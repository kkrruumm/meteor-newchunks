# meteor-newchunks
new-chunks as a standalone Meteor Client addon for anarchy Minecraft servers

This is the new-chunks module pulled out of meteor-rejects (https://github.com/AntiCope/meteor-rejects) and nothing else. This exists because I only needed this specific module, and is fully detached from meteor-rejects. Targets Minecraft 1.21.11.

I will not be providing prebuilt jars, as I don't want to encourage running things the user hasn't audited themselves, especially in the world of anarchy Minecraft.

I have not tested and will not be testing building this on Windows.

# Dependencies
- JDK 21 to build. On a musl distro this must be a musl native build (e.g. your distros openjdk21), not a glibc tarball.
- Fabric Loader for Minecraft 1.21.11 to run
- Meteor Client for Minecraft 1.21.11 to run

Minecraft, Loom and Meteor are fetched by Gradle on the first build, so it needs network access once.

# Building (glibc)

- Build the jar: `./gradlew build`

The result is `build/libs/newchunks-1.0.0.jar`. Ignore the `-sources` jar.

# Building (musl)

Gradle ships glibc-linked native libraries and only auto-detects musl on Alpine, so on other musl distros (such as Void) the build will fail. To build on a musl system:

- `JAVA_TOOL_OPTIONS="-Dorg.gradle.native=false" ./gradlew build`

# Installation

- Drop `newchunks-1.0.0.jar` into the `mods/` folder of a Fabric 1.21.11 profile that already contains Meteor Client.

This addon should appear under a `New Chunks` category in meteors UI.

# Usage

- Enable the `new-chunks` module, then move through unloaded terrain to populate it.

Red boxes mark chunks that are (most likely) newly generated; green boxes mark chunks that have (most likely) been loaded before. Only chunks within ~1024 blocks of the camera are drawn. It is a heuristic, so chunks with no fluids may never be classified.

# There's a blob in the source tree!
Yep. That's the gradle wrapper bootstrap jar, also included in the meteor-rejects source tree.

Gradle publishes checksums for all of their jars [here](https://gradle.org/release-checksums/), so authenticity can be verified.

The expected sha256 checksum is `2db75c40782f5e8ba1fc278a5574bab070adccb2d21ca5a6e5ed840888448046`.

# License

GPL-3.0, inherited from meteor-rejects.

# Misc

Have fun base hunting.
