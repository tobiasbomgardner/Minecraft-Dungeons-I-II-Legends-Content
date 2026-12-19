package net.weirdninja9.mcdl.mixin;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.server.commands.EnchantCommand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collection;

@Mixin(EnchantCommand.class)
public class EnchantCommandMixin {
    private static final SimpleCommandExceptionType ERROR_MAX_ENCHANTS =
            new SimpleCommandExceptionType(Component.literal("This item has reached its max enchantment amount (3/3)"));

    @Inject(method = "enchant", at = @At("HEAD"))
    private static void mcdl$checkThreeEnchantCap(CommandSourceStack source, Collection<? extends Entity> targets, Holder<Enchantment> enchantment, int level, CallbackInfoReturnable<Integer> cir) throws CommandSyntaxException {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity living) {
                ItemStack stack = living.getMainHandItem();
                if (!stack.isEmpty()
                        && !EnchantmentHelper.getEnchantments(stack).containsKey(enchantment.value())
                        && EnchantmentHelper.getEnchantments(stack).size() >= 3) {
                    throw ERROR_MAX_ENCHANTS.create();
                }
            }
        }
    }
}