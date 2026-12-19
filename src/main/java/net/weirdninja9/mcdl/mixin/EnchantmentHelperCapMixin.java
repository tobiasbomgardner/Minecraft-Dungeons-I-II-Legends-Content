package net.weirdninja9.mcdl.mixin;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.LinkedHashMap;
import java.util.Map;

@Mixin(EnchantmentHelper.class)
public class EnchantmentHelperCapMixin {

    // Automatically cap any enchantment map applied to an ItemStack at 3 entries
    @ModifyVariable(method = "setEnchantments", at = @At("HEAD"), argsOnly = true)
    private static Map<Enchantment, Integer> mcdl$capMaxThreeEnchantments(Map<Enchantment, Integer> map, Map<Enchantment, Integer> ignored, ItemStack stack) {
        if (map.size() <= 3) return map;

        Map<Enchantment, Integer> capped = new LinkedHashMap<>();
        int count = 0;
        for (Map.Entry<Enchantment, Integer> entry : map.entrySet()) {
            if (count >= 3) break;
            capped.put(entry.getKey(), entry.getValue());
            count++;
        }
        return capped;
    }
}