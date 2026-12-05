# Google Play adaptive quality (Tier 3) — checklist

**Progress:** 0 / 6 · **Current step:** 1

Plan, findings and rationale: [IMPLEMENTATION_PLAN.md](IMPLEMENTATION_PLAN.md) (the 2026-12-04
audit for `docs/revisit.md` entry 72). Finished steps move to `CHECKLIST-DONE.md`. One PR into
`dev` per step. Deadline: Play blocks updates for apps failing Tier 3 from April 2027.

## Step 1 — keep `MainNavHost` at one composition position (gap 1, size S)

`MainScreen.kt` calls `mainContent` from three branches (drawer, rail, bare), so crossing the
rail ↔ drawer breakpoint rebuilds the nav host and loses every screen's saved UI state. Make
it one position: `remember { movableContentOf { … } }`, or restructure so the chrome changes
around a single unconditional call. Check the drawer's `NavigationBackHandler` ordering comment
still holds.

- [ ] Fix
- [ ] Verify: foldable — scroll Issues, fold, unfold, position kept at each step; comment draft
  kept through fold/unfold. Tablet split-screen — shrink below 480dp tall and back, Kanban scroll
  and a comment draft kept. Desktop — drag the window across 600dp wide. A jvmTest around a
  `rememberSaveable` value across a window-size-class change, if the desktop Compose test API
  allows resizing (check first).

## Step 2 — tablet rotation losses not explained by gap 1 (gap 2, size S–M)

Depends on step 1. Re-run the gap 2 table; if anything is still lost, find which candidate in
the plan it is and fix that.

- [ ] Verify: every row of the gap 2 table kept.

## Step 3 — `rememberSaveable` for the dialog forms (gap 3, size S)

Independent of step 1. `TagEditDialog`, `ProjectValuesScreen` edit + delete dialogs,
`EpicColorWidget` (file:line list in the plan). `Color` needs a saver or an Int value. Leave
dialog-visibility flags alone unless gregory says otherwise.

- [ ] Verify: type in each dialog, rotate, text kept.

## Step 4 — restore keyboard focus after recreation (gap 4, size M, optional)

⛔ **Gated — do not start without asking.** Decide after steps 1–3 whether it's needed.

- [ ] Verify: focused field → rotate → keyboard back up.

## Step 5 — full Tier 3 sign-off pass (size M)

Depends on steps 1–3 (and 4 if done). Add a 4:3 foldable AVD; test desktop windowing
(minimize/maximize/restore); run `T-Config_State` and `T-Config_Combinations` on every main
screen; basic keyboard, mouse and stylus input.

- [ ] Verify: pass/fail per screen recorded in IMPLEMENTATION_PLAN.md.

## Step 6 — foldable screenshots for the Play listing (size S)

Revisit entry 72's step 3. Needs gregory for the Play Console upload.

- [ ] Verify: 3 foldable screenshots uploaded in Play Console.
