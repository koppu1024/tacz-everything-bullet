package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.item;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.TebNbtUtil;

/**
 * everything弾の見た目を決定するBEWLR。
 * 収納物がある場合は収納アイテムそのものの見た目をそのまま描画し、無ければ
 * everything_bullet_empty(空の弾ケース)モデルを描画する。
 * 本体Itemの登録モデルは"builtin/entity"なので、インベントリ・手持ち・地面落下、全ての
 * 描画パスがこのレンダラーを通る。
 */
public class EverythingBulletItemRenderer extends BlockEntityWithoutLevelRenderer {

    public static final EverythingBulletItemRenderer INSTANCE = new EverythingBulletItemRenderer();

    private static final ModelResourceLocation EMPTY_MODEL = new ModelResourceLocation(
            new ResourceLocation("tacz_everything_bullet", "everything_bullet_empty"), "inventory");

    private EverythingBulletItemRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack,
                              MultiBufferSource buffer, int packedLight, int packedOverlay) {
        Minecraft minecraft = Minecraft.getInstance();
        boolean leftHand = displayContext == ItemDisplayContext.FIRST_PERSON_LEFT_HAND;

        ItemStack contained = TebNbtUtil.readContainedItem(stack);
        BakedModel model;
        ItemStack renderedStack;
        if (!contained.isEmpty()) {
            renderedStack = contained;
            model = minecraft.getItemRenderer().getModel(contained, minecraft.level, null, 0);
        } else {
            renderedStack = stack;
            model = minecraft.getModelManager().getModel(EMPTY_MODEL);
        }

        poseStack.pushPose();
        minecraft.getItemRenderer().render(renderedStack, displayContext, leftHand, poseStack, buffer,
                packedLight, packedOverlay, model);
        poseStack.popPose();
    }
}
