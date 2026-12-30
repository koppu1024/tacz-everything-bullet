package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;

import java.util.Collection;

/**
 * everything弾(およびeverything弾を注入されたTaczの弾薬)が内部に収納しているアイテムの
 * NBT読み書きと、そのアイテムの「攻撃力」を算出するための共通処理。
 */
public final class TebNbtUtil {

    public static final String TAG_CONTAINED_ITEM = "TebContainedItem";

    private TebNbtUtil() {
    }

    public static boolean hasContainedItem(ItemStack stack) {
        return !readContainedItem(stack).isEmpty();
    }

    public static ItemStack readContainedItem(ItemStack stack) {
        if (stack.isEmpty() || !stack.hasTag()) {
            return ItemStack.EMPTY;
        }
        CompoundTag tag = stack.getTag();
        if (tag == null || !tag.contains(TAG_CONTAINED_ITEM, CompoundTag.TAG_COMPOUND)) {
            return ItemStack.EMPTY;
        }
        return ItemStack.of(tag.getCompound(TAG_CONTAINED_ITEM));
    }

    public static void writeContainedItem(ItemStack stack, ItemStack contained) {
        CompoundTag containedTag = new CompoundTag();
        contained.save(containedTag);
        stack.getOrCreateTag().put(TAG_CONTAINED_ITEM, containedTag);
    }

    /**
     * 収納アイテムの攻撃力属性(ATTACK_DAMAGEのベース値合計)を返す。
     * 武器のような攻撃力属性を持たないアイテムの場合は、素手と同じ+1を返す。
     */
    public static float getAttackDamage(ItemStack stack) {
        if (stack.isEmpty()) {
            return 0.0F;
        }
        Collection<AttributeModifier> modifiers = stack.getAttributeModifiers(EquipmentSlot.MAINHAND)
                .get(Attributes.ATTACK_DAMAGE);
        if (modifiers == null || modifiers.isEmpty()) {
            return 1.0F;
        }
        float total = 0.0F;
        for (AttributeModifier modifier : modifiers) {
            if (modifier.getOperation() == AttributeModifier.Operation.ADDITION) {
                total += (float) modifier.getAmount();
            }
        }
        return total <= 0.0F ? 1.0F : total;
    }
}
