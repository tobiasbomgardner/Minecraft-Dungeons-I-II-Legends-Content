package net.weirdninja9.mcdl;

import com.mojang.logging.LogUtils;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.weirdninja9.mcdl.compat_and_plugins.AppleSkinCompat;
import net.weirdninja9.mcdl.init.*;
import net.weirdninja9.mcdl.loot.RemoveDisabledEnchantsModifier;
import org.slf4j.Logger;

@Mod(MCDL.MOD_ID)
public class MCDL {
    public static final String MOD_ID = "mcdl_content";
    private static final Logger LOGGER = LogUtils.getLogger();

    public MCDL(FMLJavaModLoadingContext context) {
        IEventBus bus = context.getModEventBus();
        MCDLBlocks.register(bus);
        MCDLCreativeModeTabs.register(bus);
        MCDLEntities.register(bus);
        MCDLItems.register(bus);
        MCDLParticles.register(bus);
        MCDLProcessors.register(bus);
        MCDLSounds.register(bus);
        MCDLSpawnEggs.register(bus);
//        ModBlockEntities.register(bus);
//        ModStructures.register(bus);
        RemoveDisabledEnchantsModifier.register(bus);
//        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, MCDLConfigHandler.CLIENT_SPEC);
//        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, MCDLConfigHandler.COMMON_SPEC);
        bus.addListener(this::setUp);
        bus.addListener(this::clientSetup);
        bus.addListener(this::complete);
//        bus.addListener(this::onModConfigInit);
    }

    private void setUp(final FMLCommonSetupEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(AppleSkinCompat::init);
    }

    private void complete(final FMLLoadCompleteEvent event) {}

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {}
    }
}
