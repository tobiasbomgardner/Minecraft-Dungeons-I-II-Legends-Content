package net.weirdninja9.mcdl.mixin;

import net.minecraft.world.level.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRules.class)
public class GameRulesMixin {

    @Inject(method = "callVisitorCap", at = @At("HEAD"), cancellable = true)
    private static <T extends GameRules.Value<T>> void mcdl$hideNaturalRegenRule(GameRules.GameRuleTypeVisitor visitor, GameRules.Key<T> key, GameRules.Type<T> type, CallbackInfo ci) {
        if (key == GameRules.RULE_NATURAL_REGENERATION) {
            ci.cancel();
        }
    }
}