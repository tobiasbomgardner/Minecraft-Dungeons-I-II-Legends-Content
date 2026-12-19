package net.weirdninja9.mcdl.init;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.weirdninja9.mcdl.MCDL;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MCDLSpawnEggs {

    public static final DeferredRegister<Item> SPAWN_EGGS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MCDL.MOD_ID);

    private static final List<String> MCD1_BASE_EGGS = null;
    private static final List<String> MCD1_DLC1_EGGS = null;
    private static final List<String> MCD1_DLC2_EGGS = null;
    private static final List<String> MCD1_DLC3_EGGS = null;
    private static final List<String> MCD1_DLC4_EGGS = null;
    private static final List<String> MCD1_DLC5_EGGS = null;
    private static final List<String> MCD1_DLC6_EGGS = null;
    private static final List<String> MCD1_SEASONS_EGGS = null;
    private static final List<String> MCD2_BASE_EGGS = null;
    private static final List<String> MCD2_DLC1_EGGS = null;
    private static final List<String> LEGENDS_EGGS = null;

    private static final Map<String, Integer> BACKGROUND_COLORS = new HashMap<>();
    private static final Map<String, Integer> HIGHLIGHT_COLORS = new HashMap<>();
    private static final Map<String, RegistryObject<? extends EntityType<? extends Mob>>> MOBS = new HashMap<>();
    private static void setUpMapsAndColors() {
//        BACKGROUND_COLORS.put("shard_lizard_scout", 0x3d3d43);
//        HIGHLIGHT_COLORS.put("shard_lizard_scout", 0xff0000);
//        MOBS.put("shard_lizard_scout", MCDLEntities.SHARD_LIZARD_SCOUT);
    }


    public static final Map<String, RegistryObject<Item>> ALL = new HashMap<>();
    public static final List<String> SORTED_ORDER_MCD1_BASE = new ArrayList<>();
    public static final List<String> SORTED_ORDER_THE_JUNGLE_AWAKENS = new ArrayList<>();
    public static final List<String> SORTED_ORDER_CREEPING_WINTER = new ArrayList<>();
    public static final List<String> SORTED_ORDER_HOWLING_PEAKS = new ArrayList<>();
    public static final List<String> SORTED_ORDER_FLAMES_OF_THE_NETHER = new ArrayList<>();
    public static final List<String> SORTED_ORDER_HIDDEN_DEPTHS = new ArrayList<>();
    public static final List<String> SORTED_ORDER_ECHOING_VOID = new ArrayList<>();
    public static final List<String> SORTED_ORDER_SEASONAL_ADVENTURES = new ArrayList<>();
    public static final List<String> SORTED_ORDER_MCD2_BASE = new ArrayList<>();
    public static final List<String> SORTED_ORDER_THE_HUMBLERS_AWAKEN = new ArrayList<>();
    public static final List<String> SORTED_ORDER_LEGENDS = new ArrayList<>();

    private static void registerMCD1BASE(String id, int backgroundColor, int highlightColor, RegistryObject<? extends EntityType<? extends Mob>> mob) {
        RegistryObject<Item> obj = SPAWN_EGGS.register(id, () -> new ForgeSpawnEggItem(mob, backgroundColor,
                highlightColor, new Item.Properties()));
        ALL.put(id, obj);
        SORTED_ORDER_MCD1_BASE.add(id);
    }
    private static void registerTheJungleAwakens(String id, int backgroundColor, int highlightColor, RegistryObject<? extends EntityType<? extends Mob>> mob) {
        RegistryObject<Item> obj = SPAWN_EGGS.register(id, () -> new ForgeSpawnEggItem(mob, backgroundColor,
                highlightColor, new Item.Properties()));
        ALL.put(id, obj);
        SORTED_ORDER_THE_JUNGLE_AWAKENS.add(id);
    }
    private static void registerCreepingWinter(String id, int backgroundColor, int highlightColor, RegistryObject<? extends EntityType<? extends Mob>> mob) {
        RegistryObject<Item> obj = SPAWN_EGGS.register(id, () -> new ForgeSpawnEggItem(mob, backgroundColor,
                highlightColor, new Item.Properties()));
        ALL.put(id, obj);
        SORTED_ORDER_CREEPING_WINTER.add(id);
    }
    private static void registerHowlingPeaks(String id, int backgroundColor, int highlightColor, RegistryObject<? extends EntityType<? extends Mob>> mob) {
        RegistryObject<Item> obj = SPAWN_EGGS.register(id, () -> new ForgeSpawnEggItem(mob, backgroundColor,
                highlightColor, new Item.Properties()));
        ALL.put(id, obj);
        SORTED_ORDER_HOWLING_PEAKS.add(id);
    }
    private static void registerFlamesOfTheNether(String id, int backgroundColor, int highlightColor, RegistryObject<? extends EntityType<? extends Mob>> mob) {
        RegistryObject<Item> obj = SPAWN_EGGS.register(id, () -> new ForgeSpawnEggItem(mob, backgroundColor,
                highlightColor, new Item.Properties()));
        ALL.put(id, obj);
        SORTED_ORDER_FLAMES_OF_THE_NETHER.add(id);
    }
    private static void registerHiddenDepths(String id, int backgroundColor, int highlightColor, RegistryObject<? extends EntityType<? extends Mob>> mob) {
        RegistryObject<Item> obj = SPAWN_EGGS.register(id, () -> new ForgeSpawnEggItem(mob, backgroundColor,
                highlightColor, new Item.Properties()));
        ALL.put(id, obj);
        SORTED_ORDER_HIDDEN_DEPTHS.add(id);
    }
    private static void registerEchoingVoid(String id, int backgroundColor, int highlightColor, RegistryObject<? extends EntityType<? extends Mob>> mob) {
        RegistryObject<Item> obj = SPAWN_EGGS.register(id, () -> new ForgeSpawnEggItem(mob, backgroundColor,
                highlightColor, new Item.Properties()));
        ALL.put(id, obj);
        SORTED_ORDER_ECHOING_VOID.add(id);
    }
    private static void registerSeasonalAdventure(String id, int backgroundColor, int highlightColor, RegistryObject<? extends EntityType<? extends Mob>> mob) {
        RegistryObject<Item> obj = SPAWN_EGGS.register(id, () -> new ForgeSpawnEggItem(mob, backgroundColor,
                highlightColor, new Item.Properties()));
        ALL.put(id, obj);
        SORTED_ORDER_SEASONAL_ADVENTURES.add(id);
    }
    private static void registerMCD2BASE(String id, int backgroundColor, int highlightColor, RegistryObject<? extends EntityType<? extends Mob>> mob) {
        RegistryObject<Item> obj = SPAWN_EGGS.register(id, () -> new ForgeSpawnEggItem(mob, backgroundColor,
                highlightColor, new Item.Properties()));
        ALL.put(id, obj);
        SORTED_ORDER_MCD2_BASE.add(id);
    }
    private static void registerTheHumblersAwaken(String id, int backgroundColor, int highlightColor, RegistryObject<? extends EntityType<? extends Mob>> mob) {
        RegistryObject<Item> obj = SPAWN_EGGS.register(id, () -> new ForgeSpawnEggItem(mob, backgroundColor,
                highlightColor, new Item.Properties()));
        ALL.put(id, obj);
        SORTED_ORDER_THE_HUMBLERS_AWAKEN.add(id);
    }
    private static void registerLegends(String id, int backgroundColor, int highlightColor, RegistryObject<? extends EntityType<? extends Mob>> mob) {
        RegistryObject<Item> obj = SPAWN_EGGS.register(id, () -> new ForgeSpawnEggItem(mob, backgroundColor,
                highlightColor, new Item.Properties()));
        ALL.put(id, obj);
        SORTED_ORDER_LEGENDS.add(id);
    }


    static {
        setUpMapsAndColors();
        if (MCD1_BASE_EGGS != null) {
            for (String prefix : MCD1_BASE_EGGS) {
                int backgroundColor = BACKGROUND_COLORS.get(prefix);
                int highlightColor = HIGHLIGHT_COLORS.get(prefix);
                RegistryObject<? extends EntityType<? extends Mob>> mob = MOBS.get(prefix);
                String id = prefix + "_spawn_egg";
                registerMCD1BASE(id, backgroundColor, highlightColor, mob);
            }
        }
        if (MCD1_DLC1_EGGS != null) {
            for (String prefix : MCD1_DLC1_EGGS) {
                int backgroundColor = BACKGROUND_COLORS.get(prefix);
                int highlightColor = HIGHLIGHT_COLORS.get(prefix);
                RegistryObject<? extends EntityType<? extends Mob>> mob = MOBS.get(prefix);
                String id = prefix + "_spawn_egg";
                registerTheJungleAwakens(id, backgroundColor, highlightColor, mob);
            }
        }
        if (MCD1_DLC2_EGGS != null) {
            for (String prefix : MCD1_DLC2_EGGS) {
                int backgroundColor = BACKGROUND_COLORS.get(prefix);
                int highlightColor = HIGHLIGHT_COLORS.get(prefix);
                RegistryObject<? extends EntityType<? extends Mob>> mob = MOBS.get(prefix);
                String id = prefix + "_spawn_egg";
                registerCreepingWinter(id, backgroundColor, highlightColor, mob);
            }
        }
        if (MCD1_DLC3_EGGS != null) {
            for (String prefix : MCD1_DLC3_EGGS) {
                int backgroundColor = BACKGROUND_COLORS.get(prefix);
                int highlightColor = HIGHLIGHT_COLORS.get(prefix);
                RegistryObject<? extends EntityType<? extends Mob>> mob = MOBS.get(prefix);
                String id = prefix + "_spawn_egg";
                registerHowlingPeaks(id, backgroundColor, highlightColor, mob);
            }
        }
        if (MCD1_DLC4_EGGS != null) {
            for (String prefix : MCD1_DLC4_EGGS) {
                int backgroundColor = BACKGROUND_COLORS.get(prefix);
                int highlightColor = HIGHLIGHT_COLORS.get(prefix);
                RegistryObject<? extends EntityType<? extends Mob>> mob = MOBS.get(prefix);
                String id = prefix + "_spawn_egg";
                registerFlamesOfTheNether(id, backgroundColor, highlightColor, mob);
            }
        }
        if (MCD1_DLC5_EGGS != null) {
            for (String prefix : MCD1_DLC5_EGGS) {
                int backgroundColor = BACKGROUND_COLORS.get(prefix);
                int highlightColor = HIGHLIGHT_COLORS.get(prefix);
                RegistryObject<? extends EntityType<? extends Mob>> mob = MOBS.get(prefix);
                String id = prefix + "_spawn_egg";
                registerHiddenDepths(id, backgroundColor, highlightColor, mob);
            }
        }
        if (MCD1_DLC6_EGGS != null) {
            for (String prefix : MCD1_DLC6_EGGS) {
                int backgroundColor = BACKGROUND_COLORS.get(prefix);
                int highlightColor = HIGHLIGHT_COLORS.get(prefix);
                RegistryObject<? extends EntityType<? extends Mob>> mob = MOBS.get(prefix);
                String id = prefix + "_spawn_egg";
                registerEchoingVoid(id, backgroundColor, highlightColor, mob);
            }
        }
        if (MCD1_SEASONS_EGGS != null) {
            for (String prefix : MCD1_SEASONS_EGGS) {
                int backgroundColor = BACKGROUND_COLORS.get(prefix);
                int highlightColor = HIGHLIGHT_COLORS.get(prefix);
                RegistryObject<? extends EntityType<? extends Mob>> mob = MOBS.get(prefix);
                String id = prefix + "_spawn_egg";
                registerSeasonalAdventure(id, backgroundColor, highlightColor, mob);
            }
        }
        if (MCD2_BASE_EGGS != null) {
            for (String prefix : MCD2_BASE_EGGS) {
                int backgroundColor = BACKGROUND_COLORS.get(prefix);
                int highlightColor = HIGHLIGHT_COLORS.get(prefix);
                RegistryObject<? extends EntityType<? extends Mob>> mob = MOBS.get(prefix);
                String id = prefix + "_spawn_egg";
                registerMCD2BASE(id, backgroundColor, highlightColor, mob);
            }
        }
        if (MCD2_DLC1_EGGS != null) {
            for (String prefix : MCD2_DLC1_EGGS) {
                int backgroundColor = BACKGROUND_COLORS.get(prefix);
                int highlightColor = HIGHLIGHT_COLORS.get(prefix);
                RegistryObject<? extends EntityType<? extends Mob>> mob = MOBS.get(prefix);
                String id = prefix + "_spawn_egg";
                registerTheHumblersAwaken(id, backgroundColor, highlightColor, mob);
            }
        }
        if (LEGENDS_EGGS != null) {
            for (String prefix : LEGENDS_EGGS) {
                int backgroundColor = BACKGROUND_COLORS.get(prefix);
                int highlightColor = HIGHLIGHT_COLORS.get(prefix);
                RegistryObject<? extends EntityType<? extends Mob>> mob = MOBS.get(prefix);
                String id = prefix + "_spawn_egg";
                registerLegends(id, backgroundColor, highlightColor, mob);
            }
        }
    }

    public static RegistryObject<Item> get(String id) {
        return ALL.get(id);
    }

    public static void register(IEventBus bus) {
        SPAWN_EGGS.register(bus);
    }

}