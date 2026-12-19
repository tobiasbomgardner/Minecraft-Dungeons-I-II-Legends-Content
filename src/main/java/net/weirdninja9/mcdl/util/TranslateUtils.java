package net.weirdninja9.mcdl.util;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.weirdninja9.mcdl.MCDL;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

public class TranslateUtils {
    public static Component simpleText(String namespace, String prefix, @NotNull String key, ChatFormatting format, String suffix, @Nullable Object... args) {
        if (args == null) args = new Object[0];

        if (namespace == null) namespace = MCDL.MOD_ID;
        String finalPrefix = prefix + namespace;
        key = subDescriptionId(key);
        MutableComponent component = Component.translatable(finalPrefix + key + suffix, args);
        if (format != null) component.withStyle(format);
        return component;
    }

    public static Component simpleConfigText(String key, ChatFormatting format, @Nullable Object... args) {
        return simpleText(MCDL.MOD_ID, "config.", key, format, "", args);
    }

    public static String subDescriptionId(@NotNull String descriptionId) {
        int i = descriptionId.lastIndexOf(".");
        if (i == -1) return descriptionId;
        return descriptionId.substring(i + 1);
    }
}