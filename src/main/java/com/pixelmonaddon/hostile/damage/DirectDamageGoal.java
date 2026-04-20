package com.pixelmonaddon.hostile.damage;

import com.pixelmonaddon.hostile.HostileConfig;
import com.pixelmonmod.pixelmon.api.pokemon.Element;
import com.pixelmonmod.pixelmon.entities.pixelmon.PixelmonEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;

import java.util.EnumSet;

public class DirectDamageGoal extends Goal {

    private final PixelmonEntity pokemon;
    private Player target;
    private int cooldownTicks;

    public DirectDamageGoal(PixelmonEntity pokemon) {
        this.pokemon = pokemon;
        this.cooldownTicks = 0;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (!HostileConfig.enableHostile) return false;
        if (isInBattle()) return false;

        double radius = HostileConfig.detectionRadius;
        this.target = pokemon.level().getNearestPlayer(pokemon, radius);
        return target != null && !target.isCreative() && !target.isSpectator() && target.isAlive();
    }

    @Override
    public boolean canContinueToUse() {
        if (!HostileConfig.enableHostile) return false;
        if (isInBattle()) return false;
        if (target == null || !target.isAlive() || target.isCreative() || target.isSpectator()) return false;

        double maxDist = HostileConfig.detectionRadius * 2.0;
        return pokemon.distanceToSqr(target) < maxDist * maxDist;
    }

    @Override
    public void start() {
        cooldownTicks = 0;
    }

    @Override
    public void stop() {
        target = null;
        pokemon.getNavigation().stop();
    }

    @Override
    public void tick() {
        if (target == null) return;

        pokemon.getNavigation().moveTo(target, getEffectiveSpeed());
        pokemon.getLookControl().setLookAt(target, 30.0F, 30.0F);

        if (cooldownTicks > 0) {
            cooldownTicks--;
        } else {
            cooldownTicks = HostileConfig.attackCooldownTicks;
            attemptDamage();
        }
    }

    private void attemptDamage() {
        if (target == null) return;
        // Only deal damage in melee range (~2 blocks)
        if (pokemon.distanceToSqr(target) > 4.0D) return;

        int level = pokemon.getPokemon() != null ? pokemon.getPokemon().getPokemonLevel() : 1;
        float damage = (float) (HostileConfig.damageBase + level * HostileConfig.damageScalePerLevel);

        target.hurt(pokemon.damageSources().mobAttack(pokemon), damage);
    }

    private double getEffectiveSpeed() {
        if (pokemon.getPokemon() == null) return HostileConfig.moveSpeed;
        if (pokemon.getPokemon().getForm().getTypes().contains(Element.FLYING)) {
            return HostileConfig.moveSpeed * 0.45;
        }
        return HostileConfig.moveSpeed;
    }

    private boolean isInBattle() {
        // isUnbattleable() returns true when Pokemon is already engaged (in battle, fainted, etc.)
        return pokemon.isUnbattleable();
    }
}
