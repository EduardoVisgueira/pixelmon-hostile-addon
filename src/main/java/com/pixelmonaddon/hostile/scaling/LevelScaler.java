package com.pixelmonaddon.hostile.scaling;

import com.pixelmonaddon.hostile.HostileConfig;
import com.pixelmonaddon.hostile.PixelmonHostileMod;
import com.pixelmonmod.pixelmon.api.pokemon.Pokemon;
import com.pixelmonmod.pixelmon.entities.pixelmon.PixelmonEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

public class LevelScaler {

    public static void applyScaling(PixelmonEntity pixelmon) {
        Level level = pixelmon.level();
        if (!(level instanceof ServerLevel serverLevel)) return;

        Pokemon pokemon = pixelmon.getPokemon();
        if (pokemon == null) return;

        BlockPos spawnPos = serverLevel.getSharedSpawnPos();
        BlockPos entityPos = pixelmon.blockPosition();

        double dx = entityPos.getX() - spawnPos.getX();
        double dz = entityPos.getZ() - spawnPos.getZ();
        double distance = Math.sqrt(dx * dx + dz * dz);

        int targetLevel = calculateLevel(distance);
        pokemon.setLevel(targetLevel);

        PixelmonHostileMod.LOGGER.debug(
            "Scaled Pokemon to level {} at distance {} from spawn",
            targetLevel, (int) distance
        );
    }

    private static int calculateLevel(double distance) {
        int base = HostileConfig.baseLevelAtSpawn;
        int blocksPerLevel = HostileConfig.levelPerBlocks;
        int min = HostileConfig.minLevel;
        int max = HostileConfig.maxLevel;

        int computed = base + (int) (distance / blocksPerLevel);
        return Math.max(min, Math.min(max, computed));
    }
}
