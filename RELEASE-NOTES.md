# Hunting Helper 1.8.0

Sparkling Mutuals 5.1.0 is now built into Hunting Helper (the edition without the auto-updater). `/sm` commands and `config/sparkling-mutuals` settings, history and PBs carry over.

- **Safari Party Finder.** Open `/sm partyfinder` or **Party → Interactions → Safari Party Finder** to browse or list a Safari party with a mode and Hotspot setting. Confirmed joins apply the listing's mode and can show new teammates' Safari cards in local chat. Only active finder requests are invited or accepted automatically.
- **Party sync on SM's primary service.** Shared party sync now runs on Sparkling Mutuals' own primary host, with the backup taking over after sustained failures. Teammates need a client on the same service.
- **Miria reward tracking.** Open Miria's reward summary to start tracking unclaimed contest rewards. You get a warning at 26/28 and a full reminder at 28/28; move it in `/sm gui`.
- **Full-rewards entry protection.** At 28 unclaimed rewards the party is alerted and the leader's entry guard holds the next run until rewards are claimed.
- **More from SM 5.x.** Per-critter glow and box controls, Safari splits, the Ubik's Cube cooldown, hotspot preferences, a custom Sparkling celebration editor, history recovery from logs and a Reset page (Advanced → Reset). Hotspot preferences, the celebration editor and Reset also work from Hunting Helper's settings screen.
- **Unique mode counts one catch per species.** The missing panel no longer shows quota rows such as "1/4 Gazer" in Unique mode. Shining Coin and Icebreaker drops count as done once one is held, was picked up this run, or Gimmiegold or Troodon was caught. `/unique` also turns on Uniques only and Hide collected quest items; `/fullclear` turns Uniques only off so quotas count again. A Hunter trade that wants an item still keeps it highlighted.
- The update check still follows Hunting Helper releases only. There is no auto-update or beta channel.
- Sparkling Mutuals is now licensed LGPL-2.1-only. Its source in Hunting Helper keeps that license; Hunting Helper's own code stays MIT. [Upstream source and local changes](https://github.com/SleepCodeX/foragingPuckGrinding/blob/main/docs/SM-UPSTREAM.md)

# Hunting Helper 1.7.2

The settings menu and Puff timer use larger, semibold Nunito lettering. Labels render at your GUI scale, Safari descriptions wrap with more space, and compact run reports let you switch between catches and drops.

![Hunting Helper settings in Minecraft](https://github.com/SleepCodeX/foragingPuckGrinding/releases/download/v1.7.2/home.png)

# Hunting Helper 1.7.1

- **Puffs on sight.** Hunting Helper recognizes the Puff head on invisible armor stands and item displays. A small countdown appears above each Puff as soon as the client recognizes it. A separate health label shares the same timer.
- **Safari glow.** Selected critters stay eligible for their outline behind walls. The game still checks camera direction and render distance.
- **Shining Coins.** The collected-item filter keeps coin markers eligible after the third pickup. Gems, food, incense and the Icebreaker keep their existing limits.

# Hunting Helper 1.7.0

- **Rift Puff Crux timer.** Open **/hh → Puff Crux** or **/hh puff** to enable the estimated despawn countdown and optional pop reminder. The timer runs locally and works with hunting tracers switched off.

- **Sparkling Mutuals is now Hunting Helper source.** The 4.3.7 suite is compiled into Hunting Helper instead of being nested as a separate JAR. `/sm` commands and `config/sparkling-mutuals` settings are unchanged. A standalone Sparkling Mutuals JAR in `mods` is now reported as a conflict. [Upstream source and local changes](https://github.com/SleepCodeX/foragingPuckGrinding/blob/main/docs/SM-UPSTREAM.md)
- **One Safari mod.** The field journal's CritterMod tools now use the Sparkling Mutuals run ledger for Hunter trades, world marks, capsule attempts, catches, shard values and encounter broadcasts. Open the integrated hunting settings with **/hh journal** and the run report with **/hh run**. The standalone CritterMod commands have retired.
- **One missing panel.** SM's missing panel gains "Missing panel extras" (HUDs → Missing / Unchecked): quota species stay listed as "Gazer 2/4" until their quota, the "N left" title counts them, rows show "· N located", and done species with creatures left appear under "also here". **Uniques only** (off by default) keeps exactly SM's list. Sparkling mode is unchanged. **Everything except Macaw done!** and **Everything Done!** follow the same count. (The separate "Missing in this area" HUD from earlier builds is gone; its settings carry over.)
- **Floor-drop filter.** "Quest items only" and "Hide collected quest items" (both off) under ESP → Floor drops. Items an active Hunter trade wants stay highlighted.
- **Hunting Helper look everywhere.** `/hh`, `/sm` and the HUD editor open SM's settings in Hunting Helper's matte charcoal screen, built from SM's settings metadata. SM's HUDs, history, banners and chat accents use the same palette. The update check follows Hunting Helper releases.
- **Party prefixes in any case.** "party >" and "PARTY >" lines are read like "Party >" for shared trades and SM's party commands.
- **Imports.** Settings and run history from standalone CritterMod (`config/crittermod*.json`) and from the 1.6 field journal are merged once into the new settings and SM's history. With CritterMod also installed, Hunting Helper's trade box, marks and broadcasts stay off.
- The full-clear "remaining" override of SM's panels was removed; SM's own panels show again with the extras above.
- **Located creatures** (from 1.6.2) now come straight from Sparkling Mutuals' run: the missing panel shows "· N located" and the run report (**/hh run**, **/hh remaining**) has a Located column.

# Hunting Helper 1.6.2

- **All 37 Safari species** have a located-creature count in **/hh remaining**. When the total is uncertain, **/fc** can show how many have been located alongside the expected remainder. The row keeps its progress through burrows, escapes and biome changes.
- **Cavern checklist.** See how many Shyworms, Chuckwallas, Driftlings and Scrappies are still accounted for after personal and party catches. The packaged Minecraft test also covers the other three areas, feeder birds, wall and mound critters, and coin spawns.
- **Install on Fabric Loader** with the Hunting Helper JAR. Fabric API, Kotlin and the Safari suite are included.
- [Cavern screenshot](https://github.com/SleepCodeX/foragingPuckGrinding/releases/download/v1.6.2/cavern-checklist.png) · [All species and spawn counts](https://github.com/SleepCodeX/foragingPuckGrinding/blob/v1.6.2/docs/FIELD-JOURNAL.md#per-species-counts)

# Hunting Helper 1.6.1

- **One JAR on Fabric Loader.** Hunting Helper includes the matching Fabric API, Sparkling Mutuals, Kotlin runtime and field journal for Minecraft 26.2.
- **Full-clear HUD.** Track first captures across all 37 Safari species alongside strict full-clear progress. The current area's second list shows exact remaining counts, spawn ranges and unresolved sources.
- **Browse any area.** Open **/hh remaining** or **/hh → Field journal → Remaining critters** for Forest, Cavern, Icy and Haunted. Visible, chat-helper-hidden and Fabric-filtered catch messages feed the same run.
- [In-game remaining list](https://github.com/SleepCodeX/foragingPuckGrinding/releases/download/v1.6.1/full-clear-remaining.png) · [Controls and spawn references](https://github.com/SleepCodeX/foragingPuckGrinding/blob/v1.6.1/docs/FIELD-JOURNAL.md)

# Hunting Helper 1.6.0

The **Field journal** brings Critter Safari Tracker tools into Hunting Helper. Open **/hh → Field journal**, or type **/hh journal**.

![Field journal captured in Minecraft](https://github.com/SleepCodeX/foragingPuckGrinding/releases/download/v1.6.0/field-journal.png)

- Track nearby Hunter offers, share them with a party, and retire a trade when someone takes it.
- Mark Hideonwall perches, Troodon walls and the return position of a critter during a capsule throw.
- See who caught each species, how many capsules you tried, and how many shards you earned. Compare instant-sell and sell-offer values with the same Bazaar feed used by the Safari suite.
- Choose staged encounter alerts, per-event chat audiences, Safari darkness suppression, panel positions and marker colors.

Install **Hunting Helper and Fabric API** for Minecraft 26.2 with Java 25 and Fabric Loader 0.19.5+. The journal ships as Hunting Helper code. Sparkling Mutuals and Fabric Language Kotlin remain bundled. [Controls and screenshots](https://github.com/SleepCodeX/foragingPuckGrinding/blob/v1.6.0/docs/FIELD-JOURNAL.md) · [Critter Safari Tracker source](https://github.com/MrCloudy2/critterMod/tree/f26b5ead85ce66e30b7815386497dc9b3442a127)

# Hunting Helper 1.5.0

The HD ivory-and-honey Frost Hivethief opens into a matte charcoal dashboard. Type **`/hh`** for hunting presets, custom trackers and the complete Sparkling Mutuals Safari suite.

![Frost Hivethief opening the in-game dashboard](https://github.com/SleepCodeX/foragingPuckGrinding/releases/download/v1.5.0/menu-opening.gif)

- **Custom trackers** can run together. Add, edit, toggle or remove individual rules, each with its own line and glow colors.
- **Nametag** reads floating armor stands, text displays and direct mob names. Enter **Revenant Sycophant** for the miniboss or **rev** to include Revenant names and the Tier V **Atoned Horror**.
- **Mob type** accepts IDs such as **wither_skeleton** and **zombie** across different SkyBlock names. Tracking checks all loaded entities across the effective render distance every tick.
- **Critter Safari** has eight dashboard shortcuts and **All Safari settings**. The full Sparkling Mutuals 4.3.7 mod, including party sync, and Fabric Language Kotlin ship inside the Hunting Helper JAR.
- **Existing players** keep their five hunting presets, saved colors and toggles. **V** toggles tracers. A separate settings shortcut can be assigned in Minecraft Controls.

**Install** the Hunting Helper JAR with Fabric API for Minecraft 26.2, Fabric Loader 0.19.5+ and Java 25. Downloadable screenshots, SHA-256 checksums and a source archive accompany the release.

# Hunting Helper 1.4.0

A matte charcoal redesign and five Hypixel hunting trackers.

![Matte charcoal settings](https://github.com/SleepCodeX/foragingPuckGrinding/releases/download/v1.4.0/settings.png)

- **Parched** and **Pollendart** join Vex, Blue Jay and Hivethief, each with independent Line and Glow colors.
- Smaller icons and an adaptive two-row layout fit all five trackers at the usual GUI size. Compact windows retain scrolling and keyboard navigation.
- Hypixel nametags remain authoritative. Every loaded entity across the full render distance is checked on every client tick; a reusable horizontal index speeds up pairing without adding a tracking radius or a height limit.
- Through-wall model outlines gain a light matching tint and full-distance rendering for small mobs. Glow **Off** disables both outline and tint.
- **Match line**, separate colors, saved settings, the Hivethief opening fade, **V**, and **F1** remain available.
- **`/hh`** opens settings; **`/hh debug`** toggles diagnostics. Debug logging and render counters stay idle while diagnostics are off.

![All five trackers through a wall](https://github.com/SleepCodeX/foragingPuckGrinding/releases/download/v1.4.0/trackers.png)

Thanks to [evolveperformance](https://github.com/SleepCodeX/foragingPuckGrinding/pull/5) for the new trackers, nametag detection and glow improvements.

**Install:** Minecraft 26.2, Java 25, Fabric Loader 0.19.5+ and Fabric API 0.161.0+26.2. Replace the older Hunting Helper JAR.

Tests cover unit/config migration, the packaged Minecraft client, small and large menu layouts, palette controls, name pairing, movement, distance, tint, location/F1/master gates and entity removal. Live Hypixel and the user's complete modpack are not reproduced by CI.

# Hunting Helper 1.3.0

![Hivethief opening fade and smaller tracker cards](https://raw.githubusercontent.com/SleepCodeX/foragingPuckGrinding/v1.3.0/docs/media/1.3.0/menu-opening.gif)

Smaller icons, wider card spacing and scrollable per-mob color dropdowns. A Hivethief fades into the settings header as the menu opens.

![Through-wall model glow, matching boxes and tracers](https://raw.githubusercontent.com/SleepCodeX/foragingPuckGrinding/v1.3.0/docs/media/1.3.0/trackers.png)

Native model glow shows tracked mobs through walls. Set **Line** and **Glow** independently; glow also offers **Match line** and **Off**. All choices persist.

Open **`/huntinghelper`**; **V** toggles your selection and **F1** hides overlays. Full loaded render-distance coverage is preserved.

**Install:** Minecraft 26.2, Java 25, Fabric Loader 0.19.5+ and Fabric API 0.161.0+26.2. Replace the older mod JAR. Source archive and checksums are included.
