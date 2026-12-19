package net.weirdninja9.mcdl.init;

import net.minecraft.core.particles.ParticleType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.weirdninja9.mcdl.MCDL;

public class MCDLParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLES;
//    public static final RegistryObject<SimpleParticleType> FLAME;

    static {
        PARTICLES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, MCDL.MOD_ID);
//        FLAME = PARTICLES.register("flame", () -> new SimpleParticleType(true));
    }

    public static void register(IEventBus eventBus) {
        PARTICLES.register(eventBus);
    }
}