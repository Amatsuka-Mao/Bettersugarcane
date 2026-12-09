# BetterSugarcane

Fabric mod for Minecraft 26.3. Bone meal can accelerate sugar-cane growth, and
Fortune affects sugar-cane drops.

For the separately maintained 26.1.2, 26.2, 26.3, and 26.4 release projects, see
[VERSIONS.md](VERSIONS.md).

## Requirements

- Java 25
- Fabric Loader 0.19.5 or newer
- Fabric API for Minecraft 26.3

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
