# 2026-12-10 — F-Droid hasn't published 2.3.0 or 2.4.0: R8 output doesn't match

**Status:** Done (pending F-Droid building 2.4.1)
**Link:** no issue filed. F-Droid build logs:
[50 (2.3.0)](https://monitor.f-droid.org/builds/log/com.grappim.taigamobile.fdroid/50),
[51 (2.4.0)](https://monitor.f-droid.org/builds/log/com.grappim.taigamobile.fdroid/51).
Same bug in Wallosmobile: `Wallosmobile/docs/issues/177-fdroid-build-not-reproducible.md`.
**Updated:** 2026-12-10

## Report

Nobody reported this. It turned up while checking whether Wallosmobile's R8 bug (Wallos #177: F-Droid
couldn't reproduce v1.2.0 because R8 9.5.29 gives different dex for the same input) also affects this
app.

- F-Droid's latest published version is **2.2.3** (versionCode 49). The f-droid.org API returns
  `suggestedVersionCode: 49`.
- 2.3.0 (50) and 2.4.0 (51) have entries in `fdroiddata` but were never published.
- On 2026-11-25 an F-Droid maintainer added a `postbuild` loop to the recipe ("misc fixes"). It
  downloads our GitHub APK and rebuilds up to 10 times until `assets/dexopt/baseline.prof` matches.
  On 2026-12-05 they dropped the 2.3.0 entry ("keep latest").

## Findings

1. **Both F-Droid builds failed verification the same way as Wallos.** In both logs:
   - the baseline-profile check printed `FAILED` on all 10 attempts;
   - verification failed with `CHUNKED_SHA256 digest mismatch` and `NOT verified`;
   - the differing entries were `assets/dexopt/baseline.prof`, `classes.dex` and `classes2.dex`.
2. **F-Droid's 10 rebuilds all produced the same profile, and it isn't ours.** For 2.4.0, all 10
   rebuilds gave `530b2beb…`, while our GitHub APK has `0c82a252…`. For 2.3.0 it was `54d932a3…`
   against ours. So retrying on F-Droid's side never converged.
3. **Our GitHub APK is the normal output of the tag.** A local build of `v2.4.0`, in a worktree with
   F-Droid's four prebuild `sed`s, gave `classes.dex`, `classes2.dex` and `baseline.prof`
   byte-identical to the GitHub release asset. Both have `pg-map-id` `3d476544…` and R8 `9.5.29`.
4. **R8 9.5.29 (bundled with AGP 9.5.3) is nondeterministic on this app.** Eight runs of
   `minifyFdroidReleaseWithR8 --rerun` on the same `v2.4.0` tree (16 CPUs, JDK 21) gave
   **three** different map-ids: `496aab87` ×4, `3d476544` ×3, `90c8a1cf` ×1. Wallos saw one flip in
   eight. This app flips more.
5. **R8 9.6.1 is stable here.** With `com.android.tools:r8:9.6.1` on the root `buildscript`
   classpath (Wallos's fix), 15 reruns all gave `90899f7c`, and the dex marker reads
   `"version":"9.6.1"`.
6. **It lines up with the AGP bump.** v2.2.3 (published) used AGP 9.4.0; v2.3.0 used 9.5.2; v2.4.0
   used 9.5.3. *Inference: the R8 shipped with AGP 9.5.x introduced the nondeterminism. Not
   bisected.*

## Root cause

R8 9.5.x, bundled with AGP 9.5.2/9.5.3, does not always produce the same dex from the same input
(finding 4). Our GitHub release build and F-Droid's build therefore don't match, and F-Droid's
reproducible-build check (`Binaries:` in its metadata) rejects the release. `baseline.prof` differs
only because it is keyed to the dex.

**Not explained:** why F-Droid got one variant 10 times out of 10 when it varies locally. That variant
isn't one of the three seen locally either. Possibly something in F-Droid's environment (CPU count,
memory, JDK build) shifts which outcome R8 picks. It doesn't change the fix: with a deterministic R8,
both sides should converge. That is shown locally (finding 5), not yet on F-Droid.

## Impact

- F-Droid users have been stuck on 2.2.3 since 2026-10-31 and have missed two releases.
- Every future release fails on F-Droid the same way until R8 is deterministic.
- No effect on how the app behaves. Every variant is valid code. Play and GitHub users are unaffected.

## Open questions

- Will F-Droid's environment reproduce our 9.6.1 output? It's only proven once F-Droid builds a
  release that has the pin. Not a blocker: no other fix is available.
- What should happen to 2.4.0 on F-Droid? The 2.4.0 tag can't be changed, so F-Droid can only ship
  the next release.

## Options

**A. Pin R8 9.6.1 (Wallos's fix), then cut 2.4.1.** Add `r8 = "9.6.1"` to the version catalog and put
it on the root `buildscript` classpath ahead of AGP, the same as Wallos `acd2976`. Then release 2.4.1
through `release-prepare.yml`, so F-Droid's bot picks it up.
- Pros: fixes the cause, with the evidence above. Same setup as Wallos, so one pattern across both
  apps.
- Cons: the pin drifts from AGP. Each AGP bump needs a decision to bump or drop the pin, and Renovate
  updates `r8` separately. A release just for this.
- Risk: R8 9.6.1 is newer than AGP 9.5.3 expects. Wallos smoke-tested a 9.6.1 release on device; this
  app needs its own smoke test of the `fdroidRelease` APK.

**B. Option A plus the release-PR determinism check** (Wallos's `r8-determinism.yml`: on a
`release/*` → `master` PR, rerun R8 ten times and fail if the output differs).
- Pros: catches the next nondeterministic R8, for example after an AGP bump, before a tag ships.
- Cons: adds minutes to each release PR's CI. At a 1-in-8 flip rate it misses about a quarter of
  cases. Here the rate was much higher (3 variants in 8), so it would have caught this one.

**C. Do nothing / ask F-Droid to retry.**
- Cons: doesn't work. F-Droid's 10 retries got the same mismatched output every time.

**Recommendation: B.** The pin is the fix. The check costs a few minutes per release, which is rare,
and turns a silent F-Droid stall into a red PR. This stall went unnoticed for three weeks.

## Decision

Option B, the same as Wallosmobile: pin R8 9.6.1, add the release-PR determinism check, then
release 2.4.1 (gregory, 2026-12-10).

## What landed

- `com.android.tools:r8:9.6.1` is on the root `buildscript` classpath (`r8` in
  `gradle/libs.versions.toml`), ahead of AGP 9.5.3's bundled 9.5.29. The dex marker reads
  `"version":"9.6.1"`.
  - On `dev` plus the pin, 13 runs of `minifyFdroidReleaseWithR8` gave one map-id, `37e3455e`.
  - On `v2.4.0` plus the pin, 15 runs gave `90899f7c`.
  - Without the pin, 8 runs gave 3 map-ids (finding 4).
- `.github/workflows/r8-determinism.yml` runs only on a `release/*` → `master` PR. It reruns R8 ten
  times and fails on more than one distinct map-id. It passes `actionlint`. Its loop was dry-run
  locally (3 runs) in a clean worktree with no keystore and no `TAIGA_*` signing variables, which
  confirms that the R8 task needs no secrets.
- Smoke test of the `fdroidRelease` APK built with 9.6.1 on `Pixel_10a` (API 37), against the local
  Taiga:
  - cold start, login, project selection, Dashboard;
  - the Issues list and an issue's detail;
  - no crash and no serialization errors in logcat.
- Not done: an upstream R8 report. Wallos skipped it too, since the pin holds.
