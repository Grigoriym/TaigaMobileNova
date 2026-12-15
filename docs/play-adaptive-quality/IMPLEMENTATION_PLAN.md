# Google Play adaptive quality, Tier 3 audit

Investigation for revisit entry 72 (now in `docs/archive/revisit-resolved.md`). Audited 2026-12-04 at `dev` d20e817f, fdroid debug build.
Executable steps and progress: [CHECKLIST.md](CHECKLIST.md). This file is the reference: findings,
causes, and what each step teaches.

## Summary

From April 2027, Play blocks updates for apps that fail Tier 3. The app passes the layout half
(no letterboxing, no compatibility mode, fills every window it was given). At the audit it failed the
state-retention half: **UI state such as list scroll position, comment drafts and some dialog
text is lost, or replaced with an older copy, when the window size changes.** The main cause is
one structural bug in the app shell (`MainScreen.kt`), and it is small to fix. The losses on
plain tablet rotation (gap 2) turned out to be a grappim-kit navigation bug, fixed in kit 0.1.11.

**Status (2026-12-07): passes.** Steps 1–4 fixed gaps 1–4, and the step 5 sign-off pass (below)
found no remaining Tier 3 failure on a 4:3 foldable, a 1:1 foldable or a tablet in desktop windowing.
Step 6 put the 3 required foldable screenshots on the Play listing (2026-12-07). The initiative is complete.

## The Tier 3 checklist

Source: [Tier 3](https://developer.android.com/docs/quality-guidelines/adaptive-app-quality/tier-3),
read 2026-12-04. Guideline IDs are Google's.

| Guideline | What it asks | Applies here? | Result |
|---|---|---|---|
| `Config_Changes` | Fill the window, no letterboxing or compatibility mode | yes | **pass** |
| `Config_Changes` | Keep state (scroll, typed text, keyboard) through rotation, fold/unfold, resize | yes | **pass** after steps 1–4 (sign-off below) |
| `Config_Combinations` | Same, for combinations (resize then rotate, rotate then fold) | yes | **pass** after steps 1–4 |
| `Multi-Window_Functionality` | Fully usable in multi-window at every size | yes | **pass** (split-screen, freeform, desktop windowing) |
| `Multi-Resume` | Keep updating when not focused; release camera/mic | barely: no media, camera or mic | n/a |
| `Camera_Preview`, `Media_Projection` | Camera preview and screen capture | no: the app hands photo capture to another app | n/a |
| `Keyboard_Input` | External keyboard input, switch physical/virtual without relaunch | yes | **pass** |
| `Mouse_Trackpad_Basic` | Click, select, scroll with a mouse/trackpad | yes | **pass** (click, wheel scroll) |
| `Stylus_Basic`, `Stylus_Text_Input` | Stylus navigation; handwriting into text fields on API 34+ | yes | **pass** |

Google's test note asks for a large-screen device (sw ≥ 600dp) and **both** foldable emulators
(1:1 and 4:3 inner display) on API 31+. The audit used a tablet and one foldable (Pixel 9 Pro
Fold, close to 1:1); the step 5 sign-off added the 4:3 foldable and desktop windowing.

Tier 2 ([page](https://developer.android.com/docs/quality-guidelines/adaptive-app-quality/tier-2))
is optional, for Play badging: adaptive layouts, secondary elements that don't stretch full-width,
48dp touch targets, keyboard navigation and shortcuts, Esc to exit, right-click menus, hover
states. Out of scope here; one Tier 2 observation is in "Side notes".

## How it was tested

- AVDs: `Taiga_Tablet` (Pixel Tablet, API 36, 2560×1600) and `Taiga_Fold` (Pixel 9 Pro Fold,
  API 36, inner 2076×2152, outer 1080×2424), both created for this audit. Logged in to the local
  Taiga (`10.0.2.2:9000`, `admin`) and seeded with 40 extra issues, 40 epics and 30 user stories
  so lists can scroll.
- Rotation via `user_rotation`, fold with `adb emu fold`/`unfold`, split-screen with
  Meta+Ctrl+Left, divider resize with `input draganddrop`. Night-mode toggle
  (`cmd uimode night`) used as a control: it recreates the activity without changing the window
  size.
- "Kept"/"lost" means the first visible row, or the field text, read from a `uiautomator` dump
  before and after.

## What already passes

- **Manifest**: `androidApp/src/main/AndroidManifest.xml` has no `screenOrientation`,
  `resizeableActivity="false"`, `maxAspectRatio` or `minAspectRatio`, and nothing in the code
  calls `requestedOrientation`. With target SDK 37 the activity is resizable by default. The app
  filled its window in every state tried: tablet landscape and portrait, foldable folded and
  unfolded, split-screen at 1270px, 1656px and 884px tall.
- **ViewModel-held text survives everything tried.** New issue title and description
  (`CreateTaskScreen`, VM state) kept through rotation. The same holds by construction for
  every field whose value comes from a ViewModel: edit-description, wiki create, project
  details, modules, custom headers, edit-sprint dialog.
- **A night-mode recreation keeps state**: the Epics list scroll position and a comment draft both
  survived it. So saving and restoring itself works; what breaks it is a *size* change.
- **Kanban's horizontal scroll** survived tablet rotation and a split-screen resize that stayed
  above 480dp tall.
- **Comment draft survived entering split-screen** (window became 1600×1270, still rail layout).
- Multi-window: the app stays usable at every split size tried. Below 480dp tall it switches from
  the rail to the drawer, as designed.

## Gaps

### Gap 1: the whole nav host is rebuilt when the shell switches between rail and drawer (main cause)

`composeApp/src/commonMain/kotlin/com/grappim/taigamobile/main/MainScreen.kt:144` picks
`useModalDrawer` from the window size class (width < 600dp or height < 480dp). The nav host
lives in the `mainContent` lambda (`:150`), which is called from three different branches:
inside `DrawerWidget` (`:208`), inside `NavigationSuiteWidget` (`:242`), and bare (`:245`).
On Android, crossing the breakpoint (fold, split-screen resize) recreates the activity. Saved
state (`rememberSaveable`) is filed under the composable's position in the composition and looked
up by position on restore. It was saved with `MainNavHost` in one branch and is looked up with it
in another, so nothing is found and everything below it starts from nothing: Nav3's
`SaveableStateHolder`, every entry's `rememberSaveable` state, every `LazyListState`/`ScrollState`.
ViewModels survive, because they are scoped to the nav entry, not to the composition position.
That's why VM-held text is fine. On desktop a live window resize doesn't recreate anything, but the
content still moves between branches and loses its state the same way.

It's worse than a reset. The saved-state registry keeps restored values that nobody read, and
saves them again. So the branch you left keeps its *old* state, and coming back to it
restores that stale copy.

Seen on device:

| Action | Branch change | Result |
|---|---|---|
| Foldable: Issues scrolled to #48, **fold** | rail → drawer | list back at the top (#63) |
| then open issue #63, type a comment, **unfold** | drawer → rail | comment draft gone; the Issues list pane shows **#48 again**, the position from before the fold |
| Tablet split-screen, Epic details with a comment draft, shrink to 884px (442dp) tall | rail → drawer | comment draft gone |
| Tablet split-screen, Kanban scrolled to "IN PROGRESS", shrink to 442dp tall | rail → drawer | back at "NEW" |

This affects every screen. It hits fold/unfold on every foldable (folded is compact-width,
unfolded is not), split-screen and desktop-windowing resizes across a breakpoint. By the same code, the
desktop JVM app's live window resize does too (not tested). A phone never crosses it: portrait and landscape both use the
drawer.

**Fix (step 1, done 2026-12-05):** `grappim-kit-uikit` 0.1.10's `AdaptiveNavigationWidget`
always composes the modal drawer and the rail scaffold, toggling which one shows, so the content
has one position in every mode. `MainScreen.kt` calls it once with `ModalDrawer`/`Rail`/`None`.
The drawer's `NavigationBackHandler` stays inside the content lambda after `mainContent()`, so it is
still composed last. `AdaptiveNavigationWidgetTest` in the kit covers it on JVM.

What step 1 taught:

- **`movableContentOf` does not fix this on Android** (tried first, checked on the foldable: Issues
  scroll still reset on fold). It moves state within one live composition; a recreation starts a
  new composition and restores by position. The desktop `StateRestorationTester` couldn't show
  this either: its save step throws `NotImplementedError` on skiko, so the kit test drives a
  `SaveableStateRegistry` by hand.
- **The fix had to live in the kit**: its two widgets wrap the content in different structures and
  the rail is private, so the app had no way to give the content one position.
- **Issues still loses its scroll on fold**, while Epics and an epic comment draft now survive fold
  and unfold. Issues is the one main list in a list-detail scene, which goes from two panes to one
  on fold, so this is gap 2's candidate 2 showing up on the foldable as well. Moved to step 2.
  (Step 2 found otherwise: it was the kit's unsaved `resetGeneration`, see gap 2.)
- **Epics scroll survives fold only once the list has loaded.** Scrolled right after the app
  opened, it was lost on fold; scrolled again, it survived fold and unfold. Likely the paged list
  is empty for the first frame after recreation and the restored index is clamped to 0 (the
  audit's gap 2 Epics-on-rotation loss may be the same thing). Step 2. (Step 2 found otherwise:
  "right after the app opened" meant "first recreation", the kit's unsaved `resetGeneration`.)
- Desktop: Epics at 600 → 500 → 600 dp wide (rail → drawer → rail) kept its position. Tablet
  split-screen was not re-run: it recreates the activity like a fold does.

### Gap 2: some state is still lost on tablet rotation, which never changes the shell branch

Tablet portrait (800dp wide) and landscape (1280dp) both use the rail, so gap 1 doesn't explain
these:

| Screen | Action | Result |
|---|---|---|
| Issues list (paging) | scroll to #50, rotate landscape → portrait | back at the top |
| Epics list (paging) | scroll to epic 16, rotate portrait → landscape | back at the top |
| Epic details | comment draft "EpicDraft", rotate | gone |
| Kanban | horizontal scroll, rotate | **kept** |
| Create issue | title + description, rotate | kept (VM state) |

The same Epics scroll and the same kind of comment draft both **survive a night-mode
recreation**, so this is tied to the size change, not to recreation as such. The cause isn't
confirmed. Candidates, to rule out in order:

1. A transient first frame after a size-changing recreation, where `currentWindowAdaptiveInfoV2()`
   reports a compact size. That would flip `useModalDrawer` for one frame, which is gap 1 again.
   Step 1 would then fix this too. Kanban keeping its scroll argues against it.
2. The list-detail directive (`MainNavHost.kt:331`) changes between 1280dp (two panes) and 800dp
   (one pane). The `ListDetailSceneStrategy` then builds a different scene, and Nav3 cross-fades
   between them. During the fade the entry is composed in both scenes, and the new one may
   restore before the old one saves. That explains Issues (a list-detail entry), but not Epics
   or Epic details, which have no pane metadata.

**Fix (step 2, size S–M):** re-run this table after step 1 lands, plus Issues scroll through a
fold (still lost after step 1, see above). If anything is still lost,
log the `useModalDrawer` value and the scene key per frame across a rotation to find which
candidate it is, then fix that.

**Cause found (2026-12-05): neither candidate. It's grappim-kit-navigation's unsaved
`resetGeneration`.** Re-run on `Taiga_Tablet` after step 1: Epics scroll and the epic comment
draft now survive rotation. Issues scroll still resets, but only on the *first* recreation after
launch. Logging showed why:

- `Navigator.resetTo()` bumps `NavigationState.resetGeneration`, and the kit's `toEntries()` builds
  every section's decorators under `key(resetGeneration)`. Startup calls `resetTo(Dashboard)`
  (`MainNavHost.kt`, `navigateToDashboardAsTopDestination()`), so the counter is 1 while the app runs.
- The counter is a plain `mutableIntStateOf` in a `remember`ed `NavigationState`, so it is not
  saved. After any activity recreation (rotation, fold, split-screen resize, and process death) it
  is 0 again. The `key()` then differs, and so does the composite key hash that both Nav3
  decorators key their state by: `rememberViewModelStoreProvider()` files its store holder in
  the activity's `ViewModelStore` under `currentCompositeKeyHashCode`, and the
  `SaveableStateHolder` is a `rememberSaveable`. Every entry gets a new ViewModel (no
  `onCleared` for the old one, which leaks until the activity finishes) and empty saved UI state.
- Later recreations go 0 → 0 and keep everything. That's why it looked screen-specific: the
  audit's and step 1's later checks came after an earlier recreation had already reset the
  counter. The step 1 note's "Epics scroll lost on fold right after launch" is the same bug, not
  a paging-clamp issue.
- Proof: with the startup `resetTo` temporarily swapped for `navigate()` (counter stays 0), the
  Issues scroll and its ViewModel survived the first rotation. A `rememberSaveable` probe at the
  nav host (outside the `key()`) survived the rotation in every run.
- Not the cause: `ListDetailSceneStrategy(shouldHandleSinglePaneLayout = true)`, which keeps the
  Issues entry in the same scene type at one and two panes, changed nothing.

Fix: the kit has to save the counter (`rememberSaveable` in `rememberNavigationState`), requested
from the grappim-kit session as 0.1.11. The kit session's restore test found a second, related bug, fixed in
the same release. `key(resetGeneration)` only recreates the decorators. An entry still on screen
across a `resetTo()` keeps its composition, so its `rememberSaveable` state isn't wiped and stays
registered with the discarded holder. The next recreation then loses it even with the counter
saved. 0.1.11 adds an outermost decorator that keys entry content by the generation.

**Fixed (2026-12-05, kit 0.1.11).** Each row checked on the *first* recreation after a fresh
launch on `Taiga_Tablet`: Issues scroll, Epics scroll, epic comment draft, Kanban horizontal scroll
and Create issue title + description are all kept. On `Taiga_Fold`, Issues and Epics scroll
survive fold and unfold right after launch. Process death (`am kill`): the epic comment draft
comes back, but the Issues scroll returns to the top. That one is the paged list being empty on the
first frames with a new ViewModel, not saved state. It was tracked separately as revisit entry 73
and closed as won't fix (2026-12-10,
[investigation](../issues/2026-12-10-paged-lists-lose-scroll-after-process-death.md)).

**Lesson for later checks:** test rotation on the first recreation after launch, not only after
some other recreation. A bug that fires once per process looks screen-specific otherwise.

### Gap 3: dialog text held in plain `remember`

These dialogs keep typed text or a picked value in `remember`, not `rememberSaveable`, so it
resets on any recreation, rotation or not. Found by code reading, not tested on device:

- `feature/workitem/ui/.../widgets/tags/editdialog/TagEditDialog.kt:78`: tag name; `:80` colour.
  Used by the work-item Edit Tags screen and Settings → Tags.
- `feature/settings/ui/.../attributes/projectvalues/ProjectValuesScreen.kt:294`: the whole edit
  form (name, colour, value, days-to-due); `:541`: the "move items to" choice in the delete dialog.
- `feature/epics/ui/.../widgets/EpicColorWidget.kt:118`: picked colour, and `:62` whether the
  picker is open.

Whether a dialog itself stays open is mixed: most visibility flags live in ViewModel state and
survive, but `EpicColorWidget:62`, `CommentsSectionWidget.kt:98`, `WorkItemEpicInfoWidget.kt:105`,
`CustomFieldsWidget.kt:353` (date picker) and `KanbanScreen.kt:161` (bottom sheet) close on
recreation. Google's checklist doesn't ask for open dialogs to survive, but a closed dialog
also discards its typed text.

**Fix (step 3, size S):** `rememberSaveable` with a `Saver` for the form data classes
(`Color` needs a custom saver or an `Int`/hex value). Leave visibility flags alone unless gregory
wants them kept.

**Fixed (step 3, 2026-12-06).** `Color` is saved as its ARGB int (`ColorSaver` in `utils:ui`;
`EditFormState` has its own `listSaver`). The "move items to" choice is saved by item id. The epic
colour picker's visibility flag became saveable as well (gregory's call). Its colour alone was
useless, since the picker closed. The other visibility flags listed above still close.
The skydoves `HsvColorPicker` reports a colour on its first layout. Without `initialColor` that
is the wheel's centre, white, so any picker that reopens after a recreation must pass the saved
colour back as `initialColor` or the save is overwritten. The tag and Project Values dialogs avoid
this because their "Custom color" section is collapsed after a recreation (its flag is plain
`remember`). Don't make that flag saveable without passing `initialColor` too.

### Gap 4: the soft keyboard closes on every recreation

Create issue with the description field focused: `dumpsys input_method` showed
`mInputShown=true` before rotation and `false` after; the text stayed. Same after a night-mode
toggle. Compose doesn't restore focus across recreation. Tier 3 lists "typed text and keyboard
state are restored" as an example of state to keep. Whether a reviewer would fail the app on
this alone is unclear: Google's test steps (`T-Config_State`) only check that the text is
retained.

**Fix (step 4, size M, optional):** a small helper that saves "this field had focus" with
`rememberSaveable` and requests focus again after restore. Apply it to the comment bar, create
task, edit description, and wiki create/edit screens. Decide after steps 1–3: if a full
manual pass doesn't hit it, skip it.

**Done in step 4 (2026-12-06), gregory's call:** `rememberRestoreFocusModifier()` in `uikit/utils`,
applied to the comment bar, both create-task fields, the edit-description field (which wiki page
edit also uses) and both wiki create-page fields. A plain `rememberSaveable` flag isn't enough.
On a recreation the activity saves `true` after `onStop`, then teardown removes the focused node
and `onFocusChanged(false)` fires. The Nav3 entry's `SaveableStateHolder` saves again on disposal,
and that later `false` is the value restored. The helper therefore ignores a focus loss while the
lifecycle is below `STARTED`. One consequence: a field that had focus when the app went to the
background gets it back after process death, and so does a field whose keyboard the user had
dismissed with Back (Compose keeps focus when the IME hides).

## Sign-off pass (step 5, 2026-12-07)

**Result: the app passes Tier 3.** Tested at `dev` d826ef35 (steps 1–4 merged), fdroid debug.
Every check below was run from a fresh launch (`force-stop`, start), so it covers the first
recreation after launch. The process id stayed the same throughout: these were recreations, not
restarts.

Devices:

- `Taiga_Fold43`: Android Studio's "7.6in Foldable" profile (7.6" fold-in with outer display),
  API 36, 1768×2208 at 420 dpi (674×841 dp unfolded, about 4:5). This is the closest profile
  to 4:3 that the SDK ships; `pixel_fold` is 6:5. Headless, `adb emu fold` sets the
  device state to `CLOSED` but the display stays 1768×2208. So "fold" here is
  `wm size 884x2208` (the folded half, 337 dp wide, drawer layout), which is the same
  size-changing recreation for the app. Rotation is `settings put system user_rotation`.
- `Taiga_Fold` (Pixel 9 Pro Fold, about 1:1): a real `adb emu fold` (the display switches to
  1080×2424) and `adb emu rotate`.
- `Taiga_Tablet`: desktop windowing, entered with
  `dumpsys activity service SystemUIService WMShell desktopmode moveTaskToDesk <taskId>`, which
  gives a captioned window with minimize/maximize/close.

`T-Config_State`. The sequence on both foldables was scroll or type, then fold, unfold, rotate
to landscape and back. "Kept" means the first visible row or the field text read from a
`uiautomator` dump matched before and after every change, and `mInputShown` stayed true for
text fields.

| Screen | What was set | 4:3 fold | 1:1 fold |
|---|---|---|---|
| Dashboard | two sections expanded, scrolled | kept | kept |
| Epics | list scrolled | kept | kept |
| Issues | list scrolled (two panes in landscape on 4:3; two panes unfolded on 1:1) | kept | kept |
| Kanban | horizontal scroll | kept | kept |
| Backlog | list scrolled | kept | kept |
| Issue details | comment draft, keyboard up | kept, keyboard back | kept, keyboard back |
| Create issue | title + description, description focused | kept, focus on description | kept |
| Wiki create page | slug + content | kept, keyboard back | kept |
| Settings → Tags → Add tag dialog | name + preset colour | kept | — (step 3 covered it on the tablet) |

`T-Config_Combinations`: on both foldables, with a comment draft open over a scrolled Issues
list, landscape → fold → portrait → unfold → fold → landscape → unfold → portrait (4:3), and rotate →
fold → rotate → unfold → rotate ×2 (1:1). The draft, the keyboard and the list position were kept
at every step, including the switch between one pane and the two-pane list-detail scene.

Multi-window and desktop windowing:

- 4:3 foldable, freeform window (`am start --windowingMode 5`, `am task resize`): 571 dp → 674 dp
  (drawer → rail) → 571 dp → under 480 dp tall → full. The Epics scroll, an epic comment draft and
  the keyboard were kept at each size. Home and back to the app also kept them.
- Tablet desktop window: the caption's maximize and restore, plus `am task resize` down to
  540×431 dp (below both breakpoints) and back. An epic comment draft, the keyboard and Kanban's
  horizontal scroll were kept. The caption's minimize ends the desktop session; reopening the app
  from the launcher brings it back fullscreen (the OS's choice), with the Epics scroll kept.
- In a 600 dp tall desktop window the collapsed rail's last item (Settings) is cut off at the
  bottom edge. The rail scrolls, so it is still reachable; not a Tier 3 failure.

Input:

- `Keyboard_Input`: a USB keyboard attached through the device's `uinput` shell command (a real
  `KEYBOARD_QWERTY` device, unlike `input keyboard text`) while a comment draft was open. The
  soft keyboard went away, the draft stayed, and keys typed on the external keyboard landed in
  the field. Detaching it brought the soft keyboard back with the text intact, in the same process.
- `Mouse_Trackpad_Basic`: `input mouse tap` on rail items and list rows, `input mouse scroll`
  (wheel) up and down the Issues list. Trackpad gestures weren't tried separately; there's no
  adb source for them.
- `Stylus_Basic`: `input stylus tap` on rail items and rows, `input stylus swipe` scrolled Issues.
- `Stylus_Text_Input`: with `stylus_handwriting_enabled` on, a stylus stroke inside the
  comment field started Gboard's handwriting mode (its handwriting toolbar instead of the
  keyboard) and the stroke was entered as text. Compose sets
  `STYLUS_HANDWRITING_ENABLED=true` in the field's `EditorInfo`.

Not tested: the desktop JVM app (not part of Play's checklist), a real trackpad, and playback
(the app has none).

## Play listing screenshots (step 6, 2026-12-07)

Play's foldable set: at least one 1:1 unfolded, one 4:3 landscape unfolded and one 10:16 portrait
folded screenshot, PNG or JPEG, each side 960–3840 px
([Play Console help](https://support.google.com/googleplay/android-developer/answer/9866151)). For
a 1:1 foldable the folded screen reuses the phone screenshots.

How they were made, so the next set matches:
- `Taiga_Fold43`, fdroid debug build, local instance (`10.0.2.2:9000`), dark theme
  (`cmd uimode night yes`), the same test data as the existing tablet screenshots.
- No AVD display is an exact ratio, so `wm size` sets it: `2208x2208` (1:1, Issues with an issue
  open in the detail pane), `2360x1770` (4:3, Kanban), `1105x1768` (10:16, user story #12 opened
  from Kanban). At `2208x1656` the rail's Settings label was cut off (the rail scrolls, so it's not
  a bug), so the 4:3 shot keeps the real device height.
- SystemUI demo mode for a clean status bar (12:00, full Wi-Fi and battery, no notifications).
- `screencap` writes RGBA; converted with `ffmpeg -pix_fmt rgb24`, since Play asks for 24-bit PNG.

The first take showed the comment bar's doubled navigation-bar inset (revisit entry 74), fixed in
#528 before the final take.

## Fix plan

One PR per step; the steps, their sizes and their `Verify:` lines are in [CHECKLIST.md](CHECKLIST.md).
Step 1 first: it's the biggest win and the smallest change, and step 2 can't be scoped until it
lands. Steps 3 and 4 don't depend on it. Step 5 runs after 1–3 (and 4 if done); its results are in "Sign-off pass" above. Step 6 is in "Play listing screenshots".

## Side notes (not Tier 3 blockers)

- `MainActivity.kt:40` calls `appUpdateChecker.checkAndRequestUpdate(this)` in every `onCreate`, so
  every rotation and fold triggers a Play in-app update check on gplay. It's harmless if the check is
  cheap, but worth guarding with `savedInstanceState == null`.
- Tier 2 (`UI_Secondary_Elements`): on the tablet in landscape, the create-issue title and
  description fields stretch across the full 1280dp width.
- After picking a project from the Select Project screen, the app stays there (checkmark shown)
  instead of going on to a section. Seen on both AVDs; probably intended, but not checked.
