package net.weirdninja9.mcdl.event;

import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.event.GrindstoneEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.mcdl.MCDL;

@Mod.EventBusSubscriber(modid = MCDL.MOD_ID)
public class MCDLBlockRestrictionEvents {

    // 1. Anvil: Allow renaming ONLY; block anything involving enchantments or enchanted books
    @SubscribeEvent
    public static void onAnvilEnchantBlock(AnvilUpdateEvent event) {
        ItemStack left = event.getLeft();
        ItemStack right = event.getRight();

        boolean hasRightItem = !right.isEmpty();
        boolean leftHasEnchants = !EnchantmentHelper.getEnchantments(left).isEmpty() || left.is(Items.ENCHANTED_BOOK);
        boolean rightHasEnchants = !EnchantmentHelper.getEnchantments(right).isEmpty() || right.is(Items.ENCHANTED_BOOK) || right.getItem() instanceof EnchantedBookItem;

        // If a second item is present and either side involves enchantments (or merging two items), block it
        if (hasRightItem && (leftHasEnchants || rightHasEnchants || left.is(right.getItem()))) {
            event.setCanceled(true);
        }
    }

    // 2. Grindstone: Block disenchanting items
    @SubscribeEvent
    public static void onGrindstonePlace(GrindstoneEvent.OnPlaceItem event) {
        ItemStack top = event.getTopItem();
        ItemStack bottom = event.getBottomItem();

        if (!EnchantmentHelper.getEnchantments(top).isEmpty()
                || !EnchantmentHelper.getEnchantments(bottom).isEmpty()
                || top.is(Items.ENCHANTED_BOOK)
                || bottom.is(Items.ENCHANTED_BOOK)) {
            event.setCanceled(true);
        }
    }

    // 3. Enchanting Table: Prevent placing or right-clicking it
    @SubscribeEvent
    public static void onEnchantingTablePlace(BlockEvent.EntityPlaceEvent event) {
        if (event.getPlacedBlock().is(Blocks.ENCHANTING_TABLE)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onEnchantingTableInteract(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().getBlockState(event.getPos()).is(Blocks.ENCHANTING_TABLE)) {
            event.setCanceled(true);
        }
    }
}