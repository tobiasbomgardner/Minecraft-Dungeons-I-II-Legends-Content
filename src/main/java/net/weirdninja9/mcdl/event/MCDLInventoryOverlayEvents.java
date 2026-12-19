package net.weirdninja9.mcdl.event;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.mcdl.MCDL;

@Mod.EventBusSubscriber(modid = MCDL.MOD_ID, value = Dist.CLIENT)
public class MCDLInventoryOverlayEvents {
    private static final int PURPLE_TEXT_COLOR = 0xD580FF;

    @SubscribeEvent
    public static void onRenderInventoryOverlay(ScreenEvent.Render.Post event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return;

        GuiGraphics graphics = event.getGuiGraphics();
        Font font = mc.font;
        int iconSize = 16;
        int mouseX = event.getMouseX();
        int mouseY = event.getMouseY();

        // 1. Survival Inventory: Icon + number above top-left edge + hover tooltip
        if (event.getScreen() instanceof InventoryScreen screen) {
            int iconX = screen.getGuiLeft() + 2;
            int iconY = screen.getGuiTop() - iconSize - 3;

            graphics.blit(MCDLEnchantHudEvents.ENCHANT_POINT_ICON, iconX, iconY, 0, 0, iconSize, iconSize, iconSize, iconSize);

            String pointsText = String.valueOf(player.experienceLevel);
            int textX = iconX + iconSize + 4;
            int textY = iconY + (iconSize - font.lineHeight) / 2 + 1;

            graphics.drawString(font, pointsText, textX, textY, PURPLE_TEXT_COLOR, true);

            if (isHovering(mouseX, mouseY, iconX, iconY, iconSize)) {
                renderPointsTooltip(graphics, font, player.experienceLevel, mouseX, mouseY);
            }
        }

        // 2. Creative Inventory: Icon-only on the left side of the GUI + hover tooltip
        else if (event.getScreen() instanceof CreativeModeInventoryScreen screen) {
            int iconX = screen.getGuiLeft() - iconSize - 4;
            int iconY = screen.getGuiTop() + 4;

            graphics.blit(MCDLEnchantHudEvents.ENCHANT_POINT_ICON, iconX, iconY, 0, 0, iconSize, iconSize, iconSize, iconSize);

            if (isHovering(mouseX, mouseY, iconX, iconY, iconSize)) {
                renderPointsTooltip(graphics, font, player.experienceLevel, mouseX, mouseY);
            }
        }
    }

    private static boolean isHovering(int mouseX, int mouseY, int x, int y, int size) {
        return mouseX >= x && mouseX < x + size && mouseY >= y && mouseY < y + size;
    }

    private static void renderPointsTooltip(GuiGraphics graphics, Font font, int points, int mouseX, int mouseY) {
        String label = points == 1 ? "1 Enchantment Point" : points + " Enchantment Points";
        Component tooltip = Component.literal(label).withStyle(ChatFormatting.LIGHT_PURPLE);
        graphics.renderTooltip(font, tooltip, mouseX, mouseY);
    }
}