package net.weirdninja9.mcdl.mixin;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerEatMixin {

    @Inject(method = "canEat", at = @At("HEAD"), cancellable = true)
    private void mcdl$allowEatingWhenInjured(boolean ignoreHunger, CallbackInfoReturnable<Boolean> cir) {
        Player player = (Player) (Object) this;
        if (player.getAbilities().invulnerable) {
            cir.setReturnValue(false);
            return;
        }
        // Allow eating if the item ignores hunger (Golden Apple, Chorus Fruit) OR if the player needs healing
        cir.setReturnValue(ignoreHunger || player.getHealth() < player.getMaxHealth());
    }
}