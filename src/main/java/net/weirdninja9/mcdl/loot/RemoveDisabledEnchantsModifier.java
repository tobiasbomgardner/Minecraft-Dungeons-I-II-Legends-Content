package net.weirdninja9.mcdl.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.weirdninja9.mcdl.MCDL;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public class RemoveDisabledEnchantsModifier extends LootModifier {
    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> LOOT_MODIFIERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, MCDL.MOD_ID);

    public static final Codec<RemoveDisabledEnchantsModifier> CODEC = RecordCodecBuilder.create(inst ->
            codecStart(inst).apply(inst, RemoveDisabledEnchantsModifier::new));

    public static final RegistryObject<Codec<RemoveDisabledEnchantsModifier>> REMOVE_DISABLED_ENCHANTS =
            LOOT_MODIFIERS.register("remove_disabled_enchants", () -> CODEC);

    public RemoveDisabledEnchantsModifier(LootItemCondition[] conditionsIn) {
        super(conditionsIn);
    }

    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        for (int i = 0; i < generatedLoot.size(); i++) {
            ItemStack stack = generatedLoot.get(i);
            Map<Enchantment, Integer> enchants = EnchantmentHelper.getEnchantments(stack);

            boolean removedMending = enchants.remove(Enchantments.MENDING) != null;
            boolean removedUnbreaking = enchants.remove(Enchantments.UNBREAKING) != null;

            if (removedMending || removedUnbreaking) {
                if (stack.is(Items.ENCHANTED_BOOK) && enchants.isEmpty()) {
                    generatedLoot.set(i, new ItemStack(Items.BOOK, stack.getCount()));
                } else {
                    EnchantmentHelper.setEnchantments(enchants, stack);
                }
            }
        }
        return generatedLoot;
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }

    public static void register(IEventBus modEventBus) {
        LOOT_MODIFIERS.register(modEventBus);
    }
}