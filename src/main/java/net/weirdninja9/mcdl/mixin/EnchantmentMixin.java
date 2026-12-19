package net.weirdninja9.mcdl.mixin;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Enchantment.class)
public class EnchantmentMixin {

    private boolean mcdl$isRemovedEnchantment() {
        Enchantment self = (Enchantment) (Object) this;
        return self == Enchantments.MENDING || self == Enchantments.UNBREAKING;
    }

    @Inject(method = "canEnchant", at = @At("HEAD"), cancellable = true)
    private void mcdl$blockCanEnchant(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (mcdl$isRemovedEnchantment()) cir.setReturnValue(false);
    }

    @Inject(method = "canApplyAtEnchantingTable", at = @At("HEAD"), cancellable = true, remap = false)
    private void mcdl$blockEnchantingTable(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (mcdl$isRemovedEnchantment()) cir.setReturnValue(false);
    }

    @Inject(method = "isTradeable", at = @At("HEAD"), cancellable = true)
    private void mcdl$blockVillagerTrades(CallbackInfoReturnable<Boolean> cir) {
        if (mcdl$isRemovedEnchantment()) cir.setReturnValue(false);
    }

    @Inject(method = "isDiscoverable", at = @At("HEAD"), cancellable = true)
    private void mcdl$blockLootDiscovery(CallbackInfoReturnable<Boolean> cir) {
        if (mcdl$isRemovedEnchantment()) cir.setReturnValue(false);
    }
}