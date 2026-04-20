package com.pixelmonaddon.hostile;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

@Mod.EventBusSubscriber(modid = PixelmonHostileMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class HostileConfig {

    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    // --- Scaling ---
    private static final ForgeConfigSpec.IntValue MIN_LEVEL;
    private static final ForgeConfigSpec.IntValue MAX_LEVEL;
    private static final ForgeConfigSpec.IntValue LEVEL_PER_BLOCKS;
    private static final ForgeConfigSpec.IntValue BASE_LEVEL_AT_SPAWN;

    // --- Aggression ---
    private static final ForgeConfigSpec.BooleanValue ENABLE_HOSTILE;
    private static final ForgeConfigSpec.DoubleValue DETECTION_RADIUS;
    private static final ForgeConfigSpec.IntValue ATTACK_COOLDOWN_TICKS;
    private static final ForgeConfigSpec.DoubleValue DAMAGE_BASE;
    private static final ForgeConfigSpec.DoubleValue DAMAGE_SCALE_PER_LEVEL;
    private static final ForgeConfigSpec.DoubleValue MOVE_SPEED;

    public static final ForgeConfigSpec SPEC;

    static {
        BUILDER.push("scaling");
        MIN_LEVEL = BUILDER
                .comment("Minimum level a spawned Pokemon can have")
                .defineInRange("minLevel", 1, 1, 100);
        MAX_LEVEL = BUILDER
                .comment("Maximum level a spawned Pokemon can have")
                .defineInRange("maxLevel", 100, 1, 100);
        LEVEL_PER_BLOCKS = BUILDER
                .comment("Number of blocks from world spawn per +1 level increase")
                .defineInRange("levelPerBlocks", 150, 1, Integer.MAX_VALUE);
        BASE_LEVEL_AT_SPAWN = BUILDER
                .comment("Level of Pokemon at world spawn point (distance = 0)")
                .defineInRange("baseLevelAtSpawn", 5, 1, 100);
        BUILDER.pop();

        BUILDER.push("aggression");
        ENABLE_HOSTILE = BUILDER
                .comment("Master toggle - set false to disable all hostile behavior")
                .define("enableHostile", true);
        DETECTION_RADIUS = BUILDER
                .comment("Radius in blocks within which Pokemon detect and chase players")
                .defineInRange("detectionRadius", 16.0, 1.0, 64.0);
        ATTACK_COOLDOWN_TICKS = BUILDER
                .comment("Ticks between damage applications (20 ticks = 1 second)")
                .defineInRange("attackCooldownTicks", 20, 1, 200);
        DAMAGE_BASE = BUILDER
                .comment("Base damage per hit in half-hearts")
                .defineInRange("damageBase", 1.5, 0.0, 100.0);
        DAMAGE_SCALE_PER_LEVEL = BUILDER
                .comment("Additional damage per Pokemon level")
                .defineInRange("damageScalePerLevel", 0.03, 0.0, 10.0);
        MOVE_SPEED = BUILDER
                .comment("Movement speed multiplier when chasing a player (0.8 = slower, 1.0 = normal, 1.2 = fast)")
                .defineInRange("moveSpeed", 0.65, 0.1, 3.0);
        BUILDER.pop();

        SPEC = BUILDER.build();
    }

    // Loaded static fields for fast access at runtime
    public static int minLevel;
    public static int maxLevel;
    public static int levelPerBlocks;
    public static int baseLevelAtSpawn;

    public static boolean enableHostile;
    public static double detectionRadius;
    public static int attackCooldownTicks;
    public static double damageBase;
    public static double damageScalePerLevel;
    public static double moveSpeed;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        minLevel = MIN_LEVEL.get();
        maxLevel = MAX_LEVEL.get();
        levelPerBlocks = LEVEL_PER_BLOCKS.get();
        baseLevelAtSpawn = BASE_LEVEL_AT_SPAWN.get();

        enableHostile = ENABLE_HOSTILE.get();
        detectionRadius = DETECTION_RADIUS.get();
        attackCooldownTicks = ATTACK_COOLDOWN_TICKS.get();
        damageBase = DAMAGE_BASE.get();
        damageScalePerLevel = DAMAGE_SCALE_PER_LEVEL.get();
        moveSpeed = MOVE_SPEED.get();
    }
}
