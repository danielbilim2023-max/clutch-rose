package dev.clutch.schematic;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Asynchronous DonutSMP auction price cache.
 *
 * <p>Fetches {@code POST https://api.donutsmp.net/v1/auction/list/1} with
 * {@code {"sort":"recently_listed"}} and keeps the <b>minimum</b> price seen per item id.
 * The worker only touches its own fields; the render thread reads an immutable snapshot.</p>
 *
 * <p><b>Scope note:</b> this is page 1 of the auction, not the whole market. Prices are
 * therefore a lower-bound sample, not a guarantee. The UI says so explicitly.</p>
 */
@Environment(EnvType.CLIENT)
public final class AuctionPriceIndex {
   public static final long CACHE_MILLIS = 60_000L;
   private static final String ENDPOINT = "https://api.donutsmp.net/v1/auction/list/1";
   private static final String REQUEST_BODY = "{\"sort\":\"recently_listed\"}";

   private static final HttpClient HTTP = HttpClient.newBuilder()
      .connectTimeout(Duration.ofSeconds(8))
      .executor(Executors.newSingleThreadExecutor(runnable -> {
         Thread thread = new Thread(runnable, "schematic-auction-http");
         thread.setDaemon(true);
         return thread;
      }))
      .build();

   private final ExecutorService worker = Executors.newSingleThreadExecutor(runnable -> {
      Thread thread = new Thread(runnable, "schematic-auction");
      thread.setDaemon(true);
      return thread;
   });
   private final AtomicBoolean fetching = new AtomicBoolean(false);
   private volatile Snapshot snapshot = Snapshot.EMPTY;

   /** Requests a refresh unless a fetch is already running or the cache is still fresh. */
   public void refresh(String apiKey, boolean force) {
      String key = apiKey == null ? "" : apiKey.trim();
      if (key.isEmpty()) {
         this.snapshot = new Snapshot(this.snapshot.prices(), this.snapshot.fetchedAt(),
            "No API key set", this.snapshot.itemCount());
         return;
      }
      if (!force && this.snapshot.fresh()) return;
      if (!this.fetching.compareAndSet(false, true)) return;

      this.snapshot = new Snapshot(this.snapshot.prices(), this.snapshot.fetchedAt(),
         "Fetching auction page 1...", this.snapshot.itemCount());
      this.worker.execute(() -> {
         try {
            Map<String, Double> prices = fetch(key);
            this.snapshot = new Snapshot(Collections.unmodifiableMap(prices), System.currentTimeMillis(),
               "OK - minimum price from auction page 1", prices.size());
         } catch (Exception exception) {
            String message = exception.getMessage() == null ? exception.getClass().getSimpleName() : exception.getMessage();
            this.snapshot = new Snapshot(this.snapshot.prices(), this.snapshot.fetchedAt(),
               "Auction error: " + message, this.snapshot.itemCount());
         } finally {
            this.fetching.set(false);
         }
      });
   }

   private static Map<String, Double> fetch(String apiKey) throws Exception {
      HttpRequest request = HttpRequest.newBuilder()
         .uri(URI.create(ENDPOINT))
         .timeout(Duration.ofSeconds(15))
         .header("Authorization", "Bearer " + apiKey)
         .header("Content-Type", "application/json")
         .header("Accept", "application/json")
         .header("Accept-Encoding", "identity")
         .POST(HttpRequest.BodyPublishers.ofString(REQUEST_BODY))
         .build();
      HttpResponse<String> response = HTTP.send(request, HttpResponse.BodyHandlers.ofString());
      if (response.statusCode() != 200) {
         throw new IllegalStateException("HTTP " + response.statusCode());
      }

      JsonElement parsed = JsonParser.parseString(response.body());
      if (!parsed.isJsonObject()) throw new IllegalStateException("malformed JSON");
      JsonElement result = parsed.getAsJsonObject().get("result");
      if (result == null || !result.isJsonArray()) throw new IllegalStateException("missing result[]");

      JsonArray rows = result.getAsJsonArray();
      Map<String, Double> prices = new HashMap<>();
      for (JsonElement rowElement : rows) {
         if (!rowElement.isJsonObject()) continue;
         JsonObject row = rowElement.getAsJsonObject();
         JsonElement itemElement = row.get("item");
         if (itemElement == null || !itemElement.isJsonObject()) continue;
         JsonElement idElement = itemElement.getAsJsonObject().get("id");
         JsonElement priceElement = row.get("price");
         if (idElement == null || priceElement == null) continue;
         String id = normalize(idElement.getAsString());
         double price = readPrice(priceElement);
         if (id.isEmpty() || !Double.isFinite(price) || price <= 0.0) continue;
         prices.merge(id, price, Math::min);
      }
      return prices;
   }

   private static double readPrice(JsonElement element) {
      try {
         if (element.isJsonPrimitive()) {
            if (element.getAsJsonPrimitive().isString()) {
               String text = element.getAsString().replace(",", "").replace("$", "").trim();
               return Double.parseDouble(text);
            }
            return element.getAsDouble();
         }
         if (element.isJsonObject()) {
            JsonElement value = element.getAsJsonObject().get("amount");
            if (value != null) return readPrice(value);
         }
      } catch (RuntimeException ignored) {
      }
      return Double.NaN;
   }

   /** Strips the namespace and lowercases so {@code minecraft:stone} matches {@code STONE}. */
   public static String normalize(String id) {
      if (id == null) return "";
      String text = id.trim().toLowerCase(Locale.ROOT);
      if (text.startsWith("minecraft:")) {
         text = text.substring("minecraft:".length());
      }
      return text;
   }

   public Map<String, Double> prices() {
      return this.snapshot.prices();
   }

   /** Minimum known price for an item registry id, or {@link Double#NaN} when unknown. */
   public double priceFor(String itemId) {
      Double value = this.snapshot.prices().get(normalize(itemId));
      return value == null ? Double.NaN : value;
   }

   public String status() {
      return this.snapshot.status();
   }

   public boolean isFresh() {
      return this.snapshot.fresh();
   }

   public int itemCount() {
      return this.snapshot.itemCount();
   }

   /** True while the background worker is fetching; the UI can show a non-blocking spinner. */
   public boolean isFetching() {
      return this.fetching.get();
   }

   /** Milliseconds since the last successful/attempted snapshot, or -1 when never fetched. */
   public long ageMillis() {
      long fetchedAt = this.snapshot.fetchedAt();
      return fetchedAt <= 0L ? -1L : Math.max(0L, System.currentTimeMillis() - fetchedAt);
   }

   private record Snapshot(Map<String, Double> prices, long fetchedAt, String status, int itemCount) {
      private static final Snapshot EMPTY = new Snapshot(Map.of(), 0L, "Prices not loaded", 0);

      private boolean fresh() {
         return !this.prices.isEmpty() && System.currentTimeMillis() - this.fetchedAt < CACHE_MILLIS;
      }
   }
}
