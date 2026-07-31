# Dyeable Animals

A Minecraft Forge mod that lets you dye farm animals. Right-click a pig, cow, chicken,
rabbit, or cat with any of the 16 dyes and it changes colour. The colour is saved with
the animal and is visible to everyone on the server.

Sheep and wolves are deliberately left out, since vanilla already dyes them.

- **Minecraft:** 1.20.1
- **Forge:** 47.4.10
- **Java:** 17

## Easiest way: double-click

- **Play Dyeable Animals.bat** — opens a test Minecraft with the mod already loaded.
- **Build Mod Jar.bat** — builds the mod and tells you where the finished file is.

Both work from anywhere; no terminal needed.

## From a terminal instead

In **Command Prompt** you need `cd /d`, not plain `cd`, or you will stay on your
current drive and get "not recognized as an internal or external command":

```
cd /d D:\MinecraftMods\DyeableAnimals
gradlew build
```

In **PowerShell**, prefix with `.\`:

```
cd D:\MinecraftMods\DyeableAnimals
.\gradlew build
```

Use `runClient` instead of `build` to launch a test Minecraft. The finished mod lands
in `build/libs/dyeableanimals-<version>.jar`.

## Installing for real

1. Install Forge 47.4.10 for Minecraft 1.20.1 in the Minecraft launcher.
2. Drop `dyeableanimals-<version>.jar` into `%APPDATA%\.minecraft\mods`.
3. Every player needs the same jar, and so does the server if you run one.

## How it works

| File | Job |
| --- | --- |
| `AnimalDyeData` | Stores the colour on the animal and lists which animals are dyeable |
| `ServerEvents` | Handles the right-click, consumes the dye, plays the sound |
| `ModNetwork` / `SyncDyeColorPacket` | Sends colours from the server to players |
| `ClientSetup` / `DyeTintLayer` | Draws the animal in its dye colour |

To add another animal, add its `EntityType` in **both** `AnimalDyeData.DYEABLE` and
`ClientSetup.onAddLayers`.
