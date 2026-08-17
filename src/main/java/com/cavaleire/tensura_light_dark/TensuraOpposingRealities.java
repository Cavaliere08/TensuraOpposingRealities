package com.cavaleire.tensura_light_dark;

import io.github.manasmods.manascore.config.ConfigRegistry;
import com.cavaleire.tensura_light_dark.config.ShadeConfig;
import com.cavaleire.tensura_light_dark.race.Races;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.common.Mod;

@Mod(TensuraOpposingRealities.MOD_ID)
public final class TensuraOpposingRealities {

    public static final String MOD_ID = "tensura_light_dark";

    public static final ShadeConfig SHADE_CONFIG = new ShadeConfig();

    public TensuraOpposingRealities() {
        ConfigRegistry.registerConfig(SHADE_CONFIG);

        Races.init();
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}

