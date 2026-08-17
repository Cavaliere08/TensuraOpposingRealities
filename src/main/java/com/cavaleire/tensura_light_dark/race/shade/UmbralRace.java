package com.cavaleire.tensura_light_dark.race.shade;

import java.util.Map;
import io.github.manasmods.tensura.race.template.EvolutionRequirement;
import com.cavaleire.tensura_light_dark.TensuraOpposingRealities;
import com.cavaleire.tensura_light_dark.config.ShadeConfig;
import com.cavaleire.tensura_light_dark.race.Races;
import com.mojang.datafixers.util.Pair;
import io.github.manasmods.manascore.race.api.ManasRace;
import io.github.manasmods.manascore.race.api.ManasRaceInstance;
import io.github.manasmods.tensura.race.TensuraRace;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.List;

public class UmbralRace extends TensuraRace {

    private static final ResourceLocation UMBRAL_MAX_HEALTH =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "umbral_max_health"
            );

    private static final ResourceLocation UMBRAL_ATTACK =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "umbral_attack"
            );

    private static final ResourceLocation UMBRAL_ATTACK_SPEED =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "umbral_attack_speed"
            );

    private static final ResourceLocation UMBRAL_KNOCKBACK_RESISTANCE =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "umbral_knockback_resistance"
            );

    private static final ResourceLocation UMBRAL_MOVEMENT_SPEED =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "umbral_movement_speed"
            );

    public UmbralRace() {
        super(Difficulty.HARD);

        ShadeConfig.Umbral config =
                TensuraOpposingRealities.SHADE_CONFIG.Umbral;

        addAttributeModifier(
                Attributes.MAX_HEALTH,
                UMBRAL_MAX_HEALTH,
                config.getMaxHealth(),
                AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.ATTACK_DAMAGE,
                UMBRAL_ATTACK,
                config.getAttack(),
                AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.ATTACK_SPEED,
                UMBRAL_ATTACK_SPEED,
                config.getAttackSpeed(),
                AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.KNOCKBACK_RESISTANCE,
                UMBRAL_KNOCKBACK_RESISTANCE,
                config.getKnockbackResistance(),
                AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.MOVEMENT_SPEED,
                UMBRAL_MOVEMENT_SPEED,
                config.getMovementSpeed(),
                AttributeModifier.Operation.ADD_VALUE
        );
    }

    @Override
    public Pair<Double, Double> getBaseAuraRange() {
        ShadeConfig.Umbral config =
                TensuraOpposingRealities.SHADE_CONFIG.Umbral;

        return Pair.of(
                config.getMinAura(),
                config.getMaxAura()
        );
    }

    @Override
    public Pair<Double, Double> getBaseMagiculeRange() {
        ShadeConfig.Umbral config =
                TensuraOpposingRealities.SHADE_CONFIG.Umbral;

        return Pair.of(
                config.getMinMagicule(),
                config.getMaxMagicule()
        );
    }

    @Override
    public Map<EvolutionRequirement, Float> getEvolutionRequirements(
            ManasRaceInstance instance,
            LivingEntity entity
    ) {
        ShadeConfig.Umbral config =
                TensuraOpposingRealities.SHADE_CONFIG.Umbral;

        return Map.of(
                new EvolutionRequirement.EPRequirement(
                        config.epRequirement
                ),
                1.0F
        );
    }

    @Override
    public float getEvolutionProgress(
            ManasRaceInstance instance,
            LivingEntity entity,
            ManasRace evolution
    ) {
        float normalizedProgress =
                super.getEvolutionProgress(instance, entity, evolution);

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
        return Races.ECLIPSED.get();
    }

    @Override
    public List<ManasRace> getNextEvolutions(
            ManasRaceInstance instance,
            LivingEntity entity
    ) {
        return List.of(
                Races.ECLIPSED.get()
        );
    }

    @Override
    public void onRaceSet(
            ManasRaceInstance instance,
            LivingEntity living
    ) {
        addAttributeModifiers(instance, living);
    }

    @Override
    public void onRaceEvolution(
            ManasRaceInstance instance,
            LivingEntity living,
            ManasRaceInstance evolution
    ) {
        removeAttributeModifiers(instance, living);
    }
}

