package net.weirdninja9.mcdl.event;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.mcdl.MCDL;

@Mod.EventBusSubscriber(modid = MCDL.MOD_ID, value = Dist.CLIENT)
public class MCDLHudEvents {
    @SubscribeEvent
    public static void onRenderGuiOverlay(RenderGuiOverlayEvent.Pre event) {
        if (event.getOverlay() == VanillaGuiOverlay.FOOD_LEVEL.type()) {
            event.setCanceled(true);
            // Lower the right-side HUD height offset so air bubbles sit flush above the hotbar
            if (event.getWindow() != null && net.minecraft.client.Minecraft.getInstance().gui instanceof ForgeGui forgeGui) {
                forgeGui.rightHeight -= 10;
            }
        }
    }
}