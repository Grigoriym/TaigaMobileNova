# Two-pane list-detail for the remaining lists — done steps

Precedent for steps cited by number; open work is in [CHECKLIST.md](CHECKLIST.md).

## 1. ✅ Refresh signal: separate keys for lists and details

Implement the option chosen in the plan's "refresh-signal problem" section (A favored): lists
listen on a list key, details on `UpdateDataOnBack`, every detail's `goBack` sends both. Fold
`IssueListUpdateDataOnBack` into the list key. No layout change in this step.

Verify: on the phone AVD, edit an item from Epics, Backlog, Open sprints → Sprint → story, Wiki
pages and Kanban, go back each time, and check the screen underneath shows the edit.

Note (2026-12-15): Option A landed as planned, plus a `ResultBus.sendUpdateDataOnBack()` helper
(`MainNavHost.kt`) so every details `goBack` sends both keys in one call. Kanban counts as a list.
The phone check found a bug already on `dev`: a details screen that listens on the key it sends
(Epic details, Sprint) took its own message, so Epics and Open sprints never refreshed on return.
A/B on the same AVD: `dev` left the Epics list stale, this step refreshed it. Every screen in the
Verify line, plus Issues, showed a title changed on the server while the details screen was open.
Next: step 2 (Epics ↔ Epic details).

## 1b. ✅ Refresh signal: a counter, not a flag

Added during step 2 (gregory, 2026-12-15). Every screen's `updateData: Boolean` becomes an `Int`
that the nav graph increments on each `ResultEffect`; the screen refreshes when it changes and is
above 0. A list that stays composed next to a detail otherwise refreshes only once, because its
flag never goes back to `false`.

Verify: tablet: Issues → issue → change it through the API → back, twice in a row; the list shows
both edits.

Note (2026-12-15): Found on the tablet in step 2: Epics refreshed after the first back, not the
second. Issues (two-pane since November) had the same bug on `dev`. The verify passed on Issues
with both edits shown. Next: step 2 (Epics ↔ Epic details).

## 2. ✅ Epics ↔ Epic details

`EpicNavGraph.kt`: Epics `listPane()`, Epic details `detailPane()`, both in `PaneTopBarHost`.

Verify: tablet: Epics → epic (two panes, both bars), → linked user story (replaces the right pane),
back twice.

Note (2026-12-15): Done as described. Both screens' top-bar `LaunchedEffect`s were keyed on
`Unit`/state only, so they also got `topBarController` as a key (recipe item 3). The tablet check
found that a list next to a detail refreshed only once; that became step 1b, committed before this
one. Tablet: two panes with both bars, the story replaced the epic, both backs refreshed (title
changed through the API each time), portrait went single-pane with the epic kept and back landed on
the list. Phone: unchanged. Next: step 3 (Scrum backlog ↔ User story, Task details).

## 3. ✅ Scrum backlog ↔ User story, Task details

`ScrumNavGraph.kt`: backlog `listPane()` in `PaneTopBarHost`. `TaskNavGraph.kt`: Task details
`detailPane()` in `PaneTopBarHost` (User story is already set up).

Verify: tablet: Backlog → story → task, back twice; Kanban → story still opens full-screen.

Note (2026-12-15): Done as described, plus `topBarController` keys on the Backlog and Task details
top-bar effects (recipe item 3). The Verify line's "story → task" can't be done: User story details
lists no tasks; Task details opens only from Sprint and Dashboard. Its two-pane check moves to
step 4's Verify. Tablet: Backlog → story two panes with both bars; back refreshed the list twice
(title changed through the API each time); Kanban → story and Closed sprints → Sprint 3 → task both
full-screen with their bars; portrait went single-pane with the story kept, landscape back to two
panes. Phone: unchanged. Next: step 4 (Open / Closed sprints ↔ Sprint).

## 4. ✅ Open / Closed sprints ↔ Sprint

`ScrumNavGraph.kt`: both sprint lists `listPane()`. `MainNavHost.kt`: `SprintNavDestination`
`detailPane()`. All in `PaneTopBarHost`.

Verify: tablet: Open sprints → sprint → story (replaces the sprint) → back: the sprint shows the
edit. Same from Closed sprints. Sprint → task: the task replaces the sprint in the right pane, with
its own bar (the first time Task details shows as a detail pane; step 3 could only check it
full-screen).

Note (2026-12-15): Done as described, plus `topBarController` keys on the Open sprints, Closed
sprints and Sprint top-bar effects (recipe item 3). Tablet: Open sprints → Sprint 1 two panes with
both bars; Sprint → story → back showed the story's new title (changed through the API), twice,
once by the top-bar arrow and once by system back; back from the Sprint refreshed the list with the
sprint's new name, twice. Closed sprints → Sprint 3 → task: the task replaced the sprint in the right
pane with its own bar, and back showed the task's edit on the sprint board. Story open in portrait
went single-pane with the story kept; back landed on the refreshed Sprint. Phone: unchanged
single-pane. Next: step 5 (Wiki pages / links ↔ Wiki page).

## 5. ✅ Wiki pages / links ↔ Wiki page

`WikiNavGraph.kt`: Wiki pages and Wiki links `listPane()`, Wiki page `detailPane()`, all in
`PaneTopBarHost`. Create page/link stay full-screen.

Verify: tablet: open a page from each list; create a page and land on two panes with the new page
on the right; edit the description and go back.

Note (2026-12-15): Done as described, plus `topBarController` keys on the three screens' top-bar
effects (recipe item 3) and two fixes the tablet check called for. (1) After a create, the list
next to the new page still showed the old contents: create page/link hand off with
`replaceCurrent()`, so the list comes back into composition with its old data. The create entries
now send `ListUpdateDataOnBack` before the hand-off. (2) System back from a page in two panes left
the app: `WikiPageScreen` had no back handler of its own, unlike every other details screen, and
Material's list-detail scene doesn't handle that back (recipe item 6). It now has the same
`NavigationBackHandler` → `goBack()` as Epic details, which also makes system back send the refresh
signal single-pane. Tablet: All pages and Bookmarks open a page on the right with both bars; create
page and create bookmark land on two panes with the new item listed on the left; the description
edit (full-screen) came back to the page; back refreshed the list twice (slug renamed through the
API, once by system back and once by the arrow, plus a bookmark title by the arrow); portrait went
single-pane with the page kept and back landed on the list. Phone: unchanged. Next: step 6
(Dashboard ↔ work-item details).

## 6. ✅ Dashboard ↔ work-item details

`MainNavHost.kt`: Dashboard `listPane()` in `PaneTopBarHost`. Its details screens are already
`detailPane()` after steps 2–3.

Verify: tablet: open an issue, a story, a task and an epic from Dashboard.

Note (2026-12-15): Done as described, plus two things the plan left to this step. Dashboard now
listens on `ListUpdateDataOnBack` (new `updateData: Int` parameter, which calls `retry()`): two-pane
it stays visible next to the item being edited, so without it the list kept old titles. Its
top-bar effect is split from the one-off `updateInternalProjectData()` call and keyed on
`topBarController` (recipe item 3). Tablet: an issue, a story, a task and an epic each opened in
the right pane with their own bar (Dashboard had no epic, so admin now watches Epic 1 on the local
instance); an issue renamed through the API showed its new title on the Dashboard after system
back and again after the arrow; portrait with the epic open went single-pane with the epic kept,
and back landed on Dashboard. Phone: unchanged single-pane. Next: step 7 (Team ↔ Profile), which
also decides recipe item 6 (a back handler per screen, or `PopLatest` for every entry).

## 7. ✅ Team ↔ Profile

`MainNavHost.kt`: Team `listPane()`, Profile `detailPane()`, both in `PaneTopBarHost`.

Profile has no back handler of its own: give it one, or change the strategy's back behaviour (plan, recipe
item 6). Otherwise system back from Team → member leaves the app.

Verify: tablet: Team → member. Issue details → creator's profile replaces the right pane. System
back from the profile, not only the top-bar arrow.

Note (2026-12-16): Done as described, plus `topBarController` keys on the Team and Profile top-bar
effects (recipe item 3). Recipe item 6 decided: a back handler per screen, not `PopLatest`.
`ProfileScreen` got a `goBack` parameter and the same `NavigationBackHandler` as Epic details.
Tablet: Team → user1 opened two panes with both bars; system back closed the profile (Team alone,
app still open), and the arrow did too, each twice. Issue #63 → "Created by" opened admin's profile
in place of the issue; back returned to the issue, then to Issues. Portrait with a profile open
went single-pane with the profile kept, and back landed on Team. A profile opened from a profile
row pushes another, as other details do. Phone: unchanged single-pane. Next: step 8 (Settings ↔ its
pages).

## 8. ✅ Settings ↔ its pages

`SettingsNavGraph.kt`: Settings `listPane()`; About, Interface, User, Attributes, Project details,
Modules, Trusted certificates, Custom headers, Tags, Project values menu, Project values
`detailPane()`; all in `PaneTopBarHost`. Close `docs/revisit.md` entry 71 (move it to
`docs/archive/revisit-resolved.md` with a `**Fix**` paragraph).

None of the Settings pages has a back handler of its own: give each one, as step 7 did for Profile
(plan, recipe item 6).

Verify: tablet: every Settings row, closed with system back as well as the arrow; Attributes → Tags and → Project values menu → a value list.
Don't screenshot User or Custom headers unless they show the local test instance (CLAUDE.md, Git
Workflow).

Note (2026-12-16): Done as described, with `topBarController` keys on all twelve Settings
screens' top-bar effects (recipe item 3). Instead of adding the back handler inside each of the
eleven screens, `SettingsNavGraph.kt` wraps every page in one private `SettingsDetailPane`
(`PaneTopBarHost` + `NavigationBackHandler` → `navigator.goBack()`). None of these screens' own
`goBack` does more than pop, so the handler doesn't need to live in the screen. Revisit entry 71 is
closed. Tablet: each of the eight rows opened on the right with both bars (Modules' Save, Issue
Statuses' +), system back closed one page at a time with the app still open, and the arrow did too.
Attributes → Tags, then → Project Values → Issue Statuses each replaced the right pane and backed out
level by level to Settings alone. Portrait with Issue Statuses open went single-pane with the page
kept. Phone: unchanged single-pane. Tapping a second row while one page is open pushes it, as in
Issues, so back walks through the pages viewed. Found and logged as revisit entry 77: the Tags
screen's action icon is labelled "Issue options". Next: step 9 (sign-off, docs, PR screenshots).

## 9. ✅ Sign-off, docs, PR screenshots

Run the plan's verification over every screen on the tablet and foldable AVDs and on desktop.
Update CLAUDE.md's "Two-pane list-detail (Issues)" paragraph to name the new screens. Add
before/after tablet screenshots to the PR body (`pr-assets` branch, `pr-<n>/`), then mark the PR
ready for review.

Note (2026-12-16): Done as described. Tablet (`dev` build, then this branch installed over it):
Epics, Backlog, Open sprints, Wiki pages, Dashboard, Team and Settings → Modules each opened the
item on the right with both bars, and system back closed it with the app still open. A story opened
from Kanban still fills the screen. Foldable: an epic opened unfolded in two panes, went single-pane
with the epic kept when folded, came back to two panes when unfolded, and system back closed it.
Desktop (Xvfb): Dashboard → Epic 1 in two panes at 1800 px wide; a live resize to 600 px kept the epic
single-pane and back to 1800 px restored both panes; the arrow closed it. No code changed in this
step, so the code gates from step 8 stand. CLAUDE.md's two-pane paragraph names every list now. PR
#539 carries seven tablet before/after pairs (`pr-assets`, `pr-539/`) and is marked ready. Queue is
empty: the initiative is complete.
