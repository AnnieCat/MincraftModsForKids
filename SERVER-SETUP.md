# Putting Cute Dyeable Mobs on the kids' computers

This mirrors how you already host with Minecraft's `server.jar`: a folder on your son's
PC, a start script you double-click, and everyone connects to it over the home network.
The only difference is that Forge needs an installer to build the server folder first,
because the server has to know about mods.

Everything below is Minecraft **1.20.1** with **Forge 47.4.10**. Versions must match
exactly on the server and on both kids' PCs, or the mod will not load.

Everything you need is at
<https://github.com/AnnieCat/MinecraftModsForKids>, so you can follow this page on the
kid's PC itself rather than copying files across.

---

## Prerequisites

On **each kid's PC** (for playing):

| Need | How to check | Notes |
| --- | --- | --- |
| Minecraft Java Edition | The launcher opens and the account is signed in | Bedrock will not work |
| Forge 1.20.1-47.4.10 | Launcher dropdown shows a `forge` profile | Installed below if missing |
| Java | Not needed separately | The launcher ships its own for the client |

On the **son's PC only** (for hosting):

| Need | How to check | Notes |
| --- | --- | --- |
| Java 17 or newer | Run `java -version` in Command Prompt | The server needs a real Java install; the launcher's copy does not count |

If `java -version` reports "not recognized" or a version below 17, install
**Eclipse Temurin JDK 17** from [adoptium.net](https://adoptium.net/temurin/releases/?version=17).
That is the same one this project uses.

---

## Step 1: Install Forge on each kid's PC

Do this on both machines.

1. Go to the [Forge 1.20.1 downloads page](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.20.1.html).
2. Download **47.4.10**, the version marked *Recommended*. Use the **Installer** link.
   The site shows an advert page first with a **SKIP** button in the top right; the
   download starts on its own.
3. Run the installer, choose **Install client**, and press OK.
4. Open the Minecraft launcher. A new **forge** profile appears in the dropdown to the
   left of PLAY. Select it and play once, to let it finish setting itself up.

If a Forge profile is already there, check what version it says. If it is not 1.20.1,
either install 1.20.1 alongside it, or tell me and I will retarget the mod.

## Step 2: Install the mod on each kid's PC

1. Get `dyeableanimals-0.3.0.jar`. Easiest is to download it straight onto each kid's PC,
   so there is no USB stick to pass around. Open a browser on that PC and go to:

   <https://github.com/AnnieCat/MinecraftModsForKids/raw/main/download/dyeableanimals-0.3.0.jar>

   That link downloads the file immediately. It is also in `build\libs` on the
   development PC after running **Build Mod Jar.bat**.
2. On each kid's PC, press **Win+R**, type `%APPDATA%\.minecraft`, and press Enter.
3. If there is no `mods` folder, make one.
4. Drop the jar into `mods`.

Both kids need the **same version** of the jar. Mismatched versions will refuse to
connect to each other.

## Step 3: Build the server folder on your son's PC

1. Make a folder for it, for example `C:\MinecraftServers\CuteMobs`.
2. Download the **same** Forge installer, 1.20.1-47.4.10, into that folder.
3. Open Command Prompt in that folder. The easy way: click the address bar in File
   Explorer, type `cmd`, press Enter.
4. Run this, matching the filename you downloaded:

   ```
   java -jar forge-1.20.1-47.4.10-installer.jar --installServer
   ```

   This is the Forge equivalent of downloading `server.jar`. It fetches the Minecraft
   server and the libraries Forge needs, and writes a `run.bat` for you. It takes a few
   minutes and prints a lot; that is normal.

5. When it finishes, make a `mods` folder inside the server folder and put the **same**
   `dyeableanimals-0.3.0.jar` into it.
6. Copy `Start Cute Mobs Server.bat` (next to this file) into the server folder.

## Step 4: Accept the EULA and start it

1. Double-click **Start Cute Mobs Server.bat**. The first run stops almost immediately
   and creates a file called `eula.txt`. This is expected.
2. Open `eula.txt` in Notepad, change `eula=false` to `eula=true`, and save. This is
   Mojang's licence agreement for running a server, so it is yours to accept, which is
   why the script does not do it for you.
3. Double-click the script again. The first proper start takes a minute or two while it
   builds the world. It is ready when you see `Done` and a `>` prompt.

Leave that window open while they play. Typing `stop` and pressing Enter shuts it down
cleanly, which is the safe way to stop it.

## Step 5: Connect

On the **server PC**, find its address: open Command Prompt and run

```
ipconfig
```

Look for **IPv4 Address** under your active adapter, usually something like
`192.168.1.42`.

In Minecraft on each kid's PC:

1. Select the **forge** profile and press PLAY.
2. **Multiplayer → Add Server**.
3. Name it anything. For **Server Address**, enter that IPv4 address.
4. Join.

The son can also use `localhost` on the machine running the server.

---

## If something goes wrong

**"Failed to connect" / "Incompatible mods"** — the jar in the server's `mods` folder is
not the same version as the one on that kid's PC. Copy the same file everywhere.

**Kid's Minecraft crashes on startup** — usually the mod is in `mods` but they launched
the vanilla profile instead of the **forge** one.

**Server says "You need to agree to the EULA"** — step 4 above, `eula.txt` is still
`false`.

**Nobody can connect** — Windows Firewall usually prompts to allow Java the first time
the server starts. If that was dismissed, allow `java.exe` through the firewall for
**Private** networks. All three machines must also be on the same Wi-Fi.

**Mobs have normal heads on one kid's screen** — the cuteness is drawn by the client, so
that PC is missing the mod or is on the wrong profile.
