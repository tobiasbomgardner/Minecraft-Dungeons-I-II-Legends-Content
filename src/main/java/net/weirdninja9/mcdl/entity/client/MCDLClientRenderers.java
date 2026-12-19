package net.weirdninja9.mcdl.entity.client;

import net.minecraft.world.entity.EntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.mcdl.MCDL;
import net.weirdninja9.mcdl.entity.client.renders.entities.PurpleCubeOrbRenderer;

@Mod.EventBusSubscriber(modid = MCDL.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class MCDLClientRenderers {

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EntityType.EXPERIENCE_ORB, PurpleCubeOrbRenderer::new);
    }
}