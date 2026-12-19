package net.weirdninja9.mcdl.init;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.weirdninja9.mcdl.MCDL;
import net.weirdninja9.mcdl.entity.effects.CameraShakeEntity;
import net.weirdninja9.mcdl.entity.effects.FallingBlockEntity;

public class MCDLEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MCDL.MOD_ID);

    //mobs
//    public static final RegistryObject<EntityType<ShardLizardScout>> SHARD_LIZARD_SCOUT =
//            ENTITY_TYPES.register("shard_lizard_scout", () -> EntityType.Builder.of(ShardLizardScout::new, MobCategory.MONSTER)
//                    .sized(2.0f, 1.0f).build("shard_lizard_scout"));
//    public static final RegistryObject<EntityType<ShardLizardTailSpike>> SHARD_LIZARD_TAIL_SPIKE =
//            ENTITY_TYPES.register("shard_lizard_tail_spike", () -> EntityType.Builder.<ShardLizardTailSpike>of(ShardLizardTailSpike::new, MobCategory.MISC)
//                    .sized(0.35f, 0.35f).build("shard_lizard_tail_spike"));

    //mini-bosses

    //bosses

    //effects
    public static final RegistryObject<EntityType<CameraShakeEntity>> CAMERA_SHAKE_ENTITY =
            ENTITY_TYPES.register("camera_shake_entity", () -> EntityType.Builder.<CameraShakeEntity>of(CameraShakeEntity::new, MobCategory.MISC)
                    .sized(0.0f, 0.0f).clientTrackingRange(64).setUpdateInterval(1).build("camera_shake_entity"));
    public static final RegistryObject<EntityType<FallingBlockEntity>> FALLING_BLOCK_ENTITY =
            ENTITY_TYPES.register("falling_block_entity", () -> EntityType.Builder.<FallingBlockEntity>of(FallingBlockEntity::new, MobCategory.MISC)
                    .sized(0.99f, 0.99f).build("falling_block_entity"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}