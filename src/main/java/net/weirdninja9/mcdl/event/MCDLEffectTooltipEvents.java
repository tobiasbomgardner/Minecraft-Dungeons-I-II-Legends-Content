package net.weirdninja9.mcdl.event;

import com.mojang.datafixers.util.Pair;
import net.weirdninja9.mcdl.client.EffectIconRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringUtil;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.SuspiciousStewItem;
import net.minecraft.world.item.TippedArrowItem;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.mcdl.MCDL;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = MCDL.MOD_ID, value = Dist.CLIENT)
public class MCDLEffectTooltipEvents {
    private static final ResourceLocation ICONS_FONT = new ResourceLocation(MCDL.MOD_ID, "icons");

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        List<Component> tooltip = event.getToolTip();

        // 1. Collect all MobEffectInstances from Potions, Tipped Arrows, Suspicious Stew, or Foods
        List<MobEffectInstance> effects = new ArrayList<>();

        if (stack.getItem() instanceof PotionItem || stack.getItem() instanceof TippedArrowItem) {
            effects.addAll(PotionUtils.getMobEffects(stack));
            // Strip vanilla's default effect lines (and "When Applied:" header) so ours cleanly replaces them
            tooltip.removeIf(MCDLEffectTooltipEvents::isVanillaPotionLine);
        } else if (stack.is(Items.SUSPICIOUS_STEW)) {
            CompoundTag tag = stack.getTag();
            if (tag != null && tag.contains(SuspiciousStewItem.EFFECTS_TAG, Tag.TAG_LIST)) {
                ListTag list = tag.getList(SuspiciousStewItem.EFFECTS_TAG, Tag.TAG_COMPOUND);
                for (int i = 0; i < list.size(); i++) {
                    CompoundTag entry = list.getCompound(i);
                    MobEffect effect = MobEffect.byId(entry.getInt(SuspiciousStewItem.EFFECT_ID_TAG));
                    if (effect != null) {
                        int duration = entry.contains(SuspiciousStewItem.EFFECT_DURATION_TAG, Tag.TAG_ANY_NUMERIC)
                                ? entry.getInt(SuspiciousStewItem.EFFECT_DURATION_TAG)
                                : 160;
                        effects.add(new MobEffectInstance(effect, duration));
                    }
                }
            }
            tooltip.removeIf(MCDLEffectTooltipEvents::isVanillaPotionLine);
        } else {
            FoodProperties food = stack.getFoodProperties(event.getEntity());
            if (food != null) {
                for (Pair<MobEffectInstance, Float> pair : food.getEffects()) {
                    effects.add(pair.getFirst());
                }
            }
        }

        if (effects.isEmpty()) return;

        // 2. Insert formatted lines right below the item name (and below ♥ +X HP if it's a food item)
        int insertIndex = Math.min(1, tooltip.size());
        if (tooltip.size() > 1 && tooltip.get(1).getString().contains("HP")) {
            insertIndex = 2;
        }

        for (MobEffectInstance instance : effects) {
            tooltip.add(insertIndex++, formatEffectLine(instance));
        }
    }

    private static Component formatEffectLine(MobEffectInstance instance) {
        MobEffect effect = instance.getEffect();
        String glyph = EffectIconRegistry.getGlyph(effect);

        MutableComponent line = Component.empty();
        if (glyph != null) {
            line.append(Component.literal(glyph).withStyle(Style.EMPTY.withFont(ICONS_FONT)))
                    .append(Component.literal(" ").withStyle(Style.EMPTY.withFont(Style.DEFAULT_FONT)));
        } else {
            // Fallback to effect name if an icon texture wasn't found
            line.append(effect.getDisplayName()).append(" ");
        }

        String ampRoman = toRoman(instance.getAmplifier() + 1);
        String timeText;
        if (effect.isInstantenous()) {
            timeText = "Instant";
        } else if (instance.isInfiniteDuration()) {
            timeText = "\u221E"; // ∞ infinity symbol
        } else {
            timeText = StringUtil.formatTickDuration(instance.getDuration());
        }

        ChatFormatting color = effect.getCategory().getTooltipFormatting();
        line.append(Component.literal(ampRoman + ", " + timeText)
                .withStyle(Style.EMPTY.withFont(Style.DEFAULT_FONT).withColor(color)));

        return line;
    }

    private static boolean isVanillaPotionLine(Component component) {
        if (hasVanillaEffectTranslation(component)) {
            return true;
        }
        for (Component sibling : component.getSiblings()) {
            if (hasVanillaEffectTranslation(sibling)) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasVanillaEffectTranslation(Component component) {
        if (component.getContents() instanceof TranslatableContents tc) {
            String key = tc.getKey();
            return key.startsWith("potion.withAmplifier")
                    || key.startsWith("potion.withDuration")
                    || key.startsWith("effect.minecraft.")
                    || key.equals("potion.whenDrank")
                    || key.equals("effect.none");
        }
        return false;
    }

    private static String toRoman(int number) {
        return switch (number) {
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            case 4 -> "IV";
            case 5 -> "V";
            case 6 -> "VI";
            case 7 -> "VII";
            case 8 -> "VIII";
            case 9 -> "IX";
            case 10 -> "X";
            default -> String.valueOf(number);
        };
    }
}