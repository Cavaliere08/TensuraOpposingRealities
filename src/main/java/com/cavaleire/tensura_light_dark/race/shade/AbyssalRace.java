package com.cavaleire.tensura_light_dark.race.shade;

import com.cavaleire.tensura_light_dark.TensuraOpposingRealities;
import com.cavaleire.tensura_light_dark.config.ShadeConfig;
import com.mojang.datafixers.util.Pair;
import io.github.manasmods.manascore.race.api.ManasRace;
import io.github.manasmods.manascore.race.api.ManasRaceInstance;
import io.github.manasmods.tensura.race.TensuraRace;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class AbyssalRace extends TensuraRace {

    private static final ResourceLocation ABYSSAL_MAX_HEALTH =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "abyssal_max_health"
            );

    private static final ResourceLocation ABYSSAL_ATTACK =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "abyssal_attack"
            );

    private static final ResourceLocation ABYSSAL_ATTACK_SPEED =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "abyssal_attack_speed"
            );

    private static final ResourceLocation ABYSSAL_KNOCKBACK_RESISTANCE =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "abyssal_knockback_resistance"
            );

    private static final ResourceLocation ABYSSAL_MOVEMENT_SPEED =
            ResourceLocation.fromNamespaceAndPath(
                    TensuraOpposingRealities.MOD_ID,
                    "abyssal_movement_speed"
            );

    public AbyssalRace() {
        super(Difficulty.HARD);

        ShadeConfig.Abyssal config =
                TensuraOpposingRealities.SHADE_CONFIG.Abyssal;

        addAttributeModifier(
                Attributes.MAX_HEALTH,
                ABYSSAL_MAX_HEALTH,
                config.getMaxHealth(),
                AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.ATTACK_DAMAGE,
                ABYSSAL_ATTACK,
                config.getAttack(),
                AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.ATTACK_SPEED,
                ABYSSAL_ATTACK_SPEED,
                config.getAttackSpeed(),
                AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.KNOCKBACK_RESISTANCE,
                ABYSSAL_KNOCKBACK_RESISTANCE,
                config.getKnockbackResistance(),
                AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.MOVEMENT_SPEED,
                ABYSSAL_MOVEMENT_SPEED,
                config.getMovementSpeed(),
                AttributeModifier.Operation.ADD_VALUE
        );
    }

    @Override
    public Pair<Double, Double> getBaseAuraRange() {
        ShadeConfig.Abyssal config =
                TensuraOpposingRealities.SHADE_CONFIG.Abyssal;

        return Pair.of(
                config.getMinAura(),
                config.getMaxAura()
        );
    }

    @Override
    public Pair<Double, Double> getBaseMagiculeRange() {
        ShadeConfig.Abyssal config =
                TensuraOpposingRealities.SHADE_CONFIG.Abyssal;

        return Pair.of(
                config.getMinMagicule(),
                config.getMaxMagicule()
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

