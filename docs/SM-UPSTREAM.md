# Sparkling Mutuals source in Hunting Helper

Hunting Helper compiles the complete Sparkling Mutuals (SM) client from source. It no longer nests the upstream SM JAR.

| | |
| --- | --- |
| Upstream | https://github.com/johnceoskyblock/sparkling-mutuals |
| Tag | `v5.1.0` |
| Commit | `c87c53879dd0fb558a54de2f65fccc6a6234ce9a` |
| Edition | `full-no-auto-update` (`src/main` with the `src/noUpdates` overlay) |
| License | LGPL-2.1-only since 5.0 ([licenses/sparkling-mutuals/LICENSE-LGPL-2.1-only.txt](../licenses/sparkling-mutuals/LICENSE-LGPL-2.1-only.txt)). Earlier CC0 grants stay available ([SparklingMutuals-Original-CC0-1.0.txt](../licenses/sparkling-mutuals/SparklingMutuals-Original-CC0-1.0.txt)). Third-party notices and SM's inventory are in [licenses/sparkling-mutuals](../licenses/sparkling-mutuals) |
| Minecraft variant | 26.2 |

## Edition

SM 5.x builds three editions from one tree (`-Pedition=`, see upstream `buildSrc/src/main/kotlin/Edition.kt`):

| Edition | Sources |
| --- | --- |
| `full` | `src/main` + `src/updater` (an auto-updater that downloads releases and spawns a process to replace the JAR) |
| `full-no-auto-update` | `src/main` with `src/noUpdates` overlaid: files there replace the same paths, and `src/noUpdates/exclude.txt` drops `config/ReleaseUpdateChecker.kt` and `update/UpdateTransport.kt`. Tests: `src/test` minus `src/noUpdatesTest/exclude.txt` |
| `standard` | `src/main` + `src/noUpdates` + the `src/standard` overlay and exclusions (reduced feature set) |

Hunting Helper uses the **full-no-auto-update** content. `src/updater`, `src/updaterTest`, `src/standard` and `src/standardTest` are never copied. The overlaid sources can be checked against `versions/26.2/build/full-no-auto-update/generated/edition/main` after `./gradlew ":26.2:build" -Pedition=full-no-auto-update`.

## Where it lives

| Upstream path | Hunting Helper path |
| --- | --- |
| `src/main/kotlin/net/johnceo/sparklingmutuals/**` | `src/client/kotlin/net/johnceo/sparklingmutuals/**` |
| `src/main/java/net/johnceo/sparklingmutuals/**` | `src/client/java/net/johnceo/sparklingmutuals/**` |
| `src/main/resources/**` except `fabric.mod.json` | `src/client/resources/**` (assets `sparkling-mutuals`, `defaults/`, `safari-waypoint-sites.json`, `sparkling-mutuals.mixins.json`) |
| `src/test/kotlin/**`, `src/test/resources/**` | `src/test/kotlin/**`, `src/test/resources/**` |
| `src/noUpdates/kotlin/**` | replaces the same paths under `src/client/kotlin/**` (then Hunting Helper's `ModUpdates` replaces the overlay, see below) |
| `licenses/*`, `LICENSE` | `licenses/sparkling-mutuals/*`, `licenses/sparkling-mutuals/LICENSE-LGPL-2.1-only.txt` |

Packages (`net.johnceo.sparklingmutuals.*`), the asset namespace (`sparkling-mutuals`), the mixin config and the config folder (`config/sparkling-mutuals/`) are unchanged. Existing SM settings, history and PBs carry over.

These upstream parts are not copied: `backend/` (the Party Finder and sync workers), `buildSrc/` and the release tooling, `scripts/`, `tools/`, `docs/`, `.github/`, `.devAuth/`, the Stonecutter setup, the 26.1.2 and 26.3 variants, and the `src/updater*` and `src/standard*` edition sources.

`fabric.mod.json` is merged into Hunting Helper's. SM's `main` entrypoint (Kotlin adapter) and `sparkling-mutuals.mixins.json` are registered there. The `sparkling-mutuals:developer` custom value is `false` and `sparkling-mutuals:edition` is `full-no-auto-update`. The `license` field lists `MIT` (Hunting Helper's own code) and `LGPL-2.1-only` (the included SM source). `"breaks": {"sparkling-mutuals": "*"}` turns a standalone SM JAR in `mods` into a clear loader error instead of duplicate classes. SM has no access widener.

Build: Kotlin JVM plugin `2.4.20` (`kotlin_version`), JVM target 25. `fabric-language-kotlin` is an `implementation` dependency and is still packaged as the intact upstream JAR (`kotlinBundle`). `net.azureaaron:hm-api:1.0.4+26.2` (the same bytes the SM 5.1.0 and 4.3.7 26.2 JARs nest) is `include`d from `maven.azureaaron.net`. The `test` Kotlin compilation is associated with `client`, so the upstream unit tests compile against `internal` members as they do upstream.

## How the 26.2 source was produced

Upstream checks in the Stonecutter `vcsVersion` 26.1.2. To reproduce (use a `git worktree` per tag so the Stonecutter rewrite does not touch your main clone):

```sh
git clone https://github.com/johnceoskyblock/sparkling-mutuals.git sm
git -C sm worktree add ../sm-510 v5.1.0
cd sm-510
./gradlew "Set active project to 26.2"                            # rewrites the versioned comments in place
./gradlew ":26.2:build" -Pedition=full-no-auto-update             # sanity check: 26.2 JAR and tests pass
```

Then strip the Stonecutter comments, keeping only the active (26.2) branch. Drop every `//? ...` and `*///? ...` marker line, plus each inactive `/* ... */` block that directly follows an opening `//? if ... {` or `} else {` marker (it ends at the next `*///?` line). In 5.1.0, 22 files contain such markers (18 main, 4 test; the `src/noUpdates` files have none). Then overlay `src/noUpdates/kotlin` and drop the paths in both `exclude.txt` files.

For 4.3.7, 19 files contained markers (16 main, 3 test); that stripped tree matched what Hunting Helper had vendored, apart from the `// Hunting Helper:` edits, and was the merge base for 5.1.0.

The Hunting Helper 1.8.0 JAR contains all 1517 `net/johnceo/sparklingmutuals` classes of the upstream `sparkling-mutuals-5.1.0-full-no-auto-update+mc26.2.jar` except `config/ModUpdates$Release` (Hunting Helper's `ModUpdates` replaces the overlay), and the same SM resources (`assets/sparkling-mutuals`, `defaults/`, `releases/flagship-highlights.json`, `safari-waypoint-sites.json`, `sparkling-mutuals.mixins.json` plus one Hunting Helper mixin).

## Local modifications

Each modification is marked with a `// Hunting Helper:` comment (`#` in the defaults properties). `git grep -n "Hunting Helper:" -- src/client/kotlin src/client/java/net src/client/resources` lists them. Larger additions live in new files, so an upstream merge rarely conflicts.

### New files (Hunting Helper only)

| Path | Contents |
| --- | --- |
| `hunting/*.kt` (Kotlin) | CritterMod features built on SM: `HuntingConfig` (`sparkling-mutuals-hunting.properties`), `HuntingSettings` (the **Hunting** settings page), `HuntingCompletion` + `MilestoneTracker` (one done-rule for the missing panel extras and the run announcements), `MissingExtras` (quota rows, located counts and "also here" on SM's missing panel), `HuntingHuds` (trades box), `HuntingRuntime` (chat reader, capsule attempts, encounter broadcasts, announcements), `HuntingImport` (CritterMod / journal import), `PlayerChat` (case-insensitive player-line rules), `QuestDropFilter` (floor-drop quest filter), `HuntingOutput` (CritterMod double-install guard, chat queue), `HuntingFeatures` (startup). |
| `hunting/*.java` (`src/client/java/net/...`) | Ported CritterMod world logic: `TraderParser`, `TraderWatch`, `HideonwallSpots`, `RecatchSpots`, `TroodonWalls`, `CritterEntities`, `Visibility`, `Markers`, `WaypointRenderer`, `Where` (adapter to SM's location and roster). |
| `config/SettingsScreens.kt` | Factory that opens the settings workspace. Hunting Helper installs its own screen; upstream `SafariConfigScreen` is the fallback. `Host`, `host()` and `fresh()` let SM sub-editors (hotspot preferences, custom celebration, Reset) open from and return to Hunting Helper's screen. |
| `config/HuntingHelperUpdateChecker.kt` | Stable-only release check for Hunting Helper's releases (SM 4.3.7's checker with the Hunting Helper asset name). Replaces upstream `ReleaseUpdateChecker`, which the full-no-auto-update edition excludes. |
| `mixin/SafariCullingBypassMixin.java` (`src/client/java/net/...`) | Outlined critters count as glowing so EntityCulling and Sodium keep them rendered behind walls. Registered in `sparkling-mutuals.mixins.json` after `SafariShinyMixin`. |
| `src/test/kotlin/.../hunting/*Test.kt`, `config/HuntingHelperUpdateCheckerTest.kt` | Unit tests for the files above. |

### Edited SM files

| File | Change | Why |
| --- | --- | --- |
| `SparklingMutuals.kt` | `UPSTREAM_VERSION = "5.1.0"`; `ConfigManager.init` gets `UPSTREAM_VERSION` | No `sparkling-mutuals` mod container; What's New and the version history are keyed by SM versions |
| `debug/SafariDeveloper.kt` | Developer flag from the `foragingpuckgrinding` container; snapshot uses `UPSTREAM_VERSION` | Same |
| `config/ModUpdates.kt` | Replaces the `src/noUpdates` overlay (which turns the check off): same API (`canCheck`, `initialize`, `check`, `release`, `label`), but checks `SleepCodeX/foragingPuckGrinding` releases against the installed Hunting Helper version and asset `hunting-helper-<v>+mc<mc>.jar` through `HuntingHelperUpdateChecker`. No downloads, no auto update, no update channel (the overlay's `UpdateDetailsScreen` has no channel button) | Never point players at upstream SM builds |
| `config/ReleaseHighlights.kt` | `ReleaseTrack.current` is never `FULL` | `canCheck` is true for the Hunting Helper check, but there is no auto-updater, so updater-only highlights stay hidden |
| `party/PartyManager.kt` | `requestPartyInfo` / `refreshPartyInfo` only on Hypixel | No party queries in test worlds |
| `skyblock/market/ShardSaleGuidance.kt` | Verify the Hypixel connection before requesting the profile ID | A scoreboard titled SKYBLOCK in another world cannot trigger the market helper's command |
| `safari/SafariCatch.kt` | Loot-share parse handles rank prefixes and catchers named like a species | Correct catch counts |
| `safari/SafariTracking.kt` | `receive` is public | Canceled chat (GAME_CANCELED) is forwarded by `HuntingChat` |
| `safari/SafariRun.kt` | `populationOf(name)` reads the private `knownPopulation` high-water mark | Located counts for all species (replaces upstream Hunting Helper #10's `SafariPopulationAccess` mixin) |
| `history/RunHistory.kt` | `receiveCanceled(raw)` and `liveShards(run)` | Canceled shard lines count; run report reads live shards |
| `commands/PartyCommand.kt`, `alerts/WarpListRanks.kt` | Channel prefix (`Party >`, `guild >`) matched case-insensitively | Same fix as CritterMod PR #5 |
| `commands/SparklingCommand.kt` (`openSettings`), `contest/ContestGui.kt`, `config/SafariSettings.kt` (runnable 13) | Open settings through `SettingsScreens` | `/sm`, `/sm config`, `/sm objectives`, HUD-editor right-click open Hunting Helper's screen |
| `config/SafariSettings.kt` (hotspot preferences, runnables 14, 15, 16), `config/SafariConfigScreen.kt` (`BulkAction`), `config/HotspotPreferencesScreen.kt`, `config/CustomCatchCelebrationScreen.kt` | Accept any `SettingsScreens.host` (not only `SafariConfigScreen`) and return through `SettingsScreens.fresh` | Upstream ran these only from its own screen; from Hunting Helper's they did nothing |
| `config/SafariSettings.kt` | `@Category("Hunting") hunting = HuntingSettings()` appended after SM's `Reset` page (page 19, last); `apply()` calls `hunting.apply()` | Hunting settings in SM's metadata |
| `config/SafariConfigScreen.kt`, `config/SettingsCatalog.kt` | "Hunting" page placed under Safari → Hunting (areas are looked up by page name since SM 4.4) | Upstream screen stays usable |
| `hud/HudLayout.kt` | `SafariHud.HUNTING_TRADES` (after `DEVELOPER`) | Movable in SM's HUD editor |
| `safari/ui/SafariPanels.kt` | `missingExtras` hook: `missing()` calls the upstream body (`upstreamMissing`), then the hook. Unset in unit tests | Missing panel extras decorate SM's list instead of a second HUD |
| `config/SafariSettings.kt` (Tracking) | `missingExtras = MissingExtrasSettings()` accordion after "Missing / Unchecked"; `apply()` calls it | Extras settings next to SM's panel |
| `config/AppearanceConfig.kt` | `hunting_trades` panel style; upstream theme defaults migrate to the new theme (the black, borderless `splits` and `ubiks_cube` defaults are kept) | Same |
| `config/ConfigLayout.kt` | `HudConfigLinks` targets for the two HUDs | Right-click in the HUD editor |
| `contest/ContestGui.kt` | Adds `HuntingHuds.previews()` | Editor previews |
| `config/FloorDropToggleSettings.kt` | "Quest items only" / "Hide collected quest items"; `apply()` skips non-drop fields | Floor-drop filter |
| `safari/resources/SafariFloorDrops.kt` | `selected()` asks `QuestDropFilter.decide` first (before SM 5's source-highlight and placed-gem checks) | Same |
| `safari/esp/SafariEsp.kt` | `outlinedThroughWalls(entity)` | Used by `SafariCullingBypassMixin` |
| `src/client/resources/sparkling-mutuals.mixins.json` | `SafariCullingBypassMixin` added after `SafariShinyMixin` | Same |
| `config/SafariTheme.kt` | Hunting Helper charcoal colours (upstream values in the comment), `UPSTREAM_BORDER/BACKGROUND` | One look across HUDs and chat |
| `config/SettingsPalette.kt` | Palette 0 is "Hunting Helper" (was "Default"); `HuntingFeatures` selects it once | SM screens use HH colours |
| `history/ui/HistoryScreen.kt`, `history/ui/HistoryLogScreen.kt` | Charcoal frame, tabs, buttons, scroll thumb | Same |
| `src/client/resources/defaults/sparkling-mutuals.properties` | Fresh-install style for the Hunter trades panel | Match SM's fresh panel look |

Reverted from phase 1 (back to upstream): the phase-1 full-clear hooks in `safari/ui/SafariPanels.kt` (replaced by the `missingExtras` hook above), `history/BazaarPrices.kt` and `safari/structures/BeeNests.kt` (only the removed field journal used them).

### Upstream tests adapted

| Test | Change |
| --- | --- |
| `config/NativeSettingsTest` | 20 pages (19 upstream + Hunting) |
| `config/ConfigPresentationTest` | The `missingExtras` accordion is exempt from the HUD appearance/placement order check | It decorates the Missing panel and has no appearance or placement of its own |
| `config/SafariCustomizationTest`, `safari/completion/CommunalCompletionTest` | Expected panel background is the new `SafariTheme.BACKGROUND` |
| `safari/integration/SafariFeatureIntegrationTest` | Opt-in hunting switches (`tracking.missingExtras.uniquesOnly`, Hideonwall, recatch, Troodon marks) listed as default-off exceptions, next to upstream's Ubik's Cube timer |

Not included: upstream `config/ReleaseUpdateCheckerTest` and `update/FullUpdateManifestTest` (excluded by `src/noUpdatesTest`, like the classes they test).

### Hunting Helper code that follows SM API changes

| File | Change |
| --- | --- |
| `SafariSettingsScreen.java` | `Reset` page under Advanced; implements `SettingsScreens.Host`; computes the accordion header toggle itself (SM 4.4 removed `Row.primaryToggle`) |
| `PuffCruxTracker.java` | Passes the background and shadow arguments of the new `WorldRenderCompat.label` |
| `src/gametest/.../CavernPopulationGameChecks.java` | Toggles Scrappy's own glow switch (SM 5 replaced the global `critterGlow` with per-critter switches) |

## Merging a future SM release

1. Add a worktree for the new tag, run `./gradlew "Set active project to 26.2"` (or the Minecraft version Hunting Helper targets then) and `./gradlew ":26.2:build" -Pedition=full-no-auto-update`.
2. Strip the Stonecutter comments as above, then overlay `src/noUpdates` and apply both `exclude.txt` files.
3. Diff the result against the previous stripped tag, not against Hunting Helper. Reproduce the old one from `v5.1.0` the same way. A practical 3-way merge: on a throwaway branch, replace the upstream paths with the old stripped tree and commit, replace them with the new one and commit, then `git cherry-pick --no-commit` that second commit onto Hunting Helper. Apply that diff to `src/client/{kotlin,java}`, `src/client/resources`, `src/test` and `licenses/sparkling-mutuals`. Alternatively, copy the new tree over and reapply the `// Hunting Helper:` changes from the table.
4. Compare upstream `fabric.mod.json`, `build.gradle.kts`, `gradle.properties`, `buildSrc` and `versions/<mc>/gradle.properties` for new entrypoints, mixin configs, dependencies, `hm_api_version`, Kotlin and fabric-language-kotlin versions, editions and the license. Mirror them in Hunting Helper's `fabric.mod.json`, `gradle.properties` and `build.gradle`.
5. Update `UPSTREAM_VERSION`, this file (tag, commit), `NOTICE` and `licenses/sparkling-mutuals`.
6. Re-check the `Edited SM files` table: re-apply each change, keep `SafariSettings`' Hunting page last, and add any new SM settings page to `AREAS` in `SafariSettingsScreen` (unknown pages appear under **More** until then).
7. Run `./gradlew build runClientGameTest`. The upstream unit tests run in `:test`.
