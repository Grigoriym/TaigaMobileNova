# Revisit list

Things noticed while doing something else, deliberately **not** fixed at the time, and worth coming
back to. This exists so that "I'll remember that" stops being the plan.

**The rule:** when work surfaces a real problem outside the current task's scope, add a row here and
keep going. Do not fix it inline (it makes the diff unreviewable) and do not drop it. Every entry
needs enough evidence that a cold session can pick it up without re-deriving anything — a `file:line`
or a doc link, not just a description.

The [testing improvement plan](testing/improvement-plan.md) that used to gate this list closed
2026-08-08. This list is unblocked; nothing here is urgent, nothing here is forgotten.

Resolved and moved-out entries (originally #2–#44) live in
[docs/archive/revisit-resolved.md](archive/revisit-resolved.md), split out 2026-09-06 once this file
passed 2200 lines. This file only tracks what's still open — no separate collapsible index needed
now that the table below covers everything left.

| # | Item | Size | Source |
|---|---|---|---|
| 1 | ViewModels doing I/O in `init` | M–L | [koingraphtest issue](issues/2026-08-02-koingraphtest-leaks-coroutine-exceptions.md) |
| 52 | No way for a user to send debug logs when filing a bug report | M–L | this file |
| 57 | iOS has no `NSLocalNetworkUsageDescription` | S | this file |
| 70 | Kotlin 2.5.0 blocked by the Koin compiler plugin | S | this file |
| 71 | Should Settings be two-pane on tablets? | M | this file |
| 72 | Google Play adaptive quality standards (April 2027) | M–L | this file |
| 73 | Paged lists lose scroll position after process death | S–M | this file |

---

## 1. ViewModels doing I/O in `init`

**What:** ten ViewModels start a `viewModelScope.launch` from their `init` block that immediately
hits the repository layer:

```
feature/settings/ui/user/SettingsUserScreenViewModel.kt
feature/wiki/ui/page/details/WikiPageViewModel.kt
feature/wiki/ui/bookmark/list/WikiBookmarksViewModel.kt
feature/wiki/ui/page/list/WikiPagesViewModel.kt
feature/scrum/ui/backlog/ScrumBacklogViewModel.kt
feature/scrum/ui/open/ScrumOpenSprintsViewModel.kt
feature/workitem/ui/screens/sprint/EditSprintViewModel.kt
feature/epics/ui/list/EpicsViewModel.kt
feature/sprint/ui/SprintViewModel.kt
feature/issues/ui/list/IssuesViewModel.kt
```

**Why it came up:** constructing one of these is enough to fire a real network/DB call. That is what
made `KoinGraphTest` leak exceptions into unrelated tests. The leak is fixed at the test end
(`Dispatchers.Main` is replaced by a dispatcher that never runs), but **the fix depends on the
design staying as it is** — the first `viewModelScope.launch(Dispatchers.IO)` written in an `init`
block bypasses it and the flake returns with nothing pointing at the cause.

**The actual question** — worth answering properly, not just mechanically changing all ten:

- Is "construct = start loading" the behaviour we want? It couples object creation to I/O, which is
  why the object is untestable and unmockable without a live dispatcher.
- The alternative is an explicit `onScreenStart()` / `LaunchedEffect` trigger from the UI. That is
  more code per screen and easy to forget, which is presumably why `init` was chosen.
- There may be a middle option: keep `init` but have it collect a flow rather than run a one-shot
  suspend call, so there is nothing to throw at construction time.

**Do not treat this as a mechanical refactor.** Pick the pattern first, apply it to one ViewModel,
confirm the screen still behaves, then decide whether the other nine are worth touching. If the
answer is "the current design is fine, the test fix is sufficient" — that is a legitimate outcome,
but write down *why*, because the question will come back.

**Blocked on nothing.** Best done after the testing plan, since those ViewModels will have tests by
then and the tests are the safety net for changing them.

**Investigated (2026-08-08):** the testing plan is done, so this was picked up. Full options writeup
in [docs/issues/2026-08-08-viewmodel-init-io.md](issues/2026-08-08-viewmodel-init-io.md) — three
options (status quo / explicit `onScreenStart()` trigger / lazy `stateIn(WhileSubscribed)`
collection), recommending the explicit-trigger option. Not yet decided or implemented.

## 52. No way for a user to send debug logs when filing a bug report

**What:** raised by gregory (2026-09-07), inspired by Symfonium's pattern — a "debug mode" toggle
that a user can turn on, reproduce a bug, then send the resulting log file to the developer for
investigation. TaigaMobileNova has no equivalent today. Open questions gregory raised: how the log
gets from the user to the developer (email? pasted into a GitHub issue?), and how that interacts with
the privacy policy.

**Current logging state (`core/logger`), confirmed by reading each backend:**
- **Desktop/JVM** — already has almost the whole mechanism except the "send" step:
  `FileLogger` (`core/logger/src/jvmMain/.../FileLogger.kt`) writes every `logcat()` call to
  `taigamobile.log` in the per-user app-data dir, rotating to `<name>.old` past 5 MB
  (`MAX_LOG_FILE_BYTES`, line 8) — always on, not gated behind a debug-mode toggle. A "reveal in file
  manager" / "copy path" Settings action would need very little new code.
- **Android** — `TimberLogger` (`core/logger/src/androidMain/.../TimberLogger.kt`) uses a `DebugTree`
  (debug builds only — Logcat, ephemeral, not exportable from a release build a real user would run)
  and, Gplay only, a `CrashlyticsTree` that forwards `ERROR`-priority `logcat()` calls with throwables
  to Firebase automatically on crash — not a full session log, not user-triggered, and not present on
  F-Droid at all. **No persistent, user-exportable log file exists on Android today.**
- **iOS** — `NSLogLogger` (`core/logger/src/iosMain/.../NSLogLogger.kt`) writes to `NSLog` only, no
  persistence at all.

**Privacy policy precedent already exists to extend, not invent from scratch:** `PRIVACY_POLICY.md`
(F-Droid/base) and `PRIVACY_POLICY_GPLAY.md` (adds a Crashlytics section) already disclose what's
collected, name an opt-out path by its exact Settings menu location, and are tracked in
`docs/security/masvs.md`'s MASVS-PRIVACY-3 row (see that row and its confirmation note for the
disclosure shape a debug-log feature would need to match — what's collected, exclusions like
credentials/tokens/project content, and the exact in-app path to trigger/disable it).

**Why deferred:** a real feature investigation, not a bug — spans three platforms with three
different starting points (Desktop nearly there, Android has no persistent log at all, iOS has
nothing), a privacy-policy amendment on both `PRIVACY_POLICY.md` and `PRIVACY_POLICY_GPLAY.md`, and a
`docs/security/masvs.md` register update once shipped. Not something to scope inline here.

**Decided (2026-09-16):** opt-in toggle (nothing persists until the user enables it, matching
Symfonium's pattern rather than desktop's current always-on `FileLogger`), and the file-writing sink
should live in `grappim-kit-logger` (shared across TaigaMobileNova/wallosmobile/wayprint/
HateItOrRateIt) rather than app-local. Implementation starts in the `grappim-kit` repo — see its
`DEBUG_LOG_EXPORT_PLAN.md` for the investigation findings, the `KitLogger`-is-a-single-global-sink
constraint that shapes the Android/iOS designs differently, and what's explicitly left for this app
to do once the kit module exists (UI toggle, share-intent wiring via the already-declared
`FileProvider`, the `logcat()` call-site sanitization sweep, privacy-policy text).

**Questions a real investigation needs to answer** (not decided — options only):
- **Collection scope:** always-on rotating file (like Desktop today) vs. an explicit "debug mode"
  toggle a user enables only while reproducing a bug (Symfonium's model — smaller privacy footprint,
  matches what gregory described).
- **What's in the log:** `logcat()` calls already exclude secrets by convention (see CLAUDE.md's Error
  Handling section on `ExceptionSanitization.kt`), but a full-session export is a broader surface than
  today's ERROR-only Crashlytics forwarding — needs its own audit before shipping, same shape as the
  MASVS-PRIVACY-3 Crashlytics review.
- **Get-it-out-of-the-app mechanism:** Android/iOS have native share sheets
  (`Intent.ACTION_SEND`/`UIActivityViewController`) that can hand a file to whatever app the user
  picks (email, GitHub's own app, Files/saved-to-clipboard, etc.) without the app choosing a
  destination or embedding any credential — this avoids the "how does it get to me" question being
  the app's problem at all. Desktop's answer is likely just "reveal file location" and let the user
  attach it manually. **Do not** have the app itself post to GitHub or email anything automatically —
  that would need an embedded credential (GitHub token / SMTP creds), which is its own security
  problem this project has deliberately avoided elsewhere (see Settled Decisions).
- **Where the user is told to send it:** almost certainly "attach the exported file to the GitHub
  issue" (this repo's actual bug-report channel) rather than email, once the share-sheet approach
  above makes GitHub's own app/web upload a normal share-sheet target — worth confirming against
  gregory's actual issue-triage workflow before committing to that framing in the UI copy.

**Trigger:** pick this up as its own multi-session initiative (per CLAUDE.md's Multi-Session Work
section — `docs/architecture/debug-logging/` with `CHECKLIST.md` + `IMPLEMENTATION_PLAN.md`) once
gregory wants to prioritize it; the platform-parity gap above (Android/iOS have no persistent log at
all) is probably the first real design decision, before UI or privacy-policy wording.

---

## 57. iOS has no `NSLocalNetworkUsageDescription`

iOS 14+ gates LAN access with its own system prompt. `iosApp`'s `Info.plist` has no
`NSLocalNetworkUsageDescription`, so that prompt shows iOS's generic text. Whether a self-hosted
LAN Taiga even works on iOS today is unverified.

The Android 17 `ACCESS_LOCAL_NETWORK` half of this entry was checked by gregory on a Pixel 11 Pro
(Android 17, API 37) on 2026-11-11 against a LAN Taiga; the permission flow worked.

**Trigger:** any iOS LAN bug report, or an iOS device to test on.

---

## 70. Kotlin 2.5.0 blocked by the Koin compiler plugin

Renovate PRs #515 and #517 (`kotlin` 2.4.21 → 2.5.0) and #516 (`kotlin-serialization-plugin` → 2.5.0)
fail every compile task with `IrGenerationExtensionException: 'boolean
org.jetbrains.kotlin.ir.util.IrUtilsKt.hasDefaultValue(IrValueParameter)'`, thrown from
`org.koin.compiler.plugin.ir.KoinAnnotationProcessor.buildModuleCall`. The Koin compiler plugin
(`koin-plugin` = 1.2.3 in `gradle/libs.versions.toml`, the latest release as of 2026-12-02) calls a
Kotlin IR function that 2.5.0 removed. Upstream:
[koin-compiler-plugin#152](https://github.com/InsertKoinIO/koin-compiler-plugin/issues/152).
Nothing in this repo can fix it. The three PRs are left open on purpose (gregory, 2026-12-02).

**Trigger:** a `koin-plugin` release that supports Kotlin 2.5. Merge that first, then rebase the
Kotlin PRs and land all three version bumps in one combined PR (#515 and #517 change the same line;
close one of them).

---

## 71. Should Settings be two-pane on tablets?

On a tablet, Settings is still single-pane: tapping a row (e.g. About) replaces the whole content
area instead of opening in a right-hand pane the way Issues does. Reported by gregory, 2026-12-04,
while testing v2.4.0.

Only Issues uses `ListDetailSceneStrategy` today: `IssueNavGraph.kt:43` (`listPane()`) and `:63`
(`detailPane()`), plus `UserStoryNavGraph.kt:31` for a story opened from an issue. Every entry in
`composeApp/.../nav/SettingsNavGraph.kt` (`:44`–`:132`) has no pane metadata.

**Open question:** is this worth doing? A settings menu with sub-pages is one of the layouts
Material's list-detail pattern is meant for, but confirm against the Android/M3 adaptive guidance
before deciding.

**If yes, what it touches:**
- `SettingsNavDestination` → `listPane()`; its sub-screens (About, Interface, User, Attributes,
  ProjectDetails, Modules, TrustedCertificates, CustomHeaders) → `detailPane()`.
- Settings nests a level deeper: Attributes → Tags / ProjectValuesMenu → ProjectValues. Those stay
  `detailPane()` too (two panes max; see CLAUDE.md's two-pane section).
- Every entry that can appear in a pane must wrap its content in `PaneTopBarHost`
  (`main/PaneTopBars.kt`), or its title and actions disappear on tablets.

**Trigger:** gregory deciding it's worth doing.

---

## 72. Google Play adaptive quality standards (April 2027)

Google Play post, 2026-11-18:
[Google Play adaptive quality standards](https://developer.android.com/blog/posts/google-play-adaptive-quality-standards).
Added by gregory, 2026-12-04. Applies to the `gplay` flavor's Play listing; F-Droid is unaffected.

**What Play will require from April 2027** (from the post; the tier pages are summarized in the audit doc linked below):
- **Tier 3, "Adaptive ready" — mandatory.** Fill the available display area with no letterboxing
  or compatibility mode, and preserve state (scroll position, text input, media playback) across
  rotation, fold/unfold and resizing, including multi-window. An app below this "will no longer be
  able to publish or update on Google Play".
- **3 foldable screenshots** on the Play listing, on top of the 2 phone ones, required for any
  listing update. Already uploadable in Play Console (Grow > Store presence > Store listings).
- **Target API 37** for new apps and updates, from August 2027. This app already targets 37
  (CLAUDE.md, Platforms).

**Optional, for Play badging:** Tier 2 "Adaptive optimized" (responsive multi-pane layouts,
external keyboard/mouse/trackpad/stylus support) and Tier 1 "Adaptive differentiated" (postures,
multi-instance, etc.). Entry 71 (Settings two-pane) is Tier 2 territory, not a Tier 3 blocker.

**What to do:**
1. Read the real checklists (done 2026-12-04, summarized in the audit doc below):
   [Tier 3](https://developer.android.com/docs/quality-guidelines/adaptive-app-quality/tier-3) and
   [Tier 2](https://developer.android.com/docs/quality-guidelines/adaptive-app-quality/tier-2).
2. Audit the app against Tier 3 on a tablet and a foldable AVD: rotation, fold/unfold, resize and
   multi-window on each main screen, checking scroll position and typed text survive. **Done
   2026-12-04:** [docs/play-adaptive-quality/IMPLEMENTATION_PLAN.md](play-adaptive-quality/IMPLEMENTATION_PLAN.md) (steps in its `CHECKLIST.md`).
   Layout passed; state retention failed, mainly because `MainScreen.kt` rebuilt the nav host when
   the shell switched between rail and drawer. **Fixed in the plan's steps 1–4; the step 5 sign-off
   pass (2026-12-07) found no remaining Tier 3 failure.**
3. Capture the foldable screenshots (folded and unfolded) for the Play listing.

**Trigger:** before April 2027. Any Play release after that date is blocked until Tier 3 passes.

---

## 73. Paged lists lose scroll position after process death

Found 2026-12-05 during Tier 3 step 2 (`docs/play-adaptive-quality/`) on `Taiga_Tablet`, kit 0.1.11.
Scroll Issues to `#32`, Home, `am kill`, relaunch with `am start -n`: Issues comes back, at the top.
In the same check the epic comment draft (a plain `rememberSaveable`) came back, so saved state is
restored. The paged list is the difference: `IssuesScreen.kt:175` and `EpicsScreen.kt:175` use a
`LazyColumn` with the default `rememberLazyListState()` over `collectAsLazyPagingItems()`. After a
process death the ViewModel is new, so the first frames have 0 items and the restored index is
clamped to 0 before the first page loads. Rotation and fold keep the old ViewModel, and with it
the loaded items, so they don't hit this. Likely cause, not yet confirmed by logging.

**Possible fixes:** hold the `LazyListState` until `itemCount > 0` before handing it to the list,
or cache the paging flow in the ViewModel with `cachedIn` plus a saved initial key. Check the other
paged lists (Kanban? Backlog? wiki?) for the same shape.

**Trigger:** whenever someone touches the paged list screens. Not a Tier 3 blocker: Play's
`T-Config_State` covers only rotation, fold/unfold, multi-window resize and desktop
minimize/maximize, not process death (checked against the Tier 3 page during step 5, 2026-12-07).

