package net.weirdninja9.mcdl.event;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.mcdl.MCDL;

import java.text.DecimalFormat;
import java.util.List;

@Mod.EventBusSubscriber(modid = MCDL.MOD_ID, value = Dist.CLIENT)
public class MCDLTooltipEvents {
    private static final ResourceLocation ICONS_FONT = new ResourceLocation(MCDL.MOD_ID, "icons");
    private static final DecimalFormat HP_FORMAT = new DecimalFormat("0.##");

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        List<Component> tooltip = event.getToolTip();
        int insertIndex = Math.min(1, tooltip.size());

        // Special case for Cake (7 slices of +2 HP each)
        if (stack.is(net.minecraft.world.item.Items.CAKE)) {
            Component heartIcon = Component.literal("\uE010")
                    .withStyle(Style.EMPTY.withFont(ICONS_FONT));

            Component hpText = Component.literal(" +2 HP (x7)")
                    .withStyle(Style.EMPTY.withFont(Style.DEFAULT_FONT).withColor(ChatFormatting.RED));

            tooltip.add(insertIndex, Component.empty().append(heartIcon).append(hpText));
            return;
        }

        FoodProperties food = stack.getFoodProperties(event.getEntity());
        if (food != null) {
            float healAmount = food.getNutrition();
            if (healAmount <= 0) return;

            Component heartIcon = Component.literal("\uE010")
                    .withStyle(Style.EMPTY.withFont(ICONS_FONT));

            Component hpText = Component.literal(" +" + HP_FORMAT.format(healAmount) + " HP")
                    .withStyle(Style.EMPTY.withFont(Style.DEFAULT_FONT).withColor(ChatFormatting.RED));

            tooltip.add(insertIndex, Component.empty().append(heartIcon).append(hpText));
        }
    }
}