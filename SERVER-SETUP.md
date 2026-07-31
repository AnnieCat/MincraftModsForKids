# Putting Cute Dyeable Mobs on the kids' computers

This mirrors how you already host with Minecraft's `server.jar`: a folder on your son's
PC, a start script you double-click, and everyone connects to it over the home network.
The only difference is that NeoForge needs an installer to build the server folder first,
because the server has to know about mods.

Everything below is Minecraft **26.1.2** with **NeoForge 26.1.2.93**. Versions must match
exactly on the server and on both kids' PCs, or the mod will not load.

> **This replaces the old Forge 1.20.1 setup.** NeoForge is the successor to Forge, and
> the two are not interchangeable. If the kids still have a Forge 1.20.1 profile, leave it
> alone; the new one installs alongside it and nothing is lost.

Everything you need is at
<https://github.com/AnnieCat/MinecraftModsForKids/tree/neoforge-26.1>, so you can follow
this page on the kid's PC itself rather than copying files across.

---

## Prerequisites

On **each kid's PC** (for playing):

| Need | How to check | Notes |
| --- | --- | --- |
| Minecraft Java Edition | The launcher opens and the account is signed in | Bedrock will not work |
| Minecraft 26.1.2 | Play it once from the launcher | NeoForge needs it present first |
| NeoForge 26.1.2.93 | Launcher dropdown shows a `neoforge` profile | Installed below if missing |
| Java | Not needed separately | The launcher ships its own for the client |

On the **son's PC only** (for hosting):

| Need | How to check | Notes |
| --- | --- | --- |
| Java 25 or newer | Run `java -version` in Command Prompt | Minecraft 26.1 requires Java 25; Java 17 and 21 will not work |

If `java -version` reports "not recognized" or a version below 25, install
**Eclipse Temurin JDK 25** from [adoptium.net](https://adoptium.net/temurin/releases/?version=25).

---

## Step 1: Install NeoForge on each kid's PC

Do this on both machines.

1. Go to the [NeoForge downloads page](https://projects.neoforged.net/neoforged/neoforge).
2. Download the **installer** for **26.1.2.93**. Make sure it is that exact version and
   not a `-beta` build.
3. Run the installer, choose **Install client**, and press OK.
4. Open the Minecraft launcher. A new **neoforge** profile appears in the dropdown to the
   left of PLAY. Select it and play once, to let it finish setting itself up.

## Step 2: Install the mod on each kid's PC

1. Download the mod straight onto each kid's PC from:

   <https://github.com/AnnieCat/MinecraftModsForKids/raw/neoforge-26.1/download/dyeableanimals-0.4.0.jar>

   That link downloads the file immediately.
2. Press **Win+R**, type `%APPDATA%\.minecraft`, and press Enter.
3. If there is no `mods` folder, make one.
4. Drop the jar into `mods`.

Both kids need the **same version** of the jar. Mismatched versions will refuse to
connect to each other.

## Step 3: Build the server folder on your son's PC

1. Make a folder for it, for example `C:\MinecraftServers\CuteMobs`.
2. Download the **same** NeoForge installer, 26.1.2.93, into that folder.
3. Open Command Prompt in that folder. The easy way: click the address bar in File
   Explorer, type `cmd`, press Enter.
4. Run this, matching the filename you downloaded:

   ```
   java -jar neoforge-26.1.2.93-installer.jar --installServer
   ```

   This is the NeoForge equivalent of downloading `server.jar`. It fetches the Minecraft
   server and the libraries NeoForge needs, and writes a `run.bat` for you. It takes a few
   minutes and prints a lot; that is normal.

5. When it finishes, make a `mods` folder inside the server folder and put the **same**
   `dyeableanimals-0.4.0.jar` into it.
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

1. Select the **neoforge** profile and press PLAY.
2. **Multiplayer → Add Server**.
3. Name it anything. For **Server Address**, enter that IPv4 address.
4. Join.

The son can also use `localhost` on the machine running the server.

---

## If something goes wrong

**"Failed to connect" / "Incompatible mods"** — the jar in the server's `mods` folder is
not the same version as the one on that kid's PC. Copy the same file everywhere.

**Server exits complaining about Java** — Minecraft 26.1 needs Java 25. Older Java
versions fail here even though they were fine for 1.20.1.

**Kid's Minecraft crashes on startup** — usually the mod is in `mods` but they launched
the vanilla or old Forge profile instead of the **neoforge** one.

**Server says "You need to agree to the EULA"** — step 4 above, `eula.txt` is still
`false`.

**Nobody can connect** — Windows Firewall usually prompts to allow Java the first time
the server starts. If that was dismissed, allow `java.exe` through the firewall for
**Private** networks. All three machines must also be on the same Wi-Fi.

**Mobs have normal heads on one kid's screen** — the cuteness is drawn by the client, so
that PC is missing the mod or is on the wrong profile.

**"Chat not allowed by account settings"** — this was the reason for moving off 1.20.1.
If it still appears on 26.1, it is a Microsoft account setting rather than anything to do
with this mod; check chat permissions for the child account at
[account.microsoft.com](https://account.microsoft.com/) under Family safety.
