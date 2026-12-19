package net.weirdninja9.mcdl.mixin;

import net.weirdninja9.mcdl.event.MCDLXpMechanicsEvents;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;

@Mixin(ExperienceOrb.class)
public class ExperienceOrbHomingMixin {
    @Shadow private Player followingPlayer;

    @Inject(method = "tick", at = @At("TAIL"))
    private void mcdl$flyAtTopSpeedToOwner(CallbackInfo ci) {
        ExperienceOrb self = (ExperienceOrb) (Object) this;
        self.setNoGravity(true);

        // Always keep locked onto the owner (or nearest player within 32 blocks) regardless of height
        if (self.getPersistentData().hasUUID(MCDLXpMechanicsEvents.OWNER_TAG)) {
            UUID ownerId = self.getPersistentData().getUUID(MCDLXpMechanicsEvents.OWNER_TAG);
            Player owner = self.level().getPlayerByUUID(ownerId);
            if (owner != null && owner.isAlive()) {
                this.followingPlayer = owner;
            }
        }
        if (this.followingPlayer == null || !this.followingPlayer.isAlive()) {
            this.followingPlayer = self.level().getNearestPlayer(self, 32.0D);
        }

        if (this.followingPlayer != null && this.followingPlayer.isAlive()) {
            Vec3 targetPos = this.followingPlayer.position().add(0.0D, this.followingPlayer.getBbHeight() * 0.5D, 0.0D);
            Vec3 toPlayer = targetPos.subtract(self.position());
            double dist = toPlayer.length();

            if (dist > 0.01D) {
                Vec3 desiredVel = toPlayer.normalize().scale(0.95D);
                // Smoothly curve upward launch velocity into direct high-speed homing
                Vec3 blendedVel = self.getDeltaMovement().scale(0.55D).add(desiredVel.scale(0.45D));
                self.setDeltaMovement(blendedVel);
            }
        }
    }
}