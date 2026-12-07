# Google Play adaptive quality (Tier 3) — done steps

## Step 1 — keep `MainNavHost` at one composition position (gap 1, size S)

`MainScreen.kt` calls `mainContent` from three branches (drawer, rail, bare), so crossing the
rail ↔ drawer breakpoint rebuilds the nav host and loses every screen's saved UI state. Make
it one position: `remember { movableContentOf { … } }`, or restructure so the chrome changes
around a single unconditional call. Check the drawer's `NavigationBackHandler` ordering comment
still holds.

- [x] Fix
- [x] Verify: foldable — scroll Issues, fold, unfold, position kept at each step; comment draft
  kept through fold/unfold. Tablet split-screen — shrink below 480dp tall and back, Kanban scroll
  and a comment draft kept. Desktop — drag the window across 600dp wide. A jvmTest around a
  `rememberSaveable` value across a window-size-class change, if the desktop Compose test API
  allows resizing (check first).

Note: `movableContentOf` (the plan's suggestion) did not work: a fold recreates the activity, and
state is restored by composition position. The fix needed a new grappim-kit widget,
`AdaptiveNavigationWidget` (kit 0.1.10), which keeps the content at one position for drawer, rail
and none. Verified on the foldable (epic comment draft and Epics scroll survive fold and unfold) and
on desktop (resize across 600dp); tablet split-screen not re-run. Not fixed: Issues scroll on fold
and Epics scroll on fold right after launch, both moved into step 2. The jvmTest lives in the kit
(`AdaptiveNavigationWidgetTest`). Next: step 2.

## Step 2 — tablet rotation losses not explained by gap 1 (gap 2, size S–M)

Depends on step 1. Re-run the gap 2 table, plus two losses step 1 left: Issues scroll on fold
(list-detail scene going from two panes to one) and Epics scroll on fold right after launch (paged
list not loaded yet). Find which candidate in the plan each is and fix that.

- [x] Verify: every row of the gap 2 table kept.

Note: neither candidate. The cause was grappim-kit-navigation's unsaved `resetGeneration`, which
lost every entry's state on the first recreation after launch (plan, gap 2). Fixed in the kit
(0.1.11, done by the grappim-kit session); the only change here is the `grappimKit` bump. Verified
on the first recreation after a fresh launch: every gap 2 row on `Taiga_Tablet`, and Issues and
Epics scroll through fold/unfold on `Taiga_Fold`. Process death keeps the comment draft but resets
the paged Issues list to the top, a separate issue logged as `docs/revisit.md` entry 73. Next: step 3.

## Step 3 — `rememberSaveable` for the dialog forms (gap 3, size S)

Independent of step 1. `TagEditDialog`, `ProjectValuesScreen` edit + delete dialogs,
`EpicColorWidget` (file:line list in the plan). `Color` needs a saver or an Int value. Leave
dialog-visibility flags alone unless gregory says otherwise.

- [x] Verify: type in each dialog, rotate, text kept.

Note: done as described, plus one change outside the list. gregory chose (2026-12-06) to keep the
epic colour picker open across recreation (`isDialogVisible` saveable too): saving only its colour
did nothing, because the picker closed. That needed `initialColor` on `HsvColorPicker`, which
also fixes an older bug: the picker selected white the moment it opened. Verified on
`Taiga_Tablet`: the tag edit dialog, the Project Values edit form and the delete dialog's "move
items to" choice, and the epic picker, all kept through a rotation; the `dev` build reset the tag
dialog and opened the picker on `#FFFFFF`. Next: step 4 is gated, so ask gregory whether to do it;
otherwise step 5.

## Step 4 — restore keyboard focus after recreation (gap 4, size M, optional)

gregory chose to do it (2026-12-06) after steps 1–3.

- [x] Verify: focused field → rotate → keyboard back up.

Note: a saved "had focus" flag alone did nothing, because teardown reports the focus loss and the
Nav3 entry's state holder saves again on disposal, after the activity's own save. The helper
ignores focus loss below `STARTED` (plan, gap 4). Verified on `Taiga_Tablet`: the comment bar, edit
description, create task (focus returns to the description, not the title) and wiki create page
(slug) all keep focus and the keyboard through a rotation, and create task does through process
death too. An issue opened without focusing anything stays without a keyboard. `RestoreFocusTest`
(uikit jvmTest) fails if the lifecycle check is removed. Next: step 5, the full sign-off pass.

## Step 5 — full Tier 3 sign-off pass (size M)

Depends on steps 1–4. Add a 4:3 foldable AVD; test desktop windowing
(minimize/maximize/restore); run `T-Config_State` and `T-Config_Combinations` on every main
screen; basic keyboard, mouse and stylus input.

- [x] Verify: pass/fail per screen recorded in IMPLEMENTATION_PLAN.md.

Note: the SDK has no exact 4:3 foldable profile. The closest is "7.6in Foldable" (`Taiga_Fold43`,
about 4:5), and headless its `emu fold` doesn't shrink the display, so the fold there was
`wm size 884x2208`. Desktop windowing was entered with WMShell's `moveTaskToDesk`, and the keyboard
test attached a real external keyboard through `uinput`. Every main screen kept its scroll, text
and keyboard through fold, rotate, combinations, freeform resize and desktop
maximize/restore/minimize. No new fix needed; full table in the plan's "Sign-off pass". Next:
step 6, foldable screenshots for the Play listing, which needs gregory for the Play Console upload.

## Step 6 — foldable screenshots for the Play listing (size S)

Revisit entry 72's step 3. Needs gregory for the Play Console upload.

- [x] Verify: 3 foldable screenshots uploaded in Play Console.

Note: Play needs a 1:1 unfolded, a 4:3 landscape unfolded and a 10:16 portrait folded shot. They
were taken on `Taiga_Fold43` at exact ratios set with `wm size`: Issues two-pane, Kanban and a user
story (recipe in the plan's "Play listing screenshots"). The shots showed an empty band under the
comment bar, so it was fixed first in #528 (revisit entry 74) and the shots retaken. gregory
uploaded them on 2026-12-07. The queue is empty: Tier 3 and revisit entry 72 are complete.

