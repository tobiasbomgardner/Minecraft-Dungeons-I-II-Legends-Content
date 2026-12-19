package net.weirdninja9.mcdl.item;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;

public class ModTiers {
    public static final Tier COMMON = new ForgeTier(0, 0, 0.0f, 2.0f, 0,
            BlockTags.NEEDS_IRON_TOOL, () -> null);
    public static final Tier RARE = new ForgeTier(0, 0, 0.0f, 3.0f, 0,
            BlockTags.NEEDS_DIAMOND_TOOL, () -> null);
    public static final Tier SPECIAL = new ForgeTier(0, 0, 0.0f, 3.5f, 0,
            BlockTags.NEEDS_DIAMOND_TOOL, () -> null);
    public static final Tier UNIQUE = new ForgeTier(0, 0, 0.0f, 4.5f, 0,
            BlockTags.NEEDS_DIAMOND_TOOL, () -> null);
}