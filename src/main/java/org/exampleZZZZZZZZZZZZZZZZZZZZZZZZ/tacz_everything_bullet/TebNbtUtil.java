package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;

import java.util.Collection;

/**
 * everything弾/everything銃が内部に収納している他のアイテムのNBT読み書きと、
 * そのアイテムの「攻撃力」を算出するための共通処理。
 */
public final class TebNbtUtil {

    /** everything弾(およびeverything弾を注入されたTaczの弾薬)が収納しているアイテム */
    public static final String TAG_CONTAINED_ITEM = "TebContainedItem";
    /** everything銃(第1段階)が記憶している元の銃本体のItemStack */
    public static final String TAG_BASE_GUN = "TebBaseGun";
    /** everything銃を注入されたTaczの銃が収納している、組み合わせたアイテム */
    public static final String TAG_GUN_BONUS_ITEM = "TebGunBonusItem";

    private TebNbtUtil() {
    }

    public static boolean hasContainedItem(ItemStack stack) {
        return hasTaggedItem(stack, TAG_CONTAINED_ITEM);
    }

    public static ItemStack readContainedItem(ItemStack stack) {
        return readTaggedItem(stack, TAG_CONTAINED_ITEM);
    }

    public static void writeContainedItem(ItemStack stack, ItemStack contained) {
        writeTaggedItem(stack, TAG_CONTAINED_ITEM, contained);
    }

    public static boolean hasBaseGun(ItemStack stack) {
        return hasTaggedItem(stack, TAG_BASE_GUN);
    }

    public static ItemStack readBaseGun(ItemStack stack) {
        return readTaggedItem(stack, TAG_BASE_GUN);
    }

    public static void writeBaseGun(ItemStack stack, ItemStack baseGun) {
        writeTaggedItem(stack, TAG_BASE_GUN, baseGun);
    }

    public static boolean hasGunBonusItem(ItemStack stack) {
        return hasTaggedItem(stack, TAG_GUN_BONUS_ITEM);
    }

    public static ItemStack readGunBonusItem(ItemStack stack) {
        return readTaggedItem(stack, TAG_GUN_BONUS_ITEM);
    }

    public static void writeGunBonusItem(ItemStack stack, ItemStack bonusItem) {
        writeTaggedItem(stack, TAG_GUN_BONUS_ITEM, bonusItem);
    }

    private static boolean hasTaggedItem(ItemStack stack, String tagName) {
        return !readTaggedItem(stack, tagName).isEmpty();
    }

    private static ItemStack readTaggedItem(ItemStack stack, String tagName) {
        if (stack.isEmpty() || !stack.hasTag()) {
            return ItemStack.EMPTY;
        }
        CompoundTag tag = stack.getTag();
        if (tag == null || !tag.contains(tagName, CompoundTag.TAG_COMPOUND)) {
            return ItemStack.EMPTY;
        }
        return ItemStack.of(tag.getCompound(tagName));
    }

    private static void writeTaggedItem(ItemStack stack, String tagName, ItemStack value) {
        CompoundTag valueTag = new CompoundTag();
        value.save(valueTag);
        stack.getOrCreateTag().put(tagName, valueTag);
    }

    /**
     * 指定アイテムの攻撃力属性(ATTACK_DAMAGEのベース値合計)を返す。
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
