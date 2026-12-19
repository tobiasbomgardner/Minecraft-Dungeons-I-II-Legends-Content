package net.weirdninja9.mcdl.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.weirdninja9.mcdl.MCDL;

public class MCDLSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, MCDL.MOD_ID);

    public static final RegistryObject<SoundEvent> ENCHANTMENT_POINT_GAINED =
            SOUND_EVENTS.register("enchantment_point_gained",
                    () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(MCDL.MOD_ID, "enchantment_point_gained")));
    public static final RegistryObject<SoundEvent> ENCHANTMENT_POINT_LOST =
            SOUND_EVENTS.register("enchantment_point_lost",
                    () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(MCDL.MOD_ID, "enchantment_point_lost")));

    public static void register(IEventBus modEventBus) {
        SOUND_EVENTS.register(modEventBus);
    }
}