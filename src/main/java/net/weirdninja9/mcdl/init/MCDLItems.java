package net.weirdninja9.mcdl.init;

import com.mojang.logging.LogUtils;
import net.minecraft.util.Mth;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.weirdninja9.mcdl.MCDL;
import net.weirdninja9.mcdl.item.*;
import net.weirdninja9.mcdl.item.custom.MCDWeaponItem;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MCDLItems {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static String MOD_ID = "mcdl_content";
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MCDL.MOD_ID);

    private static final List<String> ITEM_IDS = List.of(
            "axe","firebrand","highland_axe","battlestaff","battlestaff_of_terror","growing_staff","backstabber","swift_striker",
            "boneclub","bone_cudgel","anchor","encrusted_anchor","broken_sawblade","mechanized_sawblade"
    );

    public static final RegistryObject<Item> ADVANCEMENT_ICON = ITEMS.register("advancement_icon",
            () -> new Item(new Item.Properties()));


    private static final Map<String, FoodProperties> FOOD_TYPES = new HashMap<>();
    private static final Map<String, Tier> MODDED_TIERS = new HashMap<>();
    private static final Map<String, ModArmorMaterials> ARMOR_MATERIALS = new HashMap<>();
    private static final Map<String, ArmorItem.Type> ARMOR_TYPES = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> ARMOR_ITEMS = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> MODDED_TIER_MATERIALS = new HashMap<>();
    private static final Map<String, Integer> MAX_STACK_SIZE = new HashMap<>();
    private static final Map<String, Boolean> MOD_TIERS_ISFR = new HashMap<>();
    private static final Map<String, Float> FLOAT_ATTACK_DAMAGE_MODIFIERS = new HashMap<>();
    private static final Map<String, Integer> INT_ATTACK_DAMAGE_MODIFIERS = new HashMap<>();
    private static final Map<String, MCDWeaponItem.RarityBadge> ITEM_RARITIES = new HashMap<>();
    private static final Map<String, String> ID_WEAPON_TYPES = new HashMap<>();
    private static final Map<String, Integer> LIST_INDEX = new HashMap<>();

    private static void setUpMaps() {
        foodTypes();
        moddedTiers();
        armorMaterials();
        armorTypes();
        maxStackSize();
        modTiersISFR();
        intAttackDamageModifiers();
        itemRarities();
        idWeaponTypes();
        listIndex();
    }

    private static void foodTypes() {
//        FOOD_TYPES.put("bread", ModFoods.PRISM_COLOR_BREAD);
    }
    private static void moddedTiers() {
        MODDED_TIERS.put("axe", ModTiers.COMMON);
        MODDED_TIERS.put("firebrand", ModTiers.UNIQUE);
        MODDED_TIERS.put("highland_axe", ModTiers.UNIQUE);
        MODDED_TIERS.put("battlestaff", ModTiers.COMMON);
        MODDED_TIERS.put("battlestaff_of_terror", ModTiers.UNIQUE);
        MODDED_TIERS.put("growing_staff", ModTiers.UNIQUE);
        MODDED_TIERS.put("backstabber", ModTiers.COMMON);
        MODDED_TIERS.put("swift_striker", ModTiers.UNIQUE);
        MODDED_TIERS.put("boneclub", ModTiers.COMMON);
        MODDED_TIERS.put("bone_cudgel", ModTiers.UNIQUE);
        MODDED_TIERS.put("anchor", ModTiers.COMMON);
        MODDED_TIERS.put("encrusted_anchor", ModTiers.UNIQUE);
        MODDED_TIERS.put("broken_sawblade", ModTiers.COMMON);
        MODDED_TIERS.put("mechanized_sawblade", ModTiers.UNIQUE);
    }
    private static void armorMaterials() {
//        ARMOR_MATERIALS.put("red_helmet", ModArmorMaterials.RED);
    }
    private static void armorTypes() {
//        ARMOR_TYPES.put("helmet", ArmorItem.Type.HELMET);
    }
    private static void maxStackSize() {
        MAX_STACK_SIZE.put("axe", 1);
        MAX_STACK_SIZE.put("firebrand", 1);
        MAX_STACK_SIZE.put("highland_axe", 1);
        MAX_STACK_SIZE.put("battlestaff", 1);
        MAX_STACK_SIZE.put("battlestaff_of_terror", 1);
        MAX_STACK_SIZE.put("growing_staff", 1);
        MAX_STACK_SIZE.put("backstabber", 1);
        MAX_STACK_SIZE.put("swift_striker", 1);
        MAX_STACK_SIZE.put("boneclub", 1);
        MAX_STACK_SIZE.put("bone_cudgel", 1);
        MAX_STACK_SIZE.put("anchor", 1);
        MAX_STACK_SIZE.put("encrusted_anchor", 1);
        MAX_STACK_SIZE.put("broken_sawblade", 1);
        MAX_STACK_SIZE.put("mechanized_sawblade", 1);
    }
    private static void modTiersISFR() {
        MOD_TIERS_ISFR.put("axe", false);
        MOD_TIERS_ISFR.put("firebrand", true);
        MOD_TIERS_ISFR.put("highland_axe", false);
        MOD_TIERS_ISFR.put("battlestaff", false);
        MOD_TIERS_ISFR.put("battlestaff_of_terror", false);
        MOD_TIERS_ISFR.put("growing_staff", false);
        MOD_TIERS_ISFR.put("backstabber", false);
        MOD_TIERS_ISFR.put("swift_striker", false);
        MOD_TIERS_ISFR.put("boneclub", false);
        MOD_TIERS_ISFR.put("bone_cudgel", false);
        MOD_TIERS_ISFR.put("anchor", false);
        MOD_TIERS_ISFR.put("encrusted_anchor", false);
        MOD_TIERS_ISFR.put("broken_sawblade", true);
        MOD_TIERS_ISFR.put("mechanized_sawblade", true);
    }
    private static void intAttackDamageModifiers() {
        INT_ATTACK_DAMAGE_MODIFIERS.put("axe", 5);
        INT_ATTACK_DAMAGE_MODIFIERS.put("firebrand", 6);
        INT_ATTACK_DAMAGE_MODIFIERS.put("highland_axe", 6);
        INT_ATTACK_DAMAGE_MODIFIERS.put("battlestaff", 5);
        INT_ATTACK_DAMAGE_MODIFIERS.put("battlestaff_of_terror", 6);
        INT_ATTACK_DAMAGE_MODIFIERS.put("growing_staff", 6);
        INT_ATTACK_DAMAGE_MODIFIERS.put("backstabber", 5);
        INT_ATTACK_DAMAGE_MODIFIERS.put("swift_striker", 6);
        INT_ATTACK_DAMAGE_MODIFIERS.put("boneclub", 5);
        INT_ATTACK_DAMAGE_MODIFIERS.put("bone_cudgel", 6);
        INT_ATTACK_DAMAGE_MODIFIERS.put("anchor", 5);
        INT_ATTACK_DAMAGE_MODIFIERS.put("encrusted_anchor", 6);
        INT_ATTACK_DAMAGE_MODIFIERS.put("broken_sawblade", 5);
        INT_ATTACK_DAMAGE_MODIFIERS.put("mechanized_sawblade", 6);
    }
    private static void itemRarities() {
        ITEM_RARITIES.put("axe", MCDWeaponItem.RarityBadge.COMMON);
        ITEM_RARITIES.put("firebrand", MCDWeaponItem.RarityBadge.UNIQUE);
        ITEM_RARITIES.put("highland_axe", MCDWeaponItem.RarityBadge.UNIQUE);
        ITEM_RARITIES.put("battlestaff", MCDWeaponItem.RarityBadge.COMMON);
        ITEM_RARITIES.put("battlestaff_of_terror", MCDWeaponItem.RarityBadge.UNIQUE);
        ITEM_RARITIES.put("growing_staff", MCDWeaponItem.RarityBadge.UNIQUE);
        ITEM_RARITIES.put("backstabber", MCDWeaponItem.RarityBadge.COMMON);
        ITEM_RARITIES.put("swift_striker", MCDWeaponItem.RarityBadge.UNIQUE);
        ITEM_RARITIES.put("boneclub", MCDWeaponItem.RarityBadge.COMMON);
        ITEM_RARITIES.put("bone_cudgel", MCDWeaponItem.RarityBadge.UNIQUE);
        ITEM_RARITIES.put("anchor", MCDWeaponItem.RarityBadge.COMMON);
        ITEM_RARITIES.put("encrusted_anchor", MCDWeaponItem.RarityBadge.UNIQUE);
        ITEM_RARITIES.put("broken_sawblade", MCDWeaponItem.RarityBadge.COMMON);
        ITEM_RARITIES.put("mechanized_sawblade", MCDWeaponItem.RarityBadge.UNIQUE);
    }
    private static void idWeaponTypes() {
        ID_WEAPON_TYPES.put("axe", "axe");
        ID_WEAPON_TYPES.put("firebrand", "axe");
        ID_WEAPON_TYPES.put("highland_axe", "axe");
        ID_WEAPON_TYPES.put("battlestaff", "sword");
        ID_WEAPON_TYPES.put("battlestaff_of_terror", "sword");
        ID_WEAPON_TYPES.put("growing_staff", "sword");
        ID_WEAPON_TYPES.put("backstabber", "sword");
        ID_WEAPON_TYPES.put("swift_striker", "sword");
        ID_WEAPON_TYPES.put("boneclub", "axe");
        ID_WEAPON_TYPES.put("bone_cudgel", "axe");
        ID_WEAPON_TYPES.put("anchor", "axe");
        ID_WEAPON_TYPES.put("encrusted_anchor", "axe");
        ID_WEAPON_TYPES.put("broken_sawblade", "sword");
        ID_WEAPON_TYPES.put("mechanized_sawblade", "sword");
    }
    private static void listIndex() {
        LIST_INDEX.put("axe", 1);
        LIST_INDEX.put("firebrand", 1);
        LIST_INDEX.put("highland_axe", 1);
        LIST_INDEX.put("battlestaff", 1);
        LIST_INDEX.put("battlestaff_of_terror", 1);
        LIST_INDEX.put("growing_staff", 1);
        LIST_INDEX.put("backstabber", 7);
        LIST_INDEX.put("swift_striker", 7);
        LIST_INDEX.put("boneclub", 5);
        LIST_INDEX.put("bone_cudgel", 5);
        LIST_INDEX.put("anchor", 6);
        LIST_INDEX.put("encrusted_anchor", 6);
        LIST_INDEX.put("broken_sawblade", 5);
        LIST_INDEX.put("mechanized_sawblade", 5);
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



    private static void register(String id, int maxStackSize, int listIndex) {
        RegistryObject<Item> obj = ITEMS.register(id, () -> new Item(new Item.Properties().stacksTo(maxStackSize)));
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
    private static void registerFood(String id, FoodProperties foodType, int maxStackSize, int listIndex) {
        RegistryObject<Item> obj = ITEMS.register(id, () -> new Item(new Item.Properties().food(foodType).stacksTo(maxStackSize)));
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
    private static void registerMCDWeapon(String id, Tier tier, int attackDamageModifier, float attackSpeedModifier, boolean isFireResistant, MCDWeaponItem.RarityBadge rarity, int listIndex) {
        RegistryObject<Item> obj;
        if (tier != null) {
            if (isFireResistant) {
                obj = ITEMS.register(id, () -> new MCDWeaponItem(tier, attackDamageModifier,
                        attackSpeedModifier, rarity, new Item.Properties().fireResistant()));
            } else {
                obj = ITEMS.register(id, () -> new MCDWeaponItem(tier, attackDamageModifier,
                        attackSpeedModifier, rarity, new Item.Properties()));
            }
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
        } else {
            LOGGER.atError().log("Failed to create sword type item '" + MOD_ID + ":" + id + "': Item tier is null.");
        }
    }
    private static void registerArmor(String id, ModArmorMaterials armorMaterial, ArmorItem.Type armorType, MCDWeaponItem.RarityBadge rarity, int listIndex) {
        RegistryObject<Item> obj = ITEMS.register(id, () -> new ArmorItem(armorMaterial, armorType, new Item.Properties()));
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
        ALL.put("advancement_icon", ADVANCEMENT_ICON);
        setUpMaps();
        if (ITEM_IDS != null) {
            for (String id : ITEM_IDS) {
                int listIndex = LIST_INDEX.get(id);
                if (isListIndexValid(listIndex)) {
                    int maxStackSize = MAX_STACK_SIZE.get(id);
                    Tier tierType = MODDED_TIERS.get(id);
                    MCDWeaponItem.RarityBadge rarity = ITEM_RARITIES.get(id);
                    if (tierType != null) {
                        boolean isFireResistant = MOD_TIERS_ISFR.get(id);
                        int intAttackDamageModifier;
                        intAttackDamageModifier = INT_ATTACK_DAMAGE_MODIFIERS.get(id);
                        registerMCDWeapon(id, tierType, intAttackDamageModifier, -2.3F, isFireResistant, rarity, listIndex);
                    } else {
                        ModArmorMaterials armorMaterial = ARMOR_MATERIALS.get(id);
                        ArmorItem.Type armorType = ARMOR_TYPES.get(id);
                        if (armorMaterial != null && armorType != null) {
                            registerArmor(id, armorMaterial, armorType, rarity, listIndex);
                        } else {
                            register(id, maxStackSize, listIndex);
                        }
                    }
                } else {
                    LOGGER.atError().log("Failed to construct item '" + MOD_ID + ":" + id + "'!");
                }
            }
        }
    }

    public static RegistryObject<Item> get(String id) {
        return ALL.get(id);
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

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}