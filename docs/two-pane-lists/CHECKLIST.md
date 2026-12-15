# Two-pane list-detail for the remaining lists — checklist

**Progress:** 0 / 9 · **Current step:** 1

Plan, screen decisions and rationale: [IMPLEMENTATION_PLAN.md](IMPLEMENTATION_PLAN.md). All steps
go into **one PR** (`feature/two-pane-lists` → `dev`), one commit per step (gregory, 2026-12-15).
Finished steps move to `CHECKLIST-DONE.md`. Every step's Verify includes the plan's
"Verification (every step)" section.

## 1. Refresh signal: separate keys for lists and details

Implement the option chosen in the plan's "refresh-signal problem" section (A favored): lists
listen on a list key, details on `UpdateDataOnBack`, every detail's `goBack` sends both. Fold
`IssueListUpdateDataOnBack` into the list key. No layout change in this step.

Verify: on the phone AVD, edit an item from Epics, Backlog, Open sprints → Sprint → story, Wiki
pages and Kanban, go back each time, and check the screen underneath shows the edit.

## 2. Epics ↔ Epic details

`EpicNavGraph.kt`: Epics `listPane()`, Epic details `detailPane()`, both in `PaneTopBarHost`.

Verify: tablet: Epics → epic (two panes, both bars), → linked user story (replaces the right pane),
back twice.

## 3. Scrum backlog ↔ User story, Task details

`ScrumNavGraph.kt`: backlog `listPane()` in `PaneTopBarHost`. `TaskNavGraph.kt`: Task details
`detailPane()` in `PaneTopBarHost` (User story is already set up).

Verify: tablet: Backlog → story → task, back twice; Kanban → story still opens full-screen.

## 4. Open / Closed sprints ↔ Sprint

`ScrumNavGraph.kt`: both sprint lists `listPane()`. `MainNavHost.kt`: `SprintNavDestination`
`detailPane()`. All in `PaneTopBarHost`.

Verify: tablet: Open sprints → sprint → story (replaces the sprint) → back: the sprint shows the
edit. Same from Closed sprints.

## 5. Wiki pages / links ↔ Wiki page

`WikiNavGraph.kt`: Wiki pages and Wiki links `listPane()`, Wiki page `detailPane()`, all in
`PaneTopBarHost`. Create page/link stay full-screen.

Verify: tablet: open a page from each list; create a page and land on two panes with the new page
on the right; edit the description and go back.

## 6. Dashboard ↔ work-item details

`MainNavHost.kt`: Dashboard `listPane()` in `PaneTopBarHost`. Its details screens are already
`detailPane()` after steps 2–3.

Verify: tablet: open an issue, a story, a task and an epic from Dashboard.

## 7. Team ↔ Profile

`MainNavHost.kt`: Team `listPane()`, Profile `detailPane()`, both in `PaneTopBarHost`.

Verify: tablet: Team → member. Issue details → creator's profile replaces the right pane.

## 8. Settings ↔ its pages

`SettingsNavGraph.kt`: Settings `listPane()`; About, Interface, User, Attributes, Project details,
Modules, Trusted certificates, Custom headers, Tags, Project values menu, Project values
`detailPane()`; all in `PaneTopBarHost`. Close `docs/revisit.md` entry 71 (move it to
`docs/archive/revisit-resolved.md` with a `**Fix**` paragraph).

Verify: tablet: every Settings row; Attributes → Tags and → Project values menu → a value list.
Don't screenshot User or Custom headers unless they show the local test instance (CLAUDE.md, Git
Workflow).

## 9. Sign-off, docs, PR screenshots

Run the plan's verification over every screen on the tablet and foldable AVDs and on desktop.
Update CLAUDE.md's "Two-pane list-detail (Issues)" paragraph to name the new screens. Add
before/after tablet screenshots to the PR body (`pr-assets` branch, `pr-<n>/`), then mark the PR
ready for review.
