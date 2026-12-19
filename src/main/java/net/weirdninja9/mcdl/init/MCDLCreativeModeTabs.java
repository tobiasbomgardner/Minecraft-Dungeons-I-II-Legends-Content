package net.weirdninja9.mcdl.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.weirdninja9.mcdl.MCDL;

public class MCDLCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MCDL.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MCD1_BASE = CREATIVE_MODE_TABS.register("mcd1_base",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Items.DIRT_PATH))
                    .title(Component.translatable("creativetabs.mcdl_content.mcd1_base"))
                    .displayItems((pParameters, pOutput) -> {
                        MCDLBlocks.SORTED_ORDER_MCD1_BASE.forEach(k -> pOutput.accept(MCDLBlocks.get(k).get()));
                        MCDLItems.SORTED_ORDER_MCD1_BASE.forEach(k -> pOutput.accept(MCDLItems.get(k).get()));
                        MCDLSpawnEggs.SORTED_ORDER_MCD1_BASE.forEach(k -> pOutput.accept(MCDLSpawnEggs.get(k).get()));
                    })
                    .build());
    public static final RegistryObject<CreativeModeTab> THE_JUNGLE_AWAKENS = CREATIVE_MODE_TABS.register("the_jungle_awakens",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Items.JUNGLE_LEAVES))
                    .title(Component.translatable("creativetabs.mcdl_content.the_jungle_awakens"))
                    .displayItems((pParameters, pOutput) -> {
                        MCDLBlocks.SORTED_ORDER_THE_JUNGLE_AWAKENS.forEach(k -> pOutput.accept(MCDLBlocks.get(k).get()));
                        MCDLItems.SORTED_ORDER_THE_JUNGLE_AWAKENS.forEach(k -> pOutput.accept(MCDLItems.get(k).get()));
                        MCDLSpawnEggs.SORTED_ORDER_THE_JUNGLE_AWAKENS.forEach(k -> pOutput.accept(MCDLSpawnEggs.get(k).get()));
                    })
                    .build());
    public static final RegistryObject<CreativeModeTab> CREEPING_WINTER = CREATIVE_MODE_TABS.register("creeping_winter",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Items.SNOW_BLOCK))
                    .title(Component.translatable("creativetabs.mcdl_content.creeping_winter"))
                    .displayItems((pParameters, pOutput) -> {
                        MCDLBlocks.SORTED_ORDER_CREEPING_WINTER.forEach(k -> pOutput.accept(MCDLBlocks.get(k).get()));
                        MCDLItems.SORTED_ORDER_CREEPING_WINTER.forEach(k -> pOutput.accept(MCDLItems.get(k).get()));
                        MCDLSpawnEggs.SORTED_ORDER_CREEPING_WINTER.forEach(k -> pOutput.accept(MCDLSpawnEggs.get(k).get()));
                    })
                    .build());
    public static final RegistryObject<CreativeModeTab> HOWLING_PEAKS = CREATIVE_MODE_TABS.register("howling_peaks",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Items.GOAT_HORN))
                    .title(Component.translatable("creativetabs.mcdl_content.howling_peaks"))
                    .displayItems((pParameters, pOutput) -> {
                        MCDLBlocks.SORTED_ORDER_HOWLING_PEAKS.forEach(k -> pOutput.accept(MCDLBlocks.get(k).get()));
                        MCDLItems.SORTED_ORDER_HOWLING_PEAKS.forEach(k -> pOutput.accept(MCDLItems.get(k).get()));
                        MCDLSpawnEggs.SORTED_ORDER_HOWLING_PEAKS.forEach(k -> pOutput.accept(MCDLSpawnEggs.get(k).get()));
                    })
                    .build());
    public static final RegistryObject<CreativeModeTab> FLAMES_OF_THE_NETHER = CREATIVE_MODE_TABS.register("flames_of_the_nether",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Items.NETHER_STAR))
                    .title(Component.translatable("creativetabs.mcdl_content.flames_of_the_nether"))
                    .displayItems((pParameters, pOutput) -> {
                        MCDLBlocks.SORTED_ORDER_FLAMES_OF_THE_NETHER.forEach(k -> pOutput.accept(MCDLBlocks.get(k).get()));
                        MCDLItems.SORTED_ORDER_FLAMES_OF_THE_NETHER.forEach(k -> pOutput.accept(MCDLItems.get(k).get()));
                        MCDLSpawnEggs.SORTED_ORDER_FLAMES_OF_THE_NETHER.forEach(k -> pOutput.accept(MCDLSpawnEggs.get(k).get()));
                    })
                    .build());
    public static final RegistryObject<CreativeModeTab> HIDDEN_DEPTHS = CREATIVE_MODE_TABS.register("hidden_depths",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Items.FIRE_CORAL))
                    .title(Component.translatable("creativetabs.mcdl_content.hidden_depths"))
                    .displayItems((pParameters, pOutput) -> {
                        MCDLBlocks.SORTED_ORDER_HIDDEN_DEPTHS.forEach(k -> pOutput.accept(MCDLBlocks.get(k).get()));
                        MCDLItems.SORTED_ORDER_HIDDEN_DEPTHS.forEach(k -> pOutput.accept(MCDLItems.get(k).get()));
                        MCDLSpawnEggs.SORTED_ORDER_HIDDEN_DEPTHS.forEach(k -> pOutput.accept(MCDLSpawnEggs.get(k).get()));
                    })
                    .build());
    public static final RegistryObject<CreativeModeTab> ECHOING_VOID = CREATIVE_MODE_TABS.register("echoing_void",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Items.END_STONE))
                    .title(Component.translatable("creativetabs.mcdl_content.echoing_void"))
                    .displayItems((pParameters, pOutput) -> {
                        MCDLBlocks.SORTED_ORDER_ECHOING_VOID.forEach(k -> pOutput.accept(MCDLBlocks.get(k).get()));
                        MCDLItems.SORTED_ORDER_ECHOING_VOID.forEach(k -> pOutput.accept(MCDLItems.get(k).get()));
                        MCDLSpawnEggs.SORTED_ORDER_ECHOING_VOID.forEach(k -> pOutput.accept(MCDLSpawnEggs.get(k).get()));
                    })
                    .build());
    public static final RegistryObject<CreativeModeTab> SEASONAL_ADVENTURES = CREATIVE_MODE_TABS.register("seasonal_adventures",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Items.GRASS_BLOCK))
                    .title(Component.translatable("creativetabs.mcdl_content.seasonal_adventures"))
                    .displayItems((pParameters, pOutput) -> {
                        MCDLBlocks.SORTED_ORDER_SEASONAL_ADVENTURES.forEach(k -> pOutput.accept(MCDLBlocks.get(k).get()));
                        MCDLItems.SORTED_ORDER_SEASONAL_ADVENTURES.forEach(k -> pOutput.accept(MCDLItems.get(k).get()));
                        MCDLSpawnEggs.SORTED_ORDER_SEASONAL_ADVENTURES.forEach(k -> pOutput.accept(MCDLSpawnEggs.get(k).get()));
                    })
                    .build());
    public static final RegistryObject<CreativeModeTab> MDC2_BASE = CREATIVE_MODE_TABS.register("mcd2_base",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Items.SCULK))
                    .title(Component.translatable("creativetabs.mcdl_content.mcd2_base"))
                    .displayItems((pParameters, pOutput) -> {
                        MCDLBlocks.SORTED_ORDER_MCD2_BASE.forEach(k -> pOutput.accept(MCDLBlocks.get(k).get()));
                        MCDLItems.SORTED_ORDER_MCD2_BASE.forEach(k -> pOutput.accept(MCDLItems.get(k).get()));
                        MCDLSpawnEggs.SORTED_ORDER_MCD2_BASE.forEach(k -> pOutput.accept(MCDLSpawnEggs.get(k).get()));
                    })
                    .build());
    public static final RegistryObject<CreativeModeTab> THE_HUMBLERS_AWAKEN = CREATIVE_MODE_TABS.register("the_humblers_awaken",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Items.CALIBRATED_SCULK_SENSOR))
                    .title(Component.translatable("creativetabs.mcdl_content.the_humblers_awaken"))
                    .displayItems((pParameters, pOutput) -> {
                        MCDLBlocks.SORTED_ORDER_THE_HUMBLERS_AWAKEN.forEach(k -> pOutput.accept(MCDLBlocks.get(k).get()));
                        MCDLItems.SORTED_ORDER_THE_HUMBLERS_AWAKEN.forEach(k -> pOutput.accept(MCDLItems.get(k).get()));
                        MCDLSpawnEggs.SORTED_ORDER_THE_HUMBLERS_AWAKEN.forEach(k -> pOutput.accept(MCDLSpawnEggs.get(k).get()));
                    })
                    .build());
    public static final RegistryObject<CreativeModeTab> LEGENDS = CREATIVE_MODE_TABS.register("legends",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Items.OBSIDIAN))
                    .title(Component.translatable("creativetabs.mcdl_content.legends"))
                    .displayItems((pParameters, pOutput) -> {
                        MCDLBlocks.SORTED_ORDER_LEGENDS.forEach(k -> pOutput.accept(MCDLBlocks.get(k).get()));
                        MCDLItems.SORTED_ORDER_LEGENDS.forEach(k -> pOutput.accept(MCDLItems.get(k).get()));
                        MCDLSpawnEggs.SORTED_ORDER_LEGENDS.forEach(k -> pOutput.accept(MCDLSpawnEggs.get(k).get()));
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}