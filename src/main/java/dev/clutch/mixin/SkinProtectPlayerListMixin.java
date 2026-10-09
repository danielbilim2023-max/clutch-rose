package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.AssetInfo.TextureAssetInfo;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import dev.clutch.Client;
import dev.clutch.module.impl.misc.SkinProtect;

@Environment(EnvType.CLIENT)
@Mixin(PlayerListEntry.class)
public abstract class SkinProtectPlayerListMixin {
   @Unique
   private static final TextureAssetInfo STEVE_ASSET = new TextureAssetInfo(
      Identifier.ofVanilla("textures/entity/player/wide/steve")
   );

   @Inject(method = {"method_52810"}, at = {@At("RETURN")}, cancellable = true)
   private void protectSkin(CallbackInfoReturnable<SkinTextures> cir) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.player == null || Client.get() == null || Client.get().moduleManager() == null) {
         return;
      }

      SkinProtect module = Client.get().moduleManager().get(SkinProtect.class);
      if (module == null || !module.isEnabled()) {
         return;
      }

      PlayerListEntry entry = (PlayerListEntry)(Object)this;
      boolean isLocal = client.player.getUuid().equals(entry.getProfile().id());
      if (!isLocal && !module.otherPlayers.getValue()) {
         return;
      }

      SkinTextures old = cir.getReturnValue();
      if (old != null) {
         cir.setReturnValue(new SkinTextures(STEVE_ASSET, old.cape(), old.elytra(), PlayerSkinType.WIDE, false));
      }
   }
}
