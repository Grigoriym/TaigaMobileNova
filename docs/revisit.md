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
| 67 | CI keeps downloading from Maven Central despite the Gradle cache, and Central now rate-limits (429) | S–M | this file |
| 68 | `code_analysis.yml` interpolates `github.head_ref` straight into a shell script | S | this file |
| 69 | `MarkdownTextWidgetRenderTest` asserts before the Markdown has rendered (flaky on CI) | S | this file |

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

## 67. CI keeps downloading from Maven Central despite the Gradle cache, and Central now rate-limits (429)

**Seen (2026-12-01):** PR #505's `desktop-package` job failed with `Received status code 429 from
server: Too Many Requests` fetching
`org.jetbrains.compose:gradle-plugin-internal-jdk-version-probe:1.12.2` from `repo.maven.apache.org`
for `:composeApp:checkRuntime`. The `Configuration cache state could not be cached` line above it is
a side effect of that failed download. A re-run passed. Maven Central now rejects heavy anonymous
traffic with 429, so every artifact CI downloads instead of restoring from the cache is a chance to
fail.

**Why the cache doesn't prevent it** (from `.github/actions/android-setup-composite-action/action.yml`,
the workflows, and `gh api repos/{owner}/{repo}/actions/caches`):

1. **A job's own dependencies never reach the cache.** The `dev`-scoped cache that every PR restores
   comes from `code_analysis.yml`, the only workflow that also runs on `push` to `dev`. It never runs
   `packageDeb`/`packageRpm` or `apk-size-check`'s Diffuse build, so what those jobs alone need (such as
   the jdk-version-probe jar) is missing from it. `build.yml` runs only on `pull_request`, and its jobs
   get an exact key hit on the restored cache, so they never save ("Cache hit occurred on the primary
   key …, not saving cache"). The same artifacts are downloaded from Central on every PR.
2. **One of the two cache keys ignores the version catalog.** The explicit `actions/cache` step keys
   on `hashFiles('**/*.gradle*', '**/gradle-wrapper.properties')`, without `gradle/libs.versions.toml`
   or `build-logic/**/*.kt`. `setup-java`'s `cache: 'gradle'` key does include
   `gradle/*.versions.toml`. Both restore the same directory, so after a bump the stale entry can be
   restored over the fresh one.
3. **Two caches cover the same directory.** `actions/setup-java` with `cache: 'gradle'` and the
   explicit `actions/cache` step both restore and save `~/.gradle/caches`, about 2.3–2.7 GB each.
   That doubles restore time and storage, and whichever restores last wins.
4. **Four jobs resolve at once.** Each PR starts `build`, `apk-size-check` (which builds twice: the
   base and the head), `desktop-package` and `code_analysis` in parallel, each resolving on its own. That
   is a burst from one runner pool, which is exactly what a rate limiter catches.

**Options (not decided):**

- **A. Switch to `gradle/actions/setup-gradle`** in the composite action, replacing both caches. It
  caches Gradle User Home in pieces, stores entries per job, and by default writes only from the default
  branch (`dev`), with PRs read-only. It needs `build.yml` to also run on `push` to `dev` so its jobs
  save their own entries. This is Gradle's own recommended setup and covers points 1–3.
- **B. Minimal fix to the current setup:** add `gradle/libs.versions.toml` and `build-logic/**` to
  the key, drop `cache: 'gradle'` from `setup-java`, and add a `push: dev` trigger to `build.yml`.
  This covers 2–3 without a new action, but not 1: it's still one cache per key, shared by all jobs,
  and whichever job saves first wins. setup-gradle's MIT `cache-provider: basic` has the same
  limitation. An open-source way to cover 1 is to put `${{ github.job }}` in the `actions/cache` key
  and restore-keys. That stores about 2.4 GB per job, roughly 10 GB across four jobs, GitHub's whole
  cache limit.
- **C. Use a mirror first in CI:** an init script (CI only, local builds unchanged) that puts Google's
  Maven Central mirror (`https://maven-central.storage-download.googleapis.com/maven2/`) ahead of
  `mavenCentral()`. This takes CI's traffic off Sonatype entirely. Tradeoff: one more host trusted for
  artifacts, and this repo has no `gradle/verification-metadata.xml` to check what it serves.
- **D. Retry and back off:** Gradle retries some transient HTTP errors
  (`org.gradle.internal.repository.max.tentatives`, `…initial.backoff`). Check in Gradle's source
  whether 429 counts as retryable before relying on it. At most a supplement to A, B or C.

**In progress (2026-12-01):** option A is on PR #506 (`setup-gradle@v6` with its default "enhanced"
provider, plus `push: dev` on `build.yml` with `apk-size-check` limited to PRs). Close this entry once
a PR opened after the first `dev` run with it shows no Central downloads.

**Leaning:** A, plus a `push: dev` trigger on `build.yml`. Add C only if 429s continue once the cache
actually holds everything. Changes under `.github/` need a `Gate-change:` line (CI Guardrails). Lint
the workflows with `actionlint` before pushing. To verify, open a second PR right after the first
merges and check each job's log for no Central downloads (`--info` shows `Download https://…`).

## 68. `code_analysis.yml` interpolates `github.head_ref` straight into a shell script

`.github/workflows/code_analysis.yml:83` (the "Debug coverage report" step) runs
`echo "Current branch: ${{ github.head_ref || github.ref_name }}"`. A PR's branch name is chosen by
whoever opens it, and `${{ }}` is substituted into the script before bash runs it, so a fork branch
named with `$(...)` or `"; …` runs as shell in that job. actionlint flags it (2026-12-01, found while
linting the setup-gradle change in entry 67). Fork PRs get no secrets and a read-only token, which
limits the damage, but the step is debug output anyway.

**Fix:** pass it through `env:` (`BRANCH: ${{ github.head_ref || github.ref_name }}`, then
`echo "Current branch: $BRANCH"`), or delete the debug step. Needs a `Gate-change:` line.

## 69. `MarkdownTextWidgetRenderTest` asserts before the Markdown has rendered (flaky on CI)

`uikit/src/jvmTest/kotlin/com/grappim/taigamobile/uikit/widgets/text/MarkdownTextWidgetRenderTest.kt:21`
calls `onNodeWithText("line one\nline two").assertExists()` straight after `setContent`, with no
wait. `MarkdownTextWidget` parses asynchronously, so the node may not exist yet. It failed `dev`'s
Code Analysis push run after #505 merged (run 46660724139, 2026-12-01: `Failed: assertExists`,
`100 tests completed, 1 failed`). This is the same pattern archived entries 61 and 63 fixed in other
tests.

**Fix:** `waitUntil(timeoutMillis = 5_000) { onAllNodesWithText("line one\nline two").fetchSemanticsNodes().isNotEmpty() }`
before the assertion, as `ExpandableMarkdownTextTest` does. Grep the other Markdown render tests for
an assertion with no wait before it.

