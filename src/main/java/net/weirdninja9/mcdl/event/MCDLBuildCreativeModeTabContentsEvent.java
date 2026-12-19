package net.weirdninja9.mcdl.event;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.mcdl.MCDL;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Mod.EventBusSubscriber(modid = MCDL.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class MCDLBuildCreativeModeTabContentsEvent {

    @SubscribeEvent
    public static void onBuildCreativeTab(BuildCreativeModeTabContentsEvent event) {
        List<ItemStack> toRemove = new ArrayList<>();
        for (Map.Entry<ItemStack, CreativeModeTab.TabVisibility> entry : event.getEntries()) {
            ItemStack stack = entry.getKey();
            if (stack.is(Items.ENCHANTING_TABLE)) {
                toRemove.add(stack);
            } else if (stack.is(Items.ENCHANTED_BOOK)) {
                Map<Enchantment, Integer> enchants = EnchantmentHelper.getEnchantments(stack);
                if (enchants.containsKey(Enchantments.MENDING) || enchants.containsKey(Enchantments.UNBREAKING)) {
                    toRemove.add(stack);
                }
            }
        }
        toRemove.forEach(event.getEntries()::remove);
    }
}
