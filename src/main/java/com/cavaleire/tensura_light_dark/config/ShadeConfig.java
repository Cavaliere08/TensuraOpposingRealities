package com.cavaleire.tensura_light_dark.config;

import io.github.manasmods.manascore.config.api.Comment;
import io.github.manasmods.manascore.config.api.ManasConfig;
import io.github.manasmods.manascore.config.api.SyncToClient;
import io.github.manasmods.tensura.config.race.RaceConfig;

@SyncToClient
public class ShadeConfig extends ManasConfig {

    public Shade Shade = new Shade();
    public Umbral Umbral = new Umbral();
    public Eclipsed Eclipsed = new Eclipsed();
    public Abyssal Abyssal = new Abyssal();

    public ShadeConfig() {
    }

    @Override
    public String getFileName() {
        return "tensura_light_dark/race/shade_config";
    }

    /*
     * ============================================================
     * SHADE
     * ============================================================
     *
     * Max EP:
     * 60,000 Aura + 90,000 Magicule = 150,000 EP
     *
     * Evolution:
     * 100,000 EP -> Umbral
     */

    public static class Shade extends RaceConfig.Default {

        @Comment("EP requirement to evolve into Umbral.")
        public double epRequirement = 100000.0;

        @Comment("Minimal aura.")
        public double minAura = 1000.0;

        @Comment("Maximum aura.")
        public double maxAura = 60000.0;

        @Comment("Minimal magicule.")
        public double minMagicule = 2000.0;

        @Comment("Maximum magicule.")
        public double maxMagicule = 90000.0;

        @Comment("Bonus Size.")
        public double size = 0.0;

        @Comment("Bonus Max Health.")
        public double maxHealth = 60.0;

        @Comment("Bonus Max Spiritual Health.")
        public double maxSpiritualHealth = 400.0;

        @Comment("Bonus Attack Damage.")
        public double attack = 2.0;

        @Comment("Bonus Attack Speed.")
        public double attackSpeed = 0.15;

        @Comment("Bonus Knockback Resistance.")
        public double knockbackResistance = 0.10;

        @Comment("Bonus Movement Speed.")
        public double movementSpeed = 0.15;

        @Comment("Bonus Swimming Speed Multiplier.")
        public double swimSpeed = 0.5;

        public Shade() {
        }

        @Override
        public double getMinAura() {
            return this.minAura;
        }

        @Override
        public double getMaxAura() {
            return this.maxAura;
        }

        @Override
        public double getMinMagicule() {
            return this.minMagicule;
        }

        @Override
        public double getMaxMagicule() {
            return this.maxMagicule;
        }

        @Override
        public double getSize() {
            return this.size;
        }

        @Override
        public double getMaxHealth() {
            return this.maxHealth;
        }

        @Override
        public double getMaxSpiritualHealth() {
            return this.maxSpiritualHealth;
        }

        @Override
        public double getAttack() {
            return this.attack;
        }

        @Override
        public double getAttackSpeed() {
            return this.attackSpeed;
        }

        @Override
        public double getKnockbackResistance() {
            return this.knockbackResistance;
        }

        @Override
        public double getMovementSpeed() {
            return this.movementSpeed;
        }

        @Override
        public double getSwimSpeed() {
            return this.swimSpeed;
        }
    }

    /*
     * ============================================================
     * UMBRAL
     * ============================================================
     *
     * Max EP:
     * 200,000 Aura + 300,000 Magicule = 500,000 EP
     *
     * Evolution:
     * 300,000 EP -> Eclipsed
     */

    public static class Umbral extends RaceConfig.Default {

        @Comment("EP requirement to evolve into Eclipsed.")
        public double epRequirement = 300000.0;

        @Comment("Minimal aura.")
        public double minAura = 40000.0;

        @Comment("Maximum aura.")
        public double maxAura = 200000.0;

        @Comment("Minimal magicule.")
        public double minMagicule = 50000.0;

        @Comment("Maximum magicule.")
        public double maxMagicule = 300000.0;

        @Comment("Bonus Size.")
        public double size = 0.0;

        @Comment("Bonus Max Health.")
        public double maxHealth = 220.0;

        @Comment("Bonus Max Spiritual Health.")
        public double maxSpiritualHealth = 1500.0;

        @Comment("Bonus Attack Damage.")
        public double attack = 3.0;

        @Comment("Bonus Attack Speed.")
        public double attackSpeed = 0.25;

        @Comment("Bonus Knockback Resistance.")
        public double knockbackResistance = 0.15;

        @Comment("Bonus Movement Speed.")
        public double movementSpeed = 0.20;

        @Comment("Bonus Swimming Speed Multiplier.")
        public double swimSpeed = 0.7;

        public Umbral() {
        }

        @Override
        public double getMinAura() {
            return this.minAura;
        }

        @Override
        public double getMaxAura() {
            return this.maxAura;
        }

        @Override
        public double getMinMagicule() {
            return this.minMagicule;
        }

        @Override
        public double getMaxMagicule() {
            return this.maxMagicule;
        }

        @Override
        public double getSize() {
            return this.size;
        }

        @Override
        public double getMaxHealth() {
            return this.maxHealth;
        }

        @Override
        public double getMaxSpiritualHealth() {
            return this.maxSpiritualHealth;
        }

        @Override
        public double getAttack() {
            return this.attack;
        }

        @Override
        public double getAttackSpeed() {
            return this.attackSpeed;
        }

        @Override
        public double getKnockbackResistance() {
            return this.knockbackResistance;
        }

        @Override
        public double getMovementSpeed() {
            return this.movementSpeed;
        }

        @Override
        public double getSwimSpeed() {
            return this.swimSpeed;
        }
    }

    /*
     * ============================================================
     * ECLIPSED
     * ============================================================
     *
     * Max EP:
     * 1,000,000 Aura + 1,500,000 Magicule = 2,500,000 EP
     *
     * Evolution:
     * 1,500,000 EP -> Abyssal
     */

    public static class Eclipsed extends RaceConfig.Default {

        @Comment("EP requirement to evolve into Abyssal.")
        public double epRequirement = 1500000.0;

        @Comment("Minimal aura.")
        public double minAura = 200000.0;

        @Comment("Maximum aura.")
        public double maxAura = 1000000.0;

        @Comment("Minimal magicule.")
        public double minMagicule = 300000.0;

        @Comment("Maximum magicule.")
        public double maxMagicule = 1500000.0;

        @Comment("Bonus Size.")
        public double size = 0.0;

        @Comment("Bonus Max Health.")
        public double maxHealth = 500.0;

        @Comment("Bonus Max Spiritual Health.")
        public double maxSpiritualHealth = 4500.0;

        @Comment("Bonus Attack Damage.")
        public double attack = 5.0;

        @Comment("Bonus Attack Speed.")
        public double attackSpeed = 0.40;

        @Comment("Bonus Knockback Resistance.")
        public double knockbackResistance = 0.25;

        @Comment("Bonus Movement Speed.")
        public double movementSpeed = 0.25;

        @Comment("Bonus Swimming Speed Multiplier.")
        public double swimSpeed = 0.9;

        public Eclipsed() {
        }

        @Override
        public double getMinAura() {
            return this.minAura;
        }

        @Override
        public double getMaxAura() {
            return this.maxAura;
        }

        @Override
        public double getMinMagicule() {
            return this.minMagicule;
        }

        @Override
        public double getMaxMagicule() {
            return this.maxMagicule;
        }

        @Override
        public double getSize() {
            return this.size;
        }

        @Override
        public double getMaxHealth() {
            return this.maxHealth;
        }

        @Override
        public double getMaxSpiritualHealth() {
            return this.maxSpiritualHealth;
        }

        @Override
        public double getAttack() {
            return this.attack;
        }

        @Override
        public double getAttackSpeed() {
            return this.attackSpeed;
        }

        @Override
        public double getKnockbackResistance() {
            return this.knockbackResistance;
        }

        @Override
        public double getMovementSpeed() {
            return this.movementSpeed;
        }

        @Override
        public double getSwimSpeed() {
            return this.swimSpeed;
        }
    }

    /*
     * ============================================================
     * ABYSSAL
     * ============================================================
     *
     * Max EP:
     * 3,000,000 Aura + 5,000,000 Magicule = 8,000,000 EP
     *
     * Abyssal has no further evolution requirement here.
     *
     * The intentionally high maximum gives the player room to
     * continue increasing their EP after reaching Abyssal.
     */

    public static class Abyssal extends RaceConfig.Default {

        @Comment("Minimal aura.")
        public double minAura = 600000.0;

        @Comment("Maximum aura.")
        public double maxAura = 3000000.0;

        @Comment("Minimal magicule.")
        public double minMagicule = 1000000.0;

        @Comment("Maximum magicule.")
        public double maxMagicule = 5000000.0;

        @Comment("Bonus Size.")
        public double size = 0.0;

        @Comment("Bonus Max Health.")
        public double maxHealth = 850.0;

        @Comment("Bonus Max Spiritual Health.")
        public double maxSpiritualHealth = 8500.0;

        @Comment("Bonus Attack Damage.")
        public double attack = 8.0;

        @Comment("Bonus Attack Speed.")
        public double attackSpeed = 0.50;

        @Comment("Bonus Knockback Resistance.")
        public double knockbackResistance = 0.30;

        @Comment("Bonus Movement Speed.")
        public double movementSpeed = 0.30;

        @Comment("Bonus Swimming Speed Multiplier.")
        public double swimSpeed = 1.0;

        public Abyssal() {
        }

        @Override
        public double getMinAura() {
            return this.minAura;
        }

        @Override
        public double getMaxAura() {
            return this.maxAura;
        }

        @Override
        public double getMinMagicule() {
            return this.minMagicule;
        }

        @Override
        public double getMaxMagicule() {
            return this.maxMagicule;
        }

        @Override
        public double getSize() {
            return this.size;
        }

        @Override
        public double getMaxHealth() {
            return this.maxHealth;
        }

        @Override
        public double getMaxSpiritualHealth() {
            return this.maxSpiritualHealth;
        }

        @Override
        public double getAttack() {
            return this.attack;
        }

        @Override
        public double getAttackSpeed() {
            return this.attackSpeed;
        }

        @Override
        public double getKnockbackResistance() {
            return this.knockbackResistance;
        }

        @Override
        public double getMovementSpeed() {
            return this.movementSpeed;
        }

        @Override
        public double getSwimSpeed() {
            return this.swimSpeed;
        }
    }
}

