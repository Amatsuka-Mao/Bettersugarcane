# Supported Minecraft versions

The root directory is the working copy for Minecraft 26.3. Release-specific,
independent project copies are stored below `versions/`:

| Directory | Minecraft | Fabric API | Default mod version |
| --- | --- | --- | --- |
| `versions/26.1` | 26.1.2 | 0.155.3+26.1.2 | 1.0.0+mc26.1.2 |
| `versions/26.2` | 26.2 | 0.161.0+26.2 | 1.0.0+mc26.2 |
| `versions/26.3` | 26.3 | 0.162.0+26.3 | 1.0.0+mc26.3 |
| `versions/26.4` | 26.4 | 0.169.2+26.4 | 1.0.0+mc26.4 |

Each directory has its own Gradle project, Fabric metadata, dependencies, and
source code. Change a version-specific API implementation only inside its own
directory.

## Building

Build one target from its directory:

```sh
cd versions/26.2
./gradlew build
```

Or build every target from the repository root:

```sh
./build-all.sh
```

All targets require Java 25. Output JARs are written to each target's
`build/libs/` directory.
