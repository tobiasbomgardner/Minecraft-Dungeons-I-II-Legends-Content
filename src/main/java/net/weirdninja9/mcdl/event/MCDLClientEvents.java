package net.weirdninja9.mcdl.event;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.mcdl.MCDL;
import net.weirdninja9.mcdl.entity.effects.CameraShakeEntity;

import java.util.List;

public class MCDLClientEvents {
    @Mod.EventBusSubscriber(modid = MCDL.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModBuss {
        @SubscribeEvent
        public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
//            event.registerLayerDefinition(MCDLClientRenderers.SHARD_LIZARD_SCOUT_LAYER, ShardLizardScoutModel::createBodyLayer);
        }
    }

    @Mod.EventBusSubscriber(modid = MCDL.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class ForgeBuss {
        @SubscribeEvent
        public static void onCameraSetup(ViewportEvent.ComputeCameraAngles event) {
            Minecraft mc = Minecraft.getInstance();
            Player player = mc.player;
            if (player == null || mc.level == null || mc.isPaused()) return;

            float delta = (float) event.getPartialTick();
            float totalShake = 0.0f;

            // Find all active CameraShakeEntities near the player and sum their shake strength
            List<CameraShakeEntity> shakes = mc.level.getEntitiesOfClass(
                    CameraShakeEntity.class,
                    player.getBoundingBox().inflate(64.0d)
            );
            for (CameraShakeEntity shake : shakes) {
                totalShake += shake.getShakeAmount(player, delta);
            }

            if (totalShake > 0.001f) {
                // Cap max shake so overlapping shakes don't flip the camera upside down
                totalShake = Math.min(totalShake, 4.0f);
                float ticks = player.tickCount + delta;

                // Smooth high-frequency camera tremor across Pitch, Yaw, and Roll
                event.setPitch(event.getPitch() + totalShake * Mth.cos(ticks * 3.1f) * 1.5f);
                event.setYaw(event.getYaw() + totalShake * Mth.sin(ticks * 2.7f) * 1.5f);
                event.setRoll(event.getRoll() + totalShake * Mth.cos(ticks * 3.5f) * 2.0f);
            }
        }
    }
}