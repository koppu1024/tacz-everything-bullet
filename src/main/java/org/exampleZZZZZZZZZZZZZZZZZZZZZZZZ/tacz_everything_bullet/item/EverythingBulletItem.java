package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.TebNbtUtil;

import java.util.List;
import java.util.function.Consumer;

/**
 * メインハンドに持ってオフハンドのアイテムに向かって右クリックすると、そのアイテムを
 * 内部に収納する(一度収納したら再収納は不可)。見た目・ツールチップは収納アイテムに
 * 応じて{@link EverythingBulletItemRenderer}/{@link #appendHoverText}が描画・表示する。
 */
public class EverythingBulletItem extends Item {

    public EverythingBulletItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack bulletStack = player.getItemInHand(hand);
        if (hand != InteractionHand.MAIN_HAND || TebNbtUtil.hasContainedItem(bulletStack)) {
            return InteractionResultHolder.pass(bulletStack);
        }

        ItemStack offhandStack = player.getOffhandItem();
        if (offhandStack.isEmpty()) {
            return InteractionResultHolder.pass(bulletStack);
        }

        if (!level.isClientSide) {
            ItemStack contained = offhandStack.copy();
            contained.setCount(1);
            TebNbtUtil.writeContainedItem(bulletStack, contained);
            offhandStack.shrink(1);
        }
        return InteractionResultHolder.sidedSuccess(bulletStack, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        ItemStack contained = TebNbtUtil.readContainedItem(stack);
        if (!contained.isEmpty()) {
            tooltip.add(Component.translatable("item.tacz_everything_bullet.everything_bullet.contains", contained.getHoverName())
                    .withStyle(ChatFormatting.GRAY));
        }
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return EverythingBulletItemRenderer.INSTANCE;
            }
        });
    }
}
