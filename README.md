# BetterSugarcane

Fabric mod for Minecraft 26.4. Bone meal can accelerate sugar-cane growth, and
Fortune affects sugar-cane drops.

Use bone meal on any segment of a stalk, by hand or from a dispenser. A stalk
with fewer than three segments and air above it has a 75% chance to grow one
block. Each successful growth uses one bone meal in survival or in a dispenser.

Harvesting a segment with a Fortune tool adds between one and the enchantment
level in extra sugar cane. With the default loot table, Fortune III yields
two to four items from the harvested segment.

## Requirements

- Java 25
- Fabric Loader 0.20.1 or newer
- Fabric API for Minecraft 26.4

## Mod version control

`gradle.properties` is the single source of truth for the mod version:

```properties
mod_version=1.0.0+mc26.4
```

The same value is used for the Gradle project, the output JAR, and the
`fabric.mod.json` metadata. For an unreleased or CI build, override it without
editing the file:

```sh
./gradlew build -Pmod_version=1.1.0
```
