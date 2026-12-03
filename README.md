# 32 by 9 Compatibility Mod

A Slay the Spire mod by Cem that adds 32:9 display support through ModTheSpire. It removes letterboxing above the vanilla ultrawide limit, labels 32:9 resolutions, and hides combat foreground props that can obscure the battlefield at wider aspect ratios.

## Build

Use PowerShell on Windows with JDK 9 or newer on PATH. The build targets Java 8.

1. Clone this repository and place `desktop-1.0.jar` from your Slay the Spire installation one directory above the clone.
2. Place ModTheSpire 3.6.3 at `deps/ModTheSpire/ModTheSpire.jar` inside the clone.
3. Run `.\build.ps1` from the repository.

The build produces `dist/Cem32by9CompatibilityMod.jar`. The game and loader JARs come from your own installation.

## Install and test

Copy the built JAR into the game's `mods` directory and enable **32 by 9 Compatibility Mod** in ModTheSpire. To stage the JAR under `workshop/content/`, run `.\package-workshop.ps1`.

At 5120×1440, check combat, map, menus, and mouse hitbox alignment. The mod is designed to preserve the existing 16:9 and 21:9 behavior.
