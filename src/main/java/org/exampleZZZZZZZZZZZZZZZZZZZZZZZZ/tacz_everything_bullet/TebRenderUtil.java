package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/**
 * everything弾/everything銃が収納した別アイテムの見た目を、本来のアイテムの代わりに
 * そのまま描画するための共通処理。収納アイテム自身のBakedModelを取得して
 * ItemRenderer.renderに渡すだけなので、収納アイテムが通常のアイテムである限り
 * インベントリ・手持ち・地面落下のどの描画パスでも正しく表示される。
 */
public final class TebRenderUtil {

    private TebRenderUtil() {
    }

    public static void renderAsItem(ItemStack displayStack, ItemDisplayContext displayContext, PoseStack poseStack,
                                     MultiBufferSource buffer, int packedLight, int packedOverlay) {
        Minecraft minecraft = Minecraft.getInstance();
        BakedModel model = minecraft.getItemRenderer().getModel(displayStack, minecraft.level, null, 0);
        boolean leftHand = displayContext == ItemDisplayContext.FIRST_PERSON_LEFT_HAND;
        poseStack.pushPose();
        minecraft.getItemRenderer().render(displayStack, displayContext, leftHand, poseStack, buffer,
                packedLight, packedOverlay, model);
        poseStack.popPose();
    }
}
