# Two-pane list-detail for the remaining lists — checklist

**Progress:** 5 / 9 (+ 1b) · **Current step:** 6

Plan, screen decisions and rationale: [IMPLEMENTATION_PLAN.md](IMPLEMENTATION_PLAN.md). All steps
go into **one PR** (`feature/two-pane-lists` → `dev`), one commit per step (gregory, 2026-12-15).
Finished steps move to `CHECKLIST-DONE.md`. Every step's Verify includes the plan's
"Verification (every step)" section.

## 6. Dashboard ↔ work-item details

`MainNavHost.kt`: Dashboard `listPane()` in `PaneTopBarHost`. Its details screens are already
`detailPane()` after steps 2–3.

Verify: tablet: open an issue, a story, a task and an epic from Dashboard.

## 7. Team ↔ Profile

`MainNavHost.kt`: Team `listPane()`, Profile `detailPane()`, both in `PaneTopBarHost`.

Profile has no back handler of its own: give it one, or change the strategy's back behaviour (plan, recipe
item 6). Otherwise system back from Team → member leaves the app.

Verify: tablet: Team → member. Issue details → creator's profile replaces the right pane. System
back from the profile, not only the top-bar arrow.

## 8. Settings ↔ its pages

`SettingsNavGraph.kt`: Settings `listPane()`; About, Interface, User, Attributes, Project details,
Modules, Trusted certificates, Custom headers, Tags, Project values menu, Project values
`detailPane()`; all in `PaneTopBarHost`. Close `docs/revisit.md` entry 71 (move it to
`docs/archive/revisit-resolved.md` with a `**Fix**` paragraph).

None of the Settings pages has a back handler of its own (plan, recipe item 6).

Verify: tablet: every Settings row, closed with system back as well as the arrow; Attributes → Tags and → Project values menu → a value list.
Don't screenshot User or Custom headers unless they show the local test instance (CLAUDE.md, Git
Workflow).

## 9. Sign-off, docs, PR screenshots

Run the plan's verification over every screen on the tablet and foldable AVDs and on desktop.
Update CLAUDE.md's "Two-pane list-detail (Issues)" paragraph to name the new screens. Add
before/after tablet screenshots to the PR body (`pr-assets` branch, `pr-<n>/`), then mark the PR
ready for review.
