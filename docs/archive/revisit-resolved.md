# Revisit list — resolved entries (archive)

Entries #2–#44 from [docs/revisit.md](../revisit.md), split out here 2026-09-06 once that file
passed 2200 lines. Every entry below is resolved, moved elsewhere, or otherwise closed — kept for
its reasoning and evidence, not because it's actionable. ~20 links elsewhere in the repo point at
specific entries by anchor; moving the file here (rather than deleting these sections) is what
keeps those links working — see docs/revisit.md's own history for the original numbering.

Still-open items live in [docs/revisit.md](../revisit.md); nothing here needs a fresh look.

| # | Item | Status |
|---|---|---|
| 2 | [Non-ViewModel beans may leak application-scoped coroutines](#2-non-viewmodel-beans-may-leak-application-scoped-coroutines) | ✅ resolved 2026-08-08 |
| 3 | [Wiki mapper tests duplicate the new shared DTO factories](#3-wiki-mapper-tests-duplicate-the-new-shared-dto-factories) | ✅ resolved 2026-08-07 |
| 4 | [Dead `koin-test` block in `:testing` `androidMain`](#4-dead-koin-test-block-in-testing-androidmain) | ✅ resolved 2026-08-07 |
| 5 | [`tools/seed` and `tools/utils` tests would not run in CI](#5-toolsseed-and-toolsutils-tests-would-not-run-in-ci) | ✅ resolved 2026-08-08 |
| 6 | [`GetKanbanDataUseCase` reads the current project three times](#6-getkanbandatausecase-reads-the-current-project-three-times) | ✅ resolved 2026-08-07 |
| 7 | [Date formatters cache the locale for the process lifetime](#7-date-formatters-cache-the-locale-for-the-process-lifetime) | ✅ resolved 2026-08-07 |
| 8 | [Kover's excludes are applied partially, and differently by `koverXmlReport` and `koverVerify`](#8-kovers-excludes-are-applied-partially-and-differently-by-koverxmlreport-and-koververify) | ✅ resolved 2026-08-07 |
| 9 | [`WikiRepositoryImplTest`'s failure tests can pass without reaching the SUT](#9-wikirepositoryimpltests-failure-tests-can-pass-without-reaching-the-sut) | ✅ resolved 2026-08-07 |
| 10 | [The `Plugin` and `Module` exclusion patterns hide real logic in `core/api`](#10-the-plugin-and-module-exclusion-patterns-hide-real-logic-in-coreapi) | ✅ resolved 2026-08-08 |
| 11 | [`TokenRefreshPlugin`'s `MAX_RETRIES` guard is unreachable](#11-tokenrefreshplugins-max_retries-guard-is-unreachable) | ✅ resolved 2026-08-07 |
| 12 | [Two small dead spots in `core/api`](#12-two-small-dead-spots-in-coreapi) | ✅ resolved 2026-08-07 |
| 13 | [`urlDecode` in `utils/ui` is dead code with three actuals](#13-urldecode-in-utilsui-is-dead-code-with-three-actuals) | ✅ resolved 2026-08-07 |
| 14 | [The Kover coverage floor is far below actual](#14-the-kover-coverage-floor-is-far-below-actual-1722-points-in-2026-08-03-2940-by-2026-08-05) | ✅ resolved 2026-08-07 |
| 15 | [Saving a non-editable custom field leaks its id into `editingItemIds`](#15-saving-a-non-editable-custom-field-leaks-its-id-into-editingitemids) | ✅ resolved 2026-08-07 |
| 16 | [Every `logcat` message lambda is a permanently-uncovered line](#16-every-logcat-message-lambda-is-a-permanently-uncovered-line) | ✅ resolved 2026-08-08 |
| 17 | [`StringPreference` and `LongPreferences` in `core/storage` are dead code](#17-stringpreference-and-longpreferences-in-corestorage-are-dead-code) | ✅ resolved (partial) 2026-08-07 |
| 18 | [`currentUserStory` throws from `viewModelScope` when the initial load failed](#18-currentuserstory-throws-from-viewmodelscope-when-the-initial-load-failed) | ✅ resolved 2026-08-08 |
| 19 | [`TeamMemberUpdate.Clear` is a dead `when` arm in four ViewModels](#19-teammemberupdateclear-is-a-dead-when-arm-in-four-viewmodels) | ✅ resolved 2026-08-07 |
| 20 | [`mapResult` is dead code, and its "unreachable" state is reachable](#20-mapresult-is-dead-code-and-its-unreachable-state-is-reachable) | ✅ resolved 2026-08-07 |
| 21 | [`SprintPagingSource` is dead code, and it is invisible to Kover](#21-sprintpagingsource-is-dead-code-and-it-is-invisible-to-kover) | ✅ resolved 2026-08-07 |
| 22 | [`EpicShortInfoDTO` is built by hand in three test files; no `:testing` factory exists](#22-epicshortinfodto-is-built-by-hand-in-three-test-files-no-testing-factory-exists) | ✅ resolved 2026-08-07 |
| 23 | [The coverage report counts Android-variant classes no test can reach](#23-the-coverage-report-counts-android-variant-classes-no-test-can-reach) | ✅ resolved 2026-08-08 |
| 24 | [`KoinGraphTest`/live-Taiga integration tests collide on the JVM `DataStore` file](#24-koingraphtest-and-the-live-taiga-integration-tests-collide-on-the-jvm-datastore-file-order-dependently) | ✅ resolved 2026-08-12 |
| 25 | [`FiltersStorageImplTest.resetFilters clears every section` is flaky](#25-filtersstorageimpltestresetfilters-clears-every-section-is-flaky-under-a-full-jvmtest-run) | ✅ resolved 2026-08-08 |
| 26 | [`WikiPageViewModelTest.onAttachmentAdd failure updates state with error` is flaky](#26-wikipageviewmodeltestonattachmentadd-failure-updates-state-with-error-is-flaky-under-a-full-jvmtest-run) | ✅ resolved 2026-08-08 |
| 27 | [`ExpandableMarkdownTextTest.longTextShowsExpandButtonAndTogglesOnClick` is flaky](#27-expandablemarkdowntexttestlongtextshowsexpandbuttonandtogglesonclick-is-flaky-under-a-full-jvmtest-run) | ✅ resolved 2026-08-13 |
| 28 | [`CLAUDE.md` has grown too big; split the Kover ranking heuristics out into their own doc](#28-claudemd-has-grown-too-big-split-the-kover-ranking-heuristics-out-into-their-own-doc) | ✅ resolved 2026-08-09 |
| 29 | [Login screen's server-URL regex rejects bare `localhost`](#29-login-screens-server-url-regex-rejects-bare-localhost) | ✅ resolved 2026-08-12 |
| 30 | [`CrashReporter.recordException`/`.log` are unreachable on every non-Android platform](#30-crashreporterrecordexceptionlog-are-unreachable-on-every-non-android-platform) | ✅ resolved 2026-08-14 |
| 31 | [Unused duplicate `ConnectivityManagerNetworkMonitor` in `androidApp`](#31-unused-duplicate-connectivitymanagernetworkmonitor-in-androidapp) | ✅ resolved 2026-08-12 |
| 32 | [No warning when the configured server URL is `http://`](#32-no-warning-when-the-configured-server-url-is-http-despite-the-bearer-token-being-sent-over-it) | ✅ resolved 2026-08-12 |
| 33 | [`TrustedCertificatesScreen` is reachable but permanently inert on iOS](#33-trustedcertificatesscreen-is-reachable-but-permanently-inert-on-ios) | ✅ resolved 2026-08-12 |
| 34 | [GitHub OAuth WebView doesn't restrict navigation to GitHub's own host](#34-github-oauth-webview-doesnt-restrict-navigation-to-githubs-own-host) | ✅ resolved (partial) 2026-08-13 |
| 35 | [No `FLAG_SECURE` — revealed login password can land in the recents-list screenshot](#35-no-flag_secure--revealed-login-password-can-land-in-the-recents-list-screenshot) | ✅ resolved 2026-08-10 |
| 36 | [`LocalUriHandler.openUri()` calls on server/collaborator-supplied text have no scheme allowlist](#36-localurihandleropenuri-calls-on-servercollaborator-supplied-text-have-no-scheme-allowlist) | ✅ resolved 2026-08-10 |
| 37 | [iOS logout doesn't clear the local Room cache](#37-ios-logout-doesnt-clear-the-local-room-cache) | ✅ resolved 2026-08-10 |
| 38 | [`:build-logic:convention:build` fails on a pre-existing `validatePlugins` error](#38-build-logicconventionbuild-fails-on-a-pre-existing-validateplugins-error-unrelated-to-any-specific-change) | ✅ resolved 2026-08-12 |
| 39 | [Domain-model classes read as Compose-unstable across every feature](#39-domain-model-classes-read-as-compose-unstable-across-every-feature-because-domain-modules-dont-apply-the-compose-compiler-plugin) | ✅ resolved 2026-08-12 |
| 40 | [Cold-start worst frame dominated by ART `VerifyClass` overhead](#40-cold-start-worst-frame-dominated-by-art-verifyclass-overhead--baseline-profile-candidate) | ✅ resolved 2026-08-12 |
| 41 | [Dashboard scroll shows real, hardware-confirmed jank](#41-dashboard-scroll-shows-real-hardware-confirmed-jank-baseline-profile-covers-only-the-cold-startselect-project-journey) | ✅ resolved 2026-08-12 |
| 42 | [Nav rail shown on the Login screen at wide window widths](#42-nav-rail-shown-on-the-login-screen-at-wide-window-widths) | ➡️ moved to tablet checklist 2026-08-22 |
| 43 | [Issues list has no dividers between rows on desktop](#43-issues-list-has-no-dividers-between-rows-on-desktop) | ➡️ moved to tablet checklist 2026-08-22 |
| 44 | [Desktop has no refresh affordance for pull-to-refresh screens](#44-desktop-has-no-refresh-affordance-for-pull-to-refresh-screens) | ➡️ moved to tablet checklist 2026-08-22 |
| 49 | [Kanban fetches `filters_data` twice on load](#49-kanban-fetches-filters_data-twice-on-load) | ✅ resolved 2026-09-07 |
| 51 | [Switching drawer sections is recorded on the back stack, so back cascades through prior sections](#51-switching-drawer-sections-is-recorded-on-the-back-stack-so-back-cascades-through-prior-sections) | ✅ resolved 2026-09-07 |
| 54 | [`containsMention` triggers a wasted watchers-refresh for a `@typo'd-name` that isn't a real member](#54-containsmention-triggers-a-wasted-watchers-refresh-for-a-typod-name-that-isnt-a-real-member) | ✅ resolved 2026-09-11 |
| 61 | [`EditDescriptionContentTest`'s preview assertion doesn't wait for async Markdown parsing](#61-editdescriptioncontenttests-preview-assertion-doesnt-wait-for-async-markdown-parsing) | ✅ resolved 2026-11-15 |
| 55 | [CLAUDE.md's "grappim-kit Modules" section had become a worked-example catalogue](#55-claudemds-grappim-kit-modules-section-had-become-a-worked-example-catalogue) | ✅ resolved 2026-11-22 |
| 56 | [Two unused vector copies of the old launcher logo, plus an unused tint color](#56-two-unused-vector-copies-of-the-old-launcher-logo-plus-an-unused-tint-color) | ✅ resolved 2026-11-22 |
| 59 | [Read-only Markdown rendering likely diverges from Taiga's (single newlines, 2-space nested lists)](#59-read-only-markdown-rendering-likely-diverges-from-taigas-single-newlines-2-space-nested-lists) | ✅ resolved 2026-11-22 |
| 60 | [`MarkdownTextWidget` applies its `modifier` twice when `onClick` is null](#60-markdowntextwidget-applies-its-modifier-twice-when-onclick-is-null) | ✅ resolved 2026-11-22 |
| 62 | [`CreateCommentBar`'s Markdown toolbar still edits the text while offline](#62-createcommentbars-markdown-toolbar-still-edits-the-text-while-offline) | ✅ resolved 2026-11-22 |
| 63 | [Markdown-preview UI tests wait with `waitUntil`'s 1 s default, which times out under a full `jvmTest` run](#63-markdown-preview-ui-tests-wait-with-waituntils-1-s-default-which-times-out-under-a-full-jvmtest-run) | ✅ resolved 2026-11-22 |
| 64 | [`androidApp` has no detekt/ktlint, so CI never lints it](#64-androidapp-has-no-detektktlint-so-ci-never-lints-it) | ✅ resolved 2026-11-22 |
| 47 | [`guardrails.yml`'s `push` trigger on `master` still diffs the wrong range after a release merge](#47-guardrailsymls-push-trigger-on-master-still-diffs-the-wrong-range-after-a-release-merge) | ✅ closed 2026-11-22 (one-off, not recurring) |
| 58 | [`apk-size-check` runner is killed on Gradle-wrapper bump PRs](#58-apk-size-check-runner-is-killed-on-gradle-wrapper-bump-prs) | ✅ closed 2026-11-22 (did not reproduce) |
| 53 | [Broader excessive-requests audit: possible filter-driven double list-fetch, no search debounce anywhere](#53-broader-excessive-requests-audit-possible-filter-driven-double-list-fetch-no-search-debounce-anywhere) | ✅ resolved 2026-11-22 |
| 65 | [`FiltersStorage.kanbanFilters` has no consumer](#65-filtersstoragekanbanfilters-has-no-consumer) | ✅ resolved 2026-11-23 |
| 66 | [A pane's top bar can stay empty after a live window resize into two-pane](#66-a-panes-top-bar-can-stay-empty-after-a-live-window-resize-into-two-pane) | ✅ resolved 2026-12-01 |
| 67 | [CI keeps downloading from Maven Central despite the Gradle cache, and Central now rate-limits (429)](#67-ci-keeps-downloading-from-maven-central-despite-the-gradle-cache-and-central-now-rate-limits-429) | ✅ resolved 2026-12-01 |
| 68 | [`code_analysis.yml` interpolates `github.head_ref` straight into a shell script](#68-code_analysisyml-interpolates-githubhead_ref-straight-into-a-shell-script) | ✅ resolved 2026-12-01 |
| 69 | [`MarkdownTextWidgetRenderTest` asserts before the Markdown has rendered (flaky on CI)](#69-markdowntextwidgetrendertest-asserts-before-the-markdown-has-rendered-flaky-on-ci) | ✅ resolved 2026-12-01 |
| 72 | [Google Play adaptive quality standards (April 2027)](#72-google-play-adaptive-quality-standards-april-2027) | ✅ resolved 2026-12-07 |
| 73 | [Paged lists lose scroll position after process death](#73-paged-lists-lose-scroll-position-after-process-death) | ❌ won't fix 2026-12-10 |
| 74 | [Comment bar sits a nav-bar height above the bottom](#74-comment-bar-sits-a-nav-bar-height-above-the-bottom) | ✅ resolved 2026-12-07 |
| 71 | [Should Settings be two-pane on tablets?](#71-should-settings-be-two-pane-on-tablets) | ✅ resolved 2026-12-16 |
| 46 | [No deep-link readiness plan yet (3 Navigation 3 patterns queued)](#46-no-deep-link-readiness-plan-yet-3-navigation-3-patterns-queued-for-whenever-links-are-added) | 🗑️ dropped 2026-11-23 |
| 45 | [Tablet nav rail/permanent drawer still has no scroll safety net](#45-tablet-nav-railpermanent-drawer-still-has-no-scroll-safety-net) | ✅ resolved 2026-11-24 |

---

## 2. Non-ViewModel beans may leak application-scoped coroutines

**What:** `KoinGraphTest` constructs ~147 definitions. Only ViewModel frames showed up in the leaked
stack traces, but any bean holding an application-scoped `CoroutineScope` could leak the same way,
and nothing has audited them.

**Why deferred:** no evidence it is actually happening, and the `Dispatchers.Main` fix covers any
bean that launches undispatched, whatever its type. So this is a "confirm the gap is empty" task, not
a known bug.

**How to check:** grep for `applicationScope` / injected `CoroutineScope` constructor params among
`@Single` classes, and look for `launch` in their `init` blocks.

**Resolved (2026-08-08):** the gap is empty. `grep -rl "@Single" | xargs grep -l "CoroutineScope"`
across the repo returns exactly two classes:

- `AuthStateManager` (`core/storage/.../auth/AuthStateManager.kt`) takes `@param:ApplicationScope
  applicationScope: CoroutineScope` and calls `applicationScope.launch { logoutSuspend() }` — but only
  from `logout()`, an explicit call site, never from `init` or a property initializer. Constructing it
  does nothing.
- `FiltersStorageImpl` (`core/storage/.../FiltersStorageImpl.kt:23`) builds its **own** scope
  (`CoroutineScope(Dispatchers.Main + SupervisorJob())`, not the injected application one) and does
  eagerly-shared `stateIn(scope, SharingStarted.Eagerly, ...)` on four `StateFlow`s at construction
  time. This *is* the same shape — construction-time coroutine work — but it is not an unaudited gap:
  `FiltersStorageImplTest` already exercises it and its own doc comment (`:20-23`) records the design
  explicitly.

Confirmed the same for the two nearby shapes the check didn't originally name: `grep -rn
"GlobalScope"` and `grep -rn "MainScope()"` are both empty repo-wide, and `grep -rlz "init {"` piped
into a check for `launch` returns zero non-ViewModel matches. Nothing to fix.

## 3. Wiki mapper tests duplicate the new shared DTO factories

**What:** `WikiPageMapperTest` and `WikiLinkMapperTest` (in `feature/workitem/mapper/src/commonTest/`)
each define a private `createWikiPageDTO(...)` / `createWikiLinkDTO(...)`. Task 3 added
`getWikiPageDTO()` / `getWikiLinkDTO()` to `:testing` `models/WikiFakes.kt`, which now cover the same
ground.

**Why deferred:** the surgical-changes rule — those two files were not part of task 3, and editing
them would have widened its diff for no functional gain.

**Note:** the shared factories currently expose fewer parameters than the private ones (they fix
`ownerId`, `html`, `editions`, etc.). Adopting them means widening the factory signatures, so this is
slightly more than a find-and-replace.

**Resolved (2026-08-07):** widened `getWikiPageDTO()` in `:testing` `WikiFakes.kt` with the three
params the private factories actually override (`lastModifierId`, `isWatcher`, `version`) — not the
full private-factory parameter list, since nothing needed the rest (`ownerId`, `createdDate`,
`modifiedDate`, `html`, `editions`, `totalWatchers` stay randomized, matching what every call site
already relied on). `getWikiLinkDTO()` needed no changes — none of its callers ever overrode a
param. Deleted all three private factories (`WikiPageMapperTest`, `WikiLinkMapperTest`, and a third
one in `PatchedDataMapperTest` this entry hadn't originally counted) and switched their call sites to
the shared ones. `:feature:workitem:mapper:jvmTest`, `:feature:wiki:data:jvmTest`, `:testing:jvmTest`
and `ktlintCheck` all green.

## 4. Dead `koin-test` block in `:testing` `androidMain`

**What:** `testing/build.gradle.kts` declares `koin-test`, `koin-test-junit4` and `junit4` in
`androidMain`. Nothing can reach them — the repo has no Android unit-test source set by design, and
`KoinGraphTest` gets its own `koin-test` from `composeApp`'s `jvmTest`.

**Why deferred:** removing it was explicitly out of scope for improvement-plan task 2. It is dead
weight, not a bug.

**Watch for:** confirm nothing in `androidApp` picks these up transitively before deleting.

**Resolved (2026-08-07):** removed the whole `androidMain.dependencies { ... }` block from
`testing/build.gradle.kts`. `composeApp`'s own `jvmTest` still declares `koin-test` directly for
`KoinGraphTest`, confirmed unaffected — `./gradlew jvmTest` and `:koverVerify` both stayed green.

## 5. `tools/seed` and `tools/utils` tests would not run in CI

**What:** both are `kotlin("jvm")` modules, so their test task is `test`, not `jvmTest`. CI runs
`./gradlew jvmTest`, so a test added under `tools/` would silently never execute — the exact trap
improvement-plan task 1 closed everywhere else.

**Why deferred:** neither module has any tests today, so there is nothing to lose right now. Running
root `./gradlew test` instead would drag in `androidApp`'s per-flavor Android unit-test variants and
slow CI down for zero current benefit.

**Trigger:** the moment anyone adds a test under `tools/`, add a `./gradlew :tools:seed:test` step to
`.github/workflows/code_analysis.yml`. Worth doing pre-emptively if `tools/` grows.

**Resolved, won't-fix (2026-08-08):** gregory's decision — `tools/` doesn't need tests. Closing
without a CI change; if that ever changes, re-open with the trigger above.

## 6. `GetKanbanDataUseCase` reads the current project three times

**What:** `GetKanbanDataUseCaseImpl.getData` (`feature/kanban/domain/.../GetKanbanDataUseCase.kt:44-86`)
already has `projectsRepository.getCurrentProjectSimple()` in flight as `async`, then calls
`getPermissions()` twice more at lines 81-82 — and `ProjectsRepositoryImpl.getPermissions()` is
literally `getCurrentProjectSimple().myPermissions`
(`feature/projects/data/.../ProjectsRepositoryImpl.kt:92`). So one kanban load performs three reads
of the same row where one would do. Both permission flags are derivable from `project.await()`.

**Why deferred:** noticed while writing `GetKanbanDataUseCaseTest` (improvement-plan task 5), which
is a test-only task — changing the use case would have mixed a behaviour change into the diff that
verifies it. The tests now in place make the change safe to do next.

**Not a correctness bug**, just three DB reads per board load. The fix is a few lines: await the
project once and read `myPermissions` off it.

**Resolved (2026-08-07):** awaited `project` once into a `currentProject` local and read
`currentProject.myPermissions.canAddUserStory()` / `.canModifyUserStory()` and
`currentProject.defaultSwimlane` off it, replacing the two extra `projectsRepository.getPermissions()`
calls and the third `project.await()`. `GetKanbanDataUseCaseTest`'s `getData maps permissions onto the
add and modify flags` test set permissions via `FakeProjectsRepository.permissions`, a field
independent of `getCurrentProjectSimpleResult` — that only worked because production code used to call
`getPermissions()` separately. Updated the test to set `myPermissions` on
`getCurrentProjectSimpleResult` instead, matching the real relationship (`getPermissions()` was always
just `getCurrentProjectSimple().myPermissions`). `FakeProjectsRepository.permissions` is still used by
thirteen other test files, so it was not removed. `:feature:kanban:domain:jvmTest`, the full
`./gradlew jvmTest`, `ktlintCheck` and `:koverVerify` all green.

## 7. Date formatters cache the locale for the process lifetime

**What:** all three actuals of `platformFormatMediumDate` hold their formatter in a **private
top-level `val`**, so it is built once per process from whatever locale was current at
class-initialisation time and never rebuilt:

- `utils/formatter/datetime/src/androidMain/.../PlatformDateTimeFormat.android.kt:12`
- `utils/formatter/datetime/src/jvmMain/.../KotlinxDateTimeFormatter.jvm.kt:10`
- `utils/formatter/datetime/src/iosMain/.../KotlinxDateTimeFormatter.ios.kt:12` (`NSDateFormatter`,
  same shape)

Changing the system language does not kill the app process on Android or iOS — activities are
recreated, the process survives — so every date on screen keeps rendering in the **previous**
language until the process is killed. Building the formatter inside the function (or caching it
against the current locale) fixes it; `DateTimeFormatter.ofLocalizedDate` is cheap, and
`NSDateFormatter` can key its cache on `NSLocale.currentLocale`.

**Why deferred:** found while writing `KotlinxDateTimeFormatterJvmTest` (improvement-plan task 6),
a test-only task. The app has no in-app language switcher today, so the only trigger is a system
language change, which makes it low-severity rather than invisible.

**Watch for:** this is also *why* the JVM test cannot pin a locale — the `val` is initialised before
any `@BeforeTest` can run. Fixing this would make an exact-rendering test possible, which is the
cheapest way to prove the fix.

**Resolved (2026-08-07):** changed all three actuals from a top-level cached `val` to a private
function that builds the formatter fresh on every call — `mediumFormatter()` in
`PlatformDateTimeFormat.android.kt`, `KotlinxDateTimeFormatter.jvm.kt` and
`KotlinxDateTimeFormatter.ios.kt`. `DateTimeFormatter.ofLocalizedDate` / `NSDateFormatter` read the
current default locale each time they're constructed, so a locale change now takes effect on the
very next call instead of only after a process restart. Added
`KotlinxDateTimeFormatterJvmTest.\`medium date picks up a locale changed after the formatter was
first used\`` — it calls the formatter once under `Locale.US`, switches the default to
`Locale.GERMANY`, and asserts the *exact* rendering matches a JDK formatter built fresh with that
locale. This is the exact-rendering test the entry above says was previously impossible, now possible
because the formatter is no longer baked in at class-init time; updated the test file's class doc
comment to match. `./gradlew jvmTest ktlintCheck` both green (one `core/storage` `jvmTest` failure on
the first run was the known cross-module `CoroutineExceptionHandler` flake — see CLAUDE.md, Testing —
confirmed by re-running `:core:storage:jvmTest` alone, which passed).

## 8. Kover's excludes are applied partially, and differently by `koverXmlReport` and `koverVerify`

**Resolved (2026-08-07) — and the premise was wrong.** Investigated properly against Kover 0.9.9's
own sources: [docs/issues/2026-08-07-kover-excludes-and-report-mode-flip.md](issues/2026-08-07-kover-excludes-and-report-mode-flip.md).
Both headline claims are false, so the ~100 lines of analysis and four contradicted trigger
hypotheses that used to live here have been deleted rather than archived — they would only send the
next reader down the same path. What replaced them:

- **The two tasks cannot apply excludes differently.** `VariantReportsSet.kt:87` and `:110` hand
  `koverXmlReport` and `koverDoVerify` the *same* filter object from the same root config, resolved
  through the same `collectAllFiles()`. Measured in one invocation: XML LINE 9214/9712 =
  94.872323 % / BRANCH 1643/2057 = 79.873602 %, against `:koverVerify`'s own 94.872300 % /
  79.873600 %. Agreement to six significant figures. The historical "~5 points apart" was always a
  comparison between *different invocations*.
- **No `excludes` entry silently no-ops.** `packages("a.b")` becomes the class pattern `a.b.*`
  (`ReportsImpl.kt:349`) and Kover's `*` matches dots (`#` is its non-dot wildcard,
  `KoverFeatures.kt:23`) — so a listed package covers its subpackages. `core.storage.db.dao` and
  `core.storage.db.wrapper` are **redundant** with `core.storage.db`, not broken, and deleting a
  redundant entry changing nothing is exactly what "delete an entry and diff the package list"
  should show. Nothing is special about `:core:storage`.
- **What actually varies is the denominator.** Kover's report task ends its file collection in
  `.existing()` (`AbstractKoverReportTask.kt:85`), and the root aggregates each module's *total*
  variant, which includes the KMP Android library target (`KotlinMultiPlatformLocator.kt:84`). A
  class is counted iff its compiler output is on disk — so an Android build or a KSP re-run since the
  last `clean` changes the class universe. That is the whole 742 / 744 / 781 / 787 / 798 spread, and
  it is why every "the trigger is X" hypothesis died: the trigger was never the edit.
- **The one real bug was ours.** `kover-rank.py:56` matched excluded packages by equality where Kover
  matches by prefix, so it kept `…core.storage.db.entities` — the script's own documented "745 not
  742, LINE ~53 high" caveat, misdiagnosed the same way. Fixed to prefix matching in the same session.

**Still not explained:** the 821–854 counts with ~20 suffix leaks were not reproduced; today's two
runs leaked 1 class and 0 classes respectively, and the one leak (`UtilsUiModule` vs `**.*Module`) is
intermittent and worth <=1 line. Tracked as open question 1 in the issue doc. CI has never been
affected — it always measures a fresh checkout.

**Consequences elsewhere:** the false comment at `build.gradle.kts:95-99` is gone, CLAUDE.md's
Testing section lost the workarounds built on the false premise, and [#14](#14-the-kover-coverage-floor-is-far-below-actual) is
resolved (the floor was raised to 92/77 against a same-invocation reading). [#10](#10-the-plugin-and-module-exclusion-patterns-hide-real-logic-in-coreapi)
was untouched by all of this at the time — it was a question about whether five Ktor plugins
*should* be excluded, not about whether exclusion works — and was resolved separately on 2026-08-08.
The deferred half is now [#23](#23-the-coverage-report-counts-android-variant-classes-no-test-can-reach).

---

## 9. `WikiRepositoryImplTest`'s failure tests can pass without reaching the SUT

**What:** the seven `should propagate api error` tests in
`feature/wiki/data/src/commonTest/…/WikiRepositoryImplTest.kt` assert with a bare
`assertFailsWith<IllegalStateException> { … }`. `testException` is an `IllegalStateException` — but
so is every fake's own `error("… not set")` guard, so each of those tests also goes green if
`FakeWikiApi` bails out *before* the repository reaches the code the test claims to cover. They are
correct today; they are just not load-bearing.

**Fix:** swap `assertFailsWith<IllegalStateException> { … }` for `assertFailsWithTestException { … }`
(`:testing`, `utils/TestUtils.kt`), which matches type **and** message. Seven one-line edits plus an
import.

**Why deferred:** found while establishing the failure-path convention in improvement-plan task 9,
whose scope was the convention plus `feature/workitem/data`. Editing an unrelated module's test file
would have made that diff harder to review, and the tests are not currently wrong.

**Resolved (2026-08-07):** swapped all seven `assertFailsWith<IllegalStateException> { … }` call
sites for `assertFailsWithTestException { … }` and replaced the now-unused `kotlin.test.assertFailsWith`
import with `com.grappim.taigamobile.testing.utils.assertFailsWithTestException`. Test-only change, no
production code touched. `:feature:wiki:data:jvmTest`, the full `./gradlew jvmTest` and
`ktlintCheck` all green.

---

## 10. The `Plugin` and `Module` exclusion patterns hide real logic in `core/api`

**What:** the root `build.gradle.kts` excludes `**.*Plugin` and `**.*Module` (plus the `$*` nested
variants) as "architecture boilerplate". In `core/api` that is wrong — five of the classes it drops
are the app's entire HTTP behaviour, not boilerplate:

| Class | Hand-written LINE / BRANCH hidden |
|---|---|
| `TokenRefreshPlugin$Plugin$install$1` | 50 / 14 — the whole 401-refresh, mutex and retry path |
| `ErrorMappingPlugin$Plugin` (+ `$install$1`) | 24 / 10 — status mapping, project-limit headers |
| `DebugLocalhostPlugin$Plugin$install$1` | 9 / 6 |
| `HostSelectionPlugin$Plugin$install$1` | 8 / 4 |
| `AuthHeaderPlugin$Plugin$install$1` | 7 / 4 |

That is ~98 lines and 38 branches of genuine conditional logic — auth, error translation, host
rewriting — excluded purely because the class names end in `Plugin`. Improvement-plan task 9a wrote
55 tests covering all of it and the reported package coverage barely moved (`core/api` LINE
55/74 → 63/74, BRANCH 26/50 → 28/50; `core/api/errors` did not move at all), because the tested
classes are not in the report.

**Fix:** narrow the two patterns so they only catch what they were meant to catch — the Koin
`@Module` classes and the generated Koin module facades — rather than any class whose name happens
to end in `Plugin`/`Module`. Naming the Koin modules explicitly, or excluding by package, would do
it. `KmpNetworkModule` (a real Koin `@Module`) should stay excluded; the five Ktor plugins should
not.

**Why deferred:** improvement-plan task 9a's scope is tests for one module, and changing the
excludes moves the whole project's reported coverage — see entry 8, which has to be resolved in the
same breath. Doing both here would have made the test diff unreviewable. When fixed, the
`:koverVerify` bounds must be re-tuned in the same commit.

**Resolved (2026-08-08):** removed `"Plugin"` from the `variants(...)` suffix list in root
`build.gradle.kts` (kept `"Module"` — every `grep`-able `*Module` class in the repo is a real Koin
`@Module`, so that half of the pattern was never wrong). A repo-wide grep confirmed core/api's five
Ktor plugins are the *only* `*Plugin`-suffixed classes that exist, so the pattern was catching
nothing else — this was a pure win, not a tradeoff against some other boilerplate class it also
needed to exclude. Kept `docs/testing/kover-rank.py`'s `SUFFIXES` list in sync (same one-line
removal).

Verified in isolation with `docs/testing/kover-diff.py` against a before/after pair: the only
`<class>`-level entries that appeared were the five Plugin classes (and their `$Plugin`/`$Config`/
`$install$1` nested classes) newly present in `core.api`/`core.api.errors`; the only `<package>`-level
denominator changes were those same two packages growing (LINE `core.api` 63/74 → 173/186,
`core.api.errors` 52/54 → 89/92; BRANCH `core.api` 28/50 → 54/76, `core.api.errors` 47/76 → 57/86).
Some `core.storage.cache`/`core.storage.db` classes also dropped out of the class-universe between
the two invocations — the already-documented [#23](#23-the-coverage-report-counts-android-variant-classes-no-test-can-reach)
Android-variant-class noise, confirmed unrelated because it shows up only as package-level movement
in a package this change never touched, with zero class-level movement outside `core.api`/
`core.api.errors`.

A clean `./gradlew clean jvmTest koverXmlReport` (matching CI's fresh-checkout state) reproduced the
same reading: LINE 94.9199 % (9361/9862), BRANCH 80.2198 % (1679/2093), 761 classes, 0 excluded-suffix
leaks. Cross-checked against `:koverVerify` itself (temporarily set both `minValue`s to 99 in the same
invocation, per CLAUDE.md's Testing section): it reported the identical 94.919900 % / 80.219800 %.
That is *higher* than the previous 94.8723 %/79.8736 % reading the 92/77 floor was tuned from — the
five newly-counted Plugin classes are well-tested (`core.api` LINE 93.0 %, BRANCH 71.1 %; `core.api.errors`
LINE 96.7 %, BRANCH 66.3 %) from improvement-plan task 9a's 55 tests, so adding them raised the
aggregate rather than lowering it. The 92/77 floor still has ~3 points of margin on both counters, so
it was left unchanged; only the comment above it was updated with the new measurement and date.
`./gradlew jvmTest`, `ktlintCheck` and `:koverVerify` all green.

---

## 11. `TokenRefreshPlugin`'s `MAX_RETRIES` guard is unreachable

**What:** `core/api/src/commonMain/…/TokenRefreshPlugin.kt:56-63` reads a `retryCountKey` attribute
and logs out once it reaches `MAX_RETRIES` (3). The counter is only ever written at the end of the
same interceptor invocation (`:82`, `:96`, `:123`), and `execute(request)` inside an
`HttpSend.intercept` block dispatches to the **next** sender in the chain — it does not re-enter the
interceptor that called it. So `retries` is 0 on every real request and the guard never fires.

**Evidence:** `TokenRefreshPluginTest` drives a MockEngine that answers 401 to everything. If the
interceptor re-entered, the retry loop would run until the cap and issue 4 requests; it issues
exactly 2. The test that covers the guard has to seed the attribute on the request builder by hand.

**Consequence:** a server that answers 401 to both the original request *and* the retry-with-a-
fresh-token leaves the user logged in with a token that does not work, rather than logging out.
Whether that is worth fixing depends on whether it happens in practice — the refresh call itself
failing *is* handled (`:103-111`), and that is the common case.

**Fix, if wanted:** loop inside the interceptor instead of relying on the attribute, or drop the
counter and the constant. Do not "fix" it by installing the plugin twice.

**Why deferred:** found while writing tests for the plugin (improvement-plan task 9a). It is a
behaviour change to auth code, which is not a test task's business.

**Resolved (2026-08-07):** investigated via the `investigate-issue` skill —
[docs/issues/2026-08-07-tokenrefreshplugin-max-retries-unreachable.md](issues/2026-08-07-tokenrefreshplugin-max-retries-unreachable.md).
Confirmed the root cause against Ktor's `HttpSend` source (`execute()` always dispatches to the next
sender in the chain, never back into the calling interceptor) and against the plugin's own test suite,
where two tests already demonstrated the silent-failure shape without meaning to. Removed the dead
`MAX_RETRIES`/`retryCountKey` machinery and replaced it with a `retryOrLogout` check after each of the
three retry call sites: if the retry also comes back 401, log out instead of returning it silently.
`:core:api:jvmTest`, the full `./gradlew jvmTest` and `ktlintCheck` all green.

---

## 12. Two small dead spots in `core/api`

Both found while testing the module (improvement-plan task 9a); neither is a bug, and neither is
worth its own commit — fold them into the next change that touches these files.

- **`defaultTryCatch`'s second `catch` is unreachable.**
  `TryCatchExtensions.kt:10` catches `TimeoutCancellationException` after `:8` has already caught
  `CancellationException`, which is its supertype. Behaviour is correct either way (both rethrow);
  the clause is just dead.
- **`ErrorMappingPlugin` holds a `Json` it never uses.** It is taken in `Config`, stored as a
  constructor property (`ErrorMappingPlugin.kt:17`) and read nowhere — parsing goes through
  `ErrorResponseParser`, which has its own. Removing it means touching both `KmpNetworkModule`
  install blocks.

**Resolved (2026-08-07):** both fixed. `defaultTryCatch`'s `TimeoutCancellationException` clause is
gone (its import too) — the existing `TryCatchExtensionsTest` test for it still passes unchanged,
since `CancellationException`'s clause already rethrows the subtype. `ErrorMappingPlugin`'s `json`
was dropped from the constructor and `Config`, and both `install(ErrorMappingPlugin) { this.json =
httpJson; ... }` call sites in `KmpNetworkModule.kt` and the one in `ErrorMappingPluginTest.kt` had
their `this.json = ...` line removed. `./gradlew jvmTest`, `ktlintCheck` and `:koverVerify` all green.

---

## 13. `urlDecode` in `utils/ui` is dead code with three actuals

**Where:** `utils/ui/src/commonMain/…/JsonSerializableNavType.kt:32` (`internal expect fun
urlDecode`), plus actuals in `JsonSerializableNavType.android.kt:7`, `.ios.kt:8` and `.jvm.kt:8`.

**Evidence:** `grep -rn "urlDecode" --include=*.kt . | grep -v build/` returns exactly those four
declarations and no call site. `urlEncode` is used by `serializeAsValue` on both nav types;
`parseValue` decodes the JSON directly (`Json.decodeFromString`) without ever URL-decoding, because
Navigation has already decoded the argument by the time it reaches `parseValue`.

**Consequence:** none at runtime — it is four lines of unused `expect`/`actual` and an unnecessary
`io.ktor.http.decodeURLPart` import on JVM/iOS. It does cost the reader a moment wondering why
`parseValue` does not call it.

**Why deferred:** found while writing `JsonSerializableNavTypeTest` (improvement-plan task 9a).
Deleting production declarations is not a test task's business. Note that
`JsonSerializableNavTypeTest` currently *calls* `urlDecode` to reverse `serializeAsValue`, so
removing it means rewriting those two assertions (the honest replacement is a decoded-literal
comparison, which would then be JVM-specific).

**Resolved (2026-08-07):** removed the `expect`/`actual` declarations (`commonMain`, `androidMain`,
`iosMain`, `jvmMain`) and the now-unused `decodeURLPart` imports on iOS/JVM. The two
`JsonSerializableNavTypeTest` assertions that called `urlDecode` were replaced with a new
`JsonSerializableNavTypeJvmTest` (`utils/ui/src/jvmTest/`) that decodes with
`io.ktor.http.decodeURLPart` directly — the same function the removed JVM/iOS actual delegated to —
proving the round trip still holds without reintroducing the dead production function. One gotcha:
the new file's `private data class Payload` collided with `JsonSerializableNavTypeTest`'s own
file-private `Payload` at JVM bytecode level (`jvmTest` compiles alongside `commonTest` for the same
target, and Kotlin's file-`private` top-level classes aren't name-mangled the way private
functions/properties are) — renamed to `JvmPayload` to fix it. `./gradlew jvmTest`, `ktlintCheck` and
`:koverVerify` all green.

---

## 14. The Kover coverage floor is far below actual (~17/22 points in 2026-08-03, ~29/40 by 2026-08-05)

**Where:** root `build.gradle.kts:100-112` — `Line coverage` ≥ 58, `Branch coverage` ≥ 38.

**Evidence:** on 2026-08-03, after the `utils/ui` sweep, `./gradlew :koverVerify` reports
**75.42 % line / 60.52 % branch** (read by temporarily setting both bounds to 99). Task 8 set the
bounds from a `:koverVerify` run that reported 60.47 / 40.29 the same day. CLAUDE.md states the
floor is a ratchet, so it is due a raise.

**The reason it was not raised here, and what to check first:** the gap is too large to be explained
by the tests added since. Tasks 9a's three modules plus this one added roughly 250 covered branches
against a 2049 denominator — about 12 points, not 20. So **`:koverVerify` itself may flip between
the excludes-applied and excludes-not-applied modes**, exactly as `koverXmlReport` does
([#8](#8-kovers-excludes-are-applied-partially-and-differently-by-koverxmlreport-and-koververify)),
and task 8's 60.47 / 40.29 may have been a run on the other side. Raising the floor to just under
75/60 would then break CI on the next flip.

**New evidence that narrows #8:** in this session `:koverVerify` (75.4249 / 60.5173) agreed *to four
decimal places* with `kover-rank.py`'s filtered totals over a genuine 742-class `koverXmlReport`
(75.42 % / 60.52 %). So the "~5 points apart" claim in #8 and CLAUDE.md describes `koverVerify`
against an **821/854-class** XML run, not an intrinsic difference between the two tasks: when the
XML lands on the 742 side, all three numbers coincide. That makes `kover-rank.py`'s output a
readout of the gate number, not merely an approximation of it.

**The gap has widened a lot since — re-measure before acting on the numbers above.** On 2026-08-05,
after ~15 further 9a sweep sessions, `kover-rank.py` over a clean 742-class report reports
**86.73 % line (8428/9717) / 78.38 % branch (1617/2063)** — i.e. the floor is now ~29 points below
actual on line and ~40 on branch, not 17/22. Per the note above, that readout *is* the gate number
when the XML lands on the 742 side, so the widening is real rather than a mode artifact.

**Fix:** take `:koverVerify` readings on several separate clean-tree invocations. If they are stable,
raise the bounds to a couple of points under the lowest reading. If they flip, that is a bigger
finding than the floor and belongs in #8.

**Resolved (2026-08-07):** the blocker named above — "`:koverVerify` itself may flip between the
excludes-applied and excludes-not-applied modes" — is ruled out. `koverXmlReport` and `koverVerify`
are handed the same filter object and the same artifacts (`VariantReportsSet.kt:87` and `:110`), and
in one invocation they agreed to six significant figures: XML 94.872323 % LINE / 79.873602 % BRANCH
against the gate's 94.872300 % / 79.873600 %. See
[#8](#8-kovers-excludes-are-applied-partially-and-differently-by-koverxmlreport-and-koververify) and
[the issue doc](issues/2026-08-07-kover-excludes-and-report-mode-flip.md). So the correct procedure
is not "several clean-tree readings" but **one reading from the same invocation that produced the XML**.

Raised the bounds to **line 92 / branch 77**, ~3 points under the 2026-08-07 measurement, and
replaced the comment above them (which asserted the two tasks disagree). `./gradlew :koverVerify`
green. Note the reading was taken on a local tree carrying Android compilation outputs, which only
*depresses* the figure (those classes can never be covered under `jvmTest`) — CI, on a fresh
checkout, sits at or above it, so the new floor has margin on the side that matters.

---

## 15. Saving a non-editable custom field leaks its id into `editingItemIds`

**Where:** `feature/workitem/ui/.../delegates/customfields/WorkItemCustomFieldsDelegateImpl.kt:107` —
the `onSuccess` arm of `handleCustomFieldSave` calls `onCustomFieldEditToggle(item)` unconditionally.

**What happens:** `onCustomFieldEditToggle` is a *toggle*, and the call is there to close edit mode
after a successful save. But `CustomFieldsWidget.kt:262-276` renders the save button for **every**
item type, enabled purely by `item.isModified` — edit mode is only ever entered for `EditableItem`s
(`RichTextItemState`, `UrlItemState`), whose edit button is the sole caller of the toggle
(`CustomFieldsWidget.kt:236-243`). So saving a `Text`/`Number`/`Date`/`Dropdown`/`Checkbox` field —
none of which are `EditableItem` — *adds* its id to `editingItemIds` rather than removing it, and
nothing ever takes it out again for the life of the screen.

**Consequence:** none visible today. The set is read in exactly one place,
`CustomFieldsWidget.kt:131` — `val isEditMode = isEditableItem && item.id in editingItemIds` — whose
first conjunct is false for precisely the items that leak in. It is unbounded state growth guarded
by an accident, and it will produce a real bug the moment a second reader of `editingItemIds`
appears, or an existing item type is made `EditableItem`.

**Fix:** make the post-save call an explicit removal rather than a toggle (or guard it with
`if (item is EditableItem)`). Covered by
`WorkItemCustomFieldsDelegateImplTest.handleCustomFieldSave - success - adds a non-editing item to
editingItemIds`, which documents the current behaviour and will need inverting.

**Why deferred:** found while writing that test (improvement-plan task 9a). Changing delegate
behaviour used by four detail ViewModels is not a test task's business.

**Resolved (2026-08-07):** guarded the `onCustomFieldEditToggle(item)` call in
`WorkItemCustomFieldsDelegateImpl.handleCustomFieldSave`'s success arm with `if (item is
EditableItem)`. Inverted the test that documented the leak — renamed to `handleCustomFieldSave -
success - a non-editable item never enters editingItemIds` and it now asserts `editingItemIds` stays
empty; the sibling `handleCustomFieldSave - success - closes the edit mode of an editable item` test
already covers the `EditableItem` path and needed no change. `:feature:workitem:ui:jvmTest`, the full
`./gradlew jvmTest` and `ktlintCheck` all green.

---

## 16. Every `logcat` message lambda is a permanently-uncovered line

**Where:** 96 `logcat` call sites across `feature/`, `core/`, `utils/`, `composeApp/` and `main`
(`grep -rn "logcat" --include=*.kt feature core utils composeApp main | grep -v /build/ | grep -v "import\|core/logger" | wc -l`).

**What happens:** `TaigaLogger.logger` defaults to the private `NoLog` object, whose `log()` is a
no-op that never invokes the `message: () -> String` lambda it is handed
(`core/logger/.../TaigaLogger.kt`). `install()` is called from the Android and iOS entry points only
— CLAUDE.md's Logging table already records that **Desktop/JVM installs nothing**. So under
`jvmTest`, every `logcat { "…" }` message lambda is compiled to a synthetic method that no test can
enter. Kover counts each as one missed LINE, carrying zero branches.

**Consequence:** measurement noise with a consistent signature. In fully-covered code it shows up as
a 1-line residual per `logcat` call — e.g. `feature/workitem/ui/screens/edittags` finished at LINE
124/127 with two of the three holes being exactly this (`onTagClick$lambda$0$2`, the not-found
warning, and `fetchTags$1.invokeSuspend$lambda$3$0`, the fetch-failure log). Upper bound repo-wide
is ~96 lines of the 9709 LINE denominator, i.e. under 1 point. **A session that chases one of these
to zero is chasing an unreachable line**, which is why it is written down rather than fixed.

**Fix, if it is ever judged worth it:** install a counting `TaigaLogger` in `:testing` that invokes
`message()` and discards the result. That reclaims all ~96 lines and would additionally let tests
assert *that* something was logged, which nothing can do today.

**Why deferred:** `TaigaLogger.logger` is a `@Volatile` process-global, and all modules' JVM tests
share one process (CLAUDE.md, Testing). Installing it from a `@BeforeTest` anywhere changes global
state for every concurrently-running test in the suite; doing it safely means a single install at
suite scope, which is a build/infra change, not a test task. Found while closing improvement-plan
task 9a's `edittags` module.

**Correction to the title (2026-08-04, task 9a `modules`):** not *every* one — the ~96 upper bound
stands, but whether the lambda becomes its own synthetic method varies. `ModulesViewModel`'s two
`logcat` calls, both inside `viewModelScope.launch { }` arms that the failure tests take, were folded
into the covered `invokeSuspend` and cost nothing; that package finished at LINE **88/88**.
`EditSprintViewModel`'s, in the same syntactic position, was split out at 0/1. So the 1-line-hole
signature is still the right thing to stop at, but 100 % LINE is not out of reach a priori, and the
"~96 lines reclaimable" figure is an upper bound rather than a count.

**Resolved, won't-fix (2026-08-08):** gregory's decision — closing without installing a counting
`TaigaLogger`. The entry's own numbers already say why: upper bound is ~96 lines against a >9700-line
denominator (under 1 point), and the only real fix means installing a test-scope logger that changes
`@Volatile` global state shared by every concurrently-running JVM test in the suite (CLAUDE.md,
Testing) — infra risk for sub-1-point gain. If a future session wants `logcat` assertions in tests for
some other reason, revisit then; don't chase this line count on its own.

---

## 17. `StringPreference` and `LongPreferences` in `core/storage` are dead code

**Where:** `core/storage/src/androidMain/kotlin/com/grappim/taigamobile/core/storage/utils/StringPreference.kt`
and `.../utils/LongPreferences.kt`.

**Evidence:** `grep -rn "StringPreference\|LongPreferences" --include=*.kt . | grep -v /build/`
returns only the two declaration files themselves — no call site anywhere in the project, including
`androidApp`. They are `ReadWriteProperty` delegates over `SharedPreferences`, i.e. the pre-DataStore
storage mechanism; every storage class in the module now takes a `DataStore<Preferences>` instead.

**Consequence:** none at runtime. In the coverage report they show as `StringPreference` BRANCH 0/2
LINE 0/10 and `StringPreferenceKt` LINE 0/2 — permanently, since `androidMain` code is unreachable
from `jvmTest` and the repo has no Android unit-test source set by design. Anyone ranking
`core/storage` by missed lines will keep re-finding them and re-concluding they are untestable, which
is true but beside the point: they should not exist.

**Why deferred:** found while writing the `core/storage` tests (improvement-plan task 9a). Deleting
production files is not a test task's business, and the surgical-changes rule says to mention
unrelated dead code rather than remove it.

**Correction, partially resolved (2026-08-07):** the class-name grep above was the wrong evidence for
`StringPreference` — it missed the actual call site because that call goes through the extension
function built on top of the class, not the class name. `ServerStorageImpl.kt:21`
(`core/storage/src/androidMain/.../server/ServerStorageImpl.kt`) does
`sharedPreferences.string(key = SERVER_KEY, defaultValue = ...)`, where `.string(...)` is
`StringPreference.kt`'s own extension function — `git blame` shows `ServerStorageImpl` predates this
entry, so it was live the whole time and the original grep simply didn't search for it. Deleting the
file broke `:core:storage:compileAndroidMain` (`Unresolved reference 'utils'` /
`Unresolved reference 'string'`) the first time this was attempted; **restored** it via
`git checkout HEAD -- .../StringPreference.kt`.
`LongPreferences.kt` had no equivalent gap — `grep -rn "\.long(" --include=*.kt . | grep -v /build/`
confirmed zero call sites for its `.long(...)` extension either — so **it alone was deleted**. Lesson
for the next dead-code grep: search for a class's *extension functions*, not just its own name, when
the class exists specifically to be used through one.

## 18. `currentUserStory` throws from `viewModelScope` when the initial load failed

**Where:** `feature/userstories/ui/.../UserStoryDetailsViewModel.kt:198-199`

```kotlin
private val currentUserStory: UserStory
    get() = requireNotNull(_state.value.currentUserStory)
```

**Evidence:** the same ViewModel guards the identical read in two other places —
`doOnDelete` (`:477`) does `_state.value.currentUserStory?.id ?: return@launch`-style null handling,
and `onGoingToEditEpics` (`:823`) uses `_state.value.currentUserStory?.userStoryEpics`. Sixteen other
handlers go through the `requireNotNull` getter instead.

**Consequence:** if `loadUserStory` failed, `currentUserStory` throws `IllegalArgumentException`
inside a `viewModelScope.launch`, which is an uncaught coroutine exception, not a caught error. Most
of the sixteen callers are UI callbacks that the error state presumably hides, but **`onEpicsUpdate`
is not** — it is driven by `workItemEditStateRepository.getEpicsFlow(...)`, i.e. by a *different*
screen finishing its edit, and fires regardless of whether this screen loaded. Same for
`onNewTagsUpdate`, `onNewDescriptionUpdate` and `handleTeamMemberUpdate`'s two branches.

The three sibling details ViewModels (`TaskDetailsViewModel`, `EpicDetailsViewModel`,
`IssueDetailsViewModel`) have the same getter shape — check them together. **Confirmed for
`EpicDetailsViewModel` (2026-08-05):** `currentEpic` (`:162-163`) is one of the two residual missed
branches after that module's sweep, for exactly this reason. **Confirmed again for
`IssueDetailsViewModel` (2026-08-05):** `currentIssue` (`:199-200`), likewise one of that module's two
residuals. **And for `TaskDetailsViewModel` (2026-08-05):** `currentTask` (`:198-199`), same story.
**All four are now measured and all four behave identically** — the getter is a permanent 1 missed
branch in every details package, so nothing further is learned by re-deriving it; act on it or leave
it, but do not re-measure.

**Consequence for tests:** this is why `getCurrentUserStory` stays at BRANCH 1/2. Covering the throw
arm requires letting an exception escape a `viewModelScope` coroutine, which under
`kotlinx-coroutines-test` gets attributed to whichever `runTest` is live in *another module* (the
`KoinGraphTest` failure mode, see `docs/issues/2026-08-02-koingraphtest-leaks-coroutine-exceptions.md`).
So the branch is not merely untested — it is untestable until the code stops throwing.

**Why deferred:** found while writing the `feature/userstories/ui` tests (improvement-plan task 9a).
Changing a null-handling policy across four ViewModels is a production change, not a test task's
business.

**Resolved, not a bug (2026-08-08):** gregory's design intent is that `null` means "we don't show any
UI," so nothing should ever be able to reach `currentUserStory` while it's null — traced the four
"external-trigger" call sites this entry flagged as the risky case, and the invariant holds. The only
producers of `handleTeamMemberUpdate` / `onNewTagsUpdate` / `onNewDescriptionUpdate` / `onEpicsUpdate`'s
input flows are `onEditTags()`, `onGoingToEditWatchers()`, `onGoingToEditAssignees()` and
`onGoingToEditEpics()` (`UserStoryDetailsViewModel.kt:239-266`, `:823`) — all called from this same
ViewModel's own UI, to hand data to an edit sub-screen. And `currentUserStory` is never reset back to
`null` once set (`:298`, `:845`, `:907` are all `.copy(...)`, never null). So reaching any of the four
"external" handlers requires having already navigated to an edit screen, which requires the initial
load to have already succeeded — the write-back is causally downstream of the load. There is no path
that reaches the getter while it's null.

**What's actually left:** this is an *unenforced* invariant rather than a live bug — nothing in the
type system stops a future navigation change, or a second entry point into the same
`WorkItemEditStateRepository` flow, from breaking it into a crash instead of a graceful no-op. That's
also why the branch can't get a test today (see "Consequence for tests" above) — there's no way to
drive it without breaking the invariant by hand. Decision: leave the four getters as `requireNotNull`,
don't change the null-handling policy. If this ever needs revisiting, it'll be because the navigation
graph changed, not because of anything found here.

## 19. `TeamMemberUpdate.Clear` is a dead `when` arm in four ViewModels

**Where:** `UserStoryDetailsViewModel.kt:708`, `TaskDetailsViewModel.kt:715`,
`IssueDetailsViewModel.kt:469`, `EpicDetailsViewModel.kt:282` — each
`TeamMemberUpdate.Clear -> {}`.

**Evidence:** `grep -rn "TeamMemberUpdate.Clear" --include=*.kt . | grep -v /build/` returns exactly
those four lines and nothing else. The only producers of `TeamMemberUpdate` are
`WorkItemEditStateRepository.updateAssignee` / `.updateAssignees` / `.updateWatchers`, which send
`Assignee`, `Assignees` and `Watchers` respectively. Nothing constructs `Clear`.

**Consequence:** none at runtime — it is an empty arm. In coverage it is a permanent 1 missed branch
per ViewModel (4 total), and it is the sole reason `handleTeamMemberUpdate` sits at BRANCH 5/6 in
each. Anyone sweeping one of those four packages will re-derive this. **Confirmed by measurement for
all four (2026-08-05: `UserStoryDetailsViewModel`, `EpicDetailsViewModel`, `IssueDetailsViewModel`,
`TaskDetailsViewModel`)** — in each the `Clear` line settles at exactly `mb=1 cb=1` once any other arm
is exercised, since a non-`Clear` send covers its false branch and nothing can cover the true one.
All four packages have now been swept, so this entry is closed as re-derivation risk; it stays open
as a dead-code question.

**Why deferred:** found while writing the `feature/userstories/ui` tests (improvement-plan task 9a).
Deleting the arm — or the `Clear` variant itself, if it has no purpose — is a production change
across four files, and the surgical-changes rule says to mention unrelated dead code rather than
remove it. Check whether `Clear` is meant to be sent by something unimplemented before deleting.

**Resolved (2026-08-07):** re-grepped first — still zero producers of `Clear` anywhere
(`WorkItemEditStateRepository` only ever sends `Assignee`/`Assignees`/`Watchers`). Deleted the
`data object Clear : TeamMemberUpdate` variant (`TeamMemberUpdate.kt:9`) and the four dead `when` arms
in `TaskDetailsViewModel`, `UserStoryDetailsViewModel`, `EpicDetailsViewModel` and
`IssueDetailsViewModel` — each `when` stays exhaustive over the remaining three variants with no `else`
needed. `./gradlew jvmTest`, `ktlintCheck` and `:koverVerify` all green.

## 20. `mapResult` is dead code, and its "unreachable" state is reachable

**Where:** `core/domain/src/commonMain/kotlin/com/grappim/taigamobile/core/domain/ResultExtension.kt:39-45`.

**Evidence:** `grep -rn "mapResult" --include=*.kt . | grep -v /build/` returns only the declaration
itself — **zero call sites** across the whole repo (2026-08-05).

Separately, the implementation decides success from `getOrNull() != null`:

```kotlin
val successResult = getOrNull()
return when {
    successResult != null -> resultOf { transform(successResult) }
    else -> Result.failure(exceptionOrNull() ?: error("Unreachable state"))
}
```

so a **successful** `Result` holding `null` falls into the `else` branch, finds no exception, and
throws `IllegalStateException("Unreachable state")`. Asserted by
`ResultExtensionTest.mapResult throws on a success holding null` — the test documents the trap
rather than endorsing it. `Result.success<String?>(null).mapResult { … }` is the reproduction.

**Consequence:** none today, since nothing calls it. It becomes a live bug the moment someone uses
`mapResult` on a `Result<T?>` — which is exactly the shape a nullable API response takes. The fix is
to branch on `isSuccess` / `fold` rather than on nullability.

**Why deferred:** found while writing `ResultExtensionTest` (improvement-plan task 9a, `core/domain`).
Both the deletion and the null-handling fix are production changes to a `commonMain` utility, and the
surgical-changes rule says to record unrelated dead code rather than remove it. Decide first whether
`mapResult` is meant to have callers; if not, deleting it resolves both halves at once.

**Resolved (2026-08-07):** re-confirmed zero call sites (still only the declaration itself). Deleted
`mapResult` from `ResultExtension.kt` and its six tests from `ResultExtensionTest.kt` (the `region
mapResult` block plus the cross-function `resultOf feeding mapResult carries a failure through both`
test), along with the now-unused `assertNull`/`assertIs` imports. `resultOf` itself is untouched.
`:core:domain:jvmTest`, the full `./gradlew jvmTest`, `ktlintCheck` and `:koverVerify` all green — one
`uikit:jvmTest` Skiko `ComposeTimeoutException` flake appeared on the first full run and reproduced on
a clean stashed tree with no changes present, then passed on rerun, confirming it predates and is
unrelated to this change.

## 21. `SprintPagingSource` is dead code, and it is invisible to Kover

**Where:** `feature/sprint/data/src/commonMain/kotlin/com/grappim/taigamobile/feature/sprint/data/SprintPagingSource.kt`
(41 lines).

**Evidence:** `grep -rn "SprintPagingSource" --include=*.kt --include=*.kts . | grep -v /build/`
returns **only the class declaration itself** — zero construction sites, zero DI registrations
(2026-08-05). Sprint paging is served by `SprintRemoteMediator` + `SprintDao.pagingSource(...)`
instead; `SprintsRepositoryImpl.getSprintsPaging` builds its `Pager` from the Room DAO, not from this
`PagingSource`.

**Why it went unnoticed:** the root `kover` `excludes` block drops `**.*PagingSource`, so the class
does not appear in `report.xml` at all — not as 0 %, not as anything. A dead class that is also
excluded is doubly invisible: neither the coverage report nor a missed-branch ranking can surface it.
That is the general lesson worth keeping, and it is the same shape as
[#10](#10-the-plugin-and-module-exclusion-patterns-hide-real-logic-in-coreapi): **grep the module for
classes absent from the report before concluding the report covers the module.**

**Consequence:** none at runtime — it is unreachable. It is ~40 lines of maintenance surface that
looks load-bearing, and it duplicates the mediator's paging logic with *different* behaviour (it
returns `LoadResult.Error` via `defaultTryCatch` and computes `nextKey` itself), so a future edit
could plausibly be made to the wrong one.

**Why deferred:** found while writing `SprintRemoteMediatorTest` (improvement-plan task 9a,
`feature/sprint/data`). Deleting it is a production change unrelated to that task's diff; the
surgical-changes rule says to record it. Check `WorkItemPagingSource` and any other `*PagingSource`
for the same condition when acting on this — task 9b (`WorkItemRemoteMediator`) is the natural moment.

**Resolved (2026-08-07):** re-confirmed zero construction/DI sites, then deleted the file. It was a
plain class, not `@Single`-annotated, so `SprintDataModule`'s `@ComponentScan` was never picking it up
— no DI wiring to touch. `WorkItemPagingSource` was not checked against the same condition in this
session; that check is still open if anyone wants it. `./gradlew jvmTest`, `ktlintCheck` and
`:koverVerify` all green.

## 22. `EpicShortInfoDTO` is built by hand in three test files; no `:testing` factory exists

**Where:** `feature/workitem/mapper/src/commonTest/…/WorkItemMapperTest.kt:108,114` (inline),
`feature/workitem/mapper/src/commonTest/…/UserStoryShortInfoMapperTest.kt:82` (private
`createEpicShortInfoDTO()` helper), and now
`feature/userstories/mapper/src/commonTest/…/UserStoryMapperTest.kt` (private `getEpicShortInfoDTO()`).

**Evidence:** `grep -rn "EpicShortInfoDTO" testing/src/` returns nothing (2026-08-05) — every other
DTO of this shape has a factory in `:testing/models`. It is a four-field `@Serializable data class`.

**Related, and the more useful half:** `getWorkItemResponseDTO()` hard-codes `epics = null`
(`testing/src/commonMain/…/models/WorkItemFakes.kt:36`). That default is why
`UserStoryMapper.epicsToDomain`'s entire body sat at LINE 0/6 — no test could reach it without a
`.copy(epics = …)`. Check the factory's other hard-coded `null`s (`userStoryExtraInfo`,
`dueDateStatusDTO`, `fromTaskRef`) for the same effect when a row's LINE gap looks unexplained.

**Why deferred:** found while closing improvement-plan task 9a's `feature/userstories/mapper` row.
Adding the factory means editing `:testing`, which is the one edit correlated with `koverXmlReport`
flipping into its leaky mode and costing the session's comparable before/after pair (see CLAUDE.md,
Testing). Not worth that for a four-field data class on its own — fold it in when a session is
already touching `:testing` for another reason, and de-duplicate the three local copies then.

**Resolved (2026-08-07):** added `getEpicShortInfoDTO(id, title, ref, color)` to `:testing`
`WorkItemFakes.kt` (next to `getWorkItemResponseDTO`, whose `epics` field is what it feeds) and
switched all three call sites to it — `WorkItemMapperTest`'s two inline constructions (now
`getEpicShortInfoDTO(color = "#FF0000")` / `getEpicShortInfoDTO(color = "#00FF00")`),
`UserStoryShortInfoMapperTest`'s private `createEpicShortInfoDTO()`, and
`UserStoryMapperTest`'s private `getEpicShortInfoDTO()`. Left the `getWorkItemResponseDTO().epics =
null` default untouched — that half of the entry is about a *different* factory default and wasn't
part of this de-duplication. Removed the now-unused `EpicShortInfoDTO`/`getRandomLong`/
`getRandomString` imports each edit orphaned. `.claude/agents/testing.md`'s fake inventory updated.
`:feature:workitem:mapper:jvmTest`, `:feature:userstories:mapper:jvmTest`, the full `./gradlew
jvmTest` and `ktlintCheck` all green.

## 23. The coverage report counts Android-variant classes no test can reach

**Where:** root `build.gradle.kts` `kover { reports { filters { excludes` — what is *not* in it.

**Mechanism** (established in [the #8 investigation](issues/2026-08-07-kover-excludes-and-report-mode-flip.md),
finding 3): Kover's report task ends its file collection in `.existing()`
(`AbstractKoverReportTask.kt:85`), so a class is counted iff its compiler output is on disk. The root
aggregates each module's **total** variant, and `locateKotlinMultiplatformVariants`
(`KotlinMultiPlatformLocator.kt:32-84`) locates both the plain `jvm` target *and* the KMP Android
library target as JVM origins. Native targets are not located, so iOS classes never appear — but
Android ones do.

**Consequence:** the denominator depends on whether an Android build or a KSP re-run has happened
since the last `clean`, which is the entire observed 742 / 744 / 781 / 787 / 798 class-count spread.
Every class it adds is permanently 0 %, because CI runs `jvmTest` only and the repo has no Android
unit-test source set by design. Concrete example from a clean 2026-08-07 report:
`utils/formatter/decimal/DecimalFormatterModule_androidKt` at LINE 0/1, sitting beside its covered
`_jvmKt` twin. This is also the root of three separate CLAUDE.md warnings (`*_androidKt` rows are
dead weight; `StringPreference` is unreachable from `jvmTest`; Room `*_Impl` leaks) and of
[#17](#17-stringpreference-and-longpreferences-in-corestorage-are-dead-code).

**Why deferred:** this was option C of the #8 investigation and gregory chose option A. Excluding
those classes changes *what the project measures* at the same moment as the floor ratchet, and the two
should not land in one commit. #8's docs and floor work landed first precisely so this has a
trustworthy baseline to be measured against.

**When doing it:** there is **no DSL path to a JVM-only aggregated report** — checked. The root is not
a Kotlin project so it has no `jvm` variant, and `addWithDependencies("jvm", optional = true)` then
"will not be searched even in dependencies" (`KoverVariantConfig.kt:271`); `excludedSourceSets`
filters by *compilation* name (`JvmVariantArtifacts.kt:57-72`) and both targets' compilation is named
`main`. So the realistic implementation is a name/package denylist (`**.*_androidKt`, Room `*_Impl` /
`TaigaDB_Impl`, `core.storage.utils`) — which is the same brittleness
[#10](#10-the-plugin-and-module-exclusion-patterns-hide-real-logic-in-coreapi) complains about, and
that tension is the real decision to make. Re-tune the floor in the same commit, and keep
`docs/testing/kover-rank.py`'s lists in sync.

**Resolved (2026-08-08):** added two `excludes` entries to root `build.gradle.kts` — `classes("**.*_androidKt", "**.*_androidKt$*")`
and `packages(..., "com.grappim.taigamobile.core.storage.utils")` — and the matching `EXTRA_SUFFIXES`/`PACKAGES`
entries in `docs/testing/kover-rank.py`.

- **The Room `*_Impl`/`TaigaDB_Impl` half needed no new pattern.** Checked the compiled output directly
  (`find . -name "*_Impl.class"` under both `classes/kotlin/android` and `classes/kotlin/jvm`) —
  `TaigaDB_Impl`/`ProjectDao_Impl`/`SprintDao_Impl`/`WorkItemDao_Impl` all exist on disk for both
  targets, but they're already inside the `core.storage.db`/`core.storage.db.dao` packages the
  existing excludes cover (confirmed prefix-matching works, per [#8](#8-kovers-excludes-are-applied-partially-and-differently-by-koverxmlreport-and-koververify)).
  Zero `*_Impl` classes appear in a `koverXmlReport` run.
- **The `*_androidKt` half is real**: a clean `./gradlew clean jvmTest koverXmlReport` (761 classes,
  0 leaks) showed exactly 8 classes matching `**.*_androidKt`, all at 0 % on every counter —
  `PlatformNetworkErrorMapper_androidKt` (BRANCH 0/14, LINE 0/10 — CLAUDE.md's own worked example of
  this exact shape), `GithubOAuthWebViewDialog_androidKt` (0/8, 0/15), `OpenByDefaultSettingsButton_androidKt`
  (0/6, 0/13), and five smaller ones. `core.storage.utils` contributed `StringPreference`
  (0/2, 0/10) and its `Kt` facade (0/0, 0/2) — the class [#17](#17-stringpreference-and-longpreferences-in-corestorage-are-dead-code)
  restored as live-but-Android-only code.
- **Verified in isolation with `kover-diff.py`** against the before/after pair: package-level, exactly
  the 5 packages containing those classes had their denominators shrink (`core.domain`,
  `feature.login.ui`, `feature.settings.ui.user`, `utils.formatter.datetime`,
  `utils.formatter.decimal`) plus `core.storage.utils` dropping out of the key set entirely.
  Class-level, exactly the 10 targeted classes left the key set and nothing else — no `covered` count
  changed anywhere, confirming the change is a pure denominator trim.
- **New reading, same invocation** (`:koverVerify` with both `minValue`s temporarily at 99, per
  CLAUDE.md's method): **LINE 95.481400 %, BRANCH 81.386300 %**, up from the pre-#23 94.9199 %/80.2198 %
  — a 0.56-point LINE rise and a 1.17-point BRANCH rise, matching the relative sizes of what was
  removed (46 missed LINE / 28 missed BRANCH from the `_androidKt` classes vs. 12 missed LINE / 2
  missed BRANCH from `core.storage.utils`). Raised the floor to **line 92 (unchanged — already ~3.5
  points of margin) / branch 78 (+1, keeping the same ~3-point margin convention)** — not a full
  ~3-points-under-95.48/81.39 reset, since the line side didn't move enough to justify a bump and the
  point is a ratchet, not a re-target.
- **What this does *not* close**: androidMain-only classes with unique names that don't end in
  `_androidKt` — e.g. `AndroidDecimalFormatter` (`utils/formatter/decimal`, BRANCH 0/0, LINE 0/5) —
  are still counted and still permanently 0 %. They're individually named rather than a
  pattern-matchable shape, so denylisting them one at a time would be the same brittleness
  [#10](#10-the-plugin-and-module-exclusion-patterns-hide-real-logic-in-coreapi) already warns about,
  for a residual on the order of single-digit lines per class. Left alone; re-open only if the residual
  grows enough to matter. `./gradlew jvmTest`, `ktlintCheck` and `:koverVerify` all green.

## 24. `KoinGraphTest` and the live-Taiga integration tests collide on the JVM `DataStore` file, order-dependently

**Where:** `composeApp/src/jvmTest/kotlin/com/grappim/taigamobile/di/KoinGraphTest.kt` (line 95) and
`LiveTaigaSession.kt` (line 43) — both call `koinApplication<KoinApp> { ... }.koin` in the same test
JVM process, and neither closes the `Koin` instance it builds.

**Mechanism:** `StorageModule.jvm.kt`'s DataStores read/write fixed paths under `java.io.tmpdir`
(documented in CLAUDE.md's Testing section: "only one `koinApplication<KoinApp>` per test JVM process
may touch the JVM `DataStore` files"). `LiveTaigaSession.kt`'s `sharedSession` works around this
*among the live-Taiga tests themselves* by memoizing one shared graph behind a `Lazy`. It does not
account for `KoinGraphTest`, which builds a *second*, never-closed `koinApplication` in the same
process. Gradle runs all `di` package test classes in one JVM by default, and JUnit's execution order
across classes is not alphabetical or otherwise guaranteed — so which of the two `koinApplication`
calls happens first varies between runs.

- **If a live-Taiga test builds its graph first:** `KoinGraphTest` resolves `LoginViewModel` and
  `SettingsUserScreenViewModel` — both of which touch the storage DataStore during construction — and
  their constructor exceptions land in `KoinGraphTest`'s tolerated `constructionFailures` bucket
  (only `NoDefinitionFoundException` fails that test). This is the case Task 2 of
  [docs/testing/integration-tests-plan.md](testing/integration-tests-plan.md) documented and
  confirmed passing.
- **If `KoinGraphTest` runs first:** the reverse was never checked. `KoinGraphTest`'s own
  `koinApplication` touches the DataStore first and is never closed; when `LiveTaigaSession`'s
  `sharedSession` then tries to build *its* `koinApplication`, the `IllegalStateException` (multiple
  DataStores active for the same file) surfaces inside `liveTaigaSessionOrSkip()`'s own
  `assertTrue(result.isSuccess, ...)` — which is not tolerated, so every live-Taiga test in the run
  fails with "login failed: ... multiple DataStores active".

**Reproduced 2026-08-08** while adding `UsersApiIntegrationTest` (task 3 of the integration-tests
plan): `./gradlew :composeApp:jvmTest --tests "com.grappim.taigamobile.di.*" --rerun` with the three
`TAIGA_INTEGRATION_*` env vars set failed all three live-Taiga tests (`KoinGraphTest` ran first and
passed); the identical env vars with `--tests` limited to just the three `*IntegrationTest` classes
(excluding `KoinGraphTest`) passed all three. Not caused by the new test specifically — any of the
three live-Taiga tests fails the same way whenever `KoinGraphTest` happens to go first.

**Not fixed here** — out of scope for a single-module read-test task, and the fix (closing
`KoinGraphTest`'s `Koin` instance in an `@AfterTest`, or making `LiveTaigaSession` detect and reuse
an already-open graph) touches shared test infrastructure both files rely on. Revisit if a future
integration-test session hits it again, or when task 3's sweep is otherwise complete: run the full
`com.grappim.taigamobile.di.*` pattern a few times in a row to see how often the unfavorable order
actually occurs before deciding whether it is worth fixing.

**Still not fixed (re-verified 2026-08-09):** neither `KoinGraphTest.kt` nor `LiveTaigaSession.kt` has
changed since this was written — grepped both for `.close()`, found none. Re-ran
`./gradlew :composeApp:jvmTest --tests "com.grappim.taigamobile.di.*" --rerun` against the live local
instance three times in a row: all three reproduced the favorable-order case exactly as described
(`LoginViewModel`/`SettingsUserScreenViewModel` throw the "multiple DataStores active" exception
during `KoinGraphTest`'s construction sweep, tolerated, `KoinGraphTest` passes). The unfavorable case
was not re-triggered — with the current class set, `FiltersApiIntegrationTest` and
`HistoryApiIntegrationTest` both sort alphabetically before `KoinGraphTest`, and Gradle's test
execution in this environment ran in alphabetical order all three times, so the shared session is
always built first here. That is incidental to the current file names, not a fix — nothing prevents a
future test class (or a different execution order) from landing before `KoinGraphTest` and
triggering the unfavorable path described above. Mechanism confirmed live; still unfixed.

**Resolved (2026-08-12):** first attempt — closing `KoinGraphTest`'s `Koin` instance in an
`@AfterTest` — was tried and **did not work**: `Koin.close()` tears down the instance registry but
never cancels the `CoroutineScope` `PreferenceDataStoreFactory.createWithPath` builds internally
(`StorageModule.kt:36`, no `scope` param passed), and it is that scope's liveness the JVM DataStore's
"multiple active files" guard actually tracks — confirmed by forcing `KoinGraphTest` to run before
`LoginIntegrationTest` (`--tests` limited to just those two) five times in a row with the close-based
fix in place: `LoginIntegrationTest` still failed 3/5 times with the identical "multiple DataStores
active" error.

**Actual fix:** stopped building two graphs. Added `SharedTestKoinGraph.kt`
(`composeApp/src/jvmTest/.../di/`) exposing one `internal val sharedTestKoinGraph: Koin by lazy { ... }`;
both `KoinGraphTest` and `LiveTaigaSession.kt`'s `sharedSession` now resolve the graph through it
instead of each calling `koinApplication<KoinApp>` directly. With only one graph ever built per test
JVM, there is nothing left to collide regardless of which test class Gradle happens to run first.
Verified by running `--tests "com.grappim.taigamobile.di.KoinGraphTest" --tests
"com.grappim.taigamobile.di.LoginIntegrationTest" --rerun` six times in a row (all passed, `KoinGraphTest`
went first every time in this environment) and the full `com.grappim.taigamobile.di.*` pattern three
times (all fourteen tests green each time) against the local Taiga instance. Full `./gradlew jvmTest`
and `ktlintJvmTestSourceSetCheck` both green (no live env vars needed for the non-integration suite).

## 25. `FiltersStorageImplTest.resetFilters clears every section` is flaky under a full `jvmTest` run

**Where:** `core/storage/src/jvmTest/kotlin/com/grappim/taigamobile/core/storage/FiltersStorageImplTest.kt:158`
(the `resetFilters clears every section` test, line 165 is the `awaitItem()` that times out).

**Symptom:** `app.cash.turbine.TurbineAssertionError: No value produced in 3s` — a Turbine
`awaitItem()` on the filters flow times out waiting for the post-reset emission.

**Reproduced 2026-08-08** while adding `TasksApiIntegrationTest` (task 3 of
[docs/testing/integration-tests-plan.md](testing/integration-tests-plan.md)): `./gradlew jvmTest`
failed on this test twice in a row, including on a clean `git stash -u` tree at the last committed
commit (`e20a4119`) — so it is unrelated to the new test and pre-existing. Passes reliably when run
in isolation (`./gradlew :core:storage:jvmTest --tests
"com.grappim.taigamobile.core.storage.FiltersStorageImplTest"`), which points at timing/scheduling
sensitivity specific to running inside the full multi-module `jvmTest` invocation rather than a bug
in the test's assertions themselves.

**Resolved (2026-08-08):** root cause was a dispatcher mismatch, not a race in `resetFilters` itself.
`FiltersStorageImpl`'s own `scope` is built from `Dispatchers.Main` (overridden to
`MainDispatcherRule`'s `UnconfinedTestDispatcher` in tests), but the test's `DataStore` was built by
`createTestDataStore` with no explicit scope — `PreferenceDataStoreFactory.createWithPath` then
defaults to a real `Dispatchers.IO`-backed `CoroutineScope`. So the DataStore's internal actor (the
coroutine that actually performs the file write and republishes `dataStore.data`) ran on the real IO
thread pool, decoupled from the test dispatcher, and Turbine's `awaitItem()` had to real-wall-clock-wait
for it — which occasionally exceeded 3s once a full `jvmTest` run had many modules' test JVMs
contending for that thread pool. `TrustedCertStorageImplTest` never hit this despite also using a real
DataStore, because `TrustedCertStorageImpl` has no such internal scope — every write is a plain
`suspend fun` the test directly awaits, so however long the real I/O takes, the test just suspends for
it with no separate timeout in the mix.

Fix: `createTestDataStore` (`TestDataStore.kt`) now takes an optional `scope` parameter (default
unchanged — a real `Dispatchers.IO`-backed scope, so the other three callers are unaffected).
`FiltersStorageImplTest.setup()` passes `CoroutineScope(Dispatchers.Main + SupervisorJob())` — the
same dispatcher instance `MainDispatcherRule` installs — so the whole write -> DataStore actor -> flow
emission chain runs on one deterministic, eagerly-executing test dispatcher instead of spanning into
the real thread pool. Verified with 8 consecutive full `./gradlew jvmTest --rerun` runs: zero failures
in `FiltersStorageImplTest` across all 8 (one run failed on an unrelated, separately pre-existing flake
in `feature/wiki/ui`'s `WikiPageViewModelTest`, logged separately as [#26](#26-wikipageviewmodeltestonattachmentadd-failure-updates-state-with-error-is-flaky-under-a-full-jvmtest-run)).
`ktlintCheck` green.

## 26. `WikiPageViewModelTest.onAttachmentAdd failure updates state with error` is flaky under a full `jvmTest` run

**RESOLVED 2026-08-08 — the flaky test was deleted, not fixed.** See below.

**Where it was:** `feature/wiki/ui/src/commonTest/kotlin/com/grappim/taigamobile/feature/wiki/ui/page/details/WikiPageViewModelTest.kt:282-295`.

**Symptom:** same shape as [#25](#25-filtersstorageimpltestresetfilters-clears-every-section-is-flaky-under-a-full-jvmtest-run)
was before its fix — `app.cash.turbine.TurbineAssertionError: No value produced in 3s` on one of the
three sequential `awaitItem()` calls in the `sut.attachmentsState.test { ... }` block.

**Root cause found 2026-08-08 (a session after the note below was written):** the earlier
hypothesis ("no real I/O, whatever is stealing wall-clock time is unidentified") was wrong. The test
calls `onAttachmentAdd(createTestPlatformFile(...))`, which goes through
`WorkItemAttachmentsDelegateImpl.handleAddAttachment` → `file.readBytes()` —
`io.github.vinceglb.filekit`'s JVM implementation, which is hardcoded to
`withContext(Dispatchers.IO) { ... }` internally (confirmed by reading the library's own sources).
That's a real background thread outside the `UnconfinedTestDispatcher` set up by
`MainDispatcherRule`, racing Turbine's real-wall-clock timeout. Reproduced a failure even at a 15s
Turbine timeout (5x the default) under a deliberately heavy 6-module-parallel local run, which ruled
out "just raise the timeout" as a real fix — it only lowers the odds, it doesn't remove the race.
The same shape exists in `UserStoryDetailsViewModelTest`, `TaskDetailsViewModelTest`,
`EpicDetailsViewModelTest` and `IssueDetailsViewModelTest` (10 tests total across the 5 features that
mix in `WorkItemAttachmentsDelegate`), though only the Wiki one had actually been observed flaking.

**Fix considered and rejected:** threading a fakeable `readFileBytes` seam through
`WorkItemAttachmentsDelegateImpl` and the 5 `@KoinViewModel` classes that construct it (verified safe
with Koin via bytecode inspection — a defaulted, non-injectable constructor param is correctly
skipped by the compiler plugin). Rejected on explicit direction: production code should not be
shaped by test needs — if a path can't be tested deterministically without touching production code,
remove the test rather than add a seam for it.

**Resolution (2026-08-08):** deleted all 10 real-IO-racing tests (the two `onAttachmentAdd` tests in
each of the 5 ViewModels' test files) along with their now-unused `createTestPlatformFile`/
`getAttachment` imports. The behaviour they exercised — `handleAddAttachment`'s success/failure
branches, including a real `file.readBytes()` call — remains covered deterministically by
`WorkItemAttachmentsDelegateImplTest`, which calls the delegate directly under `runTest` with no
`viewModelScope.launch` and no Turbine, so it never races real time. Each ViewModel still keeps its
`onAttachmentAdd with a null file` test, which needs no real I/O. `:koverVerify` still passes after
the removal (checked the same session). No production file was touched.

## 27. `ExpandableMarkdownTextTest.longTextShowsExpandButtonAndTogglesOnClick` is flaky under a full `jvmTest` run

**Where:** `uikit/src/jvmTest/kotlin/com/grappim/taigamobile/uikit/widgets/text/ExpandableMarkdownTextTest.kt:29-46`.

**Symptom:** `androidx.compose.ui.test.ComposeTimeoutException: Condition still not satisfied after
1000 ms` on the `waitUntil { onAllNodesWithText("Show more")... }` call at line 40, which the test's
own comment already flags as timing-sensitive (`onSizeChanged`'s layout update landing a frame after
initial composition).

**Different mechanism from [#25](#25-filtersstorageimpltestresetfilters-clears-every-section-is-flaky-under-a-full-jvmtest-run)
and [#26](#26-wikipageviewmodeltestonattachmentadd-failure-updates-state-with-error-is-flaky-under-a-full-jvmtest-run)**
— those are coroutine-dispatcher races in ViewModel tests; this is a Skiko `ComposeUiTest` real-clock
wait racing the Compose layout pass under a loaded multi-module `jvmTest` run. `runComposeUiTest`'s
`waitUntil` has a real (not virtual) 1000ms default timeout, which a busy CI/dev machine running many
modules' tests concurrently can exceed even though the condition is eventually satisfied.

**Observed 2026-08-08** as a single failure in one `./gradlew jvmTest --rerun` (composeApp's
`FiltersApiIntegrationTest` session); passed reliably run alone
(`./gradlew :uikit:jvmTest --tests "*ExpandableMarkdownTextTest*" --rerun`) and a subsequent full
`./gradlew jvmTest --rerun` was green. Not investigated further, not fixed — noted in passing while
verifying an unrelated change. If it recurs, the fix is likely a longer explicit timeout on that one
`waitUntil` call, not a dispatcher change (there is no coroutine-test scope here to fix).

**Resolved (2026-08-13):** applied exactly the fix sketched above — widened the flaky call from the
implicit 1000ms default to `waitUntil(timeoutMillis = 5_000) { ... }`
(`ExpandableMarkdownTextTest.kt:40`), with a comment pointing at this entry. No dispatcher/production
change; this is a wall-clock timeout on a real-clock Skiko wait, not a coroutine race, so widening it
is the correct fix rather than a band-aid. `:uikit:jvmTest --tests "*ExpandableMarkdownTextTest*"`,
`:uikit:ktlintCheck` and the full `./gradlew jvmTest` all green.

## 28. `CLAUDE.md` has grown too big; split the Kover ranking heuristics out into their own doc

**What:** `CLAUDE.md` is 717 lines (checked 2026-08-09). The `## Testing` section alone is lines
197–584 — 387 lines, over half the file — and almost all of that is the accumulated
missed-branch/missed-line ranking heuristics from the closed coverage-sweep work (the `mb`/`cb`
signature catalogue, the `kover-rank.py`/`kover-diff.py` usage notes, the `*_androidKt`/`logcat`/
`onCleared`/generated-code unreachability catalogue). That material is reference documentation for
*running a future coverage sweep*, not a day-to-day coding convention — it's read rarely, and its
bulk pushes the genuinely load-bearing conventions (the `XApi` interface/impl split, the
failure-path testing convention, the integration-test pattern, the `jvmTest`-vs-`src/test`
distinction) further down the file than they should be.

**Not fixed now:** out of scope for the integration-testing session that noticed it; splitting a
717-line file correctly (deciding what's a "convention CLAUDE.md should keep" vs. "sweep-specific
reference material") deserves its own focused pass, not a rushed edit bundled into an unrelated
diff.

**Suggested shape for the split** (not binding — re-evaluate when actually doing this):
- Move the Kover ranking/heuristics catalogue (roughly from "Qualify the task as `:koverVerify`"
  through the end of the `## Testing` section, i.e. most of lines ~300–584) into a new doc, e.g.
  `docs/testing/kover-coverage-heuristics.md`, and leave a one-line pointer in `CLAUDE.md`'s Testing
  section ("For missed-branch/missed-line ranking heuristics when running a coverage sweep, see
  [...]").
- Keep in `CLAUDE.md` itself: the `jvmTest`/`src/test` rule, the coverage-floor-is-a-ratchet rule,
  the `XApi` interface/impl convention, the failure-path testing convention, the `expect`/`actual`
  and integration-test-against-a-live-server conventions, and the `Skills & Agents` pointer to the
  **testing** subagent.
- Re-check line counts after the move and confirm nothing in `docs/testing/survey.md` /
  `improvement-plan.md` / `deferred.md` cross-references the moved content by its old location.

**To do on:** `test/live-taiga-login-integration` (gregory, 2026-08-09) — do this as its own commit
on the current branch, not bundled with an unrelated task's diff.

**Resolved (2026-08-09):** followed the suggested shape almost exactly. Moved the whole traps/
heuristics bullet list (old `CLAUDE.md:231-506`, the `koverXmlReport`-vs-`koverVerify` catalogue and
the `mb`/`cb` signature guide) plus the adjoining "Qualify the task as `:koverVerify`" note
(old `:508-509`) into a new [docs/testing/kover-coverage-heuristics.md](testing/kover-coverage-heuristics.md),
279 lines, with a short header explaining what it's for and pointing back to `CLAUDE.md`. Left the
ratchet rule itself (line/branch bounds, "raise it never lower it") in `CLAUDE.md` and replaced the
bullet list with a one-line pointer to the new doc. Everything else in the `## Testing` section —
the `jvmTest`/`src/test` rule, `ktlintCheck` gotcha, `XApi` convention, failure-path convention,
`expect`/`actual` and integration-test conventions, `DataStore` single-instance rule, env-var
caching — was untouched; verified with `diff` that the file is byte-identical before line 227 and
after the removed span. `CLAUDE.md` is now 440 lines (was 717). Checked `docs/testing/survey.md`,
`improvement-plan.md` and `deferred.md` for references to the moved content by line number or quoted
anchor text — none exist, so no cross-reference updates were needed. Docs-only change; no build/test
commands to run.

---

## 29. Login screen's server-URL regex rejects bare `localhost`

**Where:** `feature/login/ui/src/commonMain/kotlin/com/grappim/taigamobile/feature/login/ui/LoginViewModel.kt:33`

```kotlin
private const val SERVER_REGEX = """(http|https)://([\w\d-]+\.)+[\w\d-]+(:\d+)?(/\w+)*/?"""
```

**What happens:** the `([\w\d-]+\.)+` group requires at least one dot-separated label before the
final hostname segment, i.e. it demands a real FQDN (`api.taiga.io`, `example.com`). A single-label
host like `http://localhost:9000` fails `.matches(SERVER_REGEX)`, so `LoginViewModel.login()`
(`:109`) sets `isServerInputError = true` and the field renders red — the request is never sent, with
no error message beyond the red outline.

**Evidence:** found manually verifying [docs/desktop/linux-release-plan.md](desktop/linux-release-plan.md)
task 1 (moving desktop storage off `java.io.tmpdir`) — driving the real desktop app's login screen
against the local dev Taiga instance (`http://localhost:9000`, per this project's memory) via
`xdotool`. Typing `http://localhost:9000` produced the red-outlined field; switching to
`http://127.0.0.1:9000` (which does satisfy the regex — each dot-separated octet matches
`([\w\d-]+\.)+`) passed validation and logged in successfully.

**Consequence:** cosmetic/dev-workflow only, not a production bug — no real Taiga deployment is
reachable at a bare single-label hostname. It only bites developers and self-hosters pointing the
app at `http://localhost:<port>` (a Docker-hosted instance, a reverse-proxied instance without a
registered domain, etc.), who have to remember to type `127.0.0.1` instead.

**Fix, if wanted:** loosen `SERVER_REGEX`'s host group to `([\w\d-]+\.)*[\w\d-]+`, allowing a
single-label host without a trailing dot. Widens what "valid" data can be sent to `login()` but
doesn't change any *behavior* for currently-valid inputs — worth a quick check that no other code
(e.g. cert-pinning, `HostSelectionPlugin`) assumes a dotted hostname.

**Why deferred:** unrelated to the storage-path task in progress; a validation-regex change belongs
in its own diff.

**Resolved (2026-08-12):** applied exactly the fix above —
`LoginViewModel.kt:33`'s `SERVER_REGEX` host group changed from `([\w\d-]+\.)+[\w\d-]+` to
`([\w\d-]+\.)*[\w\d-]+`. Checked `HostSelectionPlugin.kt` (the only other place a server URL flows
through): it builds a Ktor `Url(baseUrl)` and copies `.host`/`.port`/`.protocol` onto the outgoing
request — no dotted-hostname assumption, so widening the regex changes nothing there. Added
`LoginViewModelTest.\`on validateAuthData with bare localhost server should not set server error\``
(`https://localhost:9000`) alongside the existing `10.0.2.2`-style cases.
`:feature:login:ui:jvmTest`, `:feature:login:ui:ktlintCheck` and the full `./gradlew jvmTest` all
green.

## 30. `CrashReporter.recordException`/`.log` are unreachable on every non-Android platform

**Where:** `core/crash-api/src/commonMain/kotlin/com/grappim/taigamobile/core/crashapi/CrashReporter.kt`
defines the interface; `composeApp/src/jvmMain/.../data/CrashReporterImpl.jvm.kt` and
`composeApp/src/iosMain/.../data/CrashReporterImpl.ios.kt` are both pure no-op stubs.

**What happens:** the only call site for `recordException()` anywhere in the codebase is
`androidApp/src/main/kotlin/com/grappim/taigamobile/data/CrashlyticsTree.kt` — a Timber `Tree` that
forwards `Timber.e(throwable)` calls to `crashReporter.recordException(t)`. Timber itself is
Android-only (per CLAUDE.md's Logging table), so this `Tree` is never installed on JVM/iOS. Nothing
else in the app calls `CrashReporter.recordException()` or `.log()` directly. Net effect: even if
the JVM/iOS stubs were implemented for real, there is currently no code path that would ever invoke
them — the interface is fully wired for Android only.

**Evidence:** found while scoping [docs/desktop/linux-release-plan.md](desktop/linux-release-plan.md)
task 5 (installing a real logger backend on desktop), which explicitly asked whether
`CrashReporterImpl.jvm.kt` should stop being a stub in the same pass. `grep -rn
"\.recordException("` across the repo returned exactly one non-test call site, confirming this
rather than assuming it.

**Consequence:** no observable bug today (nothing is silently dropped that was ever going to fire),
but it means "wire up desktop crash reporting" is a bigger task than filling in the two stub
methods — it also needs a JVM/iOS equivalent of the Timber-to-`CrashReporter` bridge (e.g. a global
uncaught-exception handler, or a `logcat` call site added directly at error sites) before the stubs
would ever run.

**Why deferred:** out of scope for task 5, which is specifically about the `logcat`/`TaigaLogger`
file-logging path, not crash reporting — confirmed via the call-site grep rather than left as a
guess, then left alone per the task's own scope boundary.

**Resolved (2026-08-14):** scoped down deliberately rather than building a fake crash-reporting
backend — there is no Crashlytics-equivalent service on JVM/iOS to report to, and inventing one
(e.g. wiring in Sentry) is a product decision, not something to do unilaterally while closing a
revisit item. `CrashReporterImpl.jvm.kt`/`.ios.kt` stay no-op stubs; each now carries a one-line
comment explaining why, so this doesn't get re-flagged as dead code.

The actual bug fixed: neither platform's entry point installed a global uncaught-exception handler,
so an exception escaping to the top level was invisible in `taigamobile.log`/`NSLog` — it just
printed to stderr (JVM) or crashed silently (iOS) with nothing captured. Added:
- JVM: `Thread.setDefaultUncaughtExceptionHandler { }` in `TaigaMobileDesktop.kt`'s `main()`,
  right after `FileLogger.install(...)`, logging via `logcat(LogPriority.ERROR, throwable = e)`.
- iOS: `kotlin.native.setUnhandledExceptionHook` (`@ExperimentalNativeApi`, confirmed present in
  the 2.4.10 Kotlin/Native stdlib via `strings` on the cached `.knm` klib — `package_kotlin.native`)
  in `main.ios.kt`, right after `NSLogLogger.install()`.

Verified: `:composeApp:jvmTest` and `:composeApp:ktlintCheck` green; `:composeApp:jvmTest` also runs
`KoinGraphTest` clean (no DI wiring broken by the new imports).
`:composeApp:compileKotlinIosSimulatorArm64 --rerun-tasks` compiles clean, confirming
`setUnhandledExceptionHook` resolves and the opt-in is correctly annotated.

## 31. Unused duplicate `ConnectivityManagerNetworkMonitor` in `androidApp`

**Where:** `androidApp/src/main/kotlin/com/grappim/taigamobile/data/ConnectivityManagerNetworkMonitor.kt`

**What happens:** this is a second, `@Single`-annotated connectivity monitor, separate from the one
actually wired to the app's `NetworkMonitor` interface
(`core/storage/src/androidMain/.../network/NetworkMonitorImpl.kt`, bound via `@Single(binds =
[NetworkMonitor::class])`). It duplicates the same `ConnectivityManager.NetworkCallback` logic —
`isOnline: Boolean` (point-in-time check) plus `isOnlineFlow: Flow<Boolean>` (callback-based) — but
implements neither the `NetworkMonitor` interface nor binds to it, so nothing in the app can obtain
it as `NetworkMonitor` even though Koin still constructs it as its own concrete-type single.

**Evidence:** `grep -rln "ConnectivityManagerNetworkMonitor" --include=*.kt .` returns only the one
declaration file — no injection site, no reference anywhere else in the repo.

**Consequence:** dead weight in the Android DI graph (one extra `@Single` Koin has to construct and
register, one extra `ConnectivityManager.NetworkCallback` registration if it's ever actually
resolved) and a trap for the next reader trying to find "the" network monitor — two candidates exist
with overlapping responsibility and only one is real.

**Why deferred:** found while checking `@param:IoDispatcher` usage patterns for
[docs/desktop/linux-release-plan.md](desktop/linux-release-plan.md) task 9 (JVM connectivity
detection) — unrelated to that task's `core/storage` `jvmMain` scope, and deleting an
`androidApp`-only file is a separate, single-purpose diff.

**Fix, if wanted:** delete the file. Confirm first that Koin's `@ComponentScan` in `AndroidModule`
(scans `com.grappim.taigamobile.data`) doesn't have some other reflective dependency on it existing —
unlikely given zero references, but worth a `:androidApp:assembleGplayDebug` after removal to be sure.

**Resolved (2026-08-12):** deleted the file. `grep -rln "ConnectivityManagerNetworkMonitor"` confirmed
zero remaining references before removal. `./gradlew :androidApp:assembleGplayDebug -PgplayBuild`
green, so `AndroidModule`'s `@ComponentScan` had no other dependency on it.

---

## 32. No warning when the configured server URL is `http://` despite the bearer token being sent over it

**Where:** `androidApp/src/main/AndroidManifest.xml:20` (`android:usesCleartextTraffic="true"`, no
`android:networkSecurityConfig` scoping it to specific hosts) plus
`core/api/src/commonMain/kotlin/com/grappim/taigamobile/core/api/AuthHeaderPlugin.kt:31-35`, which
attaches the stored bearer token to every outgoing request via `request.headers[AUTHORIZATION] =
generateBearerToken(token)` with no check of `request.url.protocol`.

**What happens:** cleartext is permitted app-wide (no `network_security_config.xml` restricting it to
particular domains), and the token-attaching plugin doesn't distinguish `http://` from `https://`. So
a user who points the app at a plain-HTTP self-hosted Taiga instance sends the session bearer token
over the wire in the clear on every request. `LoginViewModel` does show a one-time "Unencrypted
connection" confirmation (`login_alert_title`/`login_alert_text`) before the *first* credential
submission when `server.startsWith(ApiConstants.HTTP_SCHEME)`
(`feature/login/ui/src/commonMain/kotlin/.../LoginViewModel.kt:122-127,135-140`) — found during the
MASVS-AUTH review (task 3) — so the password send is a choice, not silent. Every request *after* that
one dialog (including every subsequent bearer-token-bearing request via `AuthHeaderPlugin`, and every
silent background token refresh) still has no equivalent warning, which is the gap this entry tracks.

**Evidence:** found during the MASVS-NETWORK review (`docs/security/masvs-review-plan.md` task 2).
`grep -n "networkSecurityConfig" androidApp/src/main/AndroidManifest.xml` returns nothing;
`AuthHeaderPlugin.kt` has no `URLProtocol` check anywhere in its `HttpSend.intercept` block.

**Consequence:** not a MASVS finding by itself — cleartext is an accepted deviation for self-hosted
LAN instances (`docs/security/masvs.md`, MASVS-NETWORK-1) — but it's a real, low-cost UX/security
improvement: warn the user once per session (not just once at login) that ongoing traffic, including
the bearer token, is unencrypted.

**Why deferred:** the MASVS review task's scope is recording the register, not shipping UI changes;
adding a warning dialog/snackbar to the server-setup flow is a small but distinct diff.

**Fix, if wanted:** on saving/validating the server URL (wherever that validation already lives for
the `localhost` regex issue in #29), branch on `URLProtocol` and show a one-time warning when it's
`http`. Small, self-contained.

**Resolved (2026-08-12) — took a different fix than the one sketched above.** The suggested fix
would have been a no-op: the server URL is only ever set in one place (`LoginViewModel`), which
already has this exact one-time dialog, so there was nowhere else to add it. The actual gap is that
the warning is a single blink-and-you-missed-it moment with no ongoing indicator for the rest of a
long-lived session (including every silent background token refresh through `AuthHeaderPlugin`).
Added a persistent indicator instead: `Settings → User` already renders the plain-text server URL
(`SettingsUserScreen.kt`, sourced from `ServerStorage.server`), so it gained a small warning row
(`Icons.Default.Warning` + `settings_unencrypted_connection_warning` string, both tinted
`MaterialTheme.colorScheme.error`) shown whenever `serverUrl.startsWith(ApiConstants.HTTP_SCHEME)`.
`SettingsUserScreenState` gained `isUnencryptedConnection: Boolean`, computed once in
`SettingsUserScreenViewModel`'s constructor-time state (not async — it's derived from the same
`ServerStorage.server` already read synchronously for `serverUrl`, unlike `canSeeAttributes` which
needs a network round trip). Added two `SettingsUserScreenViewModelTest` cases (http → true, https →
false) and a new `SettingsUserScreenTest` (Compose UI test, `feature/settings/ui/src/jvmTest/`)
asserting the row's visibility via a `testTag` — the icon itself stays `contentDescription = null`
since the adjacent text already carries the meaning for accessibility. Full `./gradlew jvmTest`,
`ktlintCheck` and `:koverVerify` all green; `:androidApp:assembleGplayDebug -PgplayBuild` too.

---

## 33. `TrustedCertificatesScreen` is reachable but permanently inert on iOS

**Where:** `core/api/src/iosMain/kotlin/com/grappim/taigamobile/core/api/PlatformHttpClientEngine.kt:7`
— `actual fun createPlatformHttpClientEngine(trustedCertStorage: TrustedCertStorage): HttpClientEngine
= Darwin.create()` ignores the `trustedCertStorage` parameter entirely; there is no iOS equivalent of
Android/JVM's `CompositeTrustManager`. The settings UI that lists/revokes trusted certificates
(`feature/settings/ui/src/commonMain/kotlin/.../trustedcerts/TrustedCertificatesScreen.kt`) lives in
`commonMain`, so it's reachable on iOS too.

**What happens:** nothing on iOS ever writes to `TrustedCertStorage` (only `CompositeTrustManager`'s
TOFU flow does that, and it doesn't exist on the Darwin engine), so `TrustedCertificatesScreen` on iOS
is permanently empty and can never gain an entry — not misleading (empty is a safe, honest state), but
dead UI a user could reach and wonder why it never does anything. Separately, an iOS user pointed at a
self-signed/self-hosted server can't connect at all — `Darwin.create()` uses `NSURLSession`'s default
TLS validation with no override, so the handshake simply fails closed. That's the safe direction (no
silent bypass), but it's a real feature-parity gap: the TOFU-with-revoke-UI flow the app ships is
Android/JVM-only.

**Evidence:** found during the MASVS-NETWORK review (`docs/security/masvs-review-plan.md` task 2).
`grep -rn "TrustedCertStorage" core/api/src/iosMain` shows the parameter is declared but never read;
`docs/security/masvs.md`'s Network section records this as a Note, not an Open MASVS finding, since
MASVS-NETWORK-2's pinning control is N/A for a user-supplied server and failing closed isn't a
violation of anything.

**Consequence:** no security bug — this is a UX/feature-completeness gap, not a MASVS control
violation. Worth fixing either by porting the TOFU flow to iOS (Keychain-backed cert storage lookup
wired into the Darwin engine, a bigger job) or by hiding `TrustedCertificatesScreen` from iOS
navigation until that lands (small).

**Why deferred:** out of the MASVS review task's scope (recording the register, not shipping a
platform port or a UI-visibility change); porting TLS trust handling to a new platform is exactly the
kind of change that needs its own task, not a rider on a documentation review.

**Resolved (2026-08-12) — took the small option, not the port.** Added
`expect val supportsCertificateTrustManagement: Boolean` (`core/api/src/commonMain/.../CertificateTrustSupport.kt`),
actual `true` on Android/JVM, `false` on iOS — mirrors exactly where `createPlatformHttpClientEngine`
does or doesn't wire a `TrustedCertStorage`-backed trust manager. `SettingsState` gained
`canSeeTrustedCertificates: Boolean = supportsCertificateTrustManagement` (defaulted from the platform
capability directly, no async fetch needed since it isn't project-dependent, unlike `canSeeAttributes`).
`SettingsScreen.kt`'s "Trusted Certificates" `ListItem` (`:187-201`) is now wrapped in
`if (state.canSeeTrustedCertificates) { ... }`, same pattern as the existing `canSeeAttributes` gate.
The nav destination itself (`SettingsNavGraph.kt`) was left registered — cheap to keep, and reaching
it now requires a deep link or back-stack manipulation a normal user can't do from the UI. Added
`SettingsScreenContentTest` (`feature/settings/ui/src/jvmTest/`) covering both visibility states via
`onNodeWithContentDescription("Trusted Certificates Screen")`. Full `./gradlew jvmTest`, `ktlintCheck`
(which also exercises `compileKotlinIosArm64`/`IosSimulatorArm64` for the new iOS actual) and
`:koverVerify` all green; `:core:api:compileKotlinIosArm64`/`IosSimulatorArm64` and
`:androidApp:compileFdroidDebugKotlin` checked directly too.

The port itself (Keychain-backed TOFU flow wired into the Darwin engine) is still open — this only
stops the UI from being reachable-but-inert.

---

## 34. GitHub OAuth WebView doesn't restrict navigation to GitHub's own host

**Where:**
`feature/login/ui/src/androidMain/kotlin/com/grappim/taigamobile/feature/login/ui/GithubOAuthWebViewDialog.android.kt:22-38`.
`settings.javaScriptEnabled = true` and `settings.domStorageEnabled = true` (`:23-24`), and
`shouldOverrideUrlLoading` (`:26-37`) only inspects the navigated URL for a `code` or `error` query
param — any other URL falls through to `return false`, i.e. the `WebView` loads it. Nothing checks
`request.url.host` against `github.com` (or the eventual OAuth-callback host) before allowing
navigation.

**What happens:** the app hosts GitHub's real login form inside a `WebView` it fully controls (full
JS execution, DOM storage, no address bar) — this is the RFC 8252 "embedded user-agent" anti-pattern
`kmp-checks.md` names, and it fails regardless of configuration. This specific instance has one real
bound already: no `addJavascriptInterface` call anywhere (`grep -rn addJavascriptInterface` across all
source sets is empty), so there's no JS-to-native bridge for a malicious page to call into. But nothing
stops the `WebView` from following a redirect to an arbitrary host during the flow — the interception
logic only reacts to the `code`/`error` params, not the host, so a redirect chain that doesn't yet
carry those params is followed unconditionally.

**Why it's a `WebView` at all, not Custom Tabs:** this was already tried and reverted in the same PR
that shipped GitHub login (commit `4236a2ef`, "feat: tg-108 replace loopback with WebView for GitHub
OAuth"). The first cut used a loopback redirect (`http://127.0.0.1:PORT/callback`) opened in a Chrome
Custom Tab — the standard RFC 8252-compliant pattern, documented in
`docs/features/github-auth/plan.md` (now stale/superseded, marked as such this task). It was reverted
because **GitHub OAuth Apps support exactly one registered callback URL**, and that URL is already the
Taiga web app's. A mobile-specific loopback redirect would either break the web login (if the callback
is repointed at `127.0.0.1`) or require a second GitHub OAuth App with its own `client_id` — a
server-admin config change outside this codebase's control and outside "zero admin changes" the
current design promises. The `WebView` approach reuses whatever callback URL is already registered
(Taiga's `connector.py` doesn't validate `redirect_uri` server-side either, per the plan doc), which is
why it was chosen instead.

**Consequence:** this is a real, if partial, hardening gap, not a full fix waiting to happen — Custom
Tabs is blocked by the external OAuth App constraint above unless that constraint changes server-side.
What *is* available without touching the OAuth architecture: restrict `shouldOverrideUrlLoading` to an
allowlist of hosts the flow actually needs (`github.com` and its auth/SSO subdomains, plus the
configured Taiga server's host for the final callback), denying/dismissing on anything else. That
narrows the WebView's blast radius without solving the underlying RFC 8252 problem, which needs the
external constraint resolved first.

**Evidence:** found during the MASVS-AUTH review (`docs/security/masvs-review-plan.md` task 3);
recorded as an Open finding, MASVS-AUTH-1, in `docs/security/masvs.md`.

**Why deferred:** correctly scoping a host allowlist (GitHub's SSO/2FA flow can involve more than the
bare `github.com` host) risks silently breaking the OAuth login for some orgs if done from a source
read alone, and this repo has no Android unit-test source set (CLAUDE.md, by design) to verify a
`WebViewClient` change automatically — it would need manual device verification. Not a rider on a
documentation review task.

**Resolved (partial), 2026-08-13:** gregory's decision — take the cookie-clearing fix, leave the
host-allowlist alone. Cookie-clearing was the unambiguous half of the gap (no SSO-breakage risk), so
`GithubOAuthWebViewDialog.android.kt` now wraps a `DisposableEffect(Unit)` around the `Dialog` whose
`onDispose` calls `CookieManager.getInstance().removeAllCookies(null)` — fires whenever the dialog
leaves composition, i.e. on both the success path (code received) and explicit dismiss, since
`LoginScreen.kt` conditionally composes the dialog off a nullable `githubWebViewUrl` state var.
`removeAllCookies` (not a scoped per-domain clear) is safe here because this is the app's only
`WebView` instance (`grep -rln "WebView(" --include=*.kt` across the repo returns exactly this one
file), so there is no other WebView session it could disturb.

**Host-allowlisting navigation is explicitly won't-fix, not merely still open** — same reasoning as
above: GitHub org SSO/SAML can redirect off `github.com` to a third-party IdP, that chain isn't
enumerable from source, and this repo can't verify a `WebViewClient` allowlist change against a real
org SSO login. Revisit only if this app needs to support org-SSO GitHub logins in practice and a
device is available to scope the allowlist correctly. `docs/security/masvs.md`'s MASVS-AUTH-1 /
MASVS-PLATFORM-2 rows still list navigation-restriction as the outstanding half of that finding —
update them in the same session as any future fix.

---

## 35. No `FLAG_SECURE` — revealed login password can land in the recents-list screenshot

**Closed 2026-08-10 — deliberate won't-fix, not left open.** The maintainer, weighing the tradeoff as
a user of the app themselves, decided against setting `FLAG_SECURE`: it would block screenshots and
screen-recording app-wide (single-`Activity` app) to close a Low-Medium, local-access-only gap. Not a
default accepted silently — recorded as an Accepted deviation in `docs/security/masvs.md` (moved out
of the Open table) with the reasoning on record.

**Where:** `androidApp/src/main/kotlin/com/grappim/taigamobile/MainActivity.kt` never calls
`window.setFlags(WindowManager.LayoutParams.FLAG_SECURE, ...)` — confirmed by `grep -rn 'FLAG_SECURE'
--include=*.kt .` returning nothing anywhere in the repo. The concrete screen this matters for:
`feature/login/ui/src/commonMain/kotlin/com/grappim/taigamobile/feature/login/ui/LoginScreen.kt:190-219`,
whose password field has a show/hide toggle (`state.isPasswordVisible` driving
`VisualTransformation.None` vs. `PasswordVisualTransformation()`).

**What happens:** this is a single-`Activity` app (`MainActivity` hosts every Compose screen), so the
absence of `FLAG_SECURE` applies app-wide, not just to login. The concrete exposure: a user taps "show
password" on the login screen, then backgrounds the app (app switcher, incoming call, notification
shade) while the field is still in `VisualTransformation.None` state — Android's recents-list snapshot
captures whatever was on screen at that moment, so the plaintext password lands in the thumbnail. The
thumbnail is local to the device (not synced or uploaded anywhere), so exploiting it needs local/
physical access to an unlocked device — same class of exposure as an unlocked phone left unattended,
not a remote one.

**Consequence:** low-to-medium severity, MASVS-PLATFORM-3. Fixing it is a one-line change
(`window.setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE)` in
`MainActivity.onCreate`), but because it's a single-Activity app the flag would apply globally —
blocking screenshots and screen recording on every screen, not just login, which is a real UX
tradeoff (e.g. no user-initiated bug-report screenshots from inside the app) that deserves a
deliberate choice rather than a silent default flip.

**Evidence:** found during the MASVS-PLATFORM review (`docs/security/masvs-review-plan.md` task 4);
recorded as an Open finding, MASVS-PLATFORM-3, in `docs/security/masvs.md`, with the live-device
verification itself moved to that register's "Needs a device" table (source can confirm the flag is
absent, not that a real screenshot actually captures the revealed password).

**Why deferred:** the app-wide vs. per-screen tradeoff is a product decision (does the team want to
give up in-app screenshot capability everywhere to close a local-access-only gap on one screen), not
something to default silently inline during a documentation review task.

---

## 36. `LocalUriHandler.openUri()` calls on server/collaborator-supplied text have no scheme allowlist

**Where:** `feature/workitem/ui/src/commonMain/kotlin/com/grappim/taigamobile/feature/workitem/ui/widgets/customfields/CustomFieldsWidget.kt`'s
`CustomFieldUrlItemWidget` was fixed in the MASVS-CODE review (task 5,
`docs/security/masvs-review-plan.md`) — it now refuses anything that isn't `http://`/`https://` before
calling `uriHandler.openUri()`. Two more call sites on the same untrusted-input class were found but
**not** fixed in that task, out of scope for a small isolated diff:

- `feature/workitem/ui/src/commonMain/kotlin/com/grappim/taigamobile/feature/workitem/ui/widgets/AttachmentsWidget.kt:160`
  — `uriHandler.openUri(attachment.url)`. Lower risk than the custom field (the URL is server/API-
  constructed, not free text a project collaborator types), but not scheme-checked either.
- Link clicks inside markdown rendered via `com.mikepenz:multiplatform-markdown-renderer`
  (`uikit/.../MarkdownTextWidget.kt`, used for task descriptions, comments and wiki pages). This
  library's link-click handling was **not confirmed** in the MASVS-CODE task — only its compiled
  classes were inspected (no `LinkClickListener`/override class found), which is consistent with, but
  does not prove, it delegating to Compose's default `LinkAnnotation.Url` click behaviour
  (`LocalUriHandler.openUri`, no scheme check). This is the highest-exposure instance of the three:
  markdown content reaches every task description/comment/wiki page, authored by any project
  collaborator with edit permission, not just the one custom-field type.

**What happens:** on Android, `LocalUriHandler.openUri` launches an implicit `ACTION_VIEW` intent with
the string as-is (`Intent(Intent.ACTION_VIEW, Uri.parse(uri))`). A crafted `intent://…` or other
non-http(s) scheme, tapped by a teammate viewing the task/comment/wiki page, can deep-link into another
installed app — a real escalation path beyond what a plain browser hyperlink allows. The attacker here
is a malicious or compromised **project collaborator** with edit rights on a shared self-hosted
instance, not the server operator.

**Consequence:** MASVS-CODE-4, same severity class as the fixed `CustomFieldsWidget.kt` instance
(Low-Medium — needs a malicious/compromised collaborator plus one user tap). Recorded as an Open
finding in `docs/security/masvs.md`.

**Why deferred:** the correct fix is architectural, not three scattered patches — wrap
`LocalUriHandler` once (e.g. at the app's theme/root composition) with a scheme-validating decorator
so every call site (markdown links, `AttachmentsWidget`, any future one) gets the same allowlist for
free, rather than repeating the `startsWith("http")` check per call site as new ones are added. That's
a cross-cutting change bigger than one review task's isolated diff. Confirming the markdown renderer's
actual link-click wiring (decompile the library, or a device test tapping a markdown link) is also
needed before writing the fix, since patching a click path that turns out not to exist would be wasted
work.

**Resolved (2026-08-10):** confirmed the markdown renderer's link-click wiring from its published
sources jar (`com.mikepenz:multiplatform-markdown-renderer:0.43.0`,
`annotator/AnnotatorSettings.kt`'s `annotatorSettings()`) rather than decompiling — its default
`linkInteractionListener` does exactly what was suspected: `uriHandler.openUri(foundReference)` with
`uriHandler` defaulted to `LocalUriHandler.current` and no scheme check of its own. That confirmed a
single fix point covers all three call sites. Added `SafeUriHandler`
(`uikit/src/commonMain/.../utils/SafeUriHandler.kt`), a `UriHandler` decorator that allowlists
`http://`/`https://` and logs+refuses (does not delegate) anything else, and provided it once via
`CompositionLocalProvider(LocalUriHandler provides SafeUriHandler(LocalUriHandler.current))` inside
`TaigaMobileTheme` (`uikit/.../theme/Theme.kt`) — the app's single composition root
(`composeApp/.../TaigaAppContent.kt:25`), also picked up by `TaigaMobilePreviewTheme`. This covers
markdown links, `AttachmentsWidget.kt:160` and `CustomFieldsWidget.kt`'s URL custom field with no
per-call-site code. Removed the now-redundant `startsWith("http")` check (and the now-unused
`LogPriority` import) from `CustomFieldUrlItemWidget` in `CustomFieldsWidget.kt`, since the wrapper
does the same check centrally. Added `SafeUriHandlerTest` (`uikit` `commonTest`) covering an allowed
`http(s)` URI (delegated) and two disallowed schemes (`intent://`, `javascript:`, both refused without
delegating). `./gradlew jvmTest`, `ktlintCheck` and `koverXmlReport`/`:koverVerify` all green. Register
updated: `docs/security/masvs.md`.

## 37. iOS logout doesn't clear the local Room cache

**Resolved (2026-08-10):** replaced the `= Unit` stub with the same three DAO `deleteAll()` calls
(`projectDao()`, `sprintDao()`, `workItemDao()`) as the JVM actual
(`core/storage/src/jvmMain/.../db/TaigaDBExt.jvm.kt:3-7`) — a direct port, no new abstraction needed.
Verified `:core:storage:compileKotlinIosSimulatorArm64`, `ktlintCheck`, and the full
`jvmTest`/`koverXmlReport`/`:koverVerify` all green. No automated test added for the iOS actual itself
(no iOS test infra in this repo, same as every other iOS-only class, and the JVM equivalent has none
either — it's pure DAO wiring). Register updated: `docs/security/masvs.md`.

**Where:** `core/storage/src/iosMain/kotlin/com/grappim/taigamobile/core/storage/db/TaigaDBExt.ios.kt:3`
— `actual suspend fun TaigaDB.clearAllTablesKmp() = Unit`, a no-op stub.

**What happens:** `AuthStateManager.logoutSuspend()`
(`core/storage/src/commonMain/kotlin/com/grappim/taigamobile/core/storage/auth/AuthStateManager.kt:26-32`)
clears `FiltersStorage`, `TaigaSessionStorage`, and `AuthStorage` correctly on every platform, then
calls `databaseWrapper.clearAllTables()` → `TaigaDB.clearAllTablesKmp()`. On iOS that call does
nothing, so the Room cache (projects, sprints, work items) survives logout untouched. The next account
that logs in on the same device sees the previous account's cached project data rendered until each
screen's own fetch overwrites it.

**Consequence:** MASVS-PRIVACY-4 ("can the user clear their data"), recorded as an Open finding in
`docs/security/masvs.md` (task 6, `docs/security/masvs-review-plan.md`). Medium severity — needs a
shared/multi-account device, and no credential is exposed (that part of logout is correct), but cached
task titles/comments/assignee names from another account can leak to whoever logs in next.

**Why deferred:** `docs/desktop/linux-release-plan.md` task 7 already found and fixed the identical bug
for JVM/desktop (Android's actual, `= clearAllTables()`, was already correct beforehand) but
deliberately scoped iOS out of that fix. The correct fix is already proven and is a straight port: add
the same three `deleteAll()` `@Query` calls the JVM actual makes
(`core/storage/src/jvmMain/kotlin/com/grappim/taigamobile/core/storage/db/TaigaDBExt.jvm.kt:3-7`) to the
iOS actual — `projectDao().deleteAll()`, `sprintDao().deleteAll()`, `workItemDao().deleteAll()` — no new
DAO methods needed, they already exist. Not fixed inline in the MASVS-PRIVACY review task because that
task is a documentation review, not a code-change task, and this repo has no iOS-executable test to
verify a Room-backed iOS actual beyond `compileKotlinIosArm64`/`compileKotlinIosSimulatorArm64`
compiling — the desktop plan's task 7 verified its fix by running the app and inspecting the SQLite
file directly, which isn't practical for iOS from this environment.

## 38. `:build-logic:convention:build` fails on a pre-existing `validatePlugins` error, unrelated to any specific change

**Where:** `build-logic/convention/src/main/kotlin/com/grappim/taigamobile.buildlogic/AndroidOutputNaming.kt`
— `RenameApkTask`.

**What happens:** `./gradlew :build-logic:convention:build` fails at the `validatePlugins` task
(registered by `JavaGradlePluginPlugin`) with "Type
`com.grappim.taigamobile.buildlogic.RenameApkTask` must be annotated either with `@CacheableTask` or
with `@DisableCachingByDefault`". This is unrelated to any specific source change — it reproduces on
a clean `dev` checkout with no edits to `build-logic` at all.

**Consequence:** none functionally (the convention plugins still compile and apply fine — confirmed
via `:build-logic:convention:compileKotlin`). The cost is that
[docs/compose/stability-reports-plan.md](compose/stability-reports-plan.md)'s "Researched facts"
section recommends `./gradlew :build-logic:convention:build` as the build-logic check in place of
`ktlintCheck` (`build-logic` is an included build, so root `ktlintCheck` doesn't reach it) — that
recommendation predates this finding and no longer holds; `:build-logic:convention:compileKotlin` is
the check that actually passes on a clean tree.

**Why deferred:** found incidentally while verifying
[docs/compose/stability-reports-plan.md](compose/stability-reports-plan.md) task 1 — out of scope
for that task, which only touched `AndroidApplicationConventionPlugin.kt`,
`KmpLibraryComposeConventionPlugin.kt`, and a new file, none of which reference `RenameApkTask`. Fix
is a one-line `@DisableCachingByDefault(because = "...")` (or `@CacheableTask`) annotation on
`RenameApkTask`, but choosing which one and the right `because` message deserves its own small task
rather than riding along on an unrelated diff.

**Resolved (2026-08-12):** annotated `RenameApkTask` with `@CacheableTask` — its inputs
(`inputDir`, `baseName`) and output (`outputDir`) are already fully declared and the copy action is
deterministic, so it's a genuine cache candidate rather than one that needed opting out.
`./gradlew :build-logic:convention:build` now passes `validatePlugins` and completes green.
Confirmed the rename still works: `androidApp/build/outputs/apk/gplay/debug/app-gplay-debug.apk` is
present and correctly named after `:androidApp:assembleGplayDebug -PgplayBuild`.

## 39. Domain-model classes read as Compose-unstable across every feature, because `*/domain` modules don't apply the Compose compiler plugin

**Where:** every `feature/*/domain` module (e.g. `feature/workitem/domain/build.gradle.kts`,
`feature/users/domain/build.gradle.kts`) applies only `taigamobile.kmp.library`, never
`taigamobile.kmp.library.compose`. The consuming `*/ui` modules apply the Compose variant. Evidence
gathered via [docs/compose/stability-scan.py](compose/stability-scan.py) run across all 24 Compose UI
modules + `androidApp` per
[docs/compose/stability-reports-plan.md](compose/stability-reports-plan.md) task 2 — full raw output
kept in that task's Result note.

**What happens:** `WorkItem` (`feature/workitem/domain/.../WorkItem.kt`) is a textbook-correct data
class — every field a `val`, the one collection field already `ImmutableList<Tag>` per this repo's own
convention — yet the Compose Compiler's stability report marks it `unstable` in every consuming module
(`uikit`, `feature/dashboard/ui`, `feature/sprint/ui`, `feature/scrum/ui`, and more). Same story for
`User`, `Project`, `Sprint`, `Epic`, `TeamMember`, `Attachment`, `Comment`, `FiltersData`, `Swimlane`,
`KanbanUserStory`, `UserStoryEpic`, `PromotedUserStoryInfo`, `ProjectValueItem`, `PendingCertTrust` —
every one of them defined in a `*/domain` module and structurally stable by inspection. Root cause
(confirmed by reading how the Compose Compiler infers stability for dependency classes): the compiler
embeds a stability marker in a class's compiled metadata only when *it itself* compiled that class.
Downstream modules trust that marker rather than re-deriving stability from bytecode. A class compiled
by a module that never applied `org.jetbrains.kotlin.plugin.compose` carries no such marker, so every
downstream Compose module treats it as unstable by default — regardless of how simple the class
actually is. This cascades: any `ImmutableList<WorkItem>`, `PersistentList<User>`, or
`ImmutableMap<WorkItem, ImmutableList<WorkItem>>` field is *also* reported unstable, because Compose
propagates a container's stability from its type arguments. 121 unstable-class findings and 60
composables-with-unstable-parameters findings came out of the task 2 audit; the large majority trace
back to this one mechanism rather than to 121 independent bugs. The one genuine, unrelated convention
violation the audit did find (`SprintState.storiesWithTasks` declared as
`ImmutableMap<WorkItem, List<WorkItem>>` — a plain `List` nested inside the map value, despite the
domain-layer `SprintData` it's assigned from already being fully `ImmutableList`-typed) was fixed
inline as part of task 2, not deferred here.

Separately and independently unstable, not part of this mechanism and not actionable the same way:
`NavController`/`NavHostController` (Navigation Compose's own type, no marker regardless of our code),
`LazyPagingItems<T>` (Paging Compose's own type, same reason), and `Any`-typed parameters
(`columnId`/`itemKey`/`avatarUrl` in `uikit`'s drag-and-drop and list widgets — `Any` is inherently
unstable by design, narrowing the type is the only fix and weakens the API). `kotlinx.datetime.LocalDate`
/`LocalDateTime` fields are a fourth, different mechanism: they're immutable value types from a
third-party library that itself doesn't apply the Compose compiler plugin, so they hit the same
"foreign, unmarked" default — fixable via a `stabilityConfigurationFiles` entry without touching any
of our own code, but that's a build-wide policy decision, not something to add speculatively without a
second data point beyond this one library.

**Consequence:** the `ImmutableList` convention documented in CLAUDE.md's Compose/Platform Rules is
correctly followed everywhere it was checked, but is being defeated by module boundaries: any
composable receiving a domain model directly (`DashboardWorkItemCard(item: WorkItem)`,
`ProjectCardWidget(project: Project)`, `TeamMemberItem(teamMember: TeamMember)`, dozens more per the
task 2 scan output) recomposes on referential inequality instead of `.equals()`, even when the
underlying data hasn't changed — the exact SSM failure mode the stability-reports tooling
([docs/compose/stability-reports-plan.md](compose/stability-reports-plan.md)) was built to catch. No
measured perf impact yet; this is a correctness-of-classification finding, not a profiled regression.

**Why deferred:** fixing it means picking one of two repo-wide approaches — (a) apply
`taigamobile.kmp.library.compose` (or a narrower Compose-compiler-only variant) to every `*/domain`
module that defines a type consumed by a composable, which is a build-topology change across ~15
modules, or (b) list every affected domain type's FQN (or a package wildcard) in a
`stabilityConfigurationFiles` config, which is a blunt trust decision the [Considered and
deferred](compose/stability-reports-plan.md#considered-and-deferred) table in the stability-reports
plan explicitly flagged as "add only in response to a concrete finding, not preemptively" — this entry
*is* that concrete finding, but choosing between (a) and (b) (and, for (a), deciding whether pulling in
Compose Compiler for pure-Kotlin domain modules with zero `@Composable` functions is worth the build-time
cost) is a judgment call for a dedicated task, not something to decide inline while triaging a scan's
output.

**Resolved (2026-08-12):** went with a narrower version of option (a) —
[docs/compose/stability-reports-plan.md](compose/stability-reports-plan.md) task 3. A new convention
plugin, `taigamobile.kmp.library.stability`
(`build-logic/convention/src/main/kotlin/KmpLibraryStabilityConventionPlugin.kt`), applies only
`org.jetbrains.kotlin.plugin.compose` (the compiler subplugin, not `org.jetbrains.compose`) plus a
`compileOnly` `compose-runtime` dependency
(`ComposeStabilityMarker.kt`'s `configureComposeStabilityMarker()`) — no Foundation/Material3/
Navigation/ViewModel-Compose reaches the domain layer. Applied alongside `taigamobile.kmp.library` on
the 11 `*/domain` modules whose types are consumed as Composable parameters: `core/domain`,
`feature/epics/domain`, `feature/filters/domain`, `feature/kanban/domain`, `feature/projects/domain`,
`feature/sprint/domain`, `feature/swimlanes/domain`, `feature/tasks/domain`,
`feature/userstories/domain`, `feature/users/domain`, `feature/workitem/domain` (the list grew from
the 10 first derived by tracing field types by hand to 11 after the empirical re-scan caught
`feature/tasks/domain`'s `Task` still unstable — see the task's Result note for why the static trace
missed it).

Re-running the task 2 audit after the fix: unstable-composable-parameter findings dropped from 60 to
11, and the 11 remaining are now **entirely** the three independently-unstable buckets already
identified as out of scope (`NavController`/`NavHostController`, `kotlinx.datetime`
`LocalDate`/`LocalDateTime`, `Any`-typed params) — zero remaining findings trace to a domain model
type. `WorkItem`, `User`, `Project`, `Sprint`, `Epic`, `TeamMember`, `Attachment`, `Comment`,
`FiltersData`, `Swimlane`, `KanbanUserStory`, `UserStoryEpic`, `PromotedUserStoryInfo`,
`ProjectValueItem`, `PendingCertTrust`, `Task` — all clear now, except for the one or two of them that
independently carry a `kotlinx.datetime` field (e.g. `WorkItem.createdDate`), which is the separate,
still-open third-party-library mechanism this entry always distinguished from the domain-module one.
A bonus, unpredicted effect: `LazyPagingItems<WorkItem>` findings (Paging Compose, itself `@Stable`)
disappeared entirely once `WorkItem`'s own stability propagated through the generic — apparently the
compiler had been propagating `WorkItem`'s instability into the wrapper the same way it does for
`ImmutableList<WorkItem>`.

`./gradlew jvmTest` and `ktlintCheck` green across the whole repo; all 11 affected domain modules
verified to compile clean on `jvm`, `androidMain`, and `iosArm64` targets (not just `jvm`, since the
new `compileOnly` dependency applies to every target these modules build for).

## 40. Cold-start worst frame dominated by ART `VerifyClass` overhead — Baseline Profile candidate

**What:** a real Perfetto capture of the fdroid debug build's cold start (`force-stop` → `am start` →
land on "Select Project", `Medium_Phone_API_36.1` AVD, 2026-08-12, see `docs/perf/profiling.md`)
showed the worst single frame taking 288.8ms, with `jank_type = 'Prediction Error, App Deadline
Missed'`. Querying the app's own main thread for slices inside that frame's window found a 289ms
`Choreographer#doFrame` containing a 281ms `traversal`, and a long run of ART `VerifyClass` slices —
`androidx.compose.ui.platform.ViewLayer`, `androidx.compose.foundation.lazy.LazyListMeasureKt`,
`androidx.compose.ui.text.android.TextAndroidCanvas`,
`androidx.compose.ui.graphics.ColorSpaceVerificationHelper`, and this app's own
`com.grappim.taigamobile.uikit.widgets.topbar.ComposableSingletons$TaigaTopAppBarKt` — each costing
tens of microseconds to ~270μs, the classic signature of first-time class verification on a cold JIT.
Of 55 frames the app rendered in that capture, all 55 were tagged janky by
`actual_frame_timeline_slice`, though `Buffer Stuffing` dominates the jank-type breakdown (32/55) and
is plausibly an artifact of the AVD's `swiftshader_indirect` software renderer rather than a real
finding — the `VerifyClass` evidence for the worst frame is the part not explained by the renderer.

**Why deferred:** this is exactly what `docs/perf/profiling-plan.md` task 3 (Baseline Profile
generator) exists to amortize — a `coldStart()` macrobenchmark journey through
`BaselineProfileRule` records which classes/methods get touched during startup so ART can
AOT-compile them ahead of time instead of verifying them on first launch. Not a code fix on its own;
task 3 is the mechanism, and this entry is the concrete before-evidence to compare a post-task-3
capture against. Re-run the same Perfetto capture after task 3 lands and check whether the
`VerifyClass` run in the worst frame's window shrinks or disappears.

**Consequence:** not a correctness bug, and the emulator/software-renderer caveat means the specific
percentages shouldn't be quoted as real-device numbers without a second capture on hardware — but the
`VerifyClass` finding itself doesn't depend on the renderer and is real, actionable startup cost.

**Update (2026-08-12):** `docs/perf/profiling-plan.md` task 3 landed — the `:benchmark` generator
exists and was confirmed to actually apply (`[status=speed-profile] [reason=bg-dexopt]` after a
plain `adb install` + `bg-dexopt-job`, full detail in `docs/perf/profiling.md`). The re-capture this
entry asked for (does the `VerifyClass` run shrink post-profile) is still open — a same-APK A/B via
`adb shell cmd package compile -m verify -f com.grappim.taigamobile.fdroid` (before) vs `-m
speed-profile -f` (after) was started but not completed: reinstalling the plain `release` build over
the `nonMinifiedRelease` build used for login setup dropped the persisted session, landing the
"before" gfxinfo capture on the Login screen (4 frames) rather than Select Project, which isn't
comparable to task 2's 73-frame Select-Project capture. To redo: install the target build once,
re-login by hand, *then* run the verify/speed-profile compile-mode toggle above without reinstalling
in between (reinstalling is what breaks the session), capturing `dumpsys gfxinfo`/Perfetto after each
`cmd package compile` call.

**Resolved (2026-08-12, same session):** redone properly on the `fdroidRelease` build, and it
surfaces a bigger correction than the shrink/no-shrink question this entry originally asked. First
attempt repeated the same mistake the note above describes fixing, in a new form: forcing
`cmd package compile -m verify -f` before the "before" capture doesn't reproduce a plain `adb
install`'s lazy runtime verification — it makes `dex2oat` verify every class **ahead of time** into
the vdex, so the "before" capture already had nothing left to verify at runtime (2 `VerifyClass`
slices, 0.1ms total, across the whole 10s trace). Redone a second time with the actual fix: uninstall,
fresh `adb install` (confirmed `[status=verify] [reason=install]` via `dumpsys package`, never
touching `cmd package compile` until after the "before" capture), re-login, then `force-stop`/`am
start` for the real lazy-verification "before" state.

That correctly-isolated "before" state **still** showed almost no `VerifyClass` cost (2 slices, 0.1ms
across the capture) — matching the contaminated first attempt, not task 2's original debug-build
finding (5+ named classes, tens-to-hundreds of μs each, inside one frame). The `-m speed-profile -f`
"after" state was the same: 1 slice, 0.055ms. **The likely explanation is debug vs. release, not
verify vs. speed-profile**: task 2's original evidence was captured on the fdroid **debug** build
(`com.grappim.taigamobile.fdroid.debug`, no R8, no baseline profile eligible); this redo used the
fdroid **release** build (`com.grappim.taigamobile.fdroid`, R8-minified — the variant
`docs/perf/profiling-plan.md` task 3 actually targets, since only release variants get a baseline
profile at all). R8 shrinking on release plausibly removes most of the unused/unreached class graph
that cost `VerifyClass` time on the unshrunk debug build, independent of whether a profile is
installed — so the original finding doesn't transfer to what ships, and there wasn't a meaningful
`VerifyClass` cost on release left for the Baseline Profile to amortize in the first place.

Worst-frame duration itself (the other candidate signal) was inconclusive on this pass: 292.7ms
"before" vs. 333.1ms "after", i.e. slightly *worse* with the profile applied — but total rendered-frame
count dropped (47 → 33) and the sum of all frame durations dropped slightly too (1572ms → 1438ms), so
this doesn't read as a real regression, just single-run noise on the `swiftshader_indirect` software
renderer already flagged as unreliable for absolute numbers (`docs/perf/profiling.md`'s Caveats
section). Not repeated for a second sample — the `VerifyClass` result above is the conclusive part of
this re-capture; the frame-duration number was always the secondary signal.

No further action: the `VerifyClass`-shrinks-post-profile question this entry asked is answered (no,
because there wasn't a `VerifyClass` cost on the release build to begin with), and a same-build,
same-renderer A/B on frame duration alone isn't going to be conclusive without a real device or many
more samples than a single-session recapture budget covers. Full commands and raw numbers in
`docs/perf/profiling.md`'s Baseline Profile section.

## 41. Dashboard scroll shows real, hardware-confirmed jank; Baseline Profile covers only the cold-start→Select-Project journey

**What:** with real hardware available for the first time (Samsung SM-A920F, Android 10/API 29,
Adreno 512 GPU — genuinely GPU-accelerated, not the AVD's `swiftshader_indirect` software renderer),
scrolling a project's **Dashboard** screen (the screen every user lands on immediately after Select
Project) shows real, reproducible jank via `dumpsys gfxinfo`, even with all four sections
(`WATCHING`/`MY WORK`/`RECENT ACTIVITY`/`COMPLETED`) collapsed — i.e. on a screen with only 6 simple
`LazyColumn` items (info banner + 4 section-header cards + spacer), no expanded item lists in play.
Three repeated scroll captures on the `fdroidRelease` build, same process (no reinstall/relaunch
between them):

| | run 1 | run 2 | run 3 (same process, "warm") |
|---|---|---|---|
| 90th percentile | 150ms | 61ms | 38ms |
| 95th percentile | 200ms | 150ms | 61ms |
| 99th percentile | 650ms | 300ms | 200ms |
| High input latency | 53/72 frames | 38/46 frames | 53/62 frames |

Frame timings improve run-over-run but never settle to a clean sub-16ms budget, and outlier frames
(200–650ms) persist even on the third pass.

**Two candidate causes, not fully disambiguated this session:**

1. **Baseline Profile has zero coverage of Dashboard.** `benchmark/.../BaselineProfileGenerator.kt`
   (`docs/perf/profiling-plan.md` task 3) has exactly one journey — `coldStart()`, which only reaches
   "Select Project" and never navigates into a project. Every class/method Dashboard's ViewModel and
   Composables touch is therefore *not* in `baseline-prof.txt`, so ART pays first-time
   verification/JIT cost for Dashboard-specific code the first time any user opens it — the same
   mechanism `docs/revisit.md` #40 characterized for cold start, just not amortized here because the
   profile's one journey never visits this screen. The run-over-run improvement above is consistent
   with this (later runs re-execute already-JITted code), but a genuine before/after A/B (adding a
   `coldStartToDashboard()` journey to the generator, matching #40's methodology) hasn't been done —
   this is the concrete next step, not a conclusion.
2. **Possible synthetic-input measurement artifact.** `Number High input latency` was flagged on the
   large majority of frames in all three runs (53/72, 38/46, 53/62) — high enough, and persistent
   enough even on the "warm" run, to suspect `adb shell input swipe`'s linear-interpolated synthetic
   touch events don't match the timestamp cadence Android's frame-metrics latency tracking expects
   from a real finger, inflating this specific counter independent of real app performance. The
   percentile numbers (which don't depend on the input-latency classifier) are the more trustworthy
   signal of the two.

**Independent, real code smell found while investigating (not yet confirmed as the jank's cause,
since it wasn't exercised — sections were collapsed during the test):**
`DashboardSectionCard` (`feature/dashboard/ui/src/commonMain/kotlin/com/grappim/taigamobile/feature/dashboard/ui/DashboardScreen.kt:301-319`)
renders each *expanded* section's item list with a plain `Column` + `sectionState.items.forEach { }`
— not `LazyColumn`/`items(items, key = ...)` — nested inside a single item slot of the screen's outer
`LazyColumn`, wrapped in `AnimatedVisibility { expandVertically() / shrinkVertically() }`. This means:
opening a section eagerly composes every item in it with no virtualization and no stable keys, and
the divider logic (`if (item != sectionState.items.last())`, line 315) is an O(n) list scan per item.
For the seeded local instance's `WATCHING (11)` section this is small, but it's a real anti-pattern
that would matter more with a larger backlog, and it's an easy, well-scoped fix on its own (convert to
`LazyColumn` + `items(sectionState.items, key = { it.id })`, drop the `.last()` scan for an index-based
check) independent of the Baseline Profile question above.

**Why deferred:** this needs a dedicated task, not an inline fix — cause 1 needs a real before/after
re-capture (mirroring #40's corrected methodology: never force `cmd package compile -m verify`, let a
fresh install's `reason=install` state be the genuine "before") with a `coldStartToDashboard()` journey
added to the Baseline Profile generator; cause 2 needs either a real-finger capture (not available
from this environment) or cross-checking against a scroll driven by `MotionEvent` batching closer to
real hardware to rule the artifact in or out; and the `DashboardSectionCard` fix is a small, clean,
independently-testable change that shouldn't ride along with either investigation.

**New technique limitations found on real hardware, worth recording for future perf work:**

- **`actual_frame_timeline_slice` is empty on this device** — it requires the SurfaceFlinger
  frame-timeline API, added in Android 12 (API 31). This device is Android 10 (API 29). The "Deep
  look: Perfetto" jank query in `docs/perf/profiling.md` (built around this table) returns zero rows
  here, not because there's no jank, but because the table doesn't exist for this OS version — always
  check `select count(*) from actual_frame_timeline_slice` before trusting an empty result as "no
  jank found."
- **App-level Perfetto/atrace slices (`Choreographer#doFrame`, `traversal`, `VerifyClass`, Compose
  composition) are completely absent, for both the release and the debug build.** Root cause
  confirmed directly: `adb shell ls /sys/kernel/debug/tracing/` returns `Permission denied` on nearly
  every entry, and `cat .../trace_marker` does too — this is a real, non-rooted, `ro.build.type=user`
  production device, and ftrace/debugfs access (which is what in-process `android.os.Trace.beginSection`
  calls need to reach the kernel ring buffer) is locked down to root regardless of whether the *app*
  itself is debuggable. Only `binder transaction async` slices (a separate, permitted tracepoint) show
  up. **Practical consequence: the "why is it slow" Perfetto slice-level technique in
  `docs/perf/profiling.md` only works on the AVD (userdebug/eng system image) or a rooted device — on
  real unrooted hardware, `dumpsys gfxinfo`'s per-frame timestamps (the "Quick look" technique) is the
  only signal available.** This is a meaningful gap: real hardware is exactly where you'd want the
  deeper "why," and it's the one place this repo's current tooling can't provide it.
- **`dumpsys gfxinfo` numbers on real hardware are clean** — no histogram-overflow artifacts, no
  `9Xth gpu percentile` landing suspiciously on a round bucket boundary (both signatures of the AVD's
  `swiftshader_indirect` software renderer, per `docs/perf/profiling.md`'s existing Caveats section).
  This is the first same-technique comparison between AVD and real hardware this project has done, and
  it supports treating prior AVD absolute numbers with the caution the docs already recommend.

**Update (2026-08-12, same session, second real device):** a Samsung SM-G998B (Galaxy S21 Ultra,
Android 15/API 35) became available and both resolves the "why deferred" items above and corrects the
"App-level Perfetto slices" limitation from device-specific to per-device, not universal.

**The ftrace/atrace restriction is per-device, not a blanket "unrooted `user`-build" rule.** Unlike the
SM-A920F, `adb shell id` on this device shows the shell user *is* in the `readtracefs` group
(`groups=...,3012(readtracefs)`), and `echo test > /sys/kernel/tracing/trace_marker` succeeds. A real
capture confirmed it: 39 `actual_frame_timeline_slice` rows and 1823 main-thread slices (vs. 0 and ~35
on the SM-A920F), including real `Choreographer#doFrame`/`VerifyClass`/Compose slices. **Check
`adb shell id | grep readtracefs` on any new real device before assuming the deep-Perfetto technique
is unavailable** — it depends on that specific device/OEM's SELinux policy, not on Android version or
`ro.build.type` alone (this device is `user`/non-debuggable too, same as the SM-A920F).

**The severe Dashboard jank does not reproduce on this device — worst frame 10.2ms vs. the SM-A920F's
650ms, same APK, same journey, same lack of Dashboard Baseline Profile coverage.** Full Perfetto
capture confirms: `actual_frame_timeline_slice`'s worst frame was 10.2ms (`App Deadline Missed`, not
`Prediction Error`), and `VerifyClass` slices were zero for both the worst-frame window and the whole
10s capture. This resolves candidate cause 1 above in the negative as the *dominant* factor: if
missing Baseline Profile coverage for Dashboard were the main driver, this device — cold-starting into
Dashboard for the first time this process, same as the SM-A920F was — should have shown at least some
elevated cost too, and it didn't. The far more likely explanation is that the SM-A920F (2018 mid-range
Snapdragon 660-class, Adreno 512) is simply weak enough hardware to make this screen's real (if modest)
Compose work visible, while a 2021 flagship shrugs it off entirely. The Baseline Profile coverage gap
described in cause 1 is still real and still worth fixing on its own merits (any screen it doesn't
cover pays some avoidable first-run cost) — it's just not established as the explanation for the
severity originally observed.

**Candidate cause 2 (synthetic-input artifact) is confirmed, at least for the `Number High input
latency` counter specifically.** On this device, real frame timing is excellent (90th percentile
8-10ms, 95th 11-17ms, only one 105ms outlier in 81 frames) — yet `Number High input latency` is still
huge (134/81, 110/61 across two captures), just as it was on the janky SM-A920F captures. A counter
that fires on the large majority of frames regardless of whether those frames were actually slow is
not measuring real input latency when driven by `adb shell input swipe` — **don't use `Number High
input latency` from this harness as a jank signal; use the percentile/histogram frame-duration numbers
instead**, which do track real performance (confirmed by matching the Perfetto worst-frame evidence on
both devices).

**Still open, unchanged by this update:** the `DashboardSectionCard` non-lazy `forEach` code smell
(`DashboardScreen.kt:301-319`) — real, independent of the above, not yet exercised by any capture
since sections stayed collapsed in every test on both devices. Worth its own small fix regardless of
whether it's ever proven to cause user-visible jank.

**No further re-capture planned** — the original two-way ambiguity is resolved with real cross-device
evidence rather than needing the previously-proposed `coldStartToDashboard()` Baseline Profile journey
work. That journey may still be worth adding for the coverage-hygiene reason (any uncovered screen pays
some avoidable cost), but it's a separate, lower-urgency task now that it's not explaining an observed
650ms-frame regression.

**Resolved (2026-08-12, same session):** the last open item, the `DashboardSectionCard` non-lazy list,
is fixed. `DashboardScreen.kt:301-320` — a nested `LazyColumn` isn't viable here (it's inside
`AnimatedVisibility { expandVertically()/shrinkVertically() }` itself nested inside the outer
`LazyColumn`'s single item, and a `LazyColumn` throws on the unbounded height that animation needs to
measure), so instead: `forEach` → `forEachIndexed`, replacing the O(n) `item != sectionState.items.last()`
scan with an O(1) `index != sectionState.items.lastIndex` check, and each `DashboardWorkItemCard` call
wrapped in `key(item.id)` for stable composable identity across recomposition. Verified on a real
Galaxy S21 Ultra (Android 15): expanded `MY WORK (6)` against the live `tasks.gregstuff.click` instance
— all 6 items rendered with a divider between each pair and none trailing after the last item, and the
collapse animation was unaffected.

---

## 42. Nav rail shown on the Login screen at wide window widths

**Where:** `composeApp/src/commonMain/kotlin/com/grappim/taigamobile/main/MainScreen.kt:182-230`.

**What:** `MainScreenContent` branches purely on window width — `isCompactWidth` picks
`TaigaDrawerWidget` (a modal drawer, closed by default, so invisible until opened) at narrow widths,
or `TaigaNavigationSuiteWidget` (a permanent nav rail with Dashboard/Board/Epics/etc.) at wide
widths (`:221-230`). Neither branch is gated on `initialNavState.isReady` or login state — contrast
with `MainNavHost.kt:122-158`, whose individual `entry<...>` blocks *do* check
`initialNavState.startDestination is LoginNavDestination` before composing. So on a wide/desktop
window the drawer items (project sections) render as a permanent rail even while `LoginNavDestination`
is the active entry and no project is selected — noticed manually 2026-08-21 launching the desktop
build for step 12a's regression check, before logging in.

**Consequence:** cosmetic/confusing on first launch (or after logout) at desktop/tablet widths — the
rail implies navigable app sections that have nothing to show yet. Not evaluated whether tapping a
rail item in this state does anything harmful; `onDrawerItemClick` calls
`appState.navigateToTopLevelDestination(item)`, whose behavior pre-login wasn't traced.

**Why deferred:** found while doing step 12a's manual regression check (an unrelated `ResultBus`
key-rename), not something to fix inside that diff.

**Fix, if wanted:** gate the `else` (wide) branch's `TaigaNavigationSuiteWidget` wrapping the same way
the compact branch's drawer gestures are gated (`:192-194`, `initialNavState.isReady &&
initialNavState.isProjectSelected`), or fall back to bare `mainContent()` while on `LoginNavDestination`
regardless of width.

**Moved to the tablet-form-factor-support checklist (2026-08-22):** gregory asked for this to become
the next active work on that initiative's PR rather than sit here. Now tracked as step 13 in
[tablet-form-factor-support/CHECKLIST.md](architecture/tablet-form-factor-support/CHECKLIST.md) — this
entry stays for the original evidence/reasoning, the checklist step is the one to pick up.

## 43. Issues list has no dividers between rows on desktop

**Where:** `feature/issues/ui/src/commonMain/kotlin/com/grappim/taigamobile/feature/issues/ui/list/IssuesScreen.kt:161`
— a plain `LazyColumn` with no divider between items.

**What:** noticed manually 2026-08-21 on the desktop build (step 12a's regression check) — the
Issues list rows have no visible separator, unlike the Dashboard's `DashboardSectionCard` list
(see #41's resolution above, which explicitly added a divider between each pair of items). Not
checked whether other list screens (Kanban, Epics, UserStories, Sprint) share the gap or already
have dividers — only Issues was open during this check.

**Why deferred:** cosmetic, found while doing an unrelated regression check; not this session's task.

**Fix, if wanted:** check `uikit-guide` for the shared divider pattern #41 used on Dashboard and apply
the same one here (and audit the other list screens while at it, per the note above).

**Moved to the tablet-form-factor-support checklist (2026-08-22):** gregory asked for this to become
the next active work on that initiative's PR rather than sit here. Now tracked as step 14 in
[tablet-form-factor-support/CHECKLIST.md](architecture/tablet-form-factor-support/CHECKLIST.md) — this
entry stays for the original evidence/reasoning, the checklist step is the one to pick up.

## 44. Desktop has no refresh affordance for pull-to-refresh screens

**What:** list screens (Issues among them) refresh via swipe/pull-to-refresh, a touch-only gesture.
Raised 2026-08-21 during step 12a's manual desktop regression check: on the desktop build there's no
mouse/keyboard equivalent visible — no refresh button, no keyboard shortcut.

**Why deferred:** this is a design question (what the desktop affordance should be — a toolbar
button, `Ctrl+R`, something else), not a bug with an obvious fix, and out of scope for step 12a's
`ResultBus` key rename. Not investigated further — no file:line surveyed yet for which screens use
pull-to-refresh or whether any already special-case desktop.

**Fix, if wanted:** survey pull-to-refresh call sites (`grep -rn "PullToRefresh\|pullRefresh"`) and
decide a desktop-appropriate trigger per the `adaptive` skill's guidance on pointer/keyboard input
devices.

**Moved to the tablet-form-factor-support checklist (2026-08-22):** gregory asked for this to become
the next active work on that initiative's PR rather than sit here. Now tracked as step 15 in
[tablet-form-factor-support/CHECKLIST.md](architecture/tablet-form-factor-support/CHECKLIST.md) — this
entry stays for the original evidence/reasoning, the checklist step is the one to pick up.

## 48. `page_size` is a no-op on the unpaginated user-stories request

**Where:** `feature/userstories/data/src/commonMain/kotlin/com/grappim/taigamobile/feature/userstories/data/UserStoriesApi.kt:38-40,64`.

**What:** noticed while investigating #386 (see
`docs/issues/386-kanban-timeout-unfiltered-userstories-fetch.md`). `applyUserStoryParams()`
unconditionally appended `page_size` to every `GET userstories` request, and separately
`getUserStories()` adds the `x-disable-pagination: true` header whenever `params.page == null`.
The header, per the code's own comment, makes the Taiga server ignore pagination — and therefore
`page_size` — entirely, regardless of its value. Every production caller left `page` unset (the
only one being `GetKanbanDataUseCaseImpl`), so `page_size` was always sent and always ignored.

**Fix (2026-09-07):** `applyUserStoryParams()` now only appends `page_size` when `params.page !=
null` — i.e. only for actual paginated calls, matching the header's own `params.page == null`
condition right above it. Verified with `./gradlew jvmTest` (full suite, clean) and
`ktlintCommonMainSourceSetCheck` on the module.

## 49. Kanban fetches `filters_data` twice on load

**Where:** `feature/kanban/ui/src/commonMain/kotlin/com/grappim/taigamobile/feature/kanban/ui/KanbanViewModel.kt:51-54,110-119`
and `feature/kanban/domain/src/commonMain/kotlin/com/grappim/taigamobile/feature/kanban/domain/GetKanbanDataUseCase.kt:49`.

**What:** noticed while walking through #386's request list with gregory. `KanbanViewModel.init`
fires `getKanbanData()` and `loadFiltersData()` at the same time. `getKanbanData()` calls
`getKanbanDataUseCase.getData()`, which calls `filtersRepository.getStatuses(UserStory)`
(`GetKanbanDataUseCase.kt:49`) to get the board's status columns. Independently,
`loadFiltersData()` calls `filtersRepository.getFiltersData(UserStory)` directly, to populate the
filter dropdown (tags/assignees/etc., stored in `allFilters`). Both hit the exact same endpoint
(`GET userstories/filters_data?project=<id>`) with the exact same params —
`FiltersRepositoryImpl.getStatuses()` is itself just `getFiltersData()` plus picking statuses out
of the result (`FiltersRepositoryImpl.kt:31-33`), so the first call's response already contains
everything the second call needs.

**Consequence:** none functionally — both calls succeed and each path gets what it needs. It's a
redundant round trip on every Kanban load/refresh, not a correctness bug.

**Fix (2026-09-07):** threaded the already-fetched `FiltersData` through the domain layer instead of
fetching it twice. `GetKanbanDataUseCaseImpl.getData()` now calls `filtersRepository.getFiltersData()`
once, derives `statuses` from it locally (`Status(color, id, name)` per entry, replacing the
`getStatuses()` call), and returns the raw `FiltersData` on a new `KanbanData.filtersData` field
(defaulted, so existing test-literal `KanbanData(...)` constructions were unaffected).
`KanbanViewModel.init` no longer calls `loadFiltersData()` — `getKanbanData()`'s `onSuccess` now sets
`allFilters = result.filtersData` directly (before computing `computeSwimlaneFilters`, which also
incidentally fixed a latent race: `allFilters` is now populated synchronously by the time the swimlane
filters are first computed, instead of depending on `loadFiltersData()`'s independent coroutine having
already completed). `loadFiltersData()` itself, and the `onRetryFilters`/`filtersError`/
`isFiltersLoading` state wired to it, were left in place unchanged as a manual retry path — see #50
for the follow-up this created (that retry UI is no longer reachable automatically, since filters can't
fail independently of the board fetch anymore). Updated `GetKanbanDataUseCaseTest.kt` (stub
`filtersDataResult`/`filtersDataThrows` instead of `statusesResult`/`statusesThrows`) and
`KanbanViewModelTest.kt` (removed the two `on init - loadFiltersData ...` tests whose premise no
longer holds, strengthened `on init - getData success/failure` to assert `filtersRepository`'s
`getFiltersData` is never called, rewrote `onRetryFilters`'s test around the new manual-only flow, and
fixed the `givenBoard` test helper — used by all `computeSwimlaneFilters - ...` tests — to route filter
data through `KanbanData.filtersData` instead of the now-unused `filtersRepository.filtersDataResult`
stub). Verified with `./gradlew jvmTest ktlintCheck` (full suite, clean) and
`./gradlew koverXmlReport :koverVerify` (floor still met).

**Follow-up #50 resolved (2026-09-07):** the fix above left `onRetryFilters`/`filtersError`/
`isFiltersLoading`/`loadFiltersData()` in place as an unreachable manual-only path (logged separately
as revisit #50). Investigated which of Kanban's board data and the filter list can genuinely fail
independently, comparing against every other screen that injects `FiltersRepository`: Scrum Backlog,
Epics and Issues (list screens) all keep a real standalone `loadFiltersData()` because their main data
(a paginated list) renders fine with zero knowledge of filters — filters there are a pure add-on
feature. UserStory/Task/Epic/Issue detail use cases and `SprintsRepositoryImpl`, by contrast, all fetch
filters/statuses *inside* the same `coroutineScope`/`resultOf` as the rest of the entity's data, with
no independent filters state — because those screens can't render without it. Kanban was already
architecturally in the second group even before this fix (`GetKanbanDataUseCaseImpl` already needed
`getStatuses()` bundled into its own `resultOf` to build `storiesByStatus` — the board's columns *are*
the statuses), so the old standalone `loadFiltersData()`/`filtersError`/`onRetryFilters` was Pattern-1
shape copy-pasted onto a Pattern-2 screen, not a deliberate design fetching genuinely independent data.
Removed `onRetryFilters`, `filtersError`, `isFiltersLoading` from `KanbanState`; removed
`loadFiltersData()` and the now-unused `filtersRepository` constructor param from `KanbanViewModel`
(the `FiltersRepository` import went with it — `FiltersData`/`Statuses` still come from
`feature.filters.domain`, so no build-file change was needed); updated `KanbanScreen.kt`'s
`KanbanFilters`/`FilterModalBottomSheetWidget` call site to pass a literal `filtersError =
NativeText.Empty` instead of state fields that no longer exist (the shared
`FilterModalBottomSheetWidget`/`FilterErrorContent` widget itself was left untouched — Issues/Epics/
Scrum still route real independent failures through it). Removed the matching
`KanbanViewModelTest.kt` scaffolding (`FakeFiltersRepository`, `testException` import, every
`filtersRepository.filtersDataResult = FiltersData()` no-op stub line, the `onRetryFilters` test).
Verified with `./gradlew jvmTest ktlintCheck` (full suite, clean), `./gradlew koverXmlReport
:koverVerify` (floor still met), and a repo-wide grep confirming no remaining Kanban-side reference to
`filtersError`/`isFiltersLoading`/`onRetryFilters`/`loadFiltersData` (Scrum/Epics/Issues's own,
legitimate copies are untouched).

## 51. Switching drawer sections is recorded on the back stack, so back cascades through prior sections

**Where:** `core/navigation/src/commonMain/kotlin/com/grappim/taigamobile/core/navigation/Navigator.kt`
— `goToTopLevel()` (lines 92-107) and `goBack()` (lines 35-47);
`core/navigation/src/commonMain/kotlin/com/grappim/taigamobile/core/navigation/NavigationState.kt:28-33`
(`topLevelStack: NavBackStack<NavKey>`, `currentTopLevelKey = topLevelStack.last()`).

**What:** reported by gregory (2026-09-07): navigate Epics → Issues via the drawer, then press back —
lands on Epics instead of wherever was open before Epics (or exiting the app), which reads as
unexpected. Traced to the mechanism: `topLevelStack` is a real stack, not a "currently selected
section" pointer. `goToTopLevel(key)` (`Navigator.kt:92-99`) removes any existing entry for that
section's class then `add(key)s` it — so switching sections *pushes*, it doesn't replace. `goBack()`
(`Navigator.kt:35-41`) pops `topLevelStack` whenever the current screen is itself the top of its
section's sub-stack, so a chain of drawer taps (Epics → Issues → Kanban → …) builds a stack of
sections that back walks through one at a time, most-recent-first, before ever reaching whatever was
open before the first drawer tap. `NavigationState.kt:20-21`'s own doc comment confirms this is by
design ("`topLevelStack` records which drawer section is active"), not an oversight — but it's a
different UX model than the typical drawer/bottom-nav pattern (Android's own bottom-nav guidance,
most drawer apps) where switching top-level destinations does *not* grow the back stack and back
either returns to the single previous screen or exits.

**Consequence:** every drawer navigation the user makes silently extends how many back-presses it
takes to leave the app, and the "previous section" back lands on is whichever was tapped most
recently — not necessarily the one the user thinks of as "before this."

**Why deferred:** UX behavior change to a core, deliberately-designed piece of shared navigation
infrastructure (`Navigator`/`NavigationState` back all top-level nav — drawer, rail, permanent drawer
across phone/tablet/desktop per the tablet-form-factor-support work), not something to redesign as a
side note. Needs a decision on the intended model, not just a code change.

**Fix, if wanted:** the conventional alternative is what `resetSubStackTo()` already does for
re-tapping the *active* section (`Navigator.kt:109-116`, `topLevelStack[lastIndex] = key` — replace,
not push) — applying the same replace-not-push shape to `goToTopLevel()` would make switching
sections never grow `topLevelStack` past whatever depth it already had, so back would skip past
previously-visited sections entirely and go straight to wherever the user was before entering the
drawer flow (or exit, if that was the start destination). Confirm with gregory this is the wanted
model before changing it — the current design may be intentional to let users "walk back" through
their drawer navigation history, which is also a defensible choice some apps make deliberately.

**Fix (2026-09-07):** gregory confirmed the replace-not-push model. Changed `goToTopLevel()`
(`Navigator.kt`) to do exactly that — `topLevelStack[topLevelStack.lastIndex] = key` instead of the
old `removeAll { it::class == key::class }` + `add(key)`, mirroring `resetSubStackTo()`'s shape. This
also made the `key::class == state.startKey::class -> clear()` special case unnecessary and it was
removed: since every `goToTopLevel()` call now replaces rather than grows the stack, there's no
accumulated history to clear regardless of which section is the target. `goBack()`/`canGoBack()`
(`Navigator.kt:35-50`) were left untouched — their existing `topLevelStack.size > 1` checks now simply
never trigger post-fix (the stack is invariant at size 1 outside of `resetTo()`), which is the correct
behavior with no code change needed there: back at any section's root now falls through to the
system/exit instead of walking through previously-visited sections. Confirmed no other file reads
`topLevelStack`/`goToTopLevel`/`currentTopLevelKey` (grepped repo-wide) — **this grep was
insufficient**: it only found direct readers of the changed state, not a caller depending on
`goBack()`'s postcondition built on top of it. `ProjectSelectorScreen`'s login-abandon back
handling relied on `goBack()` actually popping `topLevelStack` past `Login`, without reading any
of the three symbols directly — see
`docs/issues/2026-09-08-project-selector-back-after-login-does-nothing.md` for the regression this
caused and its fix. Updated `NavigatorTest.kt`'s six affected tests (renamed
`navigate to another top level key switches section...` → `...replaces the section...`; replaced
`navigate to the start key clears the top level stack` / `navigate to a top level key already in the
stack moves it to the top` with a single `navigate between top level keys never grows the top level
stack`; rewrote `goBack at a sub stack root pops the top level stack` → `goBack at a top level section
root is not handled...`; updated `canGoBack is false only at the start destination` →
`...at any top level section root, true only inside a sub stack`; fixed the payload-identity test's
expected stacks) to assert the new invariant. Verified with `./gradlew :core:navigation:jvmTest`
(12/12 green), full `./gradlew jvmTest` (all green, no cross-module fallout), and
`./gradlew :core:navigation:ktlintCommonMainSourceSetCheck :core:navigation:ktlintCommonTestSourceSetCheck`
(clean).


---

## 54. `containsMention` triggers a wasted watchers-refresh for a `@typo'd-name` that isn't a real member

**What:** raised by gregory (2026-09-11) right after the watchers-refresh-on-mention fix landed
(`66c8d21f`, see
[docs/architecture/mention-tagging-support/IMPLEMENTATION_PLAN.md](../architecture/mention-tagging-support/IMPLEMENTATION_PLAN.md)'s
added note). `containsMention(text)` (`uikit/src/commonMain/kotlin/com/grappim/taigamobile/uikit/widgets/editor/MentionQuery.kt`)
is a pure syntactic check — it mirrors the server's `\B(@)([\w.-]+)\b` regex
(`taiga-back`'s `mentions.py:48`) but has no idea whether the matched token is an actual project
member.

So posting a comment or description containing `@non-present` (a token that doesn't resolve to a
real team member) still makes `containsMention()` return `true`, which still triggers
`WorkItemWatchersDelegate.refreshWatchers()` — called from `createComment()`/
`onNewDescriptionUpdate()` in all four work-item ViewModels (`TaskDetailsViewModel.kt`,
`IssueDetailsViewModel.kt`, `UserStoryDetailsViewModel.kt`, `EpicDetailsViewModel.kt`). Server-side,
`mentions.py:66-69` silently leaves an unresolvable username as plain text and adds no watcher (per
the plan's "Server contract" section), so the refresh just re-fetches the same watchers list that
was already in state — a harmless but unnecessary `getUpdateWorkItem` + `getUsersList` round-trip.

**Why not fixed inline:** low severity (the row-based autocomplete only lets a user *insert* a
mention by picking a real member from suggestions, so a bogus `@name` only reaches the server via
manual edits or pasted text — not the normal flow) and the fix is a small, separate, independently
testable change — not worth folding into the watchers-refresh fix's diff.

**Fix (2026-09-11):** added `containsKnownMention(text, knownUsernames)` next to `containsMention`
in `MentionQuery.kt` — same syntactic regex match, narrowed to usernames present in a supplied
collection (server does an exact, case-sensitive `username=` lookup per `mentions.py:59-69`, so the
comparison is case-sensitive too, not case-insensitive). All 8 call sites across the four work-item
ViewModels (`createComment`/`onNewDescriptionUpdate` in `TaskDetailsViewModel.kt`,
`IssueDetailsViewModel.kt`, `UserStoryDetailsViewModel.kt`, `EpicDetailsViewModel.kt`) switched from
`containsMention(text)` to `containsKnownMention(text, mentionsState.value.members.map { it.username })`
— the same team-members list already loaded via `WorkItemMentionsDelegate.loadMembers()` on init for
the autocomplete row, so no new network call. Added `MentionQueryTest.kt` coverage for the new
function (known/unknown/empty-list/case-sensitivity/no-at-sign) and, per ViewModel, two tests
asserting `watchersState.value.watchers` does/doesn't change after a comment or description
containing a known-vs-unknown `@mention` (`getTeamMember()`'s test factory gained a `username`
override param for this). Verified with full `./gradlew jvmTest` (1860 green), `ktlintCheck`, and
`:koverVerify` (floor still holds).

## 61. `EditDescriptionContentTest`'s preview assertion doesn't wait for async Markdown parsing

Found during markdown-editor checklist step 7 (2026-11-14). `MarkdownTextWidget`'s renderer
(`com.mikepenz:multiplatform-markdown-renderer`) parses off the first composition, so right after
toggling Preview the rendered text isn't in the semantics tree yet. Step 7's
`WikiCreatePageScreenContentTest` failed on exactly that (the preview `Box` measured 0px) until it
waited with `waitUntil { onAllNodesWithText("plain strong", substring = true).fetchSemanticsNodes().isNotEmpty() }`.
`EditDescriptionContentTest.previewRendersMarkdownAndSwitchingBackKeepsTextAndSelection`
(`feature/workitem/ui/src/jvmTest/.../editdescription/`) asserts the same text with a bare
`onNodeWithText(...).assertExists()` and passes today, so it's either timing-dependent (a latent
flake) or something in its layout makes the parse land sooner. Add the same `waitUntil` there.

**Fix (2026-11-15):** markdown-editor checklist step 10 found it no longer passing at all, not just flaky: it failed on
every run, on a clean tree too. The bare `onNodeWithText("plain strong", substring = true).assertExists()` became
`waitUntil(timeoutMillis = 5_000) { onAllNodesWithText("plain strong", substring = true).fetchSemanticsNodes().isNotEmpty() }`.
Passed 3/3 with `--rerun`, then the full `jvmTest`. The longer timeout matches `docs/revisit.md` entry 63.

## 55. CLAUDE.md's "grappim-kit Modules" section had become a worked-example catalogue

Listed in `docs/revisit.md`'s index table, but the section body was never written. CLAUDE.md's
"grappim-kit Modules" section had grown to ~180 lines of per-swap narrative (eleven swaps). That is
the shape CLAUDE.md's own "Keeping this file lean" rule says to move out into `docs/`, the same way
the Kover heuristics went to `docs/testing/kover-coverage-heuristics.md`.

**Fix (2026-11-22):** moved the per-swap narrative verbatim to
[docs/grappim-kit/swaps.md](../grappim-kit/swaps.md). CLAUDE.md keeps a short section that links to
it, plus the general rules the swaps taught (diff published sources first, same-package implicit
references, `api` vs `implementation`, central `build-logic` wiring, kover aggregation on deletion,
explicit Koin providers, `androidApp` DI being invisible to `KoinGraphTest`, keeping persisted
identifiers stable).

## 56. Two unused vector copies of the old launcher logo, plus an unused tint color

`androidApp/src/main/res/drawable/ic_launcher_foreground.xml` and its byte-identical copy
`uikit/src/commonMain/composeResources/drawable/ic_launcher_foreground.xml` are a split two-colour
fir tree — the original project's logo, not the current forest illustration. Nothing references
either: the adaptive icon and the splash screen (`androidApp/src/main/res/values/themes.xml:20`)
both use the raster `@mipmap/ic_launcher_foreground`, and no Kotlin file uses a
`Res.drawable.ic_launcher_foreground` accessor (grep, 2026-10-28). The `androidApp` copy also
shadows the mipmap's name, which misled the issue 450 investigation
(`docs/issues/450-add-monochrome-icon.md`) into treating it as the current logo.

`ic_launcher_foreground_tint` (`androidApp/src/main/res/values/colors.xml`,
`values-night/colors.xml`) is also defined and referenced nowhere; remove it with them.

Desktop packaging (`art/taiga-mobile-logo.*`), iOS (`AppIcon.appiconset`) and the in-app logo
(`uikit`'s `taiga_mobile_logo.png`) don't use these files either (checked 2026-10-30).

A removal was made and reverted in PR 451 after an install showed a black icon background. The black
came from `ic_launcher_background_tint`, which was black in light mode and has since been replaced
with white, so it is not a reason to keep these files.

**Trigger:** any time; optional cleanup. Build both Android flavors and the desktop jar after
deleting, and check the launcher icon on a device.

**Fix (2026-11-22):** deleted both `ic_launcher_foreground.xml` copies and the
`ic_launcher_foreground_tint` color from `values/` and `values-night/`. A repo-wide grep turned up
no references first. Both Android flavors and the desktop jar build. On `Pixel_10a` (API 37) the
fdroid debug splash still shows the current forest illustration on white, since it draws
`@mipmap/ic_launcher_foreground` just like the adaptive icon does.

## 60. `MarkdownTextWidget` applies its `modifier` twice when `onClick` is null

Found during markdown-editor checklist step 6 (2026-11-14). `MarkdownTextWidget`
(`uikit/.../widgets/text/MarkdownTextWidget.kt`, the `Markdown(modifier = ...)` call) builds its
modifier as `modifier.then(if (onClick != null) Modifier.clickable { … } else modifier)`, so with
no `onClick` the caller's modifier chain runs twice. Padding is doubled, and passing
`Modifier.verticalScroll(...)` nests a scroll inside itself and crashes with "Vertically scrollable
component was measured with an infinity maximum height constraints". The `else` branch should be
`Modifier`. The edit-description Preview works around it by putting the scroll on a wrapping
`Box` (`WorkItemEditDescriptionScreen.kt`).

**Check:** every `MarkdownTextWidget(` call site that passes a `modifier` and no `onClick`. A
padding modifier there renders with double padding today, so fixing it changes spacing on screen.
Drive those screens on the emulator before and after.

**Fix (2026-11-22):** the `else` branch is now `Modifier`. Two call sites pass a padding modifier
and no `onClick`. On `Pixel_10a` (420 dpi): `CommentsSectionWidget`'s comment text now sits 11 px
(4 dp) right of the avatar, where it used to be 8 dp. `CustomFieldsWidget`'s read-only rich-text
value sits 42 px (16 dp) inside its box, lined up with the plain-text field above it, where it used
to be 32 dp. `WorkItemEditDescriptionScreen`'s wrapping-`Box` workaround still works and was left as it is.

## 62. `CreateCommentBar`'s Markdown toolbar still edits the text while offline

Found during markdown-editor checklist step 9 (2026-11-15). When `isOffline` is true the comment field is disabled
(`enabled = !isOffline`) and the send button too, but `MarkdownToolbar` has no `enabled` parameter, so its formatting
buttons still apply transforms to the text the user can't otherwise edit. Nothing is sent, so it's cosmetic. Per the
Offline State Pattern in CLAUDE.md, write actions should be disabled offline: give `MarkdownToolbar`
(`uikit/.../widgets/editor/MarkdownToolbar.kt`) an `enabled` flag that the formatting buttons respect, and pass
`!isOffline` from `CreateCommentBar`. The other three toolbar sites don't disable their fields offline, so check
whether they should too before deciding the flag's scope.

**Fix (2026-11-22):** `MarkdownToolbar` gained `enabled: Boolean = true`, and the formatting
buttons use `enabled && !isPreview`. Only `CreateCommentBar` passes `!isOffline`, because the other
three sites (`WikiCreatePageScreen`, `WorkItemEditDescriptionScreen`, `CreateTaskScreen`) keep their
text fields editable offline, so their toolbars stay enabled to match. Added
`MarkdownToolbarTest.formattingButtonsAreDisabledWhenNotEnabled`. On `Pixel_10a`, with airplane mode
on, the Bold/Italic buttons' clickable nodes report `enabled="false"`, and they come back once the
network returns. The Edit/Preview toggle stays enabled.

## 63. Markdown-preview UI tests wait with `waitUntil`'s 1 s default, which times out under a full `jvmTest` run

Found during markdown-editor checklist step 10 (2026-11-15). `CreateCommentBarTest.previewRendersTheMarkdownAndEditRestoresTheField`
(`uikit/src/jvmTest/.../widgets/CreateCommentBarTest.kt:146`) failed once with `ComposeTimeoutException: Condition still not
satisfied after 1000 ms` during a full `./gradlew jvmTest ktlintCheck … compileKotlinIosArm64` run that overlapped an emulator
cold boot, then passed 3/3 on its own (`--rerun`). The renderer parses asynchronously, and 1 s isn't enough headroom on a
loaded machine. Step 10's `WorkItemDescriptionWidgetTest` waits with `timeoutMillis = 5_000`. Do the same for the other
`waitUntil`s that wait on rendered Markdown: `CreateCommentBarTest`, `WikiCreatePageScreenContentTest`,
`CreateTaskScreenContentTest`.

**Fix (2026-11-22):** the `waitUntil` in all three tests now passes `timeoutMillis = 5_000`.
ktlint wrapped the longer call onto three lines. Full `./gradlew jvmTest` is green.

## 64. `androidApp` has no detekt/ktlint, so CI never lints it

Found 2026-11-21 (PR #491): `./gradlew :androidApp:ktlintCheck :androidApp:detekt` failed with "Task not found".
`configureLinting()` (`build-logic/convention/src/main/kotlin/com/grappim/taigamobile.buildlogic/Quality.kt`) is only
called from `KmpLibraryConventionPlugin` and `KmpLibraryComposeConventionPlugin`, so the `taigamobile.android.application`
module (`MainActivity.kt`, `TaigaApp.kt`, the flavor `AppUpdateModule`s) is skipped by `code_analysis.yml`'s root
`./gradlew detekt` / `ktlintCheck`. Fix: call `configureLinting()` from the Android application convention plugin too,
check that its source-set layout (`src/main`, `src/gplay`, `src/fdroid`) is covered, and fix whatever findings it
surfaces. It touches `build-logic/`, so the commit needs a `Gate-change:` line.

**Fix (2026-11-22):** `AndroidApplicationConventionPlugin` now calls `configureLinting()`.
ktlint-gradle picked up the `main`/`gplay`/`fdroid` source sets on its own. detekt reported
`NO-SOURCE` at first: on AGP 9's built-in Kotlin, the Kotlin source sets in the `kotlin` extension
exist, but their `srcDirs` are empty. The directories live on the Android source sets instead
(`ApplicationExtension.sourceSets[*].kotlin.directories`), which `configureLinting()` now adds.
detekt's report confirms it scanned all 11 `androidApp` files (0 findings). ktlint found 4 issues
(`class-signature` in `AppInfoProviderImpl`, `final-newline` in `CrashlyticsTree`,
`import-ordering` in `ImageLoaderProvider`), all fixed by `ktlintMainSourceSetFormat`.

## 59. Read-only Markdown rendering likely diverges from Taiga's (single newlines, 2-space nested lists)

Found during markdown-editor checklist step 1 (2026-11-14). Taiga renders with Python-Markdown
plus `nl2br`, so a single newline in a description is a hard `<br>`. Nested lists need 4-space
indentation: `- a\n  - b` renders flat (see
[markdown-editor IMPLEMENTATION_PLAN.md](features/markdown-editor/IMPLEMENTATION_PLAN.md), Open
questions → 1). `MarkdownTextWidget` (`uikit/.../widgets/text/MarkdownTextWidget.kt`) passes
the text straight to `multiplatform-markdown-renderer`, with only `@mention` rewriting. That
renderer is CommonMark/GFM, so a single newline should come out as a soft break: a description
typed as two lines on the web would show as one line in the app. **Unverified on device.** It's
inferred from the renderer's flavour and the lack of any newline preprocessing.

**Check:** save `line one\nline two` as a description on the local instance and open it on the
emulator. A fix (e.g. turning single newlines into hard breaks outside code blocks before
rendering) belongs with the markdown-editor work, if option A's Preview lands, or on its own.

**Fix (2026-11-22):** confirmed on the emulator first: a user story saved via the API as
`line one\nline two` showed as one line, while Taiga's own `description_html` had a `<br>`.
`MarkdownTextWidget` now passes `markdownAnnotator(config = markdownAnnotatorConfig(eolAsNewLine = true))`
to `Markdown`. `multiplatform-markdown-renderer` 0.46.0 then emits each paragraph `EOL` token as
`\n` rather than a space. It's a renderer setting, not a text rewrite, so `sourceOffset`'s
checkbox-toggle mapping is unaffected. An explicit hard break (two trailing spaces) still gives
one break, not two (the library skips the `EOL` after a `HARD_LINE_BREAK`). Code blocks are unchanged.
`MarkdownTextWidgetRenderTest` (`uikit` `jvmTest`) covers it and fails without the fix.

**2-space nested lists were left as they are, on purpose.** The app nests `- a\n  - b`, while
Taiga renders it flat. The app's own editor indents with 4 spaces (`MarkdownFormatting.kt`'s
`INDENT`), so text written in the app nests in both places. Only text written elsewhere with
2 spaces differs, and the app's nesting is what its author meant. Flattening it to match Taiga
would mean writing a preprocessor that makes the app render worse.

## 47. `guardrails.yml`'s `push` trigger on `master` still diffs the wrong range after a release merge

**Where:** `.github/workflows/guardrails.yml`, "Work out the range to check" step, the `else`
branch (the `push` event path, used for pushes to `dev` and `master`).

**What:** fixed the `pull_request` path for `release/* -> master` PRs in this session (PR #379,
v2.2.0) — it now diffs `origin/dev..HEAD` instead of `origin/master..HEAD`, since master only
advances on releases and the old range re-checked weeks of already-gated dev history. The `push`
path has the identical root problem and was **not** touched: once a release PR merges,
`push: branches: [master]` fires with `github.event.before` = the previous master tip (the last
release) and `HEAD` = the new tip (the whole dev backlog just merged in). That range will re-trip
the same old, already-gated commits this session just fixed the PR-side check for.

**Consequence:** low — the merge has already happened by the time this run fires, so a failure here
doesn't block anything (unlike the PR check). It just leaves a red X on `master`'s history after
every release, which is misleading (it reads as "this release broke guardrails," but the commits it
flags predate the release entirely).

**Why deferred:** out of scope for unblocking PR #379, which only needed the `pull_request` path
fixed. Same fix shape applies (`before` should become `dev`'s tip rather than the previous
`master` tip when the pushed range looks like a release merge), but it needs its own verification —
there's no in-flight release-merge push to test against right now, and `github.event.before` isn't
easily fake-able locally the way `check-guardrails.sh <range>` is.

**Trigger:** next time a release PR merges into `master`, check whether the resulting `push`-triggered
guardrails run on `master` failed. If it did (for the reason above, not a real new violation), fix
the `else` branch the same way: when the event is a push to `master` and `before` is not an ancestor
of `dev`'s current tip reachable within the release-only commits, use `dev`'s merge-base instead.

**Closed (2026-11-22), not fixed:** the misleading red X only happened once. Re-running
`.github/scripts/check-guardrails.sh "<merge>^1..<merge>"` locally on each release merge into
`master` gives the same results as CI did: v2.2.0 (`5702b4d6`) fails, and v2.2.1 (`155a641b`),
v2.2.2 (`910971c8`), v2.2.3 (`40ae4d4d`) and v2.3.0 (`1af1e815`) all pass. v2.2.0's range was
the only one holding ungated commits. 7 of the 9 flagged commits predate the workflow itself
(`80df72e2`, #353). The other 2 are Renovate's detekt and composeRules bumps (#340, #341), merged
the next day without a `Gate-change:` line. Every later release range holds only commits that
already passed guardrails on their way into `dev`, so the push range is clean without any special
case. A future failure on that run is therefore a real signal (an ungated commit reached `dev`),
not noise, and the `else` branch stays as it is.

## 58. `apk-size-check` runner is killed on Gradle-wrapper bump PRs

On PR #466 (Gradle 9.8.2 → 9.9.1, 2026-11-13) the `apk-size-check` job was cancelled twice with
`The runner has received a shutdown signal` — once mid base-APK build (run 42865533809, first
attempt), once in the diff step on the rerun. The AGP bump PR #448, run the same day on the
unchanged wrapper, passed the same job. Unverified hypothesis: the job builds the PR head then
checks out the base in the same runner, so a wrapper bump leaves two different Gradle daemons
resident and the runner runs out of memory. A `./gradlew --stop` between the two builds would
test it.

**Trigger:** the next Renovate Gradle-wrapper PR failing this job the same way.

**Closed (2026-11-22), did not reproduce:** the next Renovate wrapper PR, #482 (Gradle 9.9.1 →
9.9.2, merged 2026-11-20), passed `apk-size-check` in 10m27s with the job unchanged (no
`./gradlew --stop` added). So the two-daemons/out-of-memory guess is not confirmed, and #466's
cancellations look like runner flakiness rather than something the wrapper bump causes. Reopen
with the run id if a wrapper PR fails this job the same way again.

## 53. Broader excessive-requests audit: possible filter-driven double list-fetch, no search debounce anywhere

**What:** raised by gregory (2026-09-07) right after commit `0c34a570` fixed Kanban firing
`filters_data` twice on load (resolving #49/#50) — the underlying problem (the app making more
Taiga API calls than it needs to) is probably not unique to Kanban. This entry is a lead list from
a quick grep-based survey, not a diagnosis — nothing here should be fixed without first confirming
it with real network traffic (see "How to confirm" below).

**Lead 1 — filter-load may double-fetch the paginated list on `IssuesViewModel`/
`EpicsViewModel`/`ScrumBacklogViewModel`, but only when the user already has saved filters:**
- `feature/issues/ui/.../list/IssuesViewModel.kt:53-69`,
  `feature/epics/ui/.../list/EpicsViewModel.kt:55-75`,
  `feature/scrum/ui/.../backlog/ScrumBacklogViewModel.kt:53-71` — each exposes its paginated list as
  `combine(session.xFilters, searchQuery).flatMapLatest { ... xRepository.getXPaging(...) }`, and
  each `init` also calls `loadFiltersData()`, whose `onSuccess` calls
  `session.changeXFilters(_state.value.activeFilters.updateData(result))` — writing to the exact
  `StateFlow` the paging `combine` watches.
- Traced `FiltersStorageImpl` (`core/storage/.../FiltersStorageImpl.kt`): `xFilters` is
  `dataStore.data.map { ... }.stateIn(scope, Eagerly, FiltersData())`, and `FiltersData.updateData`
  (`feature/filters/domain/.../FiltersData.kt`) maps over `this` (the *current* `activeFilters`),
  so on a **fresh session with no filters selected**, `activeFilters` is the all-empty default and
  `updateData` produces another structurally-equal all-empty `FiltersData` — StateFlow's built-in
  conflation (drops consecutive `equals()`-equal values) means this write likely does **not**
  re-emit, so no second list fetch happens in the common cold-start case. But once a user has
  previously selected any filter (assignee, status, tag…), `activeFilters` is non-empty at init,
  and `updateData` refreshes each selected item's `name`/`color`/`count` from the freshly-fetched
  server data — genuinely changing the value in the common case (counts drift as project data
  changes) — which *would* re-trigger `combine` → `flatMapLatest` → a second call to the paginated
  list endpoint. **Not yet confirmed** — this is inference from reading the conflation contract, not
  an observed trace.
- A background survey agent checked whether `loadFiltersData()` itself is called more than once per
  screen (it isn't, in Issues/Epics/Scrum — each calls it exactly once) and whether
  `DashboardViewModel.loadAll()`'s 4 parallel `init` launches overlap endpoints (they don't — each
  hits a distinct use case). Neither of those is a lead; the StateFlow-driven re-fetch above is the
  one worth tracing.

**Lead 2 — no debounce anywhere in the codebase** (`grep -rn debounce --include=*.kt` — zero hits).
`IssuesViewModel`, `EpicsViewModel`, `ScrumBacklogViewModel`, and
`feature/projectselector/ui/.../ProjectSelectorViewModel.kt:45` all wire `searchQuery` straight into
a `combine(...).flatMapLatest` that drives paging — every keystroke starts a new request and
`flatMapLatest` cancels whatever was still in flight, so a fast typist likely initiates one HTTP
request per keystroke (mostly aborted, not completed) rather than one per pause. Adding
`.debounce(300)` (or similar) before these `flatMapLatest` calls is the standard fix, once this is
confirmed worth doing.

**Resource for verifying any of this: the local `taiga-mcp` server**
(`/home/gregory/proj/grappim/taiga-mcp/`, gregory's own MCP server — `mcp__taiga-mcp__taiga_request`
tool) talks to the same local Taiga instance the app is configured against
(`http://localhost:9000/` per this session's memory). It's a fast way to independently issue the
same raw requests a screen *should* need and compare against what the app's Ktor client actually
sends, without setting up a full proxy — useful as a sanity check once real request logs are
captured, not a replacement for them.

**How to actually confirm any of this (not done here):** capture real per-screen request counts —
either enable Ktor call logging into the desktop `FileLogger` output (`core/logger`, see CLAUDE.md's
Logging section) or run a local proxy — for Issues, Epics, and Scrum Backlog cold loads (with and
without a previously-saved filter selection), and for typing in each screen's search box. Confirm an
actual duplicate before changing any production code.

**Trigger:** pick up as a standalone investigation (`investigate-issue` skill) once gregory wants to
prioritize it.

**Fix (2026-11-22):** confirmed on the emulator with real request counts, and it turned up a worse
bug: a saved filter could be **erased** after process death (1 restore in 5), because
`FiltersStorageImpl`'s `StateFlow`s started from a placeholder `FiltersData()` and the ViewModels
merged the server's filter data into that placeholder and wrote it back. Lead 1 was real but
narrower than described here: the list reloads only when a selected item's count has changed
since it was saved. The placeholder also caused an unfiltered first fetch after every restore.
Lead 2 was confirmed on all four search screens. Fixed in three commits: filter flows without a
placeholder plus `FiltersStorage.refresh*Filters()` doing the merge inside `dataStore.edit {}`;
the paging `combine` keyed on `FiltersData.selectsSameItemsAs` (ids only); and
`debounceSearchQuery()` (`utils/ui/.../SearchQuery.kt`, 300 ms, empty query immediate) on
Issues, Epics, Backlog and Project Selector. Re-verified on the emulator: a restore makes one
filtered list request and keeps the filter (6/6), and typing "issue" makes one request. Full
writeup: [docs/issues/2026-11-22-excessive-list-requests-and-filter-wipe.md](../issues/2026-11-22-excessive-list-requests-and-filter-wipe.md).

## 65. `FiltersStorage.kanbanFilters` has no consumer

`FiltersStorage.kanbanFilters`/`changeKanbanFilters` (`core/storage/.../FiltersStorage.kt`) and the
`filters_kanban` DataStore key in `FiltersStorageImpl` are referenced only by `FiltersStorageImpl`,
`FakeFiltersStorage` and `FiltersStorageImplTest` (`grep -rn kanbanFilters --include=*.kt`, 2026-11-22).
Kanban's own filtering doesn't go through it. Noticed while fixing revisit entry 53
(`docs/issues/2026-11-22-excessive-list-requests-and-filter-wipe.md`), left alone to keep that diff
on topic.

**Fix, if wanted:** either delete the API, its key and its tests (check that no persisted user data
under `filters_kanban` needs migrating; `resetFilters()` clears it anyway), or wire Kanban's filter
selection through it if Kanban should remember filters like Issues/Epics/Backlog do. That second
option is a product question for gregory.

**Fix (2026-11-23):** deleted. The API had no consumer from the start: #210 (2026-02-07) added it
to the old `Session.kt` alongside Kanban's filter UI, but `KanbanViewModel` kept its selection in
memory per swimlane (`filtersBySwimlane`) and never called it. A single stored `FiltersData` also
can't hold per-swimlane selections. Removed `kanbanFilters`/`changeKanbanFilters` from
`FiltersStorage`, the `filters_kanban` key from `FiltersStorageImpl`, the matching
`FakeFiltersStorage` members and `FiltersStorageImplTest` cases. No migration: nothing ever wrote
the key, and `resetFilters()` clears the whole DataStore anyway. Kanban's behavior is unchanged.

## 66. A pane's top bar can stay empty after a live window resize into two-pane

**Where:** `PaneTopBarHost` (`composeApp/src/commonMain/kotlin/com/grappim/taigamobile/main/PaneTopBars.kt`).
It's used by the Issues and user-story entries (`nav/IssueNavGraph.kt`, `nav/UserStoryNavGraph.kt`).

**What:**
- When a screen moves into a list-detail pane, `PaneTopBarHost` swaps `LocalTopBarConfig` to a
  fresh per-pane `TopBarController`.
- Screens write their bar from `LaunchedEffect`s keyed on their own state, not on the controller
  (e.g. `IssuesScreen.kt:67`). If the switch happens inside one composition, those effects don't
  re-run and the pane's bar stays empty until the screen's state changes. That would be a window
  resized without recreating the activity: desktop, or Android free-form/split-screen resize.
- Rotation on Android recreates the activity, and that path was verified fine on `Pixel_Tablet`
  (2026-11-24).

**Reproduced (2026-12-01)** by a Compose UI test, not by GUI. It runs a real `NavDisplay` +
`rememberListDetailSceneStrategy` + `PaneTopBarHost` with a directive held in state, flipped from 1
to 2 partitions. After the flip, the detail pane's bar was empty and the list pane's bar had its
title. Nav3 moves the detail entry's content into the new scene without restarting it, so its
`LaunchedEffect(Unit)` never re-ran. The list entry was composed fresh, so its effect ran. Keying the
effect on the controller (`LaunchedEffect(controller)`) made both bars show their titles, and
switching back to single-pane left the shell bar correct. Affected entries are the three with pane
metadata: Issues list, Issue details and User story details.

**Fix:** have each screen key its top-bar `LaunchedEffect` on
`LocalTopBarConfig.current` as well. That's a mechanical change per screen that calls
`topBarController.update`. Reproduce first on desktop by dragging the window across the 840dp
breakpoint with an issue open.

**Fix (2026-12-01):** keyed the top-bar `LaunchedEffect` on `topBarController` in `IssuesScreen`,
`IssueDetailsScreen` and `UserStoryDetailsScreen`, so the effect re-runs when `PaneTopBarHost`
swaps in a pane's controller. Verified on the desktop app under Xvfb: with Issue #3 open, widening
the window from 600px to 1400px left the detail pane's bar empty on `dev` and filled it (title,
back, ⋮) with the fix; shrinking back left the shell bar correct. The reproduction test used a
stand-in screen and was not kept.

## 46. No deep-link readiness plan yet (3 Navigation 3 patterns queued for whenever links are added)

**What:** scouting HedvigInsurance's Navigation 3 codebase
(`agentic-grappim/investigations/reference-app-scouting.md`, 2026-09-01) surfaced three related
patterns, none applicable today — checked while writing them up: `core/navigation`'s `Navigator.kt`
has exactly one back primitive (`goBack()`, no deep-link-aware alternative), and
`composeApp/.../main/MainAppState.kt`'s `TOP_LEVEL_KEYS` is the only cross-cutting shell-level
concern that exists today. TaigaMobileNova has no deep-link handling anywhere (not exhaustively
audited, but none found while checking).

1. **Marker interfaces on `NavKey` for cross-cutting shell concerns** (Hedvig's `TopLevelTabRoot`,
   `DeepLinkAncestry`, etc., opted into per-key) — reach for this instead of a shell-level
   `when (key) { ... }` the moment the shell needs to ask "does this screen do X" for more than one
   X. Deep-link ancestry would be the second such concern, after "is this a top-level key."
2. **Reserve a deep-link-aware "up" for the top-app-bar back arrow only.** If `Navigator` ever grows
   a second, "smarter" pop method (to rebuild a synthetic parent stack for a screen reached via deep
   link), don't wire a plain in-content "done"/"close"/"continue" button to it — only the top bar's
   back arrow should get it. Mixing the two makes a button's behavior depend on how the screen was
   reached, and can diverge from predictive/system back.
3. **Deep-link matcher aggregation + a single pending-deep-link slot for the logged-out case.** Each
   feature contributes its own URL-matching patterns into one app-wide aggregated matcher (instead of
   a central registry hardcoding every feature's patterns); a link arriving before auth state has
   resolved is held as at most one pending target and landed after login, rather than dropped or
   raced against the login flow.

**Why deferred:** no deep-link feature is planned or in progress; this is a "don't reinvent it badly
the first time" note, not a bug.

**Trigger:** the moment a deep-link feature is proposed for TaigaMobileNova (push-notification-driven
navigation, universal/app links, "open this task from a link"), read this entry and the fuller
per-pattern writeups in `agentic-grappim/investigations/reference-app-scouting.md`'s HedvigInsurance
section before designing the feature from scratch.

**Dropped (2026-11-23):** gregory dropped this entry. It was a reference note, not a defect, and no
deep-link feature is planned. The three patterns are still written up in
`agentic-grappim/investigations/reference-app-scouting.md` (HedvigInsurance section) if deep links
are ever proposed.

## 45. Tablet nav rail/permanent drawer still has no scroll safety net

**Where:** `NavigationSuiteWidget` in grappim-kit (`grappim-kit/uikit/.../widgets/drawer/NavigationSuiteWidget.kt`), called from `composeApp/.../main/MainScreen.kt:226-233`.

**Re-investigated 2026-11-23** together with tablet step 12 (list-detail):
[docs/issues/2026-11-23-tablet-nav-rail-and-list-detail.md](../issues/2026-11-23-tablet-nav-rail-and-list-detail.md).
That doc supersedes the options below. Awaiting gregory's decision.

**What:** investigated 2026-08-26 (`docs/issues/2026-08-26-tablet-nav-rail-logout-clipped.md`) —
the medium/expanded-width rail/permanent drawer passes every flattened `DrawerItem` into
`NavigationSuiteScaffold`'s `navigationSuiteItems` with no scrollable wrapper, unlike the phone's
`TaigaDrawerWidget` which explicitly wraps its item `Column` in `Modifier.verticalScroll(...)`.
Reproduced on the desktop build: at 1280×900 all items fit, at 1280×750 the last item is clipped to
a sliver, at 1280×700 it's fully off-screen and unreachable — no scrollbar or overflow affordance.

**What this session did:** removed `Logout` from the drawer/rail entirely (moved to Settings, see
the issue doc) — gregory's call, made independent of the clipping bug ("I didn't like it in the
drawer nevertheless"). That happens to reduce the flattened item count by one everywhere, but it
does **not** fix the underlying scroll gap. `Settings` is now the trailing item and will clip the
same way on a short enough window/screen height or a project with enough active sections (Wiki +
Backlog/Sprints groups both expand into multiple flat items).

**Why deferred:** out of scope for the Logout-relocation task; fixing it means either giving up
`NavigationSuiteScaffold`'s automatic rail/permanent-drawer breakpoint switching for a custom
scrollable layout, or capping/collapsing the flattened item count some other way — see Options 1–3
in the issue doc for the tradeoffs already weighed.

**Fix, if wanted:** pick up Option 1, 2, or 3 from `docs/issues/2026-08-26-tablet-nav-rail-logout-clipped.md`'s
Options section for the item(s) still at risk (Settings, and any project with both optional groups
active).

**Fix (2026-11-24):**
- The rail is now Material's expandable `WideNavigationRail` (grappim-kit `0.1.9`).
- Collapsed it shows 7 primary destinations: project selector, dashboard, epics, issues, kanban,
  backlog, settings. Expanded it shows all of them and scrolls when the window is short.
- Compact-height windows (a phone in landscape) keep the modal drawer instead of a navigation bar.
- Verified on `Pixel_Tablet` and `Pixel_10a`. `DrawerItemsBuilderTest` pins the primary set.
- Full writeup:
  [docs/issues/2026-11-23-tablet-nav-rail-and-list-detail.md](../issues/2026-11-23-tablet-nav-rail-and-list-detail.md).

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

**Fix (2026-12-01):** option A shipped in #506 (`gradle/actions/setup-gradle`, `push: dev` on
`build.yml`). The first `dev` push run after the merge (run 46677218261/46677218238, `bbfca562`)
saved separate Gradle User Home entries for `build`, `desktop-package` and `code_analysis`
(`gh api repos/{owner}/{repo}/actions/caches`: about 1.1 GB, 0.7 GB and 2 GB of dependencies plus
transforms). On #508, the first PR opened after that, every job restored all 9 entries with
`Entry restored: exact match found`, saved nothing (PRs are read-only), and no job logged a 429.
`apk-size-check` runs only on PRs, so it has no entry of its own: it restores `code_analysis`'s
entry through the restore keys. A plain Gradle log doesn't print downloads, so "nothing was fetched
from Central" is inferred from the exact cache hits, not seen in the logs. If 429s come back, start
with `apk-size-check` (base and head builds) and option C (a mirror in front of Central, CI only).

## 68. `code_analysis.yml` interpolates `github.head_ref` straight into a shell script

`.github/workflows/code_analysis.yml:83` (the "Debug coverage report" step) runs
`echo "Current branch: ${{ github.head_ref || github.ref_name }}"`. A PR's branch name is chosen by
whoever opens it, and `${{ }}` is substituted into the script before bash runs it, so a fork branch
named with `$(...)` or `"; …` runs as shell in that job. actionlint flags it (2026-12-01, found while
linting the setup-gradle change in entry 67). Fork PRs get no secrets and a read-only token, which
limits the damage, but the step is debug output anyway.

**Fix:** pass it through `env:` (`BRANCH: ${{ github.head_ref || github.ref_name }}`, then
`echo "Current branch: $BRANCH"`), or delete the debug step. Needs a `Gate-change:` line.

**Fix (2026-12-01):** the step now passes the branch, commit and base branch through `env:`
(`CURRENT_BRANCH`, `CURRENT_COMMIT`, `BASE_BRANCH`) and echoes the shell variables. actionlint no
longer reports the injection.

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

**Fix (2026-12-01):** the test now waits up to 5 s for the rendered text before asserting. The grep
found one more no-wait case: `ExpandableMarkdownTextTest.shortTextNeverShowsExpandButton` asserted
`Show more`/`Show less` don't exist straight after `setContent`. That can't flake, but it passed
before anything rendered, so it proved nothing. It now waits for the text first. The other Markdown
render tests already wait.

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
   2026-12-04:** [docs/play-adaptive-quality/IMPLEMENTATION_PLAN.md](../play-adaptive-quality/IMPLEMENTATION_PLAN.md) (steps in its `CHECKLIST.md`).
   Layout passed; state retention failed, mainly because `MainScreen.kt` rebuilt the nav host when
   the shell switched between rail and drawer. **Fixed in the plan's steps 1–4; the step 5 sign-off
   pass (2026-12-07) found no remaining Tier 3 failure.**
3. Capture the foldable screenshots (folded and unfolded) for the Play listing. **Done 2026-12-07.**

**Trigger:** before April 2027. Any Play release after that date is blocked until Tier 3 passes.

**Fix (2026-12-07):** done. Steps 1–4 of [docs/play-adaptive-quality/](../play-adaptive-quality/CHECKLIST-DONE.md)
fixed the state-retention gaps, the step 5 sign-off pass found no remaining Tier 3 failure, and
step 6 put the 3 foldable screenshots on the Play listing (uploaded by gregory). Process-death
scroll loss on paged lists is outside Tier 3 and stays open as revisit entry 73.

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

**Decision (2026-12-10): won't fix.** Confirmed by logging on `Pixel_10a`: the saved index is
restored (`idx=36`) and then clamped to 0 because the new ViewModel's `LazyPagingItems` is still
empty on the first measure. Positions past the first load (20 items) could only come back by fetching
those pages again from the server, since list items aren't stored offline. gregory chose to keep the
current behavior. Evidence, the six affected screens and the options weighed (deferred list state,
load-until-reached, won't fix):
[docs/issues/2026-12-10-paged-lists-lose-scroll-after-process-death.md](../issues/2026-12-10-paged-lists-lose-scroll-after-process-death.md).


## 74. Comment bar sits a nav-bar height above the bottom

Found 2026-12-07 while capturing the Play foldable screenshots (`docs/play-adaptive-quality/`,
step 6) on `Taiga_Fold43`. On every details screen with a comment bar (issue, user story), there is
an empty band under the bar about twice the navigation bar's height. Folded at 1105×1768 the
navigation bar is 84 px (`dumpsys window`: `navigationBars frame=[0,1684][1105,1768]`), and the
bar's surface ends at y≈1598, 170 px above the bottom. The 1:1 two-pane Issues shot has the same
band under the detail pane.

**Likely cause:** the bottom inset is applied twice. `MainScreen.kt:148`'s `Scaffold` keeps its
default `contentWindowInsets` (system bars) and passes it on through `Modifier.padding(paddingValues)`
(`MainScreen.kt:166`), which pads but doesn't consume the insets. Then
`CreateCommentBar.kt:72` adds `.navigationBarsPadding()` again. The `.imePadding()` there may double
up with the `Scaffold`'s own `imePadding()` (`MainScreen.kt:149`) the same way. Not yet confirmed
by changing either one.

**Possible fix:** consume what the `Scaffold` already applied (`consumeWindowInsets(paddingValues)`
next to `MainScreen.kt:166`'s `padding`), or drop the comment bar's own inset padding. Check the
keyboard-open case and other screens that pad for the navigation bar themselves before choosing.

**Fix (2026-12-07):** `MainScreen.kt`'s content `Column` now calls `consumeWindowInsets(paddingValues)`
after `padding(paddingValues)`, so nothing under the nav host adds the navigation bar's inset a
second time. `CreateCommentBar` keeps its own `navigationBarsPadding()`/`imePadding()`; under the
shell they are now zero. Checked on `Taiga_Fold43`: folded, the bar ends at y=1684, where the 84 px
navigation bar starts; with the keyboard open, the bar and its formatting toolbar sit directly on
the keyboard. The other inset modifiers under the nav host are all `imePadding()`, which the
`Scaffold`'s own `imePadding()` already consumed, so they are unchanged.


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

**Decision (2026-12-15):** yes, together with every other list screen except Kanban. Planned in
[docs/two-pane-lists/](two-pane-lists/CHECKLIST.md); step 8 does Settings and closes this entry.

**Fix (2026-12-16):** two-pane step 8 ([docs/two-pane-lists/](../two-pane-lists/CHECKLIST-DONE.md)).
`SettingsNavGraph.kt` marks Settings `listPane()` and all eleven pages `detailPane()`, Attributes'
children included. Each page is wrapped in a private `SettingsDetailPane`, which puts it in
`PaneTopBarHost` and gives it a system-back handler. Every Settings screen's top-bar effect is
keyed on `topBarController`. On the tablet, every row opens on the right with both bars and closes
with system back and with the arrow; Attributes → Tags and → Project Values → Issue Statuses each
take the right pane.
