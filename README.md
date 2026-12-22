# Create: Directional Bearings — development build 0.2.0

Target: Minecraft 1.21.1, NeoForge 21.1.219+, Create 6.0.10, Java 21.

## What is included
- Mod entry point and NeoForge registries.
- A first registered block: `directionalbearings:directional_bearing`.
- Block item and creative tab entry.
- Russian and English display names.
- Temporary placeholder block model using Create's mechanical-bearing side texture.

## Important limitations
This is only the first registration milestone. The block is currently a static placeholder: it does **not** yet have kinetic input/output, a block entity, a moving physical sub-level, redstone direction selection, or Aeronautics constraint integration. The placeholder cube model is not the final Mechanical Bearing model.

## Build
Requires JDK 21 and Gradle 8.10+:

```bash
gradle build
```

The mod jar will be generated in `build/libs/`.

## Next milestones
1. Verify the build and load the placeholder block in the user's exact modpack.
2. Implement Create kinetic input/output and separate tilt drive.
3. Implement analog redstone target direction/angle (0–45 degrees; equal strongest signals = neutral).
4. Investigate and implement Aeronautics physical bearing/constraint integration.
