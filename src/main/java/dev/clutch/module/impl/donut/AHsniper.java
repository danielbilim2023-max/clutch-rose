package dev.clutch.module.impl.donut;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.EnchantSelectionSetting;
import dev.clutch.module.setting.ItemSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.StringSetting;
import dev.clutch.utils.web.DiscordWebhook;

/**
 * Auction house sniper.
 *
 * <p>Two modes. <b>Manual</b> drives the auction GUI directly: it opens the search, sorts
 * by recently listed, scans the page for the target item meeting the enchant/price
 * criteria, buys it, and optionally relists it. <b>Api</b> polls the DonutSMP auction
 * endpoint and, on a hit, buys through the GUI and then closes the auction browse screen
 * so a page does not stay open.</p>
 *
 * <p>Both modes confirm purchases in the 3-row confirmation container, and can post a
 * Discord webhook when an item lands in the inventory.</p>
 *
 * <p>Two ports of note. The item and enchantment pickers became text settings
 * ({@code minecraft:diamond_sword}, {@code sharpness:5, protection:4}) because Clutch's
 * ClickGUI only renders its own setting types. And the source's {@code thresholdMap} was
 * never populated, so its API mode could never match anything â€” here the thresholds are
 * derived from the item and price settings so the mode actually works.</p>
 */
@ModuleAnnotation(name = "AH Sniper", category = Category.PLAYER, desc = "Snipes items on the auction house for cheap")
@Environment(EnvType.CLIENT)
public class AHsniper extends Module {
   private static final Pattern PRICE_LINE = Pattern.compile("(?i).*price\\s*:\\s*\\$?.*");
   private static final Pattern PRICE_NUMBER = Pattern.compile("([\\d]+(?:\\.[\\d]+)?)\\s*([KMBT])?", Pattern.CASE_INSENSITIVE);

   public static AHsniper INSTANCE;

   public final ItemSetting snipingItem = new ItemSetting(this, "Sniping Item", Items.DIAMOND_SWORD);
   public final EnchantSelectionSetting enchantments = new EnchantSelectionSetting(this, "Enchantments");
   public final StringSetting price = new StringSetting(this, "Price", "1k");
   public final BooleanSetting quickBuy = new BooleanSetting(this, "Quick Buy", false);
   public final ModeSetting mode = new ModeSetting(this, "Mode", "Manual", "Api");
   public final StringSetting apiKey = new StringSetting(this, "Api Key", "");
   public final SliderSetting refreshDelay = new SliderSetting(this, "Refresh Delay", 2.0F, 0.0F, 100.0F, 1.0F);
   public final SliderSetting buyDelay = new SliderSetting(this, "Buy Delay", 2.0F, 0.0F, 100.0F, 1.0F);
   public final SliderSetting apiRefreshRate = new SliderSetting(this, "API Refresh Rate", 250.0F, 10.0F, 5000.0F, 10.0F);
   public final BooleanSetting showApiNotifications = new BooleanSetting(this, "Show API Notifications", true);
   public final BooleanSetting autoResell = new BooleanSetting(this, "Auto Resell", false);
   public final StringSetting resellPrice = new StringSetting(this, "Resell Price", "1k");
   public final StringSetting webhook = new StringSetting(this, "Webhook", "");

   private final HttpClient httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
   private final Gson gson = new Gson();
   private final Map<String, Double> thresholdMap = new HashMap<>();

   private int delayTicks;
   private boolean readyToBuy;
   private long lastApiQueryTime;
   private volatile boolean apiQuerying;
   private volatile boolean targetFoundInApi;
   private boolean waitingForResell;
   private boolean autoReselling;
   private boolean awaitingConfirm;
   private int retryTimer;
   private int currentAuctionStep = -1;
   private String sellerName = "";
   private boolean pendingWebhookSend;
   private Item snipedItem = Items.AIR;
   private double snipedPrice = -1.0;
   private String snipedSeller = "";
   private int resellTimeout;
   private Map<String, Integer> inventorySnapshot = Collections.emptyMap();

   public AHsniper() {
      super();
      INSTANCE = this;
      this.apiKey.setVisible(this::isApiMode);
      this.apiRefreshRate.setVisible(this::isApiMode);
      this.showApiNotifications.setVisible(this::isApiMode);
      this.refreshDelay.setVisible(this::isManualMode);
      this.resellPrice.setVisible(() -> this.autoResell.getValue());
   }

   @Override
   protected void onEnable() {
      super.onEnable();
      this.resetState();
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      this.resetState();
   }

   @EventTarget
   public void onTick(EventTick event) {
      MinecraftClient mc = EventItemUse;
      if (mc.player == null) return;

      if (this.delayTicks > 0) {
         this.delayTicks--;
         return;
      }

      if (this.mode.is("Api")) {
         this.handleApiTick(mc);
         return;
      }

      if (!this.mode.is("Manual")) return;

      ScreenHandler currentHandler = mc.player.currentScreenHandler;

      if (this.pendingWebhookSend) {
         if (this.resellTimeout-- <= 0) {
            this.pendingWebhookSend = false;
            this.inventorySnapshot = Collections.emptyMap();
         } else if (this.hasInventoryChanged(this.snipedItem)) {
            ItemStack snipedStack = this.findItemStackInInventory(this.snipedItem);
            if (snipedStack == null) {
               snipedStack = new ItemStack(this.snipedItem);
            }
            this.sendDiscordWebhook(snipedStack, this.snipedPrice, this.snipedSeller);
            this.pendingWebhookSend = false;
            this.inventorySnapshot = Collections.emptyMap();
         }
      }

      if (this.autoResell.getValue() && this.waitingForResell) {
         if (!mc.player.getInventory().getStack(0).isOf(Items.AIR)) {
            double targetPrice = parsePrice(this.resellPrice.getValue()) * mc.player.getInventory().getStack(0).getCount();
            ClientPlayNetworkHandler handler = mc.getNetworkHandler();
            if (handler != null) {
               handler.sendChatCommand("ah sell " + targetPrice);
            }
            this.delayTicks = 20;
            this.waitingForResell = false;
            return;
         }
      }

      if (this.autoReselling) {
         if (mc.player.getInventory().getStack(0).isOf(Items.AIR)) {
            this.autoReselling = false;
            this.awaitingConfirm = false;
            this.delayTicks = 40;
            return;
         }
         if (mc.player.getInventory().getSelectedSlot() != 0) {
            mc.player.getInventory().setSelectedSlot(0);
         }
         return;
      }

      if (this.awaitingConfirm) {
         this.delayTicks = 1200;
         this.awaitingConfirm = false;
         return;
      }

      if (currentHandler instanceof GenericContainerScreenHandler container) {
         if (container.getRows() == 6) {
            this.handleAuctionGui(mc, container);
         } else if (container.getRows() == 3) {
            this.handleConfirmationGui(mc, container);
         }
      } else {
         Item searchItem = this.snipingItemValue();
         String itemName = new ItemStack(searchItem).getName().getString();
         String enchantQuery = this.enchantSearchText();
         ClientPlayNetworkHandler handler = mc.getNetworkHandler();
         if (handler != null) {
            handler.sendChatCommand("ah " + itemName + " " + enchantQuery.trim());
         }
         this.delayTicks = 20;
      }
   }

   public void handleApiTick(MinecraftClient mc) {
      if (this.targetFoundInApi) {
         ScreenHandler currentHandler = mc.player.currentScreenHandler;
         if (currentHandler instanceof GenericContainerScreenHandler container) {
            this.currentAuctionStep = -1;
            if (container.getRows() == 6) {
               this.handleAuctionGui(mc, container);
               return;
            }
            if (container.getRows() == 3) {
               this.handleConfirmationGui(mc, container);
               return;
            }
         }
         if (this.currentAuctionStep == -1) {
            ClientPlayNetworkHandler handler = mc.getNetworkHandler();
            if (handler != null) {
               handler.sendChatCommand("ah " + this.sellerName);
            }
            this.currentAuctionStep = 0;
            return;
         }
         if (this.currentAuctionStep <= 40) {
            this.currentAuctionStep++;
            return;
         }
         this.targetFoundInApi = false;
         this.sellerName = "";
         return;
      }

      if (mc.currentScreen != null && mc.player.currentScreenHandler instanceof GenericContainerScreenHandler
         && mc.currentScreen.getTitle().getString().contains("Page")) {
         mc.player.closeHandledScreen();
         this.delayTicks = 20;
         return;
      }

      if (this.apiQuerying) return;

      long currentTime = System.currentTimeMillis();
      if (currentTime - this.lastApiQueryTime <= (long) this.apiRefreshRate.getValue().intValue()) return;
      this.lastApiQueryTime = currentTime;

      if (this.apiKey.getValue().isEmpty()) {
         if (this.showApiNotifications.getValue()) {
            mc.player.sendMessage(Text.of("API key is not set. Set it using /api in-game."), false);
         }
         return;
      }

      this.ensureThresholds();
      if (this.thresholdMap.isEmpty()) {
         if (this.showApiNotifications.getValue()) {
            mc.player.sendMessage(Text.of("AH Sniper: set a valid item and price first."), false);
         }
         return;
      }

      this.apiQuerying = true;
      CompletableFuture
         .supplyAsync(() -> this.queryAuctionApi(mc))
         .thenAccept(auctions -> {
            try {
               this.processApiAuctions(mc, auctions);
            } finally {
               this.apiQuerying = false;
            }
         });
   }

   /** Derives API price ceilings from the item and price settings. */
   private void ensureThresholds() {
      if (!this.thresholdMap.isEmpty()) return;
      double max = parsePrice(this.price.getValue());
      if (max <= 0.0) return;
      Identifier id = Registries.ITEM.getId(this.snipingItemValue());
      if (id == null) return;
      this.thresholdMap.put(id.toString(), max);
   }

   public void processApiAuctions(MinecraftClient mc, List<JsonObject> auctions) {
      for (JsonObject auction : auctions) {
         try {
            String itemId = auction.getAsJsonObject("item").get("id").getAsString();
            if (itemId.toLowerCase(Locale.ROOT).contains("shulker_box")) {
               continue;
            }

            long auctionPrice = auction.get("price").getAsLong();
            String seller = auction.getAsJsonObject("seller").get("name").getAsString();

            for (Map.Entry<String, Double> entry : this.thresholdMap.entrySet()) {
               String targetKey = entry.getKey();
               double maxAllowedPrice = entry.getValue();

               if (itemId.contains(targetKey) && auctionPrice <= maxAllowedPrice) {
                  if (this.showApiNotifications.getValue() && mc.player != null) {
                     mc.player.sendMessage(Text.of("Found " + itemId + " for " + this.formatPrice(auctionPrice)
                        + " (threshold: " + this.formatPrice(maxAllowedPrice) + ") from seller: " + seller), false);
                  }
                  this.targetFoundInApi = true;
                  this.sellerName = seller;
                  return;
               }
            }
         } catch (Exception e) {
            if (this.showApiNotifications.getValue() && mc.player != null) {
               mc.player.sendMessage(Text.of("Error processing auction: " + e.getMessage()), false);
            }
            break;
         }
      }
   }

   public void handleAuctionGui(MinecraftClient mc, GenericContainerScreenHandler container) {
      ItemStack sortSlot = container.getSlot(47).getStack();
      if (sortSlot.isOf(Items.AIR)) {
         this.delayTicks = 2;
         return;
      }

      for (Text tooltipLine : sortSlot.getTooltip(Item.TooltipContext.DEFAULT, mc.player, TooltipType.BASIC)) {
         String text = tooltipLine.toString();
         if (text.contains("Recently Listed") && (tooltipLine.getStyle().toString().contains("white") || text.contains("white"))) {
            mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 47, 1, SlotActionType.QUICK_MOVE, mc.player);
            this.delayTicks = 5;
            return;
         }
      }

      for (int slot = 0; slot < 44; slot++) {
         ItemStack itemStack = container.getSlot(slot).getStack();
         if (!this.isShulkerBox(itemStack) && itemStack.isOf(this.snipingItemValue()) && this.matchesCriteria(mc, itemStack)) {
            if (this.readyToBuy) {
               mc.interactionManager.clickSlot(
                  mc.player.currentScreenHandler.syncId,
                  slot,
                  1,
                  this.quickBuy.getValue() ? SlotActionType.QUICK_MOVE : SlotActionType.PICKUP,
                  mc.player);
               this.waitingForResell = true;
               this.retryTimer = 60;
               this.readyToBuy = false;
               if (this.quickBuy.getValue()) {
                  List<Text> tooltip = itemStack.getTooltip(Item.TooltipContext.DEFAULT, mc.player, TooltipType.BASIC);
                  this.prepareWebhookNotification(itemStack.getItem(), this.extractPriceFromTooltip(tooltip), "");
               }
               return;
            }
            this.readyToBuy = true;
            this.delayTicks = this.buyDelay.getValue().intValue();
            return;
         }
      }

      if (this.targetFoundInApi) {
         this.targetFoundInApi = false;
         this.sellerName = "";
         mc.player.closeHandledScreen();
         return;
      }

      mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 49, 1, SlotActionType.QUICK_MOVE, mc.player);
      this.delayTicks = this.refreshDelay.getValue().intValue();
   }

   public void handleConfirmationGui(MinecraftClient mc, GenericContainerScreenHandler container) {
      ItemStack confirmItem = container.getSlot(13).getStack();
      if (this.isShulkerBox(confirmItem)) {
         if (this.targetFoundInApi) {
            this.targetFoundInApi = false;
            this.sellerName = "";
         }
         mc.player.closeHandledScreen();
         this.delayTicks = 10;
         return;
      }

      if (this.matchesCriteria(mc, confirmItem)) {
         mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 15, 1, SlotActionType.QUICK_MOVE, mc.player);
         this.delayTicks = 20;
         List<Text> tooltip = confirmItem.getTooltip(Item.TooltipContext.DEFAULT, mc.player, TooltipType.BASIC);
         this.prepareWebhookNotification(confirmItem.getItem(), this.extractPriceFromTooltip(tooltip), "");
      }

      if (this.targetFoundInApi) {
         this.targetFoundInApi = false;
         this.sellerName = "";
      }
   }

   public double extractPriceFromTooltip(List<Text> tooltip) {
      if (tooltip == null || tooltip.isEmpty()) return -1.0;
      for (Text line : tooltip) {
         String text = line.getString();
         if (PRICE_LINE.matcher(text).matches()) {
            String cleanText = text.replaceAll("[,$]", "");
            Matcher matcher = PRICE_NUMBER.matcher(cleanText);
            if (matcher.find()) {
               String numberPart = matcher.group(1);
               String unitPart = matcher.group(2) != null ? matcher.group(2).toUpperCase(Locale.ROOT) : "";
               return parsePrice(numberPart + unitPart);
            }
         }
      }
      return -1.0;
   }

   public boolean matchesCriteria(MinecraftClient mc, ItemStack itemStack) {
      for (String spec : this.enchantSpecs(this.enchantments.getValue())) {
         if (!this.hasEnchantment(itemStack, spec)) return false;
      }

      List<Text> tooltips = itemStack.getTooltip(Item.TooltipContext.DEFAULT, mc.player, TooltipType.BASIC);
      double singleItemPrice = this.extractPriceFromTooltip(tooltips) / itemStack.getCount();
      double maxPrice = parsePrice(this.price.getValue());

      if (maxPrice <= 0.0) {
         if (mc.player != null) {
            mc.player.sendMessage(Text.of("Invalid Price"), true);
         }
         this.setEnabled(false);
         return false;
      }

      if (singleItemPrice != -1.0) {
         return singleItemPrice <= maxPrice;
      }

      if (mc.player != null) {
         mc.player.sendMessage(Text.of("Invalid Auction Item Price"), true);
      }
      this.setEnabled(false);
      return false;
   }

   // --- helpers -------------------------------------------------------------

   /** Parses {@code "1k"}, {@code "1.5m"}, {@code "2b"}, {@code "1t"}; -1 when invalid. */
   public static double parsePrice(String text) {
      if (text == null) return -1.0;
      String value = text.trim().toLowerCase(Locale.ROOT).replace(",", "").replace("$", "");
      if (value.isEmpty()) return -1.0;
      double multiplier = 1.0;
      char suffix = value.charAt(value.length() - 1);
      if (suffix == 'k' || suffix == 'm' || suffix == 'b' || suffix == 't') {
         value = value.substring(0, value.length() - 1).trim();
         multiplier = switch (suffix) {
            case 'k' -> 1_000.0;
            case 'm' -> 1_000_000.0;
            case 'b' -> 1_000_000_000.0;
            default -> 1_000_000_000_000.0;
         };
      }
      try {
         return Double.parseDouble(value) * multiplier;
      } catch (NumberFormatException invalid) {
         return -1.0;
      }
   }

   public String formatPrice(double value) {
      if (value >= 1.0E12) return String.format("%.2fT", value / 1.0E12);
      if (value >= 1.0E9) return String.format("%.2fB", value / 1.0E9);
      if (value >= 1_000_000.0) return String.format("%.2fM", value / 1_000_000.0);
      if (value >= 1_000.0) return String.format("%.2fK", value / 1_000.0);
      return String.format("%.2f", value);
   }

   private Item snipingItemValue() {
      return this.snipingItem.getItem();
   }

   private List<String> enchantSpecs(String raw) {
      if (raw == null || raw.isBlank()) return List.of();
      List<String> specs = new ArrayList<>();
      for (String part : raw.split(",")) {
         String trimmed = part.trim();
         if (!trimmed.isEmpty()) {
            specs.add(trimmed);
         }
      }
      return specs;
   }

   /** {@code spec} is {@code "sharpness"} or {@code "sharpness:5"}. */
   private boolean hasEnchantment(ItemStack stack, String spec) {
      String[] parts = spec.split("=");
      String id = parts[0].trim().toLowerCase(Locale.ROOT);
      if (id.isEmpty()) return false;
      int required = 1;
      if (parts.length > 1) {
         try {
            required = Integer.parseInt(parts[1].trim());
         } catch (NumberFormatException ignored) {
            required = 1;
         }
      }
      if (!id.contains(":")) {
         id = "minecraft:" + id;
      }
      for (Object2IntMap.Entry<RegistryEntry<Enchantment>> entry : stack.getEnchantments().getEnchantmentEntries()) {
         String entryId = entry.getKey().getKey().map(key -> key.getValue().toString()).orElse("");
         if (entryId.equals(id) && entry.getIntValue() >= required) {
            return true;
         }
      }
      return false;
   }

   private String enchantSearchText() {
      StringBuilder query = new StringBuilder();
      for (String spec : this.enchantSpecs(this.enchantments.getValue())) {
         String id = spec.split("=")[0].trim();
         if (!id.isEmpty()) {
            query.append(id).append(' ');
         }
      }
      return query.toString();
   }

   public boolean isShulkerBox(ItemStack itemStack) {
      if (itemStack == null || itemStack.isEmpty()) return false;
      return itemStack.getItem().toString().toLowerCase(Locale.ROOT).contains("shulker_box");
   }

   public void prepareWebhookNotification(Item item, double price, String seller) {
      String webhookUrl = this.webhook.getValue();
      if (webhookUrl == null || webhookUrl.isEmpty()) return;

      this.snipedItem = item != null ? item : Items.AIR;
      this.snipedPrice = price;
      this.snipedSeller = seller != null ? seller : "";
      this.inventorySnapshot = this.takeInventorySnapshot();
      this.resellTimeout = 80;
      this.pendingWebhookSend = true;
   }

   public Map<String, Integer> takeInventorySnapshot() {
      Map<String, Integer> snapshot = new HashMap<>();
      MinecraftClient mc = EventItemUse;
      if (mc.player == null) return snapshot;
      for (int slot = 0; slot < mc.player.getInventory().size(); slot++) {
         ItemStack stack = mc.player.getInventory().getStack(slot);
         if (stack != null && !stack.isOf(Items.AIR)) {
            String key = stack.getItem().toString();
            snapshot.merge(key, stack.getCount(), Integer::sum);
         }
      }
      return snapshot;
   }

   public boolean hasInventoryChanged(Item item) {
      MinecraftClient mc = EventItemUse;
      if (mc.player == null || item == null || item == Items.AIR) return false;
      Map<String, Integer> current = this.takeInventorySnapshot();
      String key = item.toString();
      return current.getOrDefault(key, 0) > this.inventorySnapshot.getOrDefault(key, 0);
   }

   public ItemStack findItemStackInInventory(Item item) {
      MinecraftClient mc = EventItemUse;
      if (mc.player == null || item == null) return null;
      for (int slot = 0; slot < mc.player.getInventory().size(); slot++) {
         ItemStack stack = mc.player.getInventory().getStack(slot);
         if (stack != null && stack.getItem() == item && !stack.isOf(Items.AIR)) {
            return stack;
         }
      }
      return null;
   }

   public void sendDiscordWebhook(ItemStack itemStack, double price, String seller) {
      String webhookUrl = this.webhook.getValue();
      if (webhookUrl == null || webhookUrl.isEmpty()) return;

      DiscordWebhook client = new DiscordWebhook(webhookUrl).setUsername("Auction Sniper");
      JsonObject embed = DiscordWebhook.embed("Item Sniped", 0xFFD700);

      String itemName = itemStack == null ? this.snipedItem.toString() : itemStack.getName().getString();
      int count = itemStack != null ? itemStack.getCount() : 1;
      DiscordWebhook.addField(embed, "Item:", count > 1 ? itemName + " x" + count : itemName, true);
      DiscordWebhook.addField(embed, "Price:", price > 0.0 ? this.formatPrice(price) : "Unknown", true);
      if (seller != null && !seller.isEmpty()) {
         DiscordWebhook.addField(embed, "Seller:", seller, true);
      }
      DiscordWebhook.setFooter(embed, "clutch", null);

      client.addEmbed(embed);
      CompletableFuture.runAsync(() -> {
         try {
            client.execute();
         } catch (Exception ignored) {
         }
      });
   }

   /** Queries the DonutSMP auction endpoint; returns an empty list on any failure. */
   public List<JsonObject> queryAuctionApi(MinecraftClient mc) {
      try {
         HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://api.donutsmp.net/v1/auction/list/1"))
            .header("Authorization", "Bearer " + this.apiKey.getValue())
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString("{\"sort\": \"recently_listed\"}"))
            .build();

         HttpResponse<String> response = this.httpClient.send(request, HttpResponse.BodyHandlers.ofString());
         if (response.statusCode() != 200) {
            this.notifyApi(mc, "API Error: " + response.statusCode());
            return List.of();
         }

         JsonArray results = this.gson.fromJson(response.body(), JsonObject.class).getAsJsonArray("result");
         List<JsonObject> auctions = new ArrayList<>();
         for (JsonElement element : results) {
            auctions.add(element.getAsJsonObject());
         }
         return auctions;
      } catch (Throwable error) {
         this.notifyApi(mc, "API Error: " + error.getMessage());
         return List.of();
      }
   }

   private void notifyApi(MinecraftClient mc, String message) {
      if (this.showApiNotifications.getValue() && mc != null && mc.player != null) {
         mc.player.sendMessage(Text.literal(message), false);
      }
   }

   public void resetState() {
      this.delayTicks = 0;
      this.readyToBuy = false;
      this.lastApiQueryTime = 0L;
      this.thresholdMap.clear();
      this.apiQuerying = false;
      this.targetFoundInApi = false;
      this.waitingForResell = false;
      this.awaitingConfirm = false;
      this.autoReselling = false;
      this.retryTimer = 0;
      this.currentAuctionStep = -1;
      this.sellerName = "";
      this.pendingWebhookSend = false;
      this.inventorySnapshot = Collections.emptyMap();
   }

   public Boolean isManualMode() {
      return this.mode.is("Manual");
   }

   public Boolean isApiMode() {
      return this.mode.is("Api");
   }
}
