package com.pixelmonaddon.hostile.events;

import com.pixelmonaddon.hostile.HostileConfig;
import com.pixelmonaddon.hostile.PixelmonHostileMod;
import com.pixelmonmod.pixelmon.api.events.AggressionEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class AggressionEventHandler {

    // AggressionEvent fires when Pixelmon's own aggression system triggers.
    // The event has no setter — it is purely a notification.
    // Our hostile behaviour is driven by DirectDamageGoal injected at spawn,
    // so this handler just logs the event for debugging purposes.
    @SubscribeEvent
    public void onAggression(AggressionEvent event) {
        if (!HostileConfig.enableHostile) return;
        PixelmonHostileMod.LOGGER.debug(
            "AggressionEvent fired: aggressor={} player={}",
            event.aggressor, event.player
        );
    }
}
