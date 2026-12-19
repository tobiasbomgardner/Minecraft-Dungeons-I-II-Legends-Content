package net.weirdninja9.mcdl.event;

import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.mcdl.MCDL;
import net.weirdninja9.mcdl.entity.entities.origins.IAnimatedBoss;

public class MCDLServerEvents {
    @Mod.EventBusSubscriber(modid = MCDL.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModBuss {
        @SubscribeEvent
        public static void registerAttributes(EntityAttributeCreationEvent event) {
//            event.put(MCDLEntities.SHARD_LIZARD_SCOUT.get(), ShardLizardScout.createAttributes().build());
        }
    }

    @Mod.EventBusSubscriber(modid = MCDL.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class ForgeBuss {

        @SubscribeEvent
        public static void addDamage(LivingHurtEvent event) {
            if (!(event.getEntity() instanceof IAnimatedBoss iBoss)) return;
            iBoss.addDamage(event.getAmount(), event.getSource());
        }
    }
}