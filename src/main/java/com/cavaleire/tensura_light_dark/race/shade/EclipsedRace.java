package com.cavaleire.tensura_light_dark.race.shade;

import java.util.List;
import java.util.Map;

import com.cavaleire.tensura_light_dark.TensuraOpposingRealities;
import com.cavaleire.tensura_light_dark.config.ShadeConfig;
import com.cavaleire.tensura_light_dark.race.Races;
import com.mojang.datafixers.util.Pair;

import io.github.manasmods.manascore.race.api.ManasRace;
import io.github.manasmods.manascore.race.api.ManasRaceInstance;
import io.github.manasmods.tensura.race.TensuraRace;
import io.github.manasmods.tensura.race.template.EvolutionRequirement;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class EclipsedRace extends TensuraRace {

    private static final ResourceLocation ECLIPSED_MAX_HEALTH =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "eclipsed_max_health"
            );

    private static final ResourceLocation ECLIPSED_ATTACK =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "eclipsed_attack"
            );

    private static final ResourceLocation ECLIPSED_ATTACK_SPEED =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "eclipsed_attack_speed"
            );

    private static final ResourceLocation ECLIPSED_KNOCKBACK_RESISTANCE =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "eclipsed_knockback_resistance"
            );

    private static final ResourceLocation ECLIPSED_MOVEMENT_SPEED =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "eclipsed_movement_speed"
            );

    public EclipsedRace() {
        super(Difficulty.HARD);

        ShadeConfig.Eclipsed config =
                TensuraOpposingRealities.SHADE_CONFIG.Eclipsed;

        addAttributeModifier(
                Attributes.MAX_HEALTH,
                ECLIPSED_MAX_HEALTH,
                config.getMaxHealth(),
                AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.ATTACK_DAMAGE,
                ECLIPSED_ATTACK,
                config.getAttack(),
                AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.ATTACK_SPEED,
                ECLIPSED_ATTACK_SPEED,
                config.getAttackSpeed(),
                AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.KNOCKBACK_RESISTANCE,
                ECLIPSED_KNOCKBACK_RESISTANCE,
                config.getKnockbackResistance(),
                AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.MOVEMENT_SPEED,
                ECLIPSED_MOVEMENT_SPEED,
                config.getMovementSpeed(),
                AttributeModifier.Operation.ADD_VALUE
        );
    }

    /*
     * ============================================================
     * ECLIPSED -> ABYSSAL
     *
     * Evolution requirement:
     *
     * 1,500,000 EP -> Abyssal
     *
     * The requirement is read from ShadeConfig.Eclipsed.
     * ============================================================
     */

    @Override
    public Map<EvolutionRequirement, Float> getEvolutionRequirements(
            ManasRaceInstance instance,
            LivingEntity entity
    ) {
        ShadeConfig.Eclipsed config =
                TensuraOpposingRealities.SHADE_CONFIG.Eclipsed;

        return Map.of(
                new EvolutionRequirement.EPRequirement(
                        config.epRequirement
                ),
                1.0F
        );
    }

    /*
     * ============================================================
     * EVOLUTION PROGRESS
     *
     * The base Tensura progress calculation does not correctly
     * represent the EP requirement for this custom evolution.
     *
     * Calculate the percentage directly from:
     *
     * current base Max EP / required EP
     *
     * Eclipsed:
     * 1,500,000 EP = 100%
     * ============================================================
     */


    @Override
    public float getEvolutionProgress(
            ManasRaceInstance instance,
            LivingEntity entity,
            ManasRace evolution
    ) {
        ShadeConfig.Eclipsed config =
                TensuraOpposingRealities.SHADE_CONFIG.Eclipsed;

        double baseMaxEP =
                io.github.manasmods.tensura.util.EnergyHelper.getBaseMaxEP(entity);

        double requirement = config.epRequirement;

        if (requirement <= 0.0) {
            return 100.0F;
        }

        return (float) Math.min(
                100.0,
                (baseMaxEP / requirement) * 100.0
        );
    }

    @Override
    public Pair<Double, Double> getBaseAuraRange() {
        ShadeConfig.Eclipsed config =
                TensuraOpposingRealities.SHADE_CONFIG.Eclipsed;

        return Pair.of(
                config.getMinAura(),
                config.getMaxAura()
        );
    }

    @Override
    public Pair<Double, Double> getBaseMagiculeRange() {
        ShadeConfig.Eclipsed config =
                TensuraOpposingRealities.SHADE_CONFIG.Eclipsed;

        return Pair.of(
                config.getMinMagicule(),
                config.getMaxMagicule()
        );
    }

    @Override
    public ManasRace getDefaultEvolution(
            ManasRaceInstance instance,
            LivingEntity entity
    ) {
        return Races.ABYSSAL.get();
    }

    @Override
    public List<ManasRace> getNextEvolutions(
            ManasRaceInstance instance,
            LivingEntity entity
    ) {
        return List.of(
                Races.ABYSSAL.get()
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

