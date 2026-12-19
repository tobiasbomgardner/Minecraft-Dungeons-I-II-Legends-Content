package net.weirdninja9.mcdl.event;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.mcdl.MCDL;

import java.util.List;

@Mod.EventBusSubscriber(modid = MCDL.MOD_ID, value = Dist.CLIENT)
public class MCDLEnchantTooltipEvents {

    // LOWEST priority ensures we run after vanilla & other mods have added enchantment lines
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onItemTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        List<Component> tooltip = event.getToolTip();

        // 1. Hide vanilla's "Unbreakable" tooltip line if present on any item
        tooltip.removeIf(line -> line.getContents() instanceof TranslatableContents tc
                && tc.getKey().equals("item.unbreakable"));

        // 2. Show "X/3 Enchantments" right above enchantment lines on enchantable or already-enchanted items
        int enchantCount = Math.min(3, EnchantmentHelper.getEnchantments(stack).size());
        boolean isEnchantable = stack.isEnchantable() || enchantCount > 0 || stack.getItem() instanceof EnchantedBookItem;

        if (!isEnchantable) return;

        Component header = Component.literal(enchantCount + "/3 Enchantments")
                .withStyle(ChatFormatting.LIGHT_PURPLE);

        // Find the first enchantment line in the tooltip so we insert directly above it
        int firstEnchantIndex = -1;
        for (int i = 0; i < tooltip.size(); i++) {
            if (tooltip.get(i).getContents() instanceof TranslatableContents tc
                    && tc.getKey().startsWith("enchantment.")) {
                firstEnchantIndex = i;
                break;
            }
        }

        if (firstEnchantIndex != -1) {
            tooltip.add(firstEnchantIndex, header);
        } else {
            // Item has 0 enchantments: place right after the item title (or HP/effect lines)
            int insertIndex = Math.min(1, tooltip.size());
            tooltip.add(insertIndex, header);
        }
    }
}