package net.weirdninja9.mcdl.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.weirdninja9.mcdl.MCDL;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class MCDWeaponItem extends SwordItem {
    private static final ResourceLocation ICONS_FONT = new ResourceLocation(MCDL.MOD_ID, "icons");

    public enum RarityBadge {
        // Pixel widths in vanilla Minecraft font: Common=35, Rare=24, Special=36, Unique=35
        COMMON("Common", 35, "\uE001", "\uE002", "\uE003"),
        RARE("Rare", 23, "\uE004", "\uE005", "\uE006"),
        SPECIAL("Special", 34, "\uE007", "\uE008", "\uE009"),
        UNIQUE("Unique", 31, "\uE00A", "\uE00B", "\uE00C");

        private final String label;
        private final int textWidth;
        private final String leftGlyph;
        private final String midGlyph;
        private final String rightGlyph;

        RarityBadge(String label, int textWidth, String leftGlyph, String midGlyph, String rightGlyph) {
            this.label = label;
            this.textWidth = textWidth;
            this.leftGlyph = leftGlyph;
            this.midGlyph = midGlyph;
            this.rightGlyph = rightGlyph;
        }

        private static String negativeSpace(int pixels) {
            StringBuilder sb = new StringBuilder();
            int remaining = pixels;
            int[] values = {32, 16, 8, 4, 2, 1};
            char[] glyphs = {'\uF020', '\uF010', '\uF008', '\uF004', '\uF002', '\uF001'};
            for (int i = 0; i < values.length; i++) {
                while (remaining >= values[i]) {
                    sb.append(glyphs[i]);
                    remaining -= values[i];
                }
            }
            return sb.toString();
        }

        public Component buildBadge() {
            // With \uF001 (-1px) after each slice:
            // left cap = 3px, each mid-slice = 1px, right cap = 3px (plus 1px natural trailing advance)
            int midCount = textWidth; // Gives a crisp 3px left & right cap margin around the exact text width
            int totalBgWidth = 3 + midCount + 3; // exact visual width of the solid pill
            int textStartOffset = (totalBgWidth - textWidth) / 2;
            int backStep = (totalBgWidth + 1) - textStartOffset; // +1 accounts for rightGlyph's trailing advance
            int trailingPad = (totalBgWidth + 1) - (textStartOffset + textWidth);

            StringBuilder bgSequence = new StringBuilder();
            bgSequence.append(leftGlyph).append("\uF001");
            for (int i = 0; i < midCount; i++) {
                bgSequence.append(midGlyph).append("\uF001");
            }
            bgSequence.append(rightGlyph);
            bgSequence.append(negativeSpace(backStep));

            return Component.literal(bgSequence.toString())
                    .withStyle(Style.EMPTY.withFont(ICONS_FONT).withColor(ChatFormatting.WHITE))
                    .append(Component.literal(label).withStyle(Style.EMPTY.withFont(Style.DEFAULT_FONT).withColor(ChatFormatting.WHITE)))
                    .append(Component.literal(" ".repeat(Math.max(0, trailingPad / 4))).withStyle(Style.EMPTY.withFont(Style.DEFAULT_FONT)));
        }

        public Component asInlineComponent() {
            return Component.literal(" ").append(buildBadge());
        }
    }

    private final RarityBadge badge;

    public MCDWeaponItem(Tier tier, int attackDamageModifier, float attackSpeedModifier, RarityBadge badge, Properties properties) {
        super(tier, attackDamageModifier, attackSpeedModifier, properties);
        this.badge = badge;
    }

    public RarityBadge getBadge() {
        return badge;
    }

    @Override
    public Component getName(ItemStack stack) {
        MutableComponent baseName = super.getName(stack).copy();
        return baseName.append(badge.asInlineComponent());
    }
}