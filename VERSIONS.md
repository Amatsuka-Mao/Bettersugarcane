# Supported Minecraft versions

Each version has a standalone project at the root of its own branch:

| Branch | Minecraft | Fabric API | Default mod version |
| --- | --- | --- | --- |
| `mc/26.1` | 26.1.2 | 0.155.3+26.1.2 | 1.0.0+mc26.1.2 |
| `mc/26.2` | 26.2 | 0.161.0+26.2 | 1.0.0+mc26.2 |
| `mc/26.3` | 26.3 | 0.162.0+26.3 | 1.0.0+mc26.3 |
| `mc/26.4` | 26.4 | 0.169.2+26.4 | 1.0.0+mc26.4 |

Check out the target branch, then run `./gradlew build`. All targets require Java 25.
The default branch is an index and contains no Minecraft-version-specific project at its root.
