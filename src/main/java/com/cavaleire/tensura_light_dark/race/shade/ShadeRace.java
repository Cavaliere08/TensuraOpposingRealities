package com.cavaleire.tensura_light_dark.race.shade;

import java.util.List;
import java.util.Map;

import com.cavaleire.tensura_light_dark.TensuraOpposingRealities;
import com.cavaleire.tensura_light_dark.config.ShadeConfig;
import com.cavaleire.tensura_light_dark.race.Races;

import io.github.manasmods.manascore.config.ConfigRegistry;
import io.github.manasmods.manascore.race.api.ManasRace;
import io.github.manasmods.manascore.race.api.ManasRaceInstance;
import io.github.manasmods.tensura.config.race.RaceConfig;
import io.github.manasmods.tensura.race.template.DefaultRace;
import io.github.manasmods.tensura.race.template.EvolutionRequirement;

import net.minecraft.world.entity.LivingEntity;

public class ShadeRace extends DefaultRace {

    public ShadeRace() {
        super(ManasRace.Difficulty.INTERMEDIATE);
        applyDefaultAttributeModifiers();
    }

    @Override
    public RaceConfig.Default getDefaultConfig() {
        return ConfigRegistry.getConfig(ShadeConfig.class).Shade;
    }

    /**
     * Shade -> Umbral
     *
     * The evolution requirement is read from ShadeConfig.
     *
     * The EPRequirement internally returns a normalized
     * progress value from 0.0 to 1.0.
     *
     * The EvolutionScreen, however, expects the final
     * evolution progress to be 0.0 to 100.0.
     */
    @Override
    public Map<EvolutionRequirement, Float> getEvolutionRequirements(
            ManasRaceInstance instance,
            LivingEntity entity
    ) {
        ShadeConfig.Shade config =
                TensuraOpposingRealities.SHADE_CONFIG.Shade;

        return Map.of(
                new EvolutionRequirement.EPRequirement(
                        config.epRequirement
                ),
                1.0F
        );
    }

    /**
     * Converts Tensura's normalized evolution progress
     * (0.0 - 1.0) into the percentage expected by the
     * EvolutionScreen (0.0 - 100.0).
     */
    @Override
    public float getEvolutionProgress(
            ManasRaceInstance instance,
            LivingEntity entity,
            ManasRace evolution
    ) {
        float normalizedProgress =
                super.getEvolutionProgress(
                        instance,
                        entity,
                        evolution
                );

        return Math.min(
                100.0F,
                normalizedProgress * 100.0F
        );
    }

    @Override
    public ManasRace getDefaultEvolution(
            ManasRaceInstance instance,
            LivingEntity entity
    ) {
        return Races.UMBRAL.get();
    }

    @Override
    public List<ManasRace> getNextEvolutions(
            ManasRaceInstance instance,
            LivingEntity entity
    ) {
        return List.of(
                Races.UMBRAL.get()
        );
    }
}
