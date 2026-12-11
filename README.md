# BetterSugarcane

Fabric mod for Minecraft 26.1.2. Bone meal can accelerate sugar-cane growth, and
Fortune affects sugar-cane drops.

## Requirements

- Java 25
- Fabric Loader 0.19.5 or newer
- Fabric API for Minecraft 26.1.2

## Mod version control

`gradle.properties` is the single source of truth for the mod version:

```properties
mod_version=1.0.0
```

The same value is used for the Gradle project, the output JAR, and the
`fabric.mod.json` metadata. For an unreleased or CI build, override it without
editing the file:

```sh
./gradlew build -Pmod_version=1.1.0
```
