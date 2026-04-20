package com.pixelmonaddon.hostile.ai;

import com.pixelmonaddon.hostile.damage.DirectDamageGoal;
import com.pixelmonmod.pixelmon.entities.pixelmon.PixelmonEntity;

public class HostileGoalInjector {

    // Priority 2: runs after panic (1) but before wandering (4+)
    private static final int GOAL_PRIORITY = 2;

    public static void injectGoals(PixelmonEntity pixelmon) {
        pixelmon.goalSelector.addGoal(GOAL_PRIORITY, new DirectDamageGoal(pixelmon));
    }
}
