# BetterSugarcane releases

Download JAR files from the GitHub Releases page. Binary artifacts are attached
to releases and are not stored in the source tree.

Each Minecraft line is released independently so a new game version does not
replace the download for older versions. Use one JAR matching your Minecraft
version and Fabric API. All targets require Java 25. Minecraft 26.4 requires
Fabric Loader 0.20.1 or newer; earlier targets require 0.19.5 or newer.

## Tag and release naming

Use one tag and one release per Minecraft line and mod version:

| Minecraft | Tag pattern | Release asset |
| --- | --- | --- |
| 26.1.2 | `mc26.1-v<mod-version>` | `bettersugarcane-<mod-version>+mc26.1.2.jar` |
| 26.2 | `mc26.2-v<mod-version>` | `bettersugarcane-<mod-version>+mc26.2.jar` |
| 26.3 | `mc26.3-v<mod-version>` | `bettersugarcane-<mod-version>+mc26.3.jar` |
| 26.4 | `mc26.4-v<mod-version>` | `bettersugarcane-<mod-version>+mc26.4.jar` |

For example, publish `mc26.4-v1.0.0` with the 26.4 JAR attached. Increment the
mod version and publish a new immutable release when that Minecraft line is
updated. Include a SHA-256 checksum in the release notes or as a release asset.
