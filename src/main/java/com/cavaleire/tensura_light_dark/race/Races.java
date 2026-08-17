package com.cavaleire.tensura_light_dark.race;

import com.cavaleire.tensura_light_dark.TensuraOpposingRealities;
import com.cavaleire.tensura_light_dark.race.shade.AbyssalRace;
import com.cavaleire.tensura_light_dark.race.shade.EclipsedRace;
import com.cavaleire.tensura_light_dark.race.shade.ShadeRace;
import com.cavaleire.tensura_light_dark.race.shade.UmbralRace;
import dev.architectury.registry.registries.RegistrySupplier;
import io.github.manasmods.manascore.race.api.ManasRace;
import io.github.manasmods.manascore.race.api.RaceAPI;

public final class Races {

    public static final RegistrySupplier<ManasRace> SHADE =
            RaceAPI.getRaceRegistry().register(
                    TensuraOpposingRealities.id("shade"),
                    ShadeRace::new
            );

    public static final RegistrySupplier<ManasRace> UMBRAL =
            RaceAPI.getRaceRegistry().register(
                    TensuraOpposingRealities.id("umbral"),
                    UmbralRace::new
            );

    public static final RegistrySupplier<ManasRace> ECLIPSED =
            RaceAPI.getRaceRegistry().register(
                    TensuraOpposingRealities.id("eclipsed"),
                    EclipsedRace::new
            );

    public static final RegistrySupplier<ManasRace> ABYSSAL =
            RaceAPI.getRaceRegistry().register(
                    TensuraOpposingRealities.id("abyssal"),
                    AbyssalRace::new
            );

    private Races() {
    }

    public static void init() {
        // Calling this method forces Java to initialize
        // the Races class and therefore execute the
        // static registration fields above.
    }
}

