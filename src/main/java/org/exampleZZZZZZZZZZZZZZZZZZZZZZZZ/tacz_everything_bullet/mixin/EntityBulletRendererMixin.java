package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.tacz.guns.client.renderer.entity.EntityBulletRenderer;
import com.tacz.guns.entity.EntityKineticBullet;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.EverythingBulletCarrier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 発射された弾(EntityKineticBullet)が収納アイテムを持っている場合、Tacz本来の
 * 弾モデル描画をキャンセルし、代わりに収納アイテムそのものの見た目を描画する。
 */
@Mixin(EntityBulletRenderer.class)
public abstract class EntityBulletRendererMixin {

    @Inject(method = "render", at = @At("HEAD"), cancellable = true, remap = false)
    private void teb$renderContainedItem(EntityKineticBullet bullet, float yaw, float partialTicks,
                                          PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                                          CallbackInfo ci) {
        ItemStack contained = ((EverythingBulletCarrier) bullet).teb$getContainedItem();
        if (contained.isEmpty()) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        BakedModel model = minecraft.getItemRenderer().getModel(contained, bullet.level(), null, bullet.getId());

        poseStack.pushPose();
        // Taczの弾モデルは小さいスケールで描画される想定のため、通常アイテムより縮小する。
        // 見た目の縮尺は暫定値。実機で見て調整が必要。
        poseStack.scale(0.5F, 0.5F, 0.5F);
        minecraft.getItemRenderer().render(contained, ItemDisplayContext.GROUND, false, poseStack, buffer,
                packedLight, OverlayTexture.NO_OVERLAY, model);
        poseStack.popPose();

        ci.cancel();
    }
}
