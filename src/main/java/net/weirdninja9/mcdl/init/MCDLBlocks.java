package net.weirdninja9.mcdl.init;

import com.mojang.logging.LogUtils;
import net.minecraft.util.Mth;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.weirdninja9.mcdl.MCDL;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class MCDLBlocks {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static String MOD_ID = "mcdl_content";
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MCDL.MOD_ID);

    private static final List<String> BLOCK_IDS = null;

    private static final Map<String, Block> BLOCK_MAP = new HashMap<>();
    private static final Map<String, String> BLOCK_XP = new HashMap<>();
    private static final Map<String, BlockSetType> BLOCK_SET_TYPES = new HashMap<>();
    private static final Map<String, PressurePlateBlock.Sensitivity> BLOCK_SENSITIVITY_TYPES = new HashMap<>();
    private static final Map<String, Integer> BLOCKS_WITH_INTS = new HashMap<>();
    private static final Map<String, Boolean> BLOCKS_WITH_BOOLEANS = new HashMap<>();
    private static final Map<String, Integer> LIST_INDEX = new HashMap<>();
    private static void setupBlocks() {
        blockMap();
        blockXP();
        blockSetTypes();
        blockSensitivityTypes();
        blocksWithInts();
        blocksWithBooleans();
        listIndex();
    }

    private static void blockMap() {
//        BLOCK_MAP.put("hay_bale", Blocks.HAY_BLOCK);
    }
    private static void blockXP() {
//        BLOCK_XP.put("shattered_shard_ore", "4,8");
    }
    private static void blockSetTypes() {
//        BLOCK_SET_TYPES.put("repstone_button", BlockSetType.IRON);
    }
    private static void blockSensitivityTypes() {
//        BLOCK_SENSITIVITY_TYPES.put("repstone_pressure_plate", PressurePlateBlock.Sensitivity.EVERYTHING);
    }
    private static void blocksWithInts() {
//        BLOCKS_WITH_INTS.put("repstone_button", 30);
    }
    private static void blocksWithBooleans() {
//        BLOCKS_WITH_BOOLEANS.put("repstone_button", true);
    }
    private static void listIndex() {
//        LIST_INDEX.put("repstone_button", 1);
    }

    public static final Map<String, RegistryObject<Block>> ALL = new HashMap<>();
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

    private static void registerSans_XP(String id, Supplier<? extends Block> baseBlock, int listIndex) {
        RegistryObject<Block> obj = registerBlock(id, () -> new Block(BlockBehaviour.Properties.copy(baseBlock.get()).requiresCorrectToolForDrops()));
        ALL.put(id, obj);
        clampListIndex(listIndex);
        switch (listIndex) {
            case 1 -> SORTED_ORDER_MCD1_BASE.add(id);
            case 2 -> SORTED_ORDER_THE_JUNGLE_AWAKENS.add(id);
            case 3 -> SORTED_ORDER_CREEPING_WINTER.add(id);
            case 4 -> SORTED_ORDER_HOWLING_PEAKS.add(id);
            case 5 -> SORTED_ORDER_FLAMES_OF_THE_NETHER.add(id);
            case 6 -> SORTED_ORDER_HIDDEN_DEPTHS.add(id);
            case 7 -> SORTED_ORDER_ECHOING_VOID.add(id);
            case 8 -> SORTED_ORDER_SEASONAL_ADVENTURES.add(id);
            case 9 -> SORTED_ORDER_MCD2_BASE.add(id);
            case 10 -> SORTED_ORDER_THE_HUMBLERS_AWAKEN.add(id);
            case 11 -> SORTED_ORDER_LEGENDS.add(id);
        }
    }
    private static void registerPro_XP(String id, Supplier<? extends Block> baseBlock, int minInclusive, int maxInclusive, int listIndex) {
        RegistryObject<Block> obj = registerBlock(id, () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(baseBlock.get()).requiresCorrectToolForDrops(), UniformInt.of(minInclusive, maxInclusive)));
        ALL.put(id, obj);
        clampListIndex(listIndex);
        switch (listIndex) {
            case 1 -> SORTED_ORDER_MCD1_BASE.add(id);
            case 2 -> SORTED_ORDER_THE_JUNGLE_AWAKENS.add(id);
            case 3 -> SORTED_ORDER_CREEPING_WINTER.add(id);
            case 4 -> SORTED_ORDER_HOWLING_PEAKS.add(id);
            case 5 -> SORTED_ORDER_FLAMES_OF_THE_NETHER.add(id);
            case 6 -> SORTED_ORDER_HIDDEN_DEPTHS.add(id);
            case 7 -> SORTED_ORDER_ECHOING_VOID.add(id);
            case 8 -> SORTED_ORDER_SEASONAL_ADVENTURES.add(id);
            case 9 -> SORTED_ORDER_MCD2_BASE.add(id);
            case 10 -> SORTED_ORDER_THE_HUMBLERS_AWAKEN.add(id);
            case 11 -> SORTED_ORDER_LEGENDS.add(id);
        }
    }
    private static void registerRotatedPillarBlockCOMPLETE(String id, Supplier<? extends Block> baseBlock, int listIndex) {
        RegistryObject<Block> obj;
        obj = registerBlock(id, () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(baseBlock.get()).requiresCorrectToolForDrops()));
        ALL.put(id, obj);
        clampListIndex(listIndex);
        switch (listIndex) {
            case 1 -> SORTED_ORDER_MCD1_BASE.add(id);
            case 2 -> SORTED_ORDER_THE_JUNGLE_AWAKENS.add(id);
            case 3 -> SORTED_ORDER_CREEPING_WINTER.add(id);
            case 4 -> SORTED_ORDER_HOWLING_PEAKS.add(id);
            case 5 -> SORTED_ORDER_FLAMES_OF_THE_NETHER.add(id);
            case 6 -> SORTED_ORDER_HIDDEN_DEPTHS.add(id);
            case 7 -> SORTED_ORDER_ECHOING_VOID.add(id);
            case 8 -> SORTED_ORDER_SEASONAL_ADVENTURES.add(id);
            case 9 -> SORTED_ORDER_MCD2_BASE.add(id);
            case 10 -> SORTED_ORDER_THE_HUMBLERS_AWAKEN.add(id);
            case 11 -> SORTED_ORDER_LEGENDS.add(id);
        }
    }
    private static void registerStairsCOMPLETE(String id, Supplier<? extends Block> baseBlock, Supplier<? extends Block> ingredientBlock, int listIndex) {
        RegistryObject<Block> obj = registerBlock(id, () -> new StairBlock(() -> ingredientBlock.get().defaultBlockState(),
                BlockBehaviour.Properties.copy(baseBlock.get()).requiresCorrectToolForDrops()));
        ALL.put(id, obj);
        clampListIndex(listIndex);
        switch (listIndex) {
            case 1 -> SORTED_ORDER_MCD1_BASE.add(id);
            case 2 -> SORTED_ORDER_THE_JUNGLE_AWAKENS.add(id);
            case 3 -> SORTED_ORDER_CREEPING_WINTER.add(id);
            case 4 -> SORTED_ORDER_HOWLING_PEAKS.add(id);
            case 5 -> SORTED_ORDER_FLAMES_OF_THE_NETHER.add(id);
            case 6 -> SORTED_ORDER_HIDDEN_DEPTHS.add(id);
            case 7 -> SORTED_ORDER_ECHOING_VOID.add(id);
            case 8 -> SORTED_ORDER_SEASONAL_ADVENTURES.add(id);
            case 9 -> SORTED_ORDER_MCD2_BASE.add(id);
            case 10 -> SORTED_ORDER_THE_HUMBLERS_AWAKEN.add(id);
            case 11 -> SORTED_ORDER_LEGENDS.add(id);
        }
    }
    private static void registerSlabCOMPLETE(String id, Supplier<? extends Block> baseBlock, int listIndex) {
        RegistryObject<Block> obj = registerBlock(id, () -> new SlabBlock(BlockBehaviour.Properties.copy(baseBlock.get()).requiresCorrectToolForDrops()));
        ALL.put(id, obj);
        clampListIndex(listIndex);
        switch (listIndex) {
            case 1 -> SORTED_ORDER_MCD1_BASE.add(id);
            case 2 -> SORTED_ORDER_THE_JUNGLE_AWAKENS.add(id);
            case 3 -> SORTED_ORDER_CREEPING_WINTER.add(id);
            case 4 -> SORTED_ORDER_HOWLING_PEAKS.add(id);
            case 5 -> SORTED_ORDER_FLAMES_OF_THE_NETHER.add(id);
            case 6 -> SORTED_ORDER_HIDDEN_DEPTHS.add(id);
            case 7 -> SORTED_ORDER_ECHOING_VOID.add(id);
            case 8 -> SORTED_ORDER_SEASONAL_ADVENTURES.add(id);
            case 9 -> SORTED_ORDER_MCD2_BASE.add(id);
            case 10 -> SORTED_ORDER_THE_HUMBLERS_AWAKEN.add(id);
            case 11 -> SORTED_ORDER_LEGENDS.add(id);
        }
    }
    private static void registerButtonCOMPLETE(String id, Supplier<? extends Block> baseBlock, BlockSetType blockSetType, int ticksToStayPressed, boolean arrowsCanPress, int listIndex) {
        RegistryObject<Block> obj = registerBlock(id, () -> new ButtonBlock(
                BlockBehaviour.Properties.copy(baseBlock.get()).requiresCorrectToolForDrops(), blockSetType,
                ticksToStayPressed, arrowsCanPress));
        ALL.put(id, obj);
        clampListIndex(listIndex);
        switch (listIndex) {
            case 1 -> SORTED_ORDER_MCD1_BASE.add(id);
            case 2 -> SORTED_ORDER_THE_JUNGLE_AWAKENS.add(id);
            case 3 -> SORTED_ORDER_CREEPING_WINTER.add(id);
            case 4 -> SORTED_ORDER_HOWLING_PEAKS.add(id);
            case 5 -> SORTED_ORDER_FLAMES_OF_THE_NETHER.add(id);
            case 6 -> SORTED_ORDER_HIDDEN_DEPTHS.add(id);
            case 7 -> SORTED_ORDER_ECHOING_VOID.add(id);
            case 8 -> SORTED_ORDER_SEASONAL_ADVENTURES.add(id);
            case 9 -> SORTED_ORDER_MCD2_BASE.add(id);
            case 10 -> SORTED_ORDER_THE_HUMBLERS_AWAKEN.add(id);
            case 11 -> SORTED_ORDER_LEGENDS.add(id);
        }
    }
    private static void registerPressurePlateCOMPLETE(String id, PressurePlateBlock.Sensitivity sensitivity, Supplier<? extends Block> baseBlock, BlockSetType blockSetType, int listIndex) {
        RegistryObject<Block> obj = registerBlock(id, () -> new PressurePlateBlock(sensitivity,
                BlockBehaviour.Properties.copy(baseBlock.get()).requiresCorrectToolForDrops(), blockSetType));
        ALL.put(id, obj);
        clampListIndex(listIndex);
        switch (listIndex) {
            case 1 -> SORTED_ORDER_MCD1_BASE.add(id);
            case 2 -> SORTED_ORDER_THE_JUNGLE_AWAKENS.add(id);
            case 3 -> SORTED_ORDER_CREEPING_WINTER.add(id);
            case 4 -> SORTED_ORDER_HOWLING_PEAKS.add(id);
            case 5 -> SORTED_ORDER_FLAMES_OF_THE_NETHER.add(id);
            case 6 -> SORTED_ORDER_HIDDEN_DEPTHS.add(id);
            case 7 -> SORTED_ORDER_ECHOING_VOID.add(id);
            case 8 -> SORTED_ORDER_SEASONAL_ADVENTURES.add(id);
            case 9 -> SORTED_ORDER_MCD2_BASE.add(id);
            case 10 -> SORTED_ORDER_THE_HUMBLERS_AWAKEN.add(id);
            case 11 -> SORTED_ORDER_LEGENDS.add(id);
        }
    }
    private static void registerWallCOMPLETE(String id, Supplier<? extends Block> baseBlock, int listIndex) {
        RegistryObject<Block> obj = registerBlock(id, () -> new WallBlock(BlockBehaviour.Properties.copy(baseBlock.get()).requiresCorrectToolForDrops()));
        ALL.put(id, obj);
        clampListIndex(listIndex);
        switch (listIndex) {
            case 1 -> SORTED_ORDER_MCD1_BASE.add(id);
            case 2 -> SORTED_ORDER_THE_JUNGLE_AWAKENS.add(id);
            case 3 -> SORTED_ORDER_CREEPING_WINTER.add(id);
            case 4 -> SORTED_ORDER_HOWLING_PEAKS.add(id);
            case 5 -> SORTED_ORDER_FLAMES_OF_THE_NETHER.add(id);
            case 6 -> SORTED_ORDER_HIDDEN_DEPTHS.add(id);
            case 7 -> SORTED_ORDER_ECHOING_VOID.add(id);
            case 8 -> SORTED_ORDER_SEASONAL_ADVENTURES.add(id);
            case 9 -> SORTED_ORDER_MCD2_BASE.add(id);
            case 10 -> SORTED_ORDER_THE_HUMBLERS_AWAKEN.add(id);
            case 11 -> SORTED_ORDER_LEGENDS.add(id);
        }
    }
    private static void registerDoorCOMPLETE(String id, Supplier<? extends Block> baseBlock, BlockSetType blockSetType, int listIndex) {
        RegistryObject<Block> obj = registerBlock(id, () -> new DoorBlock(BlockBehaviour.Properties.copy(baseBlock.get()).requiresCorrectToolForDrops().noOcclusion(),
                blockSetType));
        ALL.put(id, obj);
        clampListIndex(listIndex);
        switch (listIndex) {
            case 1 -> SORTED_ORDER_MCD1_BASE.add(id);
            case 2 -> SORTED_ORDER_THE_JUNGLE_AWAKENS.add(id);
            case 3 -> SORTED_ORDER_CREEPING_WINTER.add(id);
            case 4 -> SORTED_ORDER_HOWLING_PEAKS.add(id);
            case 5 -> SORTED_ORDER_FLAMES_OF_THE_NETHER.add(id);
            case 6 -> SORTED_ORDER_HIDDEN_DEPTHS.add(id);
            case 7 -> SORTED_ORDER_ECHOING_VOID.add(id);
            case 8 -> SORTED_ORDER_SEASONAL_ADVENTURES.add(id);
            case 9 -> SORTED_ORDER_MCD2_BASE.add(id);
            case 10 -> SORTED_ORDER_THE_HUMBLERS_AWAKEN.add(id);
            case 11 -> SORTED_ORDER_LEGENDS.add(id);
        }
    }
    private static void registerTrapDoorCOMPLETE(String id, Supplier<? extends Block> baseBlock, BlockSetType blockSetType, int listIndex) {
        RegistryObject<Block> obj = registerBlock(id, () -> new TrapDoorBlock(BlockBehaviour.Properties.copy(baseBlock.get()).requiresCorrectToolForDrops().noOcclusion(),
                blockSetType));
        ALL.put(id, obj);
        clampListIndex(listIndex);
        switch (listIndex) {
            case 1 -> SORTED_ORDER_MCD1_BASE.add(id);
            case 2 -> SORTED_ORDER_THE_JUNGLE_AWAKENS.add(id);
            case 3 -> SORTED_ORDER_CREEPING_WINTER.add(id);
            case 4 -> SORTED_ORDER_HOWLING_PEAKS.add(id);
            case 5 -> SORTED_ORDER_FLAMES_OF_THE_NETHER.add(id);
            case 6 -> SORTED_ORDER_HIDDEN_DEPTHS.add(id);
            case 7 -> SORTED_ORDER_ECHOING_VOID.add(id);
            case 8 -> SORTED_ORDER_SEASONAL_ADVENTURES.add(id);
            case 9 -> SORTED_ORDER_MCD2_BASE.add(id);
            case 10 -> SORTED_ORDER_THE_HUMBLERS_AWAKEN.add(id);
            case 11 -> SORTED_ORDER_LEGENDS.add(id);
        }
    }

    static {
        setupBlocks();
        if (BLOCK_IDS != null) {
            for (String id : BLOCK_IDS) {
                Block baseBlock = BLOCK_MAP.get(id);
                if (baseBlock == null) {
                    LOGGER.atError().log("Block '" + MOD_ID + ":" + id + "' has no base block!");
                    throw new IllegalStateException("No base block mapping for block '" + MOD_ID + ":" + id + "'!");
                }
                int listIndex = LIST_INDEX.get(id);
                if (isListIndexValid(listIndex)) {
                    if (BLOCK_XP.containsKey(id)) {
                        String[] splitValues = BLOCK_XP.get(id).split(",");
                        if (splitValues.length < 2) {
                            LOGGER.atError().log("Block '" + MOD_ID + ":" + id + "' has a illegal integer count of " + splitValues.length + " for xp range!");
                            StringBuilder errorValues = new StringBuilder(100);
                            for (String value : splitValues) {
                                if (!errorValues.isEmpty()) {
                                    errorValues.append(",").append(value);
                                } else {
                                    errorValues.append(value);
                                }
                            }
                            throw new IllegalArgumentException("Illegal xp range: " + errorValues.toString());
                        }
                        int xpMin = Integer.parseInt(splitValues[0].trim());
                        int xpMax = Integer.parseInt(splitValues[1].trim());
                        registerPro_XP(id, () -> baseBlock, xpMin, xpMax, listIndex);
                    } else {
                        registerSans_XP(id, () -> baseBlock, listIndex);
                    }
                } else {
                    LOGGER.atError().log("Failed to construct block '" + MOD_ID + ":" + id + "'!");
                }
            }
        }
    }

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return MCDLItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    private static void clampListIndex(int listIndex) {
        if (listIndex > 11 || listIndex < 1) {
            if (listIndex > 11) {
                LOGGER.atWarn().log("Given list index is greater than 11! (" + listIndex + ") Clamping down to 11...");
            } else {
                LOGGER.atWarn().log("Given list index is less than 1! (" + listIndex + ") Clamping up to 1...");
            }
            listIndex = Mth.clamp(listIndex, 1, 11);
            LOGGER.atInfo().log("Successfully clamped the list index! (" + listIndex + ")");
        }
    }

    private static boolean isListIndexValid(int listIndex) {
        int[] allowedIndexes = new int[] {1,2,3,4,5,6,7,8,9,10,11};
        for (int index : allowedIndexes) {
            if (listIndex == index) {
                return true;
            }
        }
        LOGGER.atError().log("List index is in valid! (" + listIndex + ") Should be a Integer between 1 and 11!");
        return false;
    }

    public static RegistryObject<Block> get(String id) {
        return ALL.get(id);
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}