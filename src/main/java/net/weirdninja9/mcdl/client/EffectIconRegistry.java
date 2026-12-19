package net.weirdninja9.mcdl.client;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.HashMap;
import java.util.Map;

public class EffectIconRegistry {
    private static final Map<ResourceLocation, String> ICON_MAP = new HashMap<>();

    static {
        ICON_MAP.put(new ResourceLocation("minecraft", "absorption"), "\uE100");
        ICON_MAP.put(new ResourceLocation("minecraft", "bad_omen"), "\uE101");
        ICON_MAP.put(new ResourceLocation("minecraft", "blindness"), "\uE102");
        ICON_MAP.put(new ResourceLocation("minecraft", "conduit_power"), "\uE103");
        ICON_MAP.put(new ResourceLocation("minecraft", "darkness"), "\uE104");
        ICON_MAP.put(new ResourceLocation("minecraft", "dolphins_grace"), "\uE105");
        ICON_MAP.put(new ResourceLocation("minecraft", "fire_resistance"), "\uE106");
        ICON_MAP.put(new ResourceLocation("minecraft", "glowing"), "\uE107");
        ICON_MAP.put(new ResourceLocation("minecraft", "haste"), "\uE108");
        ICON_MAP.put(new ResourceLocation("minecraft", "health_boost"), "\uE109");
        ICON_MAP.put(new ResourceLocation("minecraft", "heart"), "\uE10A");
        ICON_MAP.put(new ResourceLocation("minecraft", "hero_of_the_village"), "\uE10B");
        ICON_MAP.put(new ResourceLocation("minecraft", "hunger"), "\uE10C");
        ICON_MAP.put(new ResourceLocation("minecraft", "instant_damage"), "\uE10D");
        ICON_MAP.put(new ResourceLocation("minecraft", "instant_health"), "\uE10E");
        ICON_MAP.put(new ResourceLocation("minecraft", "invisibility"), "\uE10F");
        ICON_MAP.put(new ResourceLocation("minecraft", "jump_boost"), "\uE110");
        ICON_MAP.put(new ResourceLocation("minecraft", "levitation"), "\uE111");
        ICON_MAP.put(new ResourceLocation("minecraft", "luck"), "\uE112");
        ICON_MAP.put(new ResourceLocation("minecraft", "mining_fatigue"), "\uE113");
        ICON_MAP.put(new ResourceLocation("minecraft", "nausea"), "\uE114");
        ICON_MAP.put(new ResourceLocation("minecraft", "night_vision"), "\uE115");
        ICON_MAP.put(new ResourceLocation("minecraft", "poison"), "\uE116");
        ICON_MAP.put(new ResourceLocation("minecraft", "regeneration"), "\uE117");
        ICON_MAP.put(new ResourceLocation("minecraft", "resistance"), "\uE118");
        ICON_MAP.put(new ResourceLocation("minecraft", "saturation"), "\uE119");
        ICON_MAP.put(new ResourceLocation("minecraft", "slow_falling"), "\uE11A");
        ICON_MAP.put(new ResourceLocation("minecraft", "slowness"), "\uE11B");
        ICON_MAP.put(new ResourceLocation("minecraft", "speed"), "\uE11C");
        ICON_MAP.put(new ResourceLocation("minecraft", "strength"), "\uE11D");
        ICON_MAP.put(new ResourceLocation("minecraft", "unluck"), "\uE11E");
        ICON_MAP.put(new ResourceLocation("minecraft", "water_breathing"), "\uE11F");
        ICON_MAP.put(new ResourceLocation("minecraft", "weakness"), "\uE120");
        ICON_MAP.put(new ResourceLocation("minecraft", "wither"), "\uE121");
    }

    public static String getGlyph(MobEffect effect) {
        ResourceLocation id = ForgeRegistries.MOB_EFFECTS.getKey(effect);
        return id != null ? ICON_MAP.get(id) : null;
    }
}
