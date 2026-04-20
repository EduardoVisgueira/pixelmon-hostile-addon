package com.pixelmonaddon.hostile.events;

import com.pixelmonaddon.hostile.HostileConfig;
import com.pixelmonaddon.hostile.PixelmonHostileMod;
import com.pixelmonaddon.hostile.ai.HostileGoalInjector;
import com.pixelmonaddon.hostile.scaling.LevelScaler;
import com.pixelmonmod.pixelmon.api.events.spawning.PixelmonSpawnerEvent;
import com.pixelmonmod.pixelmon.entities.pixelmon.PixelmonEntity;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class SpawnEventHandler {

    // Handles Pokemon spawned via the Pixelmon spawner block
    @SubscribeEvent
    public void onPixelmonSpawnerPost(PixelmonSpawnerEvent.Post event) {
        if (!HostileConfig.enableHostile) return;
        PixelmonEntity pixelmon = event.getEntity();
        if (pixelmon == null) return;
        if (pixelmon.level().isClientSide()) return;
        processPixelmon(pixelmon);
    }

    // Handles all other spawn paths (natural world spawns, lures, etc.)
    @SubscribeEvent
    public void onEntityJoinLevel(EntityJoinLevelEvent event) {
        if (!HostileConfig.enableHostile) return;
        Entity entity = event.getEntity();
        if (!(entity instanceof PixelmonEntity pixelmon)) return;
        if (event.getLevel().isClientSide()) return;
        processPixelmon(pixelmon);
    }

    private void processPixelmon(PixelmonEntity pixelmon) {
        try {
            // Skip owned Pokemon (player's party, NPC trainers, etc.)
            if (pixelmon.getPokemon() == null) return;
            if (pixelmon.getPokemon().getOwnerPlayerUUID() != null) return;
            if (pixelmon.getPokemon().getOwnerTrainerUUID() != null) return;

            LevelScaler.applyScaling(pixelmon);
            HostileGoalInjector.injectGoals(pixelmon);
        } catch (Exception e) {
            PixelmonHostileMod.LOGGER.error(
                "Failed to process spawned Pokemon: {}", e.getMessage()
            );
        }
    }
}
