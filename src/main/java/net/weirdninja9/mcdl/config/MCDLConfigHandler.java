package net.weirdninja9.mcdl.config;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.mcdl.MCDL;
import net.weirdninja9.mcdl.util.TranslateUtils;

@Mod.EventBusSubscriber(modid = MCDL.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class MCDLConfigHandler {
    public static final ForgeConfigSpec.Builder COMMON_BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec.Builder CLIENT_BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec COMMON_SPEC;
    public static final ForgeConfigSpec CLIENT_SPEC;
    public static final Common COMMON;
    public static final Client CLIENT;
    public static final double MAX_DOUBLE = 1000.0d;
    public static final int MAX_INT = 1000;

    static {
        COMMON = new Common(COMMON_BUILDER);
        CLIENT = new Client(CLIENT_BUILDER);
        COMMON_SPEC = COMMON_BUILDER.build();
        CLIENT_SPEC = CLIENT_BUILDER.build();
    }

    private static String getTranslationKey(String key) {
        return TranslateUtils.simpleConfigText(key, null).getString();
    }

    public static class Common {
        public Common(final ForgeConfigSpec.Builder builder) {}
    }
    public static class Client {
        public Client(final ForgeConfigSpec.Builder builder) {}
    }
}