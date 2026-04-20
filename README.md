# Pixelmon Hostile Addon

A Forge addon for Minecraft 1.20.1 that makes wild Pixelmon actively hostile and scales their level based on distance from spawn. Built as an extension to the Pixelmon mod without access to its source code.

## Features

- Wild Pixelmon entities become hostile and will attack nearby players
- Pokémon level scales dynamically based on distance from the world's spawn point — the further from spawn, the higher the level
- All behavior is fully configurable via a TOML config file
- Hostile AI goal runs at priority 2, above wandering but below panic, keeping behavior natural

## Technical Details

- **Platform:** Forge `47.4.10`
- **Minecraft:** `1.20.1`
- **Java:** `17`
- **Integration approach:** Pixelmon does not publish its source code. The Pixelmon API was mapped by inspecting decompiled `.class` files to identify the correct event types and entity classes
- **`HostileGoalInjector`** — injects a custom `DirectDamageGoal` into the `goalSelector` of `PixelmonEntity` instances at spawn time
- **`DirectDamageGoal`** — custom `Goal` implementation that targets and attacks nearby players
- **`AggressionEventHandler`** — listens to Pixelmon's `AggressionEvent` via Forge EventBus to apply the hostile goal at the right lifecycle point
- **`SpawnEventHandler`** — listens to `PixelmonSpawnerEvent.Post` to trigger level scaling immediately after spawn
- **`LevelScaler`** — calculates target level from Euclidean distance to spawn using configurable base level, blocks-per-level ratio, and min/max clamp values
- **`HostileConfig`** — ForgeConfigSpec TOML config exposing all numeric parameters

## Configuration

```toml
[hostile]
baseLevelAtSpawn = 5
levelPerBlocks = 100
minLevel = 1
maxLevel = 100
```

## Building

```bash
./gradlew build
```

The output `.jar` will be in `build/libs/`. Requires Pixelmon `9.2.3` at runtime.

## Project Context

Developed as a freelance project for a Pixelmon server that wanted a survival-oriented experience where wild Pokémon posed a genuine threat scaled to exploration distance.
