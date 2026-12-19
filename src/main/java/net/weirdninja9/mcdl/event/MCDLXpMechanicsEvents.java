package net.weirdninja9.mcdl.event;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.PlayLevelSoundEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingExperienceDropEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerXpEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.mcdl.MCDL;
import net.weirdninja9.mcdl.init.MCDLSounds;

@Mod.EventBusSubscriber(modid = MCDL.MOD_ID)
public class MCDLXpMechanicsEvents {
    public static final String OWNER_TAG = "mcdl_xp_owner";
    private static final int HOSTILE_XP_AMOUNT = 1; // Minimum possible XP (1 point per kill)

    @SubscribeEvent
    public static void onLivingExperienceDrop(LivingExperienceDropEvent event) {
        LivingEntity entity = event.getEntity();

        if (entity instanceof Player) {
            event.setCanceled(true);
            return;
        }

        if (entity instanceof Enemy) {
            event.setDroppedExperience(HOSTILE_XP_AMOUNT);
        }
    }

    @SubscribeEvent
    public static void onOrbSpawn(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) return;
        if (!(event.getEntity() instanceof ExperienceOrb orb)) return;

        orb.setNoGravity(true);

        // Lock onto the nearest player within 24 blocks (the killer)
        Player killer = event.getLevel().getNearestPlayer(orb, 24.0D);
        if (killer != null) {
            orb.getPersistentData().putUUID(OWNER_TAG, killer.getUUID());
        }
    }

    @SubscribeEvent
    public static void onPlayPositionSound(PlayLevelSoundEvent.AtPosition event) {
        if (event.getSound().value() == SoundEvents.PLAYER_LEVELUP) {
            event.setCanceled(true);
            if (!event.getLevel().isClientSide()) {
                event.getLevel().playSound(
                        null,
                        event.getPosition().x,
                        event.getPosition().y,
                        event.getPosition().z,
                        MCDLSounds.ENCHANTMENT_POINT_GAINED.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        if (!event.isWasDeath()) return;

        Player oldPlayer = event.getOriginal();
        Player newPlayer = event.getEntity();

        newPlayer.experienceLevel = oldPlayer.experienceLevel;
        newPlayer.experienceProgress = oldPlayer.experienceProgress;
        newPlayer.totalExperience = oldPlayer.totalExperience;
    }

    @SubscribeEvent
    public static void onPlayerLevelChange(PlayerXpEvent.LevelChange event) {
        if (event.getLevels() > 0 && !event.getEntity().level().isClientSide()) {
            Player player = event.getEntity();
            player.level().playSound(
                    null,
                    player.getX(),
                    player.getY(),
                    player.getZ(),
                    MCDLSounds.ENCHANTMENT_POINT_GAINED.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
        }
    }
}