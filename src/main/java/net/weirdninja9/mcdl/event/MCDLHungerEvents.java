package net.weirdninja9.mcdl.event;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.CandleCakeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.mcdl.MCDL;

@Mod.EventBusSubscriber(modid = MCDL.MOD_ID)
public class MCDLHungerEvents {

    @SubscribeEvent
    public static void onLevelLoad(LevelEvent.Load event) {
        if (!event.getLevel().isClientSide() && event.getLevel() instanceof ServerLevel serverLevel) {
            GameRules.BooleanValue naturalRegen = serverLevel.getGameRules().getRule(GameRules.RULE_NATURAL_REGENERATION);
            if (naturalRegen.get()) {
                naturalRegen.set(false, serverLevel.getServer());
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        FoodData food = player.getFoodData();

        if (food.getFoodLevel() < 20) {
            food.setFoodLevel(20);
        }
        if (food.getExhaustionLevel() > 0.0F) {
            food.setExhaustion(0.0F);
        }
    }

    @SubscribeEvent
    public static void onFoodEaten(LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntity() instanceof Player player)) return;
        ItemStack stack = event.getItem();
        FoodProperties foodProps = stack.getFoodProperties(player);

        if (foodProps != null && !player.level().isClientSide()) {
            // Heal based on the food's nutrition (e.g., Steak = 8 nutrition -> 4 hearts, or 1.0F per nutrition point)
            float healAmount = foodProps.getNutrition();
            player.heal(healAmount);
        }
    }

    @SubscribeEvent
    public static void onEatPlacedCake(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        Player player = event.getEntity();
        ItemStack held = event.getItemStack();

        // 1. Handle CandleCakeBlock (first bite pops the candle off and eats slice #1)
        if (state.getBlock() instanceof CandleCakeBlock
                && !held.is(Items.FLINT_AND_STEEL)
                && !held.is(Items.FIRE_CHARGE)
                && player.getHealth() < player.getMaxHealth()) {

            if (player.getCooldowns().isOnCooldown(Items.CAKE)) {
                event.setCancellationResult(InteractionResult.FAIL);
                event.setCanceled(true);
                return;
            }

            if (!level.isClientSide()) {
                player.heal(2.0F);
                player.getCooldowns().addCooldown(Items.CAKE, 30);

                // Drop the candle just like vanilla CandleCakeBlock does
                Block.dropResources(state, level, pos);
                level.gameEvent(player, GameEvent.EAT, pos);
                // Convert into a regular CakeBlock with 1 bite already taken
                level.setBlock(pos, Blocks.CAKE.defaultBlockState()
                        .setValue(CakeBlock.BITES, 1), 3);
            }

            event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));
            event.setCanceled(true);
            return;
        }

        // 2. Handle regular CakeBlock
        if (state.getBlock() instanceof CakeBlock && player.getHealth() < player.getMaxHealth()) {
            if (player.getCooldowns().isOnCooldown(Items.CAKE)) {
                event.setCancellationResult(InteractionResult.FAIL);
                event.setCanceled(true);
                return;
            }

            if (!level.isClientSide()) {
                player.heal(2.0F);
                player.getCooldowns().addCooldown(Items.CAKE, 30);

                int bites = state.getValue(CakeBlock.BITES);
                level.gameEvent(player, GameEvent.EAT, pos);
                if (bites < 6) {
                    level.setBlock(pos, state.setValue(CakeBlock.BITES, bites + 1), 3);
                } else {
                    level.removeBlock(pos, false);
                    level.gameEvent(player, GameEvent.BLOCK_DESTROY, pos);
                }
            }

            event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));
            event.setCanceled(true);
        }
    }
}