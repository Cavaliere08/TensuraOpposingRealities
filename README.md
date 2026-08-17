# Tensura Addon — Minecraft 1.21.1 / NeoForge

This is a clean, import-ready starting project for a Tensura: Reincarnated addon.

## Target

- Minecraft: 1.21.1
- NeoForge: 21.1.248
- Java: 21
- Tensura: Reincarnated 2.0.1.1
- ManasCore: 4.0.0.2
- Architectury API: 13.0.11
- GeckoLib: 4.9.2
- TerraBlender: 4.1.0.7

## Important

The original BanditHelps/TensuraAddonExample project targets an older Forge/Minecraft environment. This project intentionally keeps its useful source organization:

    ability/skill/
        common/
        intrinsic/
        extra/
        unique/
        ultimate/
    race/
    registry/
    mixin/
    client/

while using the modern NeoForge 1.21.1 build system.

Do NOT copy the old 1.19.2 Gradle files into this project.

## Import into IntelliJ IDEA

1. Install a 64-bit JDK 21.
2. Extract this ZIP somewhere with a short path, for example:
   C:\MinecraftModding\TensuraAddon
3. Open IntelliJ IDEA.
4. Choose File -> Open.
5. Select the folder containing this README and build.gradle.
6. IntelliJ should detect it as a Gradle project.
7. Set the Gradle JVM to JDK 21 if IntelliJ asks.
8. Wait for Gradle synchronization and Minecraft dependency setup to finish.

The first synchronization can take a while.

## First test

After Gradle finishes, use the Gradle tool window:

Tasks -> neoForge runs -> client

or run:

    gradlew.bat runClient

The project should launch a development Minecraft client.

## Before writing Tensura code

First verify that:
- the project imports without Gradle errors;
- Minecraft 1.21.1 launches;
- IntelliJ can resolve NeoForge classes;
- IntelliJ can resolve Tensura/ManasCore classes.

Then we will migrate the actual skill/race examples from the old addon template one at a time.

## Changing your mod identity

The three places you will normally change together are:

gradle.properties:
    mod_id=
    mod_name=
    mod_group_id=

TensuraAddon.java:
    MOD_ID
    package declaration

resources:
    assets/<mod_id>/

Keep the namespace consistent.

## Planned project structure

src/main/java/com/yourname/tensuraaddon/
    TensuraAddon.java

    ability/
        skill/
            common/
            intrinsic/
            extra/
            unique/
            ultimate/

    race/
    registry/
    mixin/

    client/
        animation/
        render/
        particle/

src/main/resources/
    assets/tensuraaddon/
        textures/
        animations/
        sounds/

    data/tensuraaddon/

    META-INF/

The empty folders are represented by .gitkeep files.

## Dependency note

The build uses Maven artifacts from Modrinth for the current 1.21.1 NeoForge versions. This avoids requiring you to manually put Tensura/ManasCore JARs into a lib folder.

If the Tensura developers change artifact availability in the future, the dependency coordinates in build.gradle may need updating.

## Legal / asset note

Tensura: Reincarnated is listed as All Rights Reserved. Do not redistribute Tensura's proprietary textures, animations, or other assets inside your addon unless you have permission. Prefer referencing supported runtime APIs/resources where appropriate.

## Next development milestone

The first implementation should be:

1. A single simple Intrinsic Skill.
2. A custom Race.
3. Assign the Intrinsic to that Race.
4. Verify the skill/race in a development client.
5. Only then add visual effects and animation reuse.

This keeps the first debugging target small.
