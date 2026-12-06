# Google Play adaptive quality (Tier 3) — checklist

**Progress:** 3 / 6 · **Current step:** 4 (gated) or 5

Plan, findings and rationale: [IMPLEMENTATION_PLAN.md](IMPLEMENTATION_PLAN.md) (the 2026-12-04
audit for `docs/revisit.md` entry 72). Finished steps move to `CHECKLIST-DONE.md`. One PR into
`dev` per step. Deadline: Play blocks updates for apps failing Tier 3 from April 2027.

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
