package net.weirdninja9.mcdl.event;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.mcdl.MCDL;

@Mod.EventBusSubscriber(modid = MCDL.MOD_ID, value = Dist.CLIENT)
public class MCDLEnchantHudEvents {
    private static final ResourceLocation GUI_ICONS = new ResourceLocation("minecraft", "textures/gui/icons.png");
    public static final ResourceLocation ENCHANT_POINT_ICON =
            new ResourceLocation(MCDL.MOD_ID, "textures/mcd1/gui/enchantments/enchantment_point.png");

    // Bright arcane purple for the level text
    private static final int PURPLE_TEXT_COLOR = 0xD580FF;

    @SubscribeEvent
    public static void onRenderExperienceBar(RenderGuiOverlayEvent.Pre event) {
        if (event.getOverlay() != VanillaGuiOverlay.EXPERIENCE_BAR.type()) return;

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || mc.options.hideGui || !mc.gameMode.hasExperience()) return;

        // Cancel vanilla XP bar + green number so we draw our purple version cleanly
        event.setCanceled(true);

        GuiGraphics graphics = event.getGuiGraphics();
        int screenWidth = event.getWindow().getGuiScaledWidth();
        int screenHeight = event.getWindow().getGuiScaledHeight();

        // 1. Draw the retextured purple XP bar at vanilla's exact coordinates
        int barX = screenWidth / 2 - 91;
        int barY = screenHeight - 32 + 3;
        int cap = player.getXpNeededForNextLevel();

        RenderSystem.enableBlend();
        graphics.blit(GUI_ICONS, barX, barY, 0, 64, 182, 5);
        if (cap > 0) {
            int filledWidth = (int) (player.experienceProgress * 183.0F);
            if (filledWidth > 0) {
                graphics.blit(GUI_ICONS, barX, barY, 0, 69, filledWidth, 5);
            }
        }

        // 2. Draw the Enchantment Point icon (83x84 scaled to 16x16) behind where the XP level sits
        int level = player.experienceLevel;
        if (level > 0) {
            int iconSize = 16;
            int iconX = (screenWidth - iconSize) / 2;
            int iconY = screenHeight - 31 - 8;

            graphics.blit(ENCHANT_POINT_ICON, iconX, iconY, 0, 0, iconSize, iconSize, iconSize, iconSize);

            // 3. Draw the purple XP level number centered on top of the icon
            Font font = mc.font;
            String levelStr = String.valueOf(level);
            int textX = (screenWidth - font.width(levelStr)) / 2;
            int textY = screenHeight - 31 - 4;

            // Crisp dark purple outline + bright purple center text
            graphics.drawString(font, levelStr, textX + 1, textY, 0x24093B, false);
            graphics.drawString(font, levelStr, textX - 1, textY, 0x24093B, false);
            graphics.drawString(font, levelStr, textX, textY + 1, 0x24093B, false);
            graphics.drawString(font, levelStr, textX, textY - 1, 0x24093B, false);
            graphics.drawString(font, levelStr, textX, textY, PURPLE_TEXT_COLOR, false);
        }
        RenderSystem.disableBlend();
    }
}