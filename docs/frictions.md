# Frictions

Tooling friction hit during work, newest last. One line each. Promoted or fixed entries get
deleted — see `finalize`.

- 2026-08-14: every Renovate PR failed guardrails because the `gradle/libs.versions.toml` wire
  fired on any touch to the file and a bot commit can never carry `Gate-change:`; fixed (ported
  from wallosmobile) by narrowing the wire to `detekt`/`ktlint`/`composeRules`/`agp`/`kover` keys
  only — verified against real commits `9d925e6b` (ksp bump, now passes) and `6f12f291` (detekt
  bump, still correctly fails).
- 2026-08-15: `NavigationSuiteScaffold`'s own default `layoutType` needs `currentWindowAdaptiveInfo()`
  from `org.jetbrains.compose.material3.adaptive:adaptive`, a separate artifact from
  `material3-adaptive-navigation-suite` with its own version — nothing in Maven Central metadata or
  the artifact's `.module` file said so; only found by `jar xf`-ing both artifacts and `javap`-ing
  the referenced-but-missing `WindowAdaptiveInfo` type across them.
- 2026-08-15: `currentWindowAdaptiveInfo()` and `WindowWidthSizeClass` compile clean (only a warning)
  even though both are deprecated in favor of `currentWindowAdaptiveInfoV2()` /
  `isWidthAtLeastBreakpoint()` — first pass used the deprecated pair and only caught it by reading
  compiler warning output, not from any red/failing signal.
- 2026-08-15: `Skill({skill: "android-skills:navigation-3"})` returned "Unknown skill" from inside
  a forked subagent, even though CLAUDE.md documents it as available — worked around by reading
  `~/.claude/plugins/marketplaces/android-skills/navigation/navigation-3/SKILL.md` and its
  `references/` files directly instead. Not re-tried from a non-fork session, so unclear if it's a
  fork-specific plugin-loading gap or broader. **Reproduced again 2026-08-15 (step 9) from a plain,
  non-fork session** — same "Unknown skill" error, same workaround (read the `SKILL.md` file
  directly). Not fork-specific; the skill name from CLAUDE.md's table just doesn't resolve via the
  `Skill` tool at all, in any session type. Second occurrence — one more and this needs an actual
  fix, not another line here.
- 2026-08-15: a hand-rolled `CompositionLocal` shaped like androidx's own `LocalResultEventBus`
  (an `object` wrapping a private `compositionLocalOf`) failed `ktlintCheck` twice over
  (`compose:compositionlocal-naming`, `compose:compositionlocal-allowlist`) before switching to a
  plain top-level `val = staticCompositionLocalOf<T> { error(...) }` — this repo's own
  `LocalScreenReadySignal`/`LocalOfflineState` shape — which only needed one `.editorconfig`
  allowlist addition (`compose_allowed_composition_locals`) to pass. Mirroring an upstream API's own
  internal shape is not the same as matching this repo's convention for the same concept; check
  `.editorconfig` for a `compose_*` allowlist before assuming a rule needs disabling.
- 2026-08-22: `xdotool type "http://127.0.0.1:9000"` (GUI-testing the desktop build's login screen)
  typed the colon as a caret (`http^//...`) even after `windowactivate` + plain `type` (no
  `--window`), the fix the existing `local-taiga-instance` memory already documents for the
  keystrokes-not-delivered issue. Retyping with `xdotool type --clearmodifiers "..."` produced the
  correct string. Root cause not investigated (probably a stuck-shift or dead-key state); the
  `--clearmodifiers` flag is the workaround.
- 2026-08-22: `xdotool key --window <id> ctrl+r` (GUI-testing the step-15 desktop refresh shortcut)
  silently dropped every keystroke, with no error — the exact same `--window`-drops-keyboard-input
  quirk `local-taiga-instance` already documents for `xdotool type --window`, but for `xdotool key`
  too. Cost several minutes of chasing a phantom app bug (assumed the shortcut was broken) before
  testing a plain key press and finding it worked. Fix: drop `--window` for `xdotool key` sends the
  same as for `type` — click/`windowactivate` the target first, then send the key bare.
- 2026-08-29: `xdotool mousemove --window <id> X Y click 1` against the composeApp desktop window
  registered only intermittently (roughly 1 in 5-6 attempts) — same exact coordinates, same target
  button, sometimes toggled the UI and sometimes silently did nothing, with no error and the mouse
  cursor visibly landing on target each time (`getmouselocation` confirmed). Not a coordinate/offset
  problem (retried at several nearby offsets with the same flakiness) and not specific to one widget
  (back-arrow nav and two other buttons all showed it). Gave up after ~10 attempts and verified step
  4's fix via code read + `jvmTest`/`ktlintCheck` instead of a live click-through. Root cause not
  found; worth a fresh look if this blocks a future GUI-verification step.
- 2026-08-30: `pip install pyyaml` reported "already satisfied" but `python3 -c "import yaml"` still
  failed with `ModuleNotFoundError` — this machine's `python3` on PATH resolves to a linuxbrew
  install (3.14) that doesn't see the apt-installed pyyaml under `/usr/lib/python3/dist-packages`.
  Fixed by calling `/usr/bin/python3` explicitly for the one-off YAML-parse check.
- 2026-09-08: `search.maven.org`'s Solr search API (`/solrsearch/select?...`) returned
  `numFound: 0` for `io.github.grigoriym:grappim-kit-navigation` even for the already-published
  `0.1.0` — its index lags well behind `repo1.maven.org` itself. Probing the versioned POM path
  directly (`repo1.maven.org/maven2/.../<version>/<artifact>-<version>.pom`, expect `200`) is the
  reliable freshness check; don't use the search API to confirm a fresh publish landed.
- 2026-09-09: `./gradlew :androidApp:assembleFdroidDebug --console=plain` printed no
  `compileKotlin*`/`compileFdroidDebugKotlin` task lines at all (not even `UP-TO-DATE`) on a run
  that reused the configuration cache, even though a real recompile had happened — had to confirm
  the APK actually picked up source changes by comparing its mtime against the edited files'
  mtimes instead of trusting the printed task graph.
- 2026-09-09: on `Medium_Phone_API_36.1`, `adb shell input keyevent KEYCODE_BACK` from a
  drawer-navigated screen (Settings drawer item mis-tapped, landed on "Open Sprints") exited the
  app entirely to a system "Sign in with ease" Google setup screen instead of closing the drawer
  or popping one nav level — cost a recovery detour (tap SKIP, `am force-stop` + relaunch). Root
  cause not diagnosed; avoid `KEYCODE_BACK` as a generic "undo my last tap" move on this AVD and
  re-screenshot after any BACK before assuming it stayed in-app.
- 2026-09-11: reading a raw `adb exec-out screencap -p` PNG (or even a half-scale JPEG at
  quality 70) with the Read tool failed with "over the 350-line ollama-relay threshold" —
  a harness-level gate, unrelated to this project. Fix: resize to half dimensions and
  re-encode as JPEG at a low-ish quality (35-50 was reliable; 70 still tripped it on some
  screenshots); a crop of just the region of interest at full resolution also works and is
  better for precise tap-coordinate reading. Whichever resize factor is used, any tap
  coordinate read off the resized image must be scaled back up by that same factor before
  calling `adb shell input tap` — recorded in the shared `emulator-testing` skill too.
- 2026-09-11: `./gradlew koverXmlReport :koverVerify` failed with "Not enough memory to run
  compilation" right after a full `jvmTest` run, on a machine with several other Claude
  sessions and browser processes competing for RAM. `./gradlew --stop` (kill stale Kotlin/Gradle
  daemons) plus `--max-workers=2` on the retry succeeded — a plain retry alone likely would not
  have, since the daemons holding memory don't release it on their own between invocations.
- 2026-09-12: same "Not enough memory to run compilation" failure recurred on a plain
  `./gradlew jvmTest` (no prior kover run this time) — second occurrence of the 2026-09-11 entry
  above, same `--max-workers=2` retry fixed it, no `--stop` needed this time.
- 2026-09-13: `git merge-base --is-ancestor <branch-commit-sha> dev` wrongly reported the
  @-mention feature (PR #415) as unmerged — the PR was squash-merged, so the original branch's
  commit SHAs never appear as ancestors of `dev` even though their full diff landed in the single
  squashed commit; checked the squashed commit's own `git show --stat` (file list/insertion count)
  instead to confirm content, not SHA ancestry, after a squash merge.
- 2026-10-28: Tried to preview a VectorDrawable by converting it to SVG and rendering with `rsvg-convert`/`cairosvg` — neither is installed; since the launcher vector is plain polygons, drew them directly with PIL `ImageDraw.polygon` instead.
- 2026-10-30: `git revert --no-edit HEAD -q` failed because `git revert` has no `-q` flag, and a chained `git commit --amend` then relabeled the commit being reverted as "Revert ..." with its contents unchanged; the push was rejected as non-fast-forward, so reset to the remote tip and redid the revert. Do not chain an amend after a command whose success was not checked.
- 2026-10-30: Told gregory the debug APK shared the release package id after grepping only `androidApp/build.gradle.kts` for `applicationIdSuffix`; it is `com.grappim.taigamobile.fdroid.debug`, as `docs/EMULATOR_TESTING.md` already said and `aapt2 dump packagename` confirms. Check the built APK rather than the build script.
- 2026-11-11: Guessed `:core:storage:compileDebugKotlinAndroid` and `:testing:ktlintCheck`; neither exists (KMP library Android compile is `compileAndroidMain`, and `:testing` has no ktlint task). List with `./gradlew :module:tasks --all` before naming a per-module task.
- 2026-11-11: Ran `jvmTest koverVerify detekt ktlintCheck` without `--continue`; detekt failing first meant the rest never ran, which read like a single failure. Pass `--continue` for a multi-gate check.
- 2026-11-11: Guessed `:androidApp:ktlintCheck`; it does not exist (`androidApp` has no ktlint plugin). Second per-module task-name guess today — the bare root `ktlintCheck` runs every module that has it.
- 2026-11-11: Started the emulator as bare `emulator` under `nohup … >/dev/null &`; it is not on PATH, the failure was swallowed, and `adb wait-for-device` hung until the 10-min timeout. The emulator-testing skill already gives the full `~/Android/Sdk/emulator/emulator` path — use it, and log to a file instead of /dev/null.
- 2026-11-13: Renovate AGP bump (#448) failed `guardrails` (agp key is a tripwire, checked per commit, bot commit has no `Gate-change:`); fix was amending the commit message + `--force-with-lease` push to `renovate/agp`, which the auto-mode classifier blocks until gregory approves. Every future `agp`/`kover`/`detekt`/`ktlint`/`composeRules` Renovate PR will need the same.
- 2026-11-14: `emulator` wasn't on PATH (nohup silently failed); an `emulator-5554` already up turned out to be shared with another session driving HateItOrRateIt, which stole the foreground mid-check and absorbed one of this session's taps — check `adb devices`/the foreground app before driving a shared AVD.
- 2026-11-14: Guessed Taiga's Markdown render endpoint as `POST /api/v1/mdrender`; it 404s. The real one is `POST /api/v1/wiki/render` `{project_id, content}` (`taiga-back/taiga/projects/wiki/api.py` `render`). Grepping the local `~/proj/taiga/taiga-back` checkout first would have found it.
- 2026-11-14: `git checkout -b docs/markdown-editor-investigation` failed: a squash-merged PR's local branch of the same name was still around. Picked a new name instead of reusing it. A squash merge doesn't make `git branch -d` see it as merged, so these accumulate.
- 2026-11-14: markdown-editor step 4 Verify (`:uikit:jvmTest` + `ktlintCheck`) passed with a JVM-only `StringBuilder.replace(Int, Int, String)` in `commonMain`; only `:uikit:compileKotlinIosArm64` caught it, and `:uikit:detekt` flagged a loop rule the Verify line never ran. Added both to step 5's Verify.
- 2026-11-14: markdown-editor step 6 emulator check: the AVD was still logged in to `http://10.0.2.2:9100` (the custom-headers proxy fixture), which wasn't running, so every list showed "Connection error". Logged out and back in at `:9000`.
- 2026-11-14: Clearing/appending in a multi-line Compose field on the emulator: `KEYCODE_MOVE_END` stopped at the visual line end and `input keycombination 113 123` (Ctrl+End) didn't reach the field end either, so typed text landed mid-line twice. A run of `KEYCODE_DEL` + `KEYCODE_FORWARD_DEL` that cleared the whole field, then retyping, was what worked.
- 2026-11-14: markdown-editor step 7 emulator check: after `input text` typed inside a toolbar-inserted `****` pair, neither `KEYCODE_MOVE_END` nor `KEYCODE_DPAD_RIGHT` moved the cursor past the closing `**` (Gboard still held the word as a composition), so a following Enter split the pair. Ordered the input so the bold run was typed last instead.
- 2026-11-14: markdown-editor step 7: a new Compose UI test asserting `MarkdownTextWidget`'s rendered text right after toggling Preview failed — the renderer parses asynchronously, so the preview `Box` was 0px tall at assert time. `waitUntil { onAllNodesWithText(...).fetchSemanticsNodes().isNotEmpty() }` fixed it; step 6's identical assertion has no wait (`docs/revisit.md` entry 61).
- 2026-11-14: markdown-editor step 8: `taiga_request GET /api/v1/issues?project__slug=main-2&subject=md-step8-check` ignored `subject` (not a Taiga filter) and returned every issue in the project, ~1500 lines of JSON. Find a just-created item by sorting on `created_date` or reading the newest `ref`, not by `subject=`.
- 2026-11-15: markdown-editor step 9: `taiga_request` reads worked unauthenticated (public project), so the first write (`delete_comment`) was the first call to 401. `taiga_login admin/admin` and retry fixed it; log in before any write, not after.
- 2026-11-15: markdown-editor step 10: ran the full gate suite while the emulator cold-booted; a Compose UI test using `waitUntil`'s 1 s default timed out and passed 3/3 alone afterwards (`docs/revisit.md` entry 63). Separately, `EditDescriptionContentTest`'s unwaited preview assertion (entry 61) had gone from "latent" to failing every run, clean tree included. A/B against `git stash -u` is what told the two apart.
- 2026-11-15: markdown-editor step 11: hit the `:9100` stale-login trap a second time — the gotcha was already in `docs/EMULATOR_TESTING.md`, but only its first 80 lines were read. Moved a pre-flight "check the logged-in host" line up into Device facts.
- 2026-11-16: `jq` isn't installed on this machine, so CLAUDE.md's `jq -n --rawfile` PR-edit recipe failed; built the JSON with `python3 -c json.dumps` instead.
- 2026-11-21: Renovate AGP bump (#486) failed `guardrails` again — second time (see 2026-11-13). Folded it into a hand-made combined PR (#487) with a `Gate-change:` line instead of amending the bot branch; added a CLAUDE.md line so the third time isn't a re-derivation.
- 2026-11-21: ran `detekt ktlintCheck lint jvmTest koverXmlReport :koverVerify` as one background Gradle invocation; Claude Code reaped it for low system memory before it finished, so CI was the only check for those gates. Split heavy gate runs or run them in the foreground.
- 2026-11-21: release regression run: the v2.2.3 APK build in a background shell was reaped for low memory — the API 37 emulator (~5.5 GB) plus an idle leftover Gradle daemon (~5 GB) from an earlier session were already resident. `./gradlew --stop` plus `adb emu kill` before building, then building old and new APKs one after another in the foreground, worked. Fourth memory failure in this file — raised to a standing CLAUDE.md rule (Build Commands).
- 2026-11-21: v2.3.0 release PR #488 was squash-merged; `release-finalize.yml`'s master→dev back-merge then conflicted (CLAUDE.md, frictions.md, composeApp/build.gradle.kts) and the auto-generated release notes listed only #488. Merged master into dev by hand with `-X theirs`, rewrote the notes from dev's PR numbers, added a CLAUDE.md rule.
- 2026-11-21: ran `:androidApp:ktlintCheck :androidApp:detekt` — neither task exists (`androidApp` is outside the ktlint/detekt convention setup), so the whole invocation failed with "Task not found" and had to be rerun with only the `composeApp` tasks.
- 2026-11-21: concluded there was no `google-services.json` from a single `ls androidApp/google-services.json` (the path CLAUDE.md implied); the real files are per-flavor under `androidApp/src/{gplay,fdroid}/`. Shipped a PR claiming the gplay build couldn't be made locally before the user caught it. CLAUDE.md now names the exact path.
- 2026-11-22: `assembleFdroidDebug` failed `Keystore file not set` because this shell hadn't sourced `~/.profile` (machine.local.md already says so); `. ~/.profile &&` before the build fixed it.
- 2026-11-22: tried to prove `androidApp`'s detekt scans files by planting a magic number; `MagicNumber` is disabled in `config/detekt/detekt.yml`, so the "no finding" proved nothing. The report's `number of kt files` metric (`build/reports/detekt/detekt.md`) is the real check.
- 2026-11-22: Pixel_10a (API 37) launcher ignored `input swipe` up to the app drawer four times in a row; checked the launcher-icon foreground on the splash screen (same `@mipmap`) instead.
- 2026-11-22: read a Compose `IconButton`'s `enabled` off the node carrying its `content-desc` — that's the `Icon` child, always `enabled="true"`; the real state is on the clickable parent node. Nearly reported the offline-toolbar fix as broken.
- 2026-11-22: created a test user story with the slug `main-2` (from the markdown-editor plan); the re-seeded local Taiga has `main-project` instead, so the lookup failed. `GET /api/v1/projects` lists the real ones; EMULATOR_TESTING.md now says so.
- 2026-11-22: `gh run view <id> --log` and `--log-failed` printed nothing, exit 0, even for a day-old guardrails run; reproduced the result instead by re-running `check-guardrails.sh` locally on the same commit range.
- 2026-11-22: ran `:testing:ktlintCheck`. `:testing` has no ktlint task, so the whole invocation failed with "Task not found" (second time, after `:androidApp:ktlintCheck` on 2026-11-21). A third time means adding a note about which modules are outside the ktlint convention.
- 2026-11-22: a ViewModel test collected a paging flow with `backgroundScope.launch { … }` plus `advanceUntilIdle()`. The collector never ran (`advanceUntilIdle` ignores background-only work), so the fake reported 0 calls and looked like a ViewModel bug. Took a scratch debug test to find. Now gotcha 24 in `.claude/agents/testing.md`.
- 2026-11-23: after removing two members from the `FiltersStorage` interface, `compileAndroidMain` in `feature/{scrum,issues,epics}/ui` failed with Kotlin incremental compilation "The following FqNames can't be derived from DirtyData.dirtyLookupSymbols" instead of falling back to a full compile. Deleting those modules' `build/kotlin` dirs fixed it; no code change needed.
- 2026-11-23: m3.material.io guideline pages return only the page title to WebFetch (JS-rendered), and its list-detail canonical-layout URL 404s; material-components-android's GitHub docs (raw.githubusercontent.com/.../docs/components/*.md) carry the same component guidance and load fine.
- 2026-11-23: `ui.py tap/list` printed "no node found" for every target while a second emulator (another session's) was attached; its bare `adb` calls were failing with "more than one device". Fixed in the skill (exits with the adb error now); use `ANDROID_SERIAL`.
- 2026-11-23: another session (wallosmobile) launched its app on the tablet emulator this session had booted, mid-retest. Coordinated over SendMessage; it moved to its own AVD.
- 2026-12-01: `gh pr checks 506 --json name,link` failed with `unknown flag: --json`: this machine's `gh` has no `--json` on `pr checks`. Used the tab-separated plain output (`awk -F'\t'`, link in column 4) instead.
- 2026-12-02: `gh run view --job <id> --log-failed` printed nothing for four failed Renovate-PR jobs; `gh api repos/<owner>/<repo>/actions/jobs/<id>/logs` returned the full log.
- 2026-12-02: detekt 2.0.0-alpha.7 dropped the report's `number of kt files` metric that CLAUDE.md said to check; a planted `ForEachOnRange` violation was used instead (CLAUDE.md updated). A planted `MapGetWithNotNullAssertionOperator` didn't fire: it needs type resolution, which the plain `detekt` task doesn't have.
- 2026-12-04: Tier 3 audit collided with two other sessions: a `gradle --stop` from elsewhere killed this session's build mid-run, `avdmanager create avd -n Pixel_9_Pro_Fold` found that name created seconds earlier by another session, and `Pixel_Tablet` was already booted and in use by wallosmobile. Made own `Taiga_Tablet`/`Taiga_Fold` AVDs instead.
- 2026-12-05: `StateRestorationTester.emulateSaveAndRestore()` threw `NotImplementedError` on desktop (skiko's `platformEncodeDecode`); a kit test drove a `SaveableStateRegistry` by hand instead.
- 2026-12-05: `compose.dependencies.uiTest` inside `kotlin { sourceSets { … } }` failed with "receiver type mismatch"; hoisting it to a top-level `val` in the build script (this repo's own pattern) worked.
- 2026-12-05: the step 1 fix was first tried with `movableContentOf` on the audit's word and only failed on the emulator; the audit had not checked whether a fold recreates the activity (it does).
- 2026-12-05: an emulator started with `nohup … &` inside a Bash call died when the call returned, and `Taiga_Tablet` with the default host GPU segfaulted (exit 139) right after boot; running it with `run_in_background` and `-gpu swiftshader_indirect` worked.
- 2026-12-05: `gradlew :composeApp:dependencies --configuration androidReleaseRuntimeClasspath -q` printed nothing; `:androidApp:dependencies --configuration fdroidDebugRuntimeClasspath` resolved the Nav3 versions.
- 2026-12-06: a chained `ui.py` tap sequence (Settings → Attributes → Tags → Edit) landed in Issue Statuses' edit dialog, because tapping Settings reopened its sub-stack where the last check left it; the missing labels only showed up as "0 found" lines after the later taps had already run.
- 2026-12-06: a scripted before/after run failed twice with "0 found" taps: once because the issue screen hadn't loaded within 6 s, once because the emulator's Wi-Fi network was re-created mid-run and the app showed "Connection error" while the host server answered 200. `ui.py list` on the failed screen showed which.
- 2026-12-06: a `Write` to a file I had edited with a Python one-liner was refused as "modified since read"; the following chained build/install still ran on the old (debug-logging) code and cost a round-trip.
- 2026-12-07: on a headless "7.6in Foldable" AVD, `adb emu fold` reported success and set the device state to CLOSED, but the display stayed 1768×2208, so the first "folded" readings were really unfolded ones; `wm size 884x2208` was the working fold.
- 2026-12-07: a KEYCODE_BACK sent to dismiss the keyboard after picking a project on Select Project had no keyboard to dismiss, so it backed out of the app to the launcher, and the next checks read the home screen until `topResumedActivity` showed it.
- 2026-12-07: a list-position helper grepped `ui.py list` for the first labelled nodes, which on the rail layout were the rail's own labels, so a whole fold/rotate run "passed" while reading nothing from the screen under test; filtering out the rail labels fixed it.
- 2026-12-10: another session's `koil36` emulator booted mid-check, so un-pinned `adb` calls failed with "more than one device" partway through a process-death repro. Export `ANDROID_SERIAL` from the start even when only one emulator is attached.
- 2026-12-10: reading F-Droid's 4 MB HTML build logs, a multi-pattern Python `re.findall` ran past the 2-minute timeout and `grep -o` with `.{0,60}` hit ugrep's "exceeds complexity limits"; stripping tags with a bounded `<[^>]{0,500}>` and slicing context around `str.find` hits worked in seconds.
- 2026-12-15: `ui.py tap "#10 mobile US 468"` found 0 nodes because the row's text had a trailing space; fixed in `ui.py` (agentic-grappim fbce970), which now strips whitespace before comparing.
- 2026-12-15: a scratch API-patch helper read the item's `version` before a PATCH and hit `KeyError` on `/milestones`, which has no `version` field; recorded in `docs/EMULATOR_TESTING.md`.
- 2026-12-15: system back was tried as a control for "the refresh comes from the signal", but every details screen routes system back through its own `goBack`, so it sent the signal too; an A/B against a `dev` build in a worktree was the working control.
- 2026-12-15: on the tablet login screen `ui.py tap "Password"` found 0 nodes because the open keyboard pushed the field out of the dump; `KEYCODE_TAB` from the login field (as the skill says) worked.
- 2026-12-15: `resultBus.sendResult(ListUpdateDataOnBack)` failed to compile with "No value passed for parameter 'result'" and a String mismatch; the one-argument `sendResult` is an extension function (`com.grappim.kit.navigation.sendResult`) that needs its own import, which the error doesn't hint at. Guessing a type parameter first cost a build.
- 2026-12-15: `git checkout <file>` to drop temporary debug lines from `MainNavHost.kt` also reverted a real one-line change in the same file; it showed up only in `git diff`. Remove temporary lines by hand when the file has real edits too.
- 2026-12-15: `ui.py tap "MY WORK (5)"` found 0 nodes: the dump writes the label's leading emoji as a numeric entity (`&#128203; MY WORK (5)`), so a tap by visible text misses; tapped the row's "Expand" icon by index instead.
- 2026-12-16: `ui.py tap "Back"` to press the Profile top-bar arrow matched a Team row whose role text is "Back" first, opening another profile; tapped the arrow by its dump bounds instead.
- 2026-12-16: `pkill -f "Xvfb :99"` run inside a compound Bash command also matched (and killed) that command's own shell, whose command line contains the pattern; it exited 144 and skipped every later command in the call. Use `pgrep -x Xvfb` / kill by PID instead.
