package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.tacz.guns.client.renderer.item.GunItemRendererWrapper;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.TebNbtUtil;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.TebRenderUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * everything銃でボーナスアイテムが注入された銃は、Tacz本来の(ジェコリブ/VBOによる)
 * 複雑な銃モデル描画をキャンセルし、代わりに組み合わせたアイテムそのものの見た目を
 * 描画する。GunItemRendererWrapperのrenderByItem相当メソッドは、このjarでは
 * SRG名(m_108829_)のまま保持されている。
 */
@Mixin(GunItemRendererWrapper.class)
public abstract class GunItemRendererWrapperMixin {

    @Inject(method = "m_108829_", at = @At("HEAD"), cancellable = true, remap = false)
    private void teb$renderGunBonusItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack,
                                         MultiBufferSource buffer, int packedLight, int packedOverlay, CallbackInfo ci) {
        ItemStack bonusItem = TebNbtUtil.readGunBonusItem(stack);
        if (bonusItem.isEmpty()) {
            return;
        }
        TebRenderUtil.renderAsItem(bonusItem, displayContext, poseStack, buffer, packedLight, packedOverlay);
        ci.cancel();
    }
}
