package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.util.Identifier;
import net.minecraft.util.AssetInfo.TextureAssetInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import dev.clutch.Client;
import dev.clutch.module.impl.misc.SkinProtect;

@Environment(EnvType.CLIENT)
@Mixin({AbstractClientPlayerEntity.class})
public abstract class PlayerListEntryMixin {
   @Unique
   private static final Identifier CAPE_ID = Identifier.of("client", "cape");
   @Unique
   private static final TextureAssetInfo CAPE_ASSET = new TextureAssetInfo(CAPE_ID);
   @Unique
   private static final TextureAssetInfo STEVE_ASSET = new TextureAssetInfo(
      Identifier.ofVanilla("textures/entity/player/wide/steve")
   );

   @Inject(
      method = {"method_52814"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void replaceCape(CallbackInfoReturnable<SkinTextures> cir) {
      AbstractClientPlayerEntity player = (AbstractClientPlayerEntity)(Object)this;
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.player != null && Client.get() != null && Client.get().moduleManager() != null) {
         SkinProtect skinProtect = Client.get().moduleManager().get(SkinProtect.class);
         if (skinProtect != null && skinProtect.protects(player)) {
            SkinTextures old = cir.getReturnValue();
            if (old != null) {
               cir.setReturnValue(new SkinTextures(STEVE_ASSET, old.cape(), old.elytra(), PlayerSkinType.WIDE, false));
               return;
            }
         }

         boolean isLocal = player.getUuid().equals(client.player.getUuid());
         boolean isFriend = Client.get().friendManager().isFriend(player.getName().getString());
         if (isLocal || isFriend) {
            SkinTextures old = (SkinTextures)cir.getReturnValue();
            cir.setReturnValue(new SkinTextures(old.body(), CAPE_ASSET, CAPE_ASSET, old.model(), old.secure()));
         }
      }
   }
}
