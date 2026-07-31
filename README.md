# Dyeable Animals

A Minecraft Forge mod that lets you dye farm animals. Right-click a pig, cow, chicken,
rabbit, or cat with any of the 16 dyes and it changes colour. The colour is saved with
the animal and is visible to everyone on the server.

Sheep and wolves are deliberately left out, since vanilla already dyes them.

- **Minecraft:** 1.20.1
- **Forge:** 47.4.10
- **Java:** 17

## Building

```
gradlew build
```

The finished mod lands in `build/libs/dyeableanimals-<version>.jar`.

## Testing in a dev Minecraft

```
gradlew runClient
```

This launches a Minecraft with the mod already loaded. No need to install anything
into the real game while developing.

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
