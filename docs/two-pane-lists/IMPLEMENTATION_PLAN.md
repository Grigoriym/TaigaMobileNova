# Two-pane list-detail for the remaining lists — implementation plan

**Started:** 2026-12-15. Steps: [CHECKLIST.md](CHECKLIST.md). Supersedes `docs/revisit.md` entry 71
(Settings two-pane), which this initiative closes.

## Goal

On a tablet, foldable or wide desktop window, every list screen that opens an item shows the list
on the left and the item on the right, the way Issues already does. Phones and compact-height
windows stay single-pane, which `listDetailPaneDirective()` (`main/MainNavHost.kt`) already
handles for every entry.

**Guidance.** Android's list-detail page allows this for secondary screens too: *"List-detail can
also be used for less critical paths such as dividing app preferences into a list of categories
with the preferences for each category in the detail pane."*
([list-detail](https://developer.android.com/develop/ui/compose/layouts/adaptive/list-detail)).
Play's Tier 2 list says *"Create multi-pane layouts (where appropriate)"* and names no screens.
No official page says how a detail that opens a further detail should behave. That choice is the
existing app rule: two panes at most, so the new screen replaces the right pane (gregory,
2026-11-24, CLAUDE.md two-pane section). Tier 2 is optional; this is not a Play requirement.

## Screen decisions (gregory, 2026-12-15)

| List (left pane, `listPane()`) | Item (right pane, `detailPane()`) | Decision |
|---|---|---|
| Issues | Issue details | Done in November (reference implementation) |
| Epics | Epic details | Two panes |
| Scrum backlog | User story details (already `detailPane()`) | Two panes |
| Open sprints, Closed sprints | Sprint | Two panes. A story/task opened inside the sprint replaces the right pane |
| Wiki pages, Wiki links (bookmarks) | Wiki page | Two panes |
| Dashboard | Issue / story / task / epic details | Two panes |
| Team | Profile | Two panes |
| Settings | About, Interface, User, Attributes, Project details, Modules, Trusted certificates, Custom headers, and Attributes' children (Tags, Project values menu, Project values) | Two panes |
| Kanban | — | **Stays full-screen.** The board needs the width more than a list does |

**Defaults that need no decision, following what Issues already does:**
- Create screens (`CreateTaskNavDestination`, Wiki create page/link) and the work-item edit screens
  (`WorkItemEdits*`) get no pane metadata, so they open full-screen like Issues' create and edit
  screens. Wiki create page hands off to the new page with `replaceCurrent()`, which lands on
  `[list, page]` and shows two panes again.
- Task details gets `detailPane()`. It is opened from a sprint (or Dashboard) that is already in the right
  pane, so it replaces that pane.
- Profile gets `detailPane()` for Team. From a work-item details screen it then replaces the right
  pane as well.
- A detail screen marked `detailPane()` with no `listPane()` entry below it (e.g. a story opened from
  Kanban) shows single-pane, which is what `UserStoryDetails` already does today from Kanban.
- No "selected row" highlight in the list. Issues doesn't have one either. Revisit if it's missed
  once more lists are two-pane.

## Per-screen recipe (from Issues, `nav/IssueNavGraph.kt`)

1. Add `metadata = ListDetailSceneStrategy.listPane()` / `.detailPane()` to the `entry<…>`.
2. Wrap the entry's content in `PaneTopBarHost(paneTopBars, defaultGoBack = { navigator.goBack() })`.
   Without it the screen's title and actions go to the hidden shell bar and vanish on tablets. The
   graph function takes `paneTopBars: PaneTopBars` as a parameter (see `issueNavGraph`). Entries that
   live in `MainNavHost.kt` itself (Dashboard, Team, Sprint, Profile) need the same.
3. Make sure the screen's top-bar `LaunchedEffect` is keyed on `topBarController`
   (`IssuesScreen.kt:67`): a live window resize moves the screen into a pane without restarting its
   effects.
4. A screen whose own `goBack` does more than `navigator.goBack()` must pass
   `NavigationIconConfig.Back(onBackClick = { goBack() })` (CLAUDE.md, Navigation Pattern).
5. Check the refresh signal (next section).
6. The details screen must handle system back itself (`NavigationBackHandler` → its `goBack`, as in
   `EpicDetailsScreen.kt`). Material's list-detail scene uses `PopUntilScaffoldValueChange`: a
   list alone still lays out the (empty) detail pane, so popping `[list, detail]` to `[list]` is
   "no layout change", the scene reports nothing to go back to, and system back leaves the app.
   Issue, Epic, Story, Task and Sprint details already had their own handler, which hid this;
   Wiki page (step 5) and Profile (step 7) got one, and so did every Settings page (step 8). The
   alternative is `backNavigationBehavior = BackNavigationBehavior.PopLatest` on
   `rememberListDetailSceneStrategy` (`MainNavHost.kt`), one change for every entry.
   **Chosen (step 7): a handler per screen.** Six details screens already follow it and were
   checked on device. `PopLatest` would change back for every entry at once, including the ones
   whose own handler sends a refresh, which one step can't re-check.

## The refresh-signal problem (step 1)

`ResultBus` (grappim-kit-navigation) keeps one buffered `Channel` per key. Each message goes to
**one** collector. Nearly every screen uses the single shared key `UpdateDataOnBack`
(`MainNavHost.kt`): lists listen on it, detail screens listen on it, and detail screens send it from
their `goBack`.

Single-pane, only one listener is composed at a time, so this works. Two-pane, the list stays
composed next to the detail. Example: Open sprints (list) → Sprint (detail) → User story (replaces
Sprint in the right pane) → back. `UserStoryDetails` sends `UpdateDataOnBack` to refresh the
Sprint, but Sprint isn't composed; Open sprints is, and takes the message. The Sprint comes back
stale and the sprints list reloads for nothing. The same happens for Epics → Epic → User story,
Dashboard → Issue → User story, and Backlog → Story → Task.

Issues avoided this with its own key, `IssueListUpdateDataOnBack` (`IssueNavGraph.kt:35`), sent only
by Issue details. That doesn't scale as-is: User story and Task details are opened from several
lists *and* from other details, and don't know which one is below them.

**Options for step 1** (pick one, record it here):
- **A. Two keys: one for lists, one for details.** Lists listen on a new `ListUpdateDataOnBack`,
  details keep `UpdateDataOnBack`, and every detail's `goBack` sends both. Only one list can be
  composed at a time, so there is no race. Cost: a send with no listener stays buffered and is
  delivered to the next screen of that kind that opens, so one redundant reload. That already
  happens today with `IssueListUpdateDataOnBack` when Issue details is opened from Dashboard.
- **B. Send to whatever is below.** The `goBack` lambda looks at the entry under the current one in
  the back stack and sends the key that screen listens on. Exact, with no leftover messages, but it
  needs read access to the back stack from the nav graphs, and every graph must know every other
  graph's key.

**Chosen: A** (step 1, 2026-12-15). `IssueListUpdateDataOnBack` folded into `ListUpdateDataOnBack`.

**What A also fixes, and why it works.** A `ResultBus` send happens inside `goBack`, before the pop,
while the sending screen is still composed. A details screen that listens on the key it sends
(Epic details, Issue details, Sprint) therefore takes its own message. With one shared key that
starved the list underneath even single-pane: on `dev`, Epics and Open sprints never refreshed
after returning from an epic or a sprint (shown on the phone AVD, step 1). With two keys the
details screen still eats its own `UpdateDataOnBack` (a wasted reload of the screen being left,
cancelled by the pop), but the list key reaches the list. A detail under the sender (Sprint under
a story) isn't composed at send time, so its message waits in the buffer until it comes back.

## Verification (every step)

- `./gradlew jvmTest ktlintCheck` (full run, per CLAUDE.md), plus `:composeApp:detekt` when nav
  files change.
- Emulator, per the **emulator-testing** skill and `docs/EMULATOR_TESTING.md`: the step's screens
  on the tablet AVD (two panes, both top bars with their actions, back from the detail, refresh
  after editing an item, twice in a row from the same list), then on the phone AVD (unchanged single-pane).
- Resize/rotate once with the detail open: state is kept (Tier 3 must not regress;
  `docs/play-adaptive-quality/`).

## Step notes

- **Step 1.** Lists: Issues, Epics, Backlog, Open/Closed sprints, Wiki pages/links, Kanban listen
  on `ListUpdateDataOnBack`. Details that listen on `UpdateDataOnBack`: Issue, Epic, Sprint. Senders
  (`sendUpdateDataOnBack()`): Issue, Epic, Sprint, User story, Task, Wiki page. Dashboard, Team
  and Profile listen on neither; steps 6–7 decide whether they need to (step 6: Dashboard now
  listens on `ListUpdateDataOnBack`). To verify a refresh on
  device, change the item's title through the REST API while its details screen is open, then go
  back: the list shows the new title only if the signal arrived.
- **Step 1b.** The signal a screen receives is a counter (`updateData: Int`), not a `Boolean`. A
  flag set to `true` and never reset worked single-pane only because the list leaves composition
  under a detail and its `remember` starts over. Two-pane, the list stays composed, so the second
  signal changed nothing. Test a refresh twice in a row on the tablet, not once.
- **Step 3.** User story details has no task list. Task details is reached only from Sprint and
  Dashboard, so its right-pane behaviour is first visible in step 4 (Sprint) and step 6 (Dashboard).
- **Step 4.** Task details as a right pane works: from a sprint it replaces the sprint, and its
  back refreshes the sprint underneath. On the sprint board a task card sits in its status column,
  often off screen to the right; swipe the board sideways to reach it.
- **Step 5.** A create screen that hands off with `replaceCurrent()` must send `ListUpdateDataOnBack`
  itself: two-pane, the list reappears next to the new item without a back in between. The
  message waits in the buffer because no list is composed while the full-screen create screen is
  up. And recipe item 6: Material's scene leaves back to the screen's own handler, so a details
  screen without one exits the app on system back. Found with a temporary log in `NavDisplay`'s
  `onBack` (never called), then `ThreePaneScaffoldScene.calculateOnBackResult` in
  `adaptive-navigation3` 1.3.0's sources.
- **Step 6.** Dashboard is a list like the others now: `listPane()` and `ListUpdateDataOnBack`
  (refresh = `retry()`, which reloads all four sections). Its watched/assigned items cover every
  details type, so it's the quickest single place to check Issue, Story, Task and Epic as detail
  panes together.
- **Step 7.** Profile needed only the recipe and its own back handler (no refresh: Team lists
  members, nothing on Profile edits them). It is reached from Team and from every work-item details
  screen's "Created by", and in both cases takes the right pane.
- **Step 8.** The Settings pages get their back handler from the nav graph, not from each screen:
  `SettingsDetailPane` (`SettingsNavGraph.kt`) wraps a page in `PaneTopBarHost` and a
  `NavigationBackHandler`. That works because none of them does more than pop on back. A screen
  whose `goBack` sends a refresh still needs the handler to call that `goBack`. A sibling row tapped
  while a page is open pushes, as in Issues, so back walks through every page viewed.
- **Step 9.** The foldable (fold/unfold) and a live desktop resize needed nothing beyond what the
  tablet checks covered: the pane split follows window width, and the open item survives the switch
  either way. On desktop a list opened with no item shows an empty right pane, as Issues does.
