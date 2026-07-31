# Cute Dyeable Mobs

A Minecraft Forge mod that makes every mob adorable and dyeable.

**Cute:** friendly mobs are drawn with an oversized, babylike head. Eyes are painted onto
the head texture, so bigger heads mean bigger eyes. Hostile mobs and the iron golem are
left alone on purpose, so they stay imposing instead of looking like toys.

**Dyeable:** right-click any mob with one of the 16 dyes and it changes colour. The
colour is saved with the mob and is visible to everyone on the server. This includes
sheep and wolves, overriding vanilla's own dyeing on purpose.

- **Minecraft:** 1.20.1
- **Forge:** 47.4.10
- **Java:** 17

## Playing it for real

To get the mod onto the kids' PCs and run a server they can both join, see
**[SERVER-SETUP.md](SERVER-SETUP.md)**.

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

Full step-by-step instructions, including the server, are in
**[SERVER-SETUP.md](SERVER-SETUP.md)**. The short version:

1. Install Forge 47.4.10 for Minecraft 1.20.1 in the Minecraft launcher.
2. [Download the mod](https://github.com/AnnieCat/MinecraftModsForKids/raw/main/download/dyeableanimals-0.3.0.jar)
   and drop it into `%APPDATA%\.minecraft\mods`.
3. Every player needs the same jar, and so does the server if you run one.

## How it works

| File | Job |
| --- | --- |
| `AnimalDyeData` | Stores the colour on the mob and decides what counts as dyeable |
| `ServerEvents` | Handles the right-click, consumes the dye, plays the sound |
| `ModNetwork` / `SyncDyeColorPacket` | Sends colours from the server to players |
| `ClientSetup` / `DyeTintLayer` | Draws the mob in its dye colour |
| `CuteMobs` | Enlarges friendly mobs' heads just before they are drawn |

## Tuning the cuteness

`CuteMobs.HEAD_SCALE` controls how big heads get. `1.0` is vanilla, `1.5` is the current
setting. Above roughly `1.6` heads start to clip through bodies.

`CuteMobs.shouldBeCute` decides who is spared. It skips anything implementing Minecraft's
`Enemy` marker, which covers every hostile mob including slimes and ghasts, plus the iron
golem, which is not hostile and so has to be named directly. Dyeing is unaffected: hostile
mobs and iron golems can still be dyed.

`accesstransformer.cfg` is what lets the mod reach `AgeableListModel.headParts()`, which
Minecraft normally keeps private. Without it, heads could not be found generically.
