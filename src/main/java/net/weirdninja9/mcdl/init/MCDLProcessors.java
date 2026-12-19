package net.weirdninja9.mcdl.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.weirdninja9.mcdl.MCDL;
import net.weirdninja9.mcdl.worldgen.structures.processors.NoWaterInStructureProcessor;

public class MCDLProcessors {
    public static final DeferredRegister<StructureProcessorType<?>> STRUCTURE_PROCESSOR ;
    public static final RegistryObject<StructureProcessorType<NoWaterInStructureProcessor>> NO_WATER_PROCESSOR;

    static {
        STRUCTURE_PROCESSOR = DeferredRegister.create(Registries.STRUCTURE_PROCESSOR, MCDL.MOD_ID);
        NO_WATER_PROCESSOR = STRUCTURE_PROCESSOR.register("no_water_processor", () -> () -> NoWaterInStructureProcessor.CODEC);
    }

    public static void register(IEventBus eventBus) {
        STRUCTURE_PROCESSOR.register(eventBus);
    }
}