package net.weirdninja9.mcdl.compat_and_plugins;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import net.minecraft.resources.ResourceLocation;
import net.weirdninja9.mcdl.MCDL;

@JeiPlugin
public class JEIPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return new ResourceLocation(MCDL.MOD_ID, "jei_plugin");
    }
}