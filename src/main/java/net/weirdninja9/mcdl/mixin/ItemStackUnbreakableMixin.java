package net.weirdninja9.mcdl.mixin;

import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.weirdninja9.mcdl.item.custom.MCDWeaponItem;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class ItemStackUnbreakableMixin {

    // Cancel all durability loss across every vanilla and modded item
    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true)
    private void mcdl$preventDurabilityLoss(int amount, RandomSource random, @Nullable ServerPlayer user, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }

    // Also report every item as non-damageable so durability bars never appear
    @Inject(method = "isDamageableItem", at = @At("HEAD"), cancellable = true)
    private void mcdl$neverDamageable(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }

    @Inject(method = "enchant", at = @At("HEAD"), cancellable = true)
    private void mcdl$capThreeEnchantmentsOnAdd(Enchantment enchantment, int level, CallbackInfo ci) {
        ItemStack self = (ItemStack) (Object) this;
        if (EnchantmentHelper.getEnchantments(self).size() >= 3) {
            ci.cancel();
        }
    }

    @Inject(method = "isEnchantable", at = @At("HEAD"), cancellable = true)
    private void mcdl$keepMaxDamageItemsEnchantable(CallbackInfoReturnable<Boolean> cir) {
        ItemStack self = (ItemStack) (Object) this;
        if (self.getMaxStackSize() == 1 && self.getMaxDamage() > 0) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "getHoverName", at = @At("RETURN"), cancellable = true)
    private void mcdl$appendWeaponBadgeToCustomName(CallbackInfoReturnable<Component> cir) {
        ItemStack self = (ItemStack) (Object) this;
        if (self.hasCustomHoverName() && self.getItem() instanceof MCDWeaponItem weapon) {
            String clean = cir.getReturnValue().getString().replaceAll("[\\uE000-\\uF8FF]", "").trim();
            cir.setReturnValue(Component.literal(clean).append(weapon.getBadge().asInlineComponent()));
        }
    }
}