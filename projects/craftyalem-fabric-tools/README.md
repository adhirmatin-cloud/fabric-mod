# CraftyAleem Fabric Tools

A small, original Fabric mod learning project for Minecraft Java Edition 1.21.1. It demonstrates a basic item registration workflow and adding that item to a vanilla creative inventory tab.

## Current feature

- Registers one custom item: `craftyalem_fabric_tools:craftyalem_test_tool`.
- Adds the item to the Ingredients creative inventory tab.
- Logs a startup message when the mod initializer runs.

## Technology

- Minecraft Java Edition 1.21.1
- Java 21
- Fabric Loader 0.16.10
- Fabric API 0.102.1+1.21.1
- Fabric Loom 1.7.4

## Project layout

```text
craftyalem-fabric-tools/
├── src/main/java/com/craftyalem/fabrictools/
│   └── CraftyAleemFabricTools.java
├── src/main/resources/
│   └── fabric.mod.json
├── .gitignore
├── build.gradle
├── gradle.properties
└── settings.gradle
```

## Build

Open a terminal in this project directory and run:

```bash
gradle build
```

The output JAR, if the build succeeds, will be in `build/libs/`.

## Verification status

This repository currently contains the source code and build configuration. The project has not yet been compiled or tested in a Minecraft installation. A successful build and an in-game check are still required before describing it as tested or release-ready.

## Next improvements

- Add an item model, texture, and language name.
- Add a Gradle wrapper for repeatable builds.
- Compile the project and resolve any build errors.
- Test the item in Minecraft 1.21.1 with the listed Fabric dependencies.
