package net.weirdninja9.mcdl.init;

import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.weirdninja9.mcdl.MCDL;

public class MCDLEffects {
    public static final DeferredRegister<MobEffect> EFFECTS;
//    public static final RegistryObject<MobEffect> PARALYSIS;

    static {
        EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, MCDL.MOD_ID);
//        PARALYSIS = EFFECTS.register("paralysis", ParalysisEffect::new);
    }

    public static void register(IEventBus eventBus) {
        EFFECTS.register(eventBus);
    }
}