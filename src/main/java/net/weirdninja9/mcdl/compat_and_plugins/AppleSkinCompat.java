package net.weirdninja9.mcdl.compat_and_plugins;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import squeek.appleskin.api.event.HUDOverlayEvent;
import squeek.appleskin.api.event.TooltipOverlayEvent;

public class AppleSkinCompat {

    public static void init() {
        if (ModList.get().isLoaded("appleskin")) {
            MinecraftForge.EVENT_BUS.register(new AppleSkinEvents());
        }
    }

    private static class AppleSkinEvents {
        // Cancel AppleSkin's hunger & saturation icons in item tooltips (so only our ♥ +X HP shows)
        @SubscribeEvent
        public void onAppleSkinTooltip(TooltipOverlayEvent.Pre event) {
            event.setCanceled(true);
        }

        // Cancel AppleSkin's hunger bar saturation/restoration HUD overlays since the hunger bar is hidden
        @SubscribeEvent
        public void onAppleSkinHungerHUD(HUDOverlayEvent.HungerRestored event) {
            event.setCanceled(true);
        }

        @SubscribeEvent
        public void onAppleSkinSaturationHUD(HUDOverlayEvent.Saturation event) {
            event.setCanceled(true);
        }

        @SubscribeEvent
        public void onAppleSkinExhaustionHUD(HUDOverlayEvent.Exhaustion event) {
            event.setCanceled(true);
        }
    }
}