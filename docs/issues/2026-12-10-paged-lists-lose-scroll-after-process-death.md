# 2026-12-10 — Paged lists lose scroll position after process death

**Status:** Won't fix
**Link:** `docs/archive/revisit-resolved.md` entry 73   **Updated:** 2026-12-10

## Report

From `docs/revisit.md` entry 73 (found 2026-12-05 during Tier 3 step 2, `Taiga_Tablet`, kit 0.1.11):
scroll Issues to `#32`, press Home, `am kill`, relaunch with `am start -n`, and Issues comes back at
the top. In the same check, a plain `rememberSaveable` (the epic comment draft) was restored, so saved
state itself survives. The entry's proposed cause was that the restored index gets clamped to 0 before
the first page loads. It was not confirmed by logging.

Rotation, fold/unfold and resizing are not affected. The ViewModel survives those, and so do the
loaded items.

## Findings

**Reproduced on `Pixel_10a` (API 37), fdroid debug, local Taiga `10.0.2.2:9000`, 2026-12-10.** The
default `rememberLazyListState()` was temporarily hoisted in `IssuesScreen.kt` and logged at creation
and on every change:

```
# before kill, scrolled down
SCROLL73: idx=36 off=50 count=42 refresh=NotLoading
# after Home → am kill (pidof empty) → am start
SCROLL73: restored idx=36 count=0
SCROLL73: idx=0 off=0 count=0 refresh=Loading
SCROLL73: idx=0 off=0 count=20 refresh=NotLoading
SCROLL73: idx=1 off=0 count=20 refresh=NotLoading
```

- **The saved position is restored.** `LazyListState` comes back from `rememberSaveable` with
  `idx=36`. Saving and restoring work.
- **The first measure snaps it to 0.** The new ViewModel has no items yet (`count=0`, refresh
  `Loading`), so the list only has the spacer and loader items, and the restored index is clamped
  to fit them. By the time the first page arrives, the position is already gone.
- **Even a delayed restore could not reach `idx=36` by itself.** The first load delivered 20 items.
  Issues uses `PagingConfig(pageSize = 10, enablePlaceholders = false)`
  (`IssuesRepositoryImpl.kt:30`), and Epics and user stories use the same config. A saved position
  deeper than the first load would be clamped again, to about the 20th item. *Inference: not run
  with a delayed-state build, but it follows from how `LazyList` clamps to `itemCount`.*

**Same pattern in six screens:** each one builds its `LazyColumn` on the default list state, in the
`else` branch of a `when` over `collectAsLazyPagingItems()`. That branch is chosen on the first frame
because `hasCompletedLoad()` (`utils/ui/PagingUtils.kt:23`) is false while `itemCount == 0`:

| Screen | List |
|---|---|
| Issues | `feature/issues/ui/.../list/IssuesScreen.kt` |
| Epics | `feature/epics/ui/.../list/EpicsScreen.kt` |
| Backlog | `feature/scrum/ui/.../backlog/ScrumBacklogScreen.kt` |
| Open and closed sprints | `feature/scrum/ui/.../widgets/SprintsListContentWidget.kt` (shared) |
| Project selector | `feature/projectselector/ui/.../ProjectSelectorScreen.kt` |

Only Issues was reproduced on a device. The other five are the same code shape. Sprints use a
`RemoteMediator` with Room, but their first frame is still empty because the flow is collected
asynchronously.

## Root cause

After process death, the screen's `LazyListState` is restored with the saved index on a new ViewModel
whose `LazyPagingItems` is still empty. `LazyColumn` measures right away, clamps the index to the two
non-data items, and writes the clamped value back into the state. The original index is then lost.
Separately, positions deeper than the first load (20 items for Issues) can't be restored by delaying
alone, because those items only exist after more pages are fetched.

## Impact

Anyone who leaves one of these lists scrolled, switches apps long enough for Android to kill the
process, and comes back. On low-memory phones this is common. Nothing is lost, but the user has to
scroll back. It isn't part of Play's Tier 3 `T-Config_State`, which covers rotation, fold and resizing
but not process death. Workaround: none, other than scrolling.

## Open questions

- Is restoring past the first load worth extra network requests? Restoring position 36 means fetching
  about two more pages up front. This is a product call, not a technical blocker.

## Options

**A. Wait for items before creating the list state (shared helper in `utils/ui`).** Add something like
`rememberPagingLazyListState(items)`: until `itemCount > 0`, hand the list a throwaway state, then
create the real `rememberSaveable` one so it restores with items present. Apply it on all six screens.
- Pros: small, one helper, no ViewModel or repository changes, no extra requests.
- Cons: only fixes positions inside the first load (about 20 items for Issues). A user deeper than
  that lands near item 20, not where they were. That is better than the top, but still wrong.
- Risk/blast radius: low. Compose only. The `when` branches are unchanged.

**B. Option A plus loading until the saved index is reached.** The same helper keeps the saved index
and offset itself in its own `rememberSaveable`, because `LazyListState` overwrites its copy when it
clamps. If the index is past `itemCount`, it triggers appends (by reading the last loaded item) until
the index is loaded or pagination ends, then calls `scrollToItem(index, offset)`.
- Pros: full restore at any depth, and still no ViewModel or repository changes.
- Cons: extra page requests on relaunch, one per 10 items of depth. The user briefly sees the top
  before it jumps. More logic: the helper needs to stop if the user scrolls first, and on a load error.
- Risk/blast radius: medium. A mistake in the stop condition could fetch pages in a loop or jump the
  list after the user has already started scrolling.

**C. Won't fix.** Leave revisit entry 73 open as a known limitation.
- Pros: zero cost.
- Cons: the bug stays. All six lists lose position on low-memory devices.

**Recommendation: A**, with B as a follow-up only if wanted. A fixes the common case, a short scroll,
in one small helper. B's extra requests, visible jump and stop-condition edge cases are real costs for
a minor bug. The paging config doesn't use `initialKey` or placeholders, so a "start at page N"
approach would mean reworking the paging sources and isn't listed.

## Decision

**Won't fix: keep the current behavior** (gregory, 2026-12-10). The only full fix is to fetch every
page up to the saved position again on relaunch, because list items are not stored offline, and the
Taiga data can't reasonably be cached on the device. A partial fix (option A) only restores positions
inside the first load, so it doesn't justify the change on its own. Revisit if the lists ever gain an
offline store: a persisted page cache would make full restore possible without re-fetching.
