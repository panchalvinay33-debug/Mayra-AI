# Mayra AI — Execution Roadmap

Last updated: 2026-08-05
Entry point: `START_HERE.md`
Jarvis/launcher master plan: `docs/MAYRA_JARVIS_LAUNCHER_MASTER_PLAN.md`

## Product direction

Mayra targets a practical Jarvis-style personal Android operating layer. Home, quick voice presence and full conversation should feel like one Mayra while internal modules remain isolated enough that AI/model/provider failure cannot break basic Home/app access.

## Overall program view

| Track | Status | Current truth | Next gate |
|---|---|---|---|
| Governance/backups | DONE / CONTINUOUS | Canonical docs, protected recovery and engineering backups exist | Sync every meaningful batch |
| J1 Assistant | DEVICE VERIFIED FOUNDATION | Android Assistant/Power invocation previously proven | Preserve regression |
| J2 voice/privacy | DEVICE VERIFIED FOUNDATION | Multilingual recognition, dismissal, lock/privacy proven | Preserve regression |
| J3 neural TTS | DEVICE BENCHMARK PASS / LICENSE BLOCKED | Technical offline voice proof exists; tested voice not production-cleared | License-clear voice later |
| J4 local brain | RUNTIME PROVEN / QUALITY DEVICE VERIFY | Runtime, stress/cancel/RAM harness built | Finish physical quality round |
| J5 Home core | STRONG DEVICE PROOF | Default Home, app search/launch, reboot, switch-back and Airplane behavior physically proven on #2384 | Preserve while verifying permanent owner build |
| J5 unified presence | CI GREEN / DEVICE VERIFY | Home orb + shared entry contract + voice-session-to-full-Mayra handoff green on `cc89a392…` | Verify on permanent owner package |
| J5 owner delivery line | **STABLE SIGNER ESTABLISHED / DEVICE VERIFY** | First `ai.mayra.app.owner` APK built and certificate-verified on Stable Owner Alpha #16 | Install side-by-side, then prove second owner build updates in place |
| J6 context fabric | ACCEPTED / BLOCKED ON J5 PROMOTION | reminders/memory/documents/notifications can feed typed context | Start after J5 protected baseline |
| J7 trust/actions | ACCEPTED | typed action/confirmation foundation exists | Formal GREEN/AMBER/RED policy |
| J8 proactive | ACCEPTED | briefing foundations exist | privacy/battery/context-quality gates |
| J9 multimodal | LATER | architecture can expand | privacy/RAM/thermal gate |
| J10 routines | LATER | typed workflow philosophy established | owner-defined routines after trust layer |

## Protected rollback

`baseline/mayra-0.2.1-j4-ci-recovery-green-134` at `e72488a6f6dceb24950f9b0f574ae223d52bd8bb` remains immutable.

## J5 Home core device evidence

Exact old device-proven source `6d5e773df2ef822b50061ffee2851d8f5d8b3e9a` / Android #2384 proved on Motorola Edge 70 Fusion / Android 16:

- Mayra accepted as default Home;
- 81/81 launchable apps rendered;
- search → Chrome → Home works;
- lock/unlock and reboot preserve usable Mayra Home;
- previous launcher ↔ Mayra switching works;
- Airplane mode keeps Home/search/app launch usable;
- `Ask Mayra` opens normal Mayra;
- normal Mayra has bounded offline-core behavior without general provider connectivity.

## J5 unified presence checkpoint

Exact source `cc89a392a53fcb910166c92badaab3543b5520ff`.
Backup: `backup/j5-unified-mayra-ci-green-2026-08-05`.

Green automated evidence:
- Android CI #2416
- J1 #525
- J2 #421
- J3 #243
- J4 #194
- Governance #597

Implemented:
- shared `MayraEntryContract` between launcher, Android voice session and full Mayra;
- large central Mayra orb/card on Home;
- orb/Open Mayra launches the same full Mayra activity using clear-top/single-top semantics;
- heard unlocked Android Assistant response can be tapped to continue in full Mayra;
- Home still does not initialize heavy AI/memory/privileged-action runtime;
- locked-device assistant privacy and bounded dismissal remain intact;
- all isolated and full packaging boundaries stay green.

## Permanent owner signing line — established

A durable owner-device update line now exists independently from transient `.alpha` signing:

- build type: `ownerAlpha`;
- package: `ai.mayra.app.owner`;
- label: `Mayra AI Owner`;
- encrypted GitHub Actions owner-signing Secrets configured;
- exact stable signer held outside repository source/history;
- working `.alpha` stays installed as rollback/reference during migration.

First stable owner build:

- exact source: `b72270aa83aecb24f120e619fc50094a77816f45`;
- Stable Owner Alpha #16 / run `30987409944` — SUCCESS;
- artifact `8922774120` / `mayra-stable-owner-apk-16`;
- ZIP digest `sha256:9aa9ca2b5c3f8b7a6aab9582303003471a0da17775f3707ca2a116e2178ac19d`;
- APK SHA-256 `233cb686851abeab1f923bf8be2a39dccf003d5debc3613951d2165db2d7d439`;
- signer SHA-256 `1617672fc426020921598dc4cc5f361d464ed6e65d9d7e8919b6931964d289dd`;
- v2/v3 signing verified;
- package/label verification passed.

Engineering backup: `backup/j5-stable-owner-signer-green-2026-08-05`.
Immutable signer milestone: `docs/backups/MAYRA_SNAPSHOT_2026-08-05_STABLE_OWNER_SIGNER_ESTABLISHED.md`.

## Permanent owner Motorola gate

1. Keep working `.alpha` installed.
2. Install exact Stable Owner Alpha #16 APK side-by-side.
3. Confirm `Mayra AI Owner` appears/selects as Home.
4. Confirm central orb and full-Mayra handoff.
5. Re-check app search/open/Home return.
6. Re-check Power-button Android Assistant invocation/dismissal where configured.
7. Re-check lock/unlock, reboot, Airplane mode and launcher switch-back.
8. Observe crashes/jank/thermal/battery regressions.
9. Keep `.alpha` until `.owner` is accepted.
10. Build a second stable-owner APK using the same signer and prove direct install-over-install without uninstall.

## Promotion rule

Older J5 device evidence remains valid for its exact source but does not automatically prove the permanent owner package. Protected J5 promotion requires exact promoted source + automated green + stable signer continuity + accepted Motorola evidence. After pass: synchronize docs → immutable J5 milestone snapshot → protected J5 baseline → begin J6.

## Major-step discipline

Idea/Decision/Blueprint/Roadmap/Preflight → coherent implementation → CI/package audits → Motorola proof → canonical evidence sync → immutable milestone snapshot → protected baseline. A red/pending head is never stable.

## Immediate next actions

1. Install Stable Owner Alpha #16 `ai.mayra.app.owner` on Motorola side-by-side with `.alpha`.
2. Run unified launcher/assistant regression on the owner package.
3. Produce a second stable owner build and prove update-over-update with the same signer.
4. If accepted, promote J5 protected baseline and then start J6 context cards.
5. Separately finish J4 quality/RAM/cancel/stress/background/lock/Airplane/thermal round.
6. Keep PR #12 Draft/open/unmerged until explicit owner approval.


## Parallel draft track — Aviator Smart Monitor (2026-12-20)

This is a separate experimental branch, not a replacement of the canonical Mayra/Jarvis roadmap or a promoted release. Work is staged on `rebuild/aviator-smart-monitor`, with Draft PR #17 and a pre-rebuild backup branch. The app identity is isolated as `ai.mayra.aviator` while the display name remains Mayra AI.

Current implemented scope: StarkBet HTTPS browser shell, local manual round history, descriptive statistics, rolling windows/streak/correlation/entropy diagnostics, and SHA-256 server-seed commitment checking. Pending gates: run complete Android CI and governance on the final head, validate the app on the owner's device, and determine whether a documented/permissioned live-history interface exists. No prediction, auto-betting or automatic capture is claimed.


---

## Personal Aviator Monitor execution lane — 2026-12-20

**Authority:** `docs/PRIVATE_OWNER_USE_CHARTER.md`. The older Jarvis/J5–J10 roadmap above is historical context for the preserved legacy app; it is not the active scope of this branch.

| Order | Task | Status | Completion gate |
|---|---|---|---|
| 1 | Personal-only scope and documentation charter | DONE (docs committed; exact head/CI recheck pending) | Charter, START_HERE, README and product plan aligned |
| 2 | Exact-head Android/Aviator CI + governance | IN PROGRESS / RECHECK REQUIRED | All relevant workflows conclude; failed jobs diagnosed; artifact existence verified |
| 3 | Manifest, permissions and source diff audit | PENDING | Exact source reviewed; no unjustified permissions or unrelated changes |
| 4 | Owner-device install and functional test | BLOCKED ON 2–3 | Install/launch, WebView, local history, restart, clear history and failure behavior verified |
| 5 | Approved round-history capture feasibility | NOT STARTED | Public/documented/permissioned route only; otherwise keep manual entry |
| 6 | Data-quality and statistical evaluation | BLOCKED ON 5 | Reproducible dataset, held-out validation and false-positive reporting |
| 7 | Personal-use hardening and final handover | PENDING | Privacy, recovery, UX and all documents synchronized |

### Execution rule

Complete each row's acceptance gate before starting the next row. A failure returns the work to diagnosis and repair; it does not justify starting unrelated features. Never mark pending work complete. No publication/distribution task exists.


### Smart browser / real-data discovery lane (added 2026-12-20)

| Order | Task | Status | Gate |
|---|---|---|---|
| B1 | Confirm exact owner-used StarkBet URL and redirects | PARTIAL — OWNER URL CONFIRMED; REDIRECT AUDIT PENDING | Owner confirmed `https://starkbetwebsite.com/` opens in Chrome; downstream redirects still need review |
| B2 | Harden browser navigation, progress, errors, lifecycle and session controls | CODE COMMITTED — CI/DEVICE GATE PENDING | Unit/instrumentation checks and manual device verification |
| B3 | Check provider/operator documented or permissioned data source | NOT STARTED AFTER B2 DEVICE GATE | Written/documented authorization and schema |
| B4 | Evaluate visible UI capture feasibility | BLOCKED ON B1–B3 | Site terms allow it; capture only visible completed-round fields |
| B5 | OCR fallback feasibility | NOT STARTED | User-visible review, confidence and privacy tests |
| B6 | Trusted round-data pipeline and fairness audit | BLOCKED ON B3/B4 | Data matches source history; gaps/duplicates/uncertainty handled |

Do not start B4 by probing hidden endpoints. If no approved automated source is available, retain manual entry rather than weakening privacy/security.


---

## Mayra AV Aviator — active owner-only lane (2026-12-20)

This lane is the only active scope requested by the owner. The legacy Mayra AI/Jarvis project above is historical and must remain untouched.

- Product/display name: **Mayra AV**
- Active branch: `rebuild/aviator-smart-monitor`; Draft PR #17 remains unmerged.
- Application ID: `ai.mayra.aviator` (unchanged).
- Browser hardening code: committed; exact-head CI and device verification pending.
- Implemented in current batch: address synchronization, title, progress, Back/Forward, Android Back, Stop/Reload/Home, main-frame network/HTTP errors and TLS certificate fail-closed behavior.
- Domain allowlist remains HTTPS `starkbetwebsite.com` and its subdomains. Redirect hosts are not yet independently verified; no expansion made.
- Next gate: exact-head Android build/unit tests/lint and diff audit. If green, test the owner-confirmed URL and redirect behavior on device.
- Do not modify old Mayra AI/Jarvis `main`, its app, branches or workflows.

## Mayra AV isolation and CI repair gate — 2026-12-20

The active personal-use lane is Mayra AV only. The current branch head at audit time was `cf9e8a986e3a391ada551207368820119fca243c`; PR #17 remains open, Draft and unmerged.

| Gate | Status | Evidence / next action |
|---|---|---|
| Exact-head CI diagnosis | DONE | Aviator CI #50660097121 and Android CI #50660097129 both failed compiling `RoundRecordPolicyTest.kt` nullable parser assertions; Governance #50660097079 rejected the Mayra AV START_HERE title. |
| Repair test assertions | CODE COMMITTED — RETEST REQUIRED | Explicitly unwrap parser values in valid-input assertions; rerun both CI workflows. |
| Repair branch-aware governance validation | CODE COMMITTED — RETEST REQUIRED | Validator now accepts the Mayra AV handover format while retaining the legacy Mayra AI path. |
| Separate Mayra AV build isolation | BLOCKED / NOT IMPLEMENTED | Current PR changes shared `:app` manifest and application ID; design a dedicated `:mayra-av` module and prove legacy `:app` config remains intact before merge consideration. |
| APK identity/artifact | NOT VERIFIED | Prior CI skipped identity verification and artifact upload after test compilation failed. |
| Owner-device validation | NOT STARTED | Only after exact-head CI and isolation gates pass. |

**Isolation rule:** Do not merge PR #17 in its current architecture. `main` remains at `ce3b25630601c40575a76137d6285110d2512c74` and was not modified by this work. A separate module/build path is required; no legacy app feature work is authorized.


## Mayra AV architecture isolation — 2026-12-21

| Task | Status | Evidence / gate |
|---|---|---|
| Separate `:mayra-av` application module | Implemented in branch checkpoint; CI pending | Independent application ID, manifest, theme, sources and tests |
| Restore legacy `:app` build identity + manifest | Implemented from exact `main` blobs | Gradle blob `41f2197390a8fefd412648fed07a4b8bbf93d54e`; manifest blob `7bcd4db7a53efab0847160484564ea3775f5f493` |
| Dedicated Aviator CI tasks and APK audit | Implemented; CI pending | Builds/tests `:mayra-av`; verifies package, label, one launcher and minimal permissions |
| Legacy Android workflows | Unchanged | No edits to Android/J1/J2/J3/J4 workflow files |
| Owner-device install | Not started | Requires green isolation CI and owner device access |

Next: review exact-head workflow runs and artifacts; fix only Mayra AV module failures. Do not merge PR #17.

- Implementation source commit: `28e31b82cf04b70eb1d4e5e7e3a0a77dfe21ebd2` (module migration and legacy theme/resource preservation). This documentation synchronization follows that source checkpoint; exact-head CI is required on the resulting branch head.


## Mayra AV permission-audit correction — 2026-12-21

- Exact parent HEAD: `d11d3ac2922f88a8cdf3235b102c0a30f54797fc`; PR #17 was rechecked open/Draft/unmerged immediately before this checkpoint.
- Exact-head Aviator CI run `50701695182` compiled, passed all five focused unit-test classes, linted and assembled the APK. The identity checks passed: package `ai.mayra.aviator`, label `Mayra AV`, one launcher `ai.mayra.app.AviatorMonitorActivity`.
- The only failed step was an over-strict permission count. AAPT evidence showed exactly two uses-permissions: INTERNET and `ai.mayra.aviator.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`. The latter is AndroidX Core's app-scoped permission used to keep non-exported dynamic receivers protected on older Android versions; it must not be removed merely to satisfy a count.
- Updated the dedicated Mayra AV CI audit to allow exactly those two uses-permissions and additionally inspect the packaged binary manifest, requiring exactly one matching custom permission declaration with Android `signature` protection level (numeric flag `0x2`). Any other uses-permission, duplicate custom declaration or non-signature protection fails closed.
- This is a Mayra AV workflow-only correction; no application source, legacy `:app`, Android/J1/J2/J3/J4 workflows, protected branch or repository visibility was changed.
- Acceptance: new exact-head CI must pass compilation, all five unit-test classes, lint, package/label/launcher checks, exact permission-set check and signature-level manifest check; successful APK upload must be confirmed separately. No result from the new run is available at commit time.
- Owner-device install/testing remains unperformed. Repository visibility remains Public; owner may change it to Private in GitHub settings if source confidentiality is required.
- Next single task: inspect the new exact-head Aviator CI logs and artifact; do not start unrelated feature work until this gate is green.


## Mayra AV exact-head CI and artifact verification — 2026-12-21

- Verified source HEAD: `408a26434bf040b59c1ab601b93de6e734ed1686`; PR #17 remains open, Draft and unmerged.
- Exact-head Aviator push workflow run **50714889790** completed SUCCESS; job `android` (156493637567) completed SUCCESS. Its compile/test/lint/assemble step, APK identity/permission audit, and owner-only CI artifact upload all completed successfully.
- Exact-head Aviator pull_request workflow run **50714897180** completed SUCCESS; job `android` (156493660319) completed SUCCESS and uploaded the same named debug artifact.
- The dedicated workflow executed `gradle --no-daemon :mayra-av:compileDebugKotlin :mayra-av:lintDebug :mayra-av:assembleDebug --stacktrace --console=plain` and the five named `:mayra-av:testDebugUnitTest` classes. The APK audit verified application ID `ai.mayra.aviator`, label `Mayra AV`, exactly one launcher `ai.mayra.app.AviatorMonitorActivity`, and exactly INTERNET plus the app-scoped AndroidX receiver permission. The binary manifest audit confirmed exactly one custom receiver permission declaration with signature protection level `0x2`.
- Same-head push artifact: `mayra-av-aviator-debug`, artifact ID `17401908528`, ZIP size 9,107,790 bytes, ZIP SHA-256 `dc6551d2e9a7f51f17b360866dde8475d55db034682ad4f3a4c820db72220461`, created 2026-12-21 and expires 2026-12-28. Downloaded ZIP contained one file, `mayra-av-debug.apk` (9,510,862 bytes), APK SHA-256 `4c57ac787a0c2bb52348f15f22bc226b424677b31c6f02ae7ee70b1e999ca9db`. Artifact metadata ties it to source HEAD `408a26434bf040b59c1ab601b93de6e734ed1686`.
- The pull_request event also uploaded artifact ID `17402485785`; the push artifact above is the recorded canonical candidate. These are temporary CI debug artifacts for owner-only verification, not a public release or distribution authorization.
- Exact-head Android CI **50714897269**, Governance **50714897182**, J1 **50714897268**, J2 **50714897415**, J3 **50714897419**, and J4 **50714897273** all completed SUCCESS on this same source SHA. The exact ref checks confirmed `main` and `backup/pre-aviator-rebuild-2026-12-20` both remain `ce3b25630601c40575a76137d6285110d2512c74`.
- Not verified: physical owner-device install/launch, WebView redirect chain, cookie/session behavior, history persistence across app restart, offline/error handling, accessibility on device, and any actual device performance. No device access was available in this run. The APK is a debug build, not a signed production release.
- Repository visibility remains **Public**; no visibility setting was changed. Owner should change it to Private in GitHub Settings if source confidentiality is required.
- Next single task: owner-device acceptance testing of this exact debug artifact, without sharing it or enabling external testers. Keep PR #17 Draft/unmerged.


## 2026-12-21 — Mayra AV public-repository artifact containment

Code checkpoint: 4935907b45f1d59f768ad22bce0f4271b0f0cae0. The dedicated Aviator workflow change in commit 4935907b45f1d59f768ad22bce0f4271b0f0cae0 removes its APK upload step while retaining compile, five focused unit-test classes, lint, APK assembly and package/permission audits.
Exact-head Aviator push run 50735858318 and PR run 50735862761 both completed SUCCESS. Their compile/test/lint/assemble and isolated identity/permission audit steps passed. Both exact-head artifact lists are empty. Logs confirm package ai.mayra.aviator, label Mayra AV, launcher ai.mayra.app.AviatorMonitorActivity, and exactly INTERNET plus the app-scoped AndroidX receiver permission with signature protection.
Same-head Governance 50735862724, Android CI 50735862845, J1 50735862869, J2 50735862744, J3 50735862745 and J4 50735862916 completed SUCCESS. These other workflows retain their existing artifact behavior and were not modified.
Historical Mayra AV artifacts remain present: 17401908528 and 17402485785 from source 408a26434bf040b59c1ab601b93de6e734ed1686; 17404817581 and 17405012298 from source 1bdc0227250af385fbb6fd32e320a6cdddbc2f9f. No deletion was performed in this run. Repository visibility remains Public. Owner must change visibility to Private and delete these four historical artifacts.
No APK is available from current exact-head Aviator runs, so no owner-device install is possible from this checkpoint. Device browser redirects, cookies, local-history restart persistence, offline handling and accessibility remain untested. Main and backup remain ce3b25630601c40575a76137d6285110d2512c74; PR #17 remains open, Draft and unmerged.
Next task: owner-side repository privacy change and historical Mayra AV artifact deletion, then verify a private owner-only APK retrieval path before device testing.


## 2026-12-22 — Round-history persistence test coverage

- Audited the active `:mayra-av` test tree: five focused JVM test classes existed; there was no dedicated test for `RoundHistoryStore` serialization, restoration after store recreation, malformed persisted entries, or the 2,000-record persistence cap.
- Added a narrow `RoundHistoryPreferences` seam. Production continues to use app-private Android SharedPreferences with asynchronous `apply()`; JVM tests use an in-memory preference implementation and the JSON test dependency.
- Added `RoundHistoryStoreTest` coverage for save/recreate/load ordering, mixed valid and invalid JSON entries, malformed JSON fail-safe behavior, validation, newest-first retention and the maximum record count. Registered the sixth focused test class in the dedicated Aviator workflow.
- Acceptance remains pending until the exact-head Aviator workflow completes compile, all six focused tests, lint, APK assembly and manifest identity/permission audit. This is source-level JVM coverage, not proof of physical-device process-death/disk durability; owner-device restart testing remains required.
- Scope: only the active Mayra AV module, its dedicated CI test selection and the Mayra AV documentation were changed. No legacy app/workflow, protected branch, backup branch, PR state or repository settings were changed.

## 2026-12-22 — Round-history test compile fix

- Exact parent source: `490d0a3df6b9af7217d21267a50caa6cce41a299`; exact compiler evidence from Aviator push run `51092400890` and PR run `51092423342` reported two Kotlin errors in `RoundHistoryStoreTest.kt`: missing required `value` argument at lines 29 and 41.
- Corrected both malformed test-fixture calls to pass the production SharedPreferences key `records_v1` and their JSON value explicitly.
- Fix commit: `d47482b10631aa34a1ffe7de16a5e548aa1c3fc2`.
- The corrected source was fetched back from that exact commit and inspected. The test now seeds both valid/mixed JSON and malformed JSON through the same `records_v1` key used by `RoundHistoryStore`.
- Validation status at documentation time: new exact-head Aviator CI runs are not yet present in the workflow-run listing. Therefore the six focused tests, compile, lint, APK assembly and manifest audit remain **pending**, not passed. The two failed parent runs produced no Mayra AV APK artifact.
- Android CI run `51092423284` did pass on parent SHA `490d0a3...`, but its APKs belong to legacy `:app` variants and are not Mayra AV deliverables.
- PR #17 remains open, Draft and unmerged; base SHA remains `ce3b25630601c40575a76137d6285110d2512c74`. Work remains limited to `rebuild/aviator-smart-monitor`; no legacy app/workflow was changed.
- The dedicated Mayra AV workflow intentionally does not upload APKs while the repository remains public. Do not use legacy Android CI artifacts or historical artifacts as the current candidate. Owner-only APK retrieval must be resolved before physical device testing.
- Next task: obtain green exact-head Aviator compile/test/lint/assemble/manifest evidence, then establish a safe owner-only APK retrieval path. Physical install, WebView redirects/session, restart persistence, offline handling and accessibility remain unverified.


## 2026-12-22 — Round-history preference-key isolation regression guard

- Bounded task: strengthen the in-memory `RoundHistoryPreferences` test double so it models SharedPreferences key semantics instead of storing one global string.
- Reason: the previous fake ignored its `key` argument. A future production regression that reads or writes a wrong preference key could therefore pass the round-history tests.
- Change in `mayra-av/src/test/java/ai/mayra/app/aviator/data/RoundHistoryStoreTest.kt`: fake now stores values in a keyed map; save/recreate and max-record tests assert the only touched key is exactly `records_v1`.
- Acceptance: fake returns values only for the requested key; tests fail if RoundHistoryStore changes its persistence key unexpectedly; existing ordering, malformed-input, validation and 2,000-record assertions remain intact. No production behavior or storage format changes.
- Source commit: `46290aab791cb4de8310351f7cbbc2ad19466e49`. File was fetched back from this exact commit for review. No local Gradle execution is available in this connector session.
- Previous exact-head validation on `d9537ab8aaad1435c2723ae321aea9f25200c5b5`: Aviator push run **51097861413** (job **157786217999**) and PR run **51097877205** (job **157786834270**) completed SUCCESS. The dedicated step `Compile, test, lint and assemble Mayra AV` and the isolated APK identity/permission audit both succeeded. Workflow YAML shows compileDebugKotlin, lintDebug, assembleDebug and all six focused JVM test classes, including RoundHistoryStoreTest. AAPT logs confirm application label Mayra AV and exactly INTERNET plus the app-scoped AndroidX receiver permission; signature protection audit passed.
- Both successful exact-head Aviator runs have **no artifacts**. The workflow intentionally omits APK upload because repository visibility is Public. Thus an APK was assembled transiently on GitHub's runner but is not available for owner installation from these runs.
- Exact-head PR-triggered non-Aviator checks at `d9537ab...`: Project Governance **51097877248** SUCCESS; J4 **51097877297** SUCCESS; J3 **51097877295** SUCCESS; J2 **51097877492** SUCCESS; Android CI **51097877200** SUCCESS; J1 **51097877269** FAILURE. The legacy J1 failure is not an Aviator code failure; it must be reviewed separately before treating the whole PR check suite as green. No legacy workflow was edited.
- At start of this checkpoint PR #17 was open, Draft, unmerged, base `main` SHA `ce3b25630601c40575a76137d6285110d2512c74`. Current head after the source-only test change is `46290aab791cb4de8310351f7cbbc2ad19466e49`; exact-head workflow runs for this new SHA were not yet listed at documentation time.
- Isolation spot-check: `START_HERE.md`, `app/build.gradle.kts` and `app/src/main/AndroidManifest.xml` have identical Git blob SHAs on `main` and `backup/pre-aviator-rebuild-2026-12-20` (respectively `e4b11c5d0ec5355e3976cd89b36e1d27785a1d7c`, `41f2197390a8fefd412648fed07a4b8bbf93d54e`, `7bcd4db7a53efab0847160484564ea3775f5f493`). PR base SHA remains unchanged.
- Risks/limitations: repository is still Public; historical artifacts and source confidentiality require owner-side privacy/artifact cleanup. No current artifact is available. No physical-device install, WebView redirect/session, offline, accessibility or process-death persistence test is claimed. Automatic history capture remains unimplemented without a documented/permissioned source; no prediction or betting automation.
- Next single task: inspect exact-head CI for `46290aab...`; if green, review remaining planned app behavior and only then prepare an owner-only APK retrieval plan after repository privacy/artifact controls are resolved.

## 2026-12-22 — Strict persisted round-history JSON typing

- Exact parent HEAD: `def96cced3e9ff0ca1ce7992ff7de47ffa5bcebc`; PR #17 was open, Draft and unmerged before this task. Exact-head Aviator push run `51106868153` and PR run `51106879092` were complete and successful before coding; no workflow was left running.
- Bounded task: make persisted round-history decoding reject JSON strings masquerading as numeric fields and reject fractional, non-positive or out-of-range timestamps.
- Acceptance: only JSON numeric multiplier/timestamp values are considered; timestamps must be finite positive integral milliseconds representable as Long; invalid entries are skipped without discarding valid neighboring records; existing ordering, cap and malformed-document behavior remain unchanged.
- Production change: `RoundHistoryStore.load()` now reads raw JSON field values and requires Number types. Timestamp values are range/integrality checked before conversion. No storage key, JSON schema, provider access, UI, WebView allowlist or production preference behavior changed.
- Regression test: added `loadRejectsStringEncodedAndFractionalPersistedFields`, covering string multiplier, string timestamp, fractional timestamp and Long-boundary timestamp while retaining a valid record.
- Local commands: no local Gradle executable/runtime is exposed in this GitHub connector session, so local Gradle commands were not run. Exact-head CI must run `:mayra-av:compileDebugKotlin`, all six focused test classes (including the new regression), `:mayra-av:lintDebug`, `:mayra-av:assembleDebug`, and package/permission audit. Do not claim these passed until run IDs and logs confirm.
- Prior parent validation: Aviator push `51106868153` and PR `51106879092` both succeeded on parent HEAD; job `157818526301` log confirms compile/lint/assemble and focused test tasks each reported BUILD SUCCESSFUL, plus application ID `ai.mayra.aviator`, label `Mayra AV`, and signature-protected permission audit. Neither Aviator run produced an artifact.
- Exact-head non-Aviator runs on parent: Android CI `51106878997`, Governance `51106879526`, J1 `51106879168`, J2 `51106879218`, J3 `51106879335`, J4 `51106879149` all succeeded. Android CI artifacts are legacy `:app` outputs and are not Mayra AV APKs.
- Isolation: before this task `main` and `backup/pre-aviator-rebuild-2026-12-20` compared identical at `ce3b25630601c40575a76137d6285110d2512c74`; protected `START_HERE.md`, `app/build.gradle.kts`, and `app/src/main/AndroidManifest.xml` blob SHAs matched exactly between them. No protected ref was written.
- Risks: repository remains Public; dedicated Mayra AV workflow deliberately has no APK artifact upload; no owner-device testing is claimed. Numeric strings that older code may have coerced are now ignored as malformed persisted entries. No betting, prediction, provider capture or allowlist behavior was introduced.
- Next single task: inspect exact-head Aviator CI for this checkpoint. If green, resume one remaining documented product gap; do not start device testing until a safe owner-only APK path is available.


## 2026-12-22 — Defensive analytics input validation

- Exact parent HEAD: `a90391251b2005af8695823cbcd8737798dc9425`. Before coding, PR #17 was open, Draft and unmerged; exact-head Aviator push run `51121155607` and PR run `51121161475` were complete SUCCESS. Their compile/test/lint/assemble and APK identity/permission audit steps passed. Both artifact lists were empty.
- Bounded task: make both descriptive analytics entry points independently ignore invalid RoundRecord values, rather than relying solely on upstream storage normalization.
- Acceptance: reject non-finite, below/above-policy multipliers and non-positive timestamps; preserve relative order of remaining records in newest-first diagnostics; all-invalid input yields zeroed stats/empty diagnostics; valid-only outputs remain unchanged; no prediction or betting behavior.
- Production changes: added `RoundRecordPolicy.isValid`; reused it from `normalize`, `MultiplierAnalyzer`, and `RoundDiagnosticsAnalyzer`. Diagnostic sequence order is preserved after filtering. No persistence schema, WebView, HTTPS allowlist, provider access, manifest or permissions changed.
- Regression coverage: `MultiplierAnalyzerTest` now mixes NaN, infinity, out-of-range multiplier and zero timestamp with valid values. `RoundDiagnosticsAnalyzerTest` verifies invalid records cannot distort sample count, latest value, streaks or runs, and all-invalid input returns empty diagnostics.
- Changed source/test files: `RoundRecordPolicy.kt`, `MultiplierStats.kt`, `RoundDiagnostics.kt`, `MultiplierAnalyzerTest.kt`, `RoundDiagnosticsAnalyzerTest.kt`. Documentation files are synchronized in this checkpoint.
- Local Gradle commands were not run: this connector session exposes no local Android/Gradle runtime. Exact-head CI is the required execution evidence; do not mark this task validated until the new head's Aviator workflow logs pass compile, six focused test classes, lint, APK assembly and manifest identity/permission audit.
- Prior exact-head CI evidence at parent `a90391251b2005af8695823cbcd8737798dc9425`: push `51121155607`, job `157866838473`, SUCCESS; PR `51121161475`, job `157866857773`, SUCCESS. Both ran compile/test/lint/assemble and APK identity/permission audit. Both produced zero artifacts. PR-triggered Governance `51121161515`, Android CI `51121161759`, J1 `51121161488`, J2 `51121161615`, J3 `51121161673`, J4 `51121161562` also completed SUCCESS on the parent SHA.
- Isolation at task start: PR base/main and backup ref remained `ce3b25630601c40575a76137d6285110d2512c74`; compare showed active branch 124 commits ahead and zero behind both protected refs. No protected ref was written. PR #17 remains Draft/unmerged.
- Risks and pending items: repository visibility is Public; current dedicated Aviator runs have no downloadable artifact; historical artifacts/privacy cleanup remain owner-side. No physical-device testing is claimed. Automatic history capture remains out of scope until a documented/permissioned source is available.
- Next single task after exact-head CI: inspect remaining single-tab WebView lifecycle and privacy/session controls against the product plan; do not change host allowlist without independently verified redirect evidence.


## Mayra AV — active personal-use track (2026-12-23)

- Current branch: `rebuild/aviator-smart-monitor`; PR #17 remains Draft/open/unmerged.
- Foundation and descriptive data validation are implemented. Exact parent HEAD `650d5494e67f6c7a2c47d98b1bf3dc6347231711` passed Aviator push `51134549525` and PR `51134574452`, including compile/test/lint/assemble and isolated APK identity/permission audit; both produced no artifacts.
- New task on this branch adds a confirmed WebView session/site-data clear action and approved-origin WebStorage cleanup. New exact-head CI is pending.
- Next: verify new exact-head CI. Then inspect WebView background/foreground lifecycle. Owner-device verification remains blocked until a safe owner-only APK path exists. Repository remains Public; owner-side privacy change and historical artifact cleanup are unresolved.
- No automatic capture, prediction, betting, or public distribution is in scope.


## 2026-12-23 — Site-data policy compile-gate correction

- Exact source checkpoint at task start: `db2130eaf704fb06366238340e9e0edb060bf4fa`. PR #17 was open, Draft, unmerged and mergeable; base SHA `ce3b25630601c40575a76137d6285110d2512c74`. Live refs verified before changes: `main` and `backup/pre-aviator-rebuild-2026-12-20` both resolve to `ce3b25630601c40575a76137d6285110d2512c74`; active branch ref resolved to the PR head.
- Repository visibility is Public. No visibility, artifact, branch protection, PR state, legacy module or legacy workflow setting was changed.
- Exact-head CI evidence for parent `db2130eaf704fb06366238340e9e0edb060bf4fa`: Aviator push run `51147067995`, job `157958446973`, FAILURE; Aviator PR run `51147081939`, job `157958456132`, FAILURE. Both failed at `:mayra-av:compileDebugKotlin`; compiler reported unresolved reference `StarkBetSiteDataPolicy` at `AviatorMonitorScreen.kt:240` and the dependent lambda type inference error at line 241. The identity/permission audit was skipped; both artifact lists were empty. This was a missing import, not a missing policy implementation: the policy source and its two tests existed under the `.data` package.
- Bounded task: repair the compile blocker only. Acceptance: import the existing `ai.mayra.app.aviator.data.StarkBetSiteDataPolicy` in the UI file; leave the policy implementation, origin allowlist, WebView behavior, cookies and tests unchanged; exact-head CI must then compile and run tests/lint/assemble/audit successfully before this gate is marked passed.
- Implemented one-line import fix in `mayra-av/src/main/java/ai/mayra/app/aviator/ui/AviatorMonitorScreen.kt`. Source fix commit: `1360a09e2de62d9c9d5b933bd150afc187510e7b`. No local Gradle/Android runtime is exposed in this connector session; no local build command was run.
- Review of the exact parent source confirmed `StarkBetSiteDataPolicy.kt` filters only origins through the existing `StarkBetUrlPolicy.isAllowed`; its tests cover approved HTTPS root/subdomains and reject insecure, lookalike and unrelated origins. No host allowlist expansion or provider access was introduced.
- The five required project records are synchronized in this documentation checkpoint. No architecture decision was made, so `MAYRA_DECISIONS.md` was intentionally not changed.
- New exact-head validation for the fix commit is pending at documentation time. Do not claim compilation, tests, lint, APK assembly, manifest audit, artifact availability or device validation until fresh exact-head evidence confirms each. The prior failed runs produced no Mayra AV APK artifact.
- Changed code file: `mayra-av/src/main/java/ai/mayra/app/aviator/ui/AviatorMonitorScreen.kt`. Documentation files: `START_HERE.md`, `docs/MAYRA_ROADMAP.md`, `docs/backups/MAYRA_LATEST_SNAPSHOT.md`, `docs/MAYRA_CHANGELOG.md`, `docs/AVIATOR_IMPLEMENTATION_LOG.md`.
- Next single task: inspect the new exact-head Aviator CI logs and artifact list. If green, resume the documented WebView background/foreground lifecycle review; do not start another code change while that CI is running.
- Risks remain: repository is Public; dedicated Mayra AV workflow does not currently publish artifacts; historical artifacts/privacy cleanup are owner-side; WebView redirect chain, owner-device session clearing, lifecycle, offline behavior and accessibility remain unverified. PR #17 stays Draft/unmerged and protected refs remain untouched.


## 2026-12-23 — WebStorage origin-key compile and CI coverage correction

- Starting exact PR #17 head: `eb33daf79b6c1d03349a471fabf90f26b032775d`; PR #17 open, Draft, unmerged, base `ce3b25630601c40575a76137d6285110d2512c74`.
- Exact-head Aviator push run `51159998388` / job `158003900637` and PR run `51160011806` / job `158003772061` both failed at `:mayra-av:compileDebugKotlin`, source line 241: Android WebStorage `origins.keys` was inferred as `MutableSet<Any?>`, but `StarkBetSiteDataPolicy.allowedOrigins` requires `Set<String>`. Identity/permission audit skipped. Both runs were completed before changes.
- Acceptance: filter platform origin keys to String before the existing allowlist policy; keep HTTPS host allowlist unchanged; ensure the existing SiteDataPolicy regression suite executes in dedicated CI.
- Source correction: `origins.keys.filterIsInstance<String>().toSet()` before `StarkBetSiteDataPolicy.allowedOrigins(...)`. Commit `8d555eba90b94e64d55785e6136b0fcbac0c1b21`.
- CI correction: added `StarkBetSiteDataPolicyTest` to the dedicated workflow explicit test selection. Commit `916908b3e16c6e56955e4fc1adb04c9e2b8d2b0a`.
- Existing policy tests already cover approved HTTPS root/subdomains and reject HTTP, lookalike and unrelated origins; no new test source was needed. This checkpoint ensures that suite is selected in CI.
- Diff scope: one Kotlin expression in `AviatorMonitorScreen.kt`; one test selector in `aviator-monitor-ci.yml`; five required project records synchronized. No provider, navigation, cookie, host allowlist, manifest, permission, legacy module/workflow, protected branch, repository setting or PR state change.
- Full diff review: the Kotlin change filters only non-String platform keys; `allowedOrigins` still delegates each String to unchanged `StarkBetUrlPolicy.isAllowed`. CI change only adds the existing test class. No local Gradle command was run; this connector session has no local Android/Gradle runtime.
- Protected refs: `main` vs backup comparison is identical, zero ahead/behind; both resolve to `ce3b25630601c40575a76137d6285110d2512c74`. Active branch is 152 commits ahead and zero behind main. No protected ref was written.
- Repository visibility remains Public. Dedicated Aviator CI uploads no APK while source is public; historical artifact/privacy cleanup remains owner-side. No APK or physical-device verification is claimed.
- New exact-head CI is required. Pending: compile, seven selected focused test classes (including SiteDataPolicy), lint, APK assembly, package/launcher/permission audit, artifact provenance/availability. Failed parent runs produced no Mayra AV artifact.
- Next single task: inspect new exact-head Aviator push/PR runs and logs/artifact lists. Do not begin WebView lifecycle coding until this gate is green.



## 2026-12-23 — WebView foreground/background lifecycle

- Starting exact PR #17 head: `1167c2f13fc55627634bca883b060404a31fd2aa`; PR #17 remained open, Draft and unmerged, base `ce3b25630601c40575a76137d6285110d2512c74`.
- Exact-head Aviator push run `51171999512` and PR run `51172009417` both completed SUCCESS. Each job completed `:mayra-av:compileDebugKotlin`, seven focused test classes, `:mayra-av:lintDebug`, `:mayra-av:assembleDebug`, and the isolated package/launcher/permission audit. The log confirms package `ai.mayra.aviator`, label `Mayra AV`, launcher `ai.mayra.app.AviatorMonitorActivity`, and only INTERNET plus the app-scoped AndroidX signature-protected receiver permission. Both dedicated Aviator artifact lists were empty by design.
- Android CI `51172009621` also succeeded, but its uploaded APKs are legacy Android CI outputs and are NOT Mayra AV deliverables. Do not use them for Mayra AV installation. Governance `51172009448` succeeded. J1/J3/J4 succeeded; J2 `51172009488` failed in its legacy voice-test workflow and is unrelated to Mayra AV; no legacy workflow was edited.
- Bounded task: pause the embedded WebView and its timers when the Activity leaves the foreground; resume them when it returns; keep existing disposal/destroy behavior; add a pure lifecycle policy and regression tests. Acceptance: ON_PAUSE/ON_STOP map to PAUSE, ON_START/ON_RESUME map to RESUME, unrelated events map to NONE; observer is removed on disposal; no URL allowlist, cookies, data capture, permissions or provider behavior changes.
- Implementation: `AviatorMonitorScreen.kt` registers a `LifecycleEventObserver`, calls WebView `onPause()/pauseTimers()` while backgrounded and `onResume()/resumeTimers()` on foreground events, removes observer and pauses before existing WebView teardown. Added `BrowserLifecyclePolicy.kt` and `BrowserLifecyclePolicyTest.kt` for event mapping. Added the new test class to dedicated Aviator CI selection.
- Source commits: `534225457393a51911563539dcd99cd57e5aebb6` (screen lifecycle observer), `751ee464c5d97625c114b76e5cb4e2c7223ac553` (policy), `505d16d5638ff01bcdfc84ab25add84431a5c1c0` (tests), `4fa6495fe635e8426f9dee2c5134a6968f8fcfdd` (CI selector). Documentation synchronization follows.
- No local Gradle command was run; this session has no local Android SDK/Gradle runtime. The new lifecycle test and source compile remain unverified until fresh exact-head Aviator CI.
- Full source diff reviewed: changes are confined to WebView lifecycle observer, pure event policy, its unit tests, and dedicated Aviator test selector. No legacy app/workflow, protected ref, PR state, host allowlist, manifest, permission, data-source, cookie-clearing, or betting behavior changed.
- Risks: lifecycle pause/resume and actual WebView timer behavior still require owner-device testing; `pauseTimers()` affects all WebViews in the process, and Mayra AV currently owns a single WebView. Activity context is expected to implement LifecycleOwner; if that cast is unavailable in a future host, lifecycle observation would be absent and must be caught in device validation.
- Pending: fresh exact-head compile, eight focused test classes, lint, APK assembly, identity/permission audit, and artifact provenance. Dedicated Mayra AV workflow uploads no APK while repository visibility is Public. Do not use legacy Android CI APK artifacts.
- Next single task: inspect the new exact-head Aviator push/PR CI and logs; if green, proceed to owner-device acceptance planning only after a safe private artifact retrieval path is available.


## 2026-12-23 — Browser lifecycle compile-gate correction

- Starting exact PR #17 head: `541de27e73d105f2680262fdc6d7f34999480ac7`; PR #17 was open, Draft, unmerged, mergeable, with base `ce3b25630601c40575a76137d6285110d2512c74`. Exact-head Aviator push run `51183630646` and PR run `51183635021` were both completed FAILURE before any code changes. Both failed in `:mayra-av:compileDebugKotlin` at `AviatorMonitorScreen.kt:341-342`: unresolved reference `context`. The subsequent APK identity/permission audit was skipped.
- Protected ref check before coding: `main` and `backup/pre-aviator-rebuild-2026-12-20` compare identical, zero ahead/behind; both resolve to `ce3b25630601c40575a76137d6285110d2512c74`. Active branch was 168 commits ahead and zero behind main. Repository visibility is Public.
- Bounded task: repair the lifecycle observer's missing BrowserPanel context binding and add an explicit background/foreground round-trip regression assertion. Acceptance: BrowserPanel obtains its own Compose `LocalContext.current`; existing lifecycle observer attaches to that context's LifecycleOwner when available; PAUSE/RESUME policy and disposal behavior remain unchanged; no URL allowlist, navigation, cookies, permissions, provider access, legacy module/workflow or protected ref changes.
- Source correction: declared `val context = LocalContext.current` inside `BrowserPanel`, where the DisposableEffect references it. Commit: `cf969b416c83d6129f965ffbc2adcb93adea9cff`.
- Regression update: added `backgroundAndForegroundTransitionsRemainOrdered` to `BrowserLifecyclePolicyTest`, asserting ON_PAUSE/ON_STOP map to PAUSE followed by ON_START/ON_RESUME mapping to RESUME. Commit: `4c9bc9ccb5b3338ea040c0f7f2475fe2d92edb16`.
- Full diff scope for code: one local context binding in `AviatorMonitorScreen.kt`; one additional policy-sequence test in `BrowserLifecyclePolicyTest.kt`. The lifecycle observer, event mapping, allowlist, app permissions, WebView data handling and all legacy modules/workflows are unchanged. No architecture decision was made; `MAYRA_DECISIONS.md` intentionally remains unchanged.
- Local Gradle commands were not run because this connector session has no local Android SDK/Gradle runtime. Required exact-head CI commands remain those in `.github/workflows/aviator-monitor-ci.yml`: `:mayra-av:compileDebugKotlin`, `:mayra-av:lintDebug`, `:mayra-av:assembleDebug`, and the eight focused test classes including `BrowserLifecyclePolicyTest`; then the APK package/launcher/permission audit. Do not claim these checks pass until fresh exact-head logs show success.
- Exact-head non-Aviator runs on starting SHA: Governance `51183635045` SUCCESS, Android CI `51183634986` SUCCESS, J1 `51183634979` SUCCESS, J2 `51183635164` SUCCESS, J3 `51183635211` SUCCESS, J4 `51183634932` SUCCESS. These are separate legacy/project checks and do not substitute for Mayra AV build validation; do not use legacy Android CI APK artifacts.
- New validation is pending for the source/test correction and documentation-synchronized head. Dedicated Aviator workflow currently has no artifact upload step while repository visibility is Public; historical artifacts/privacy cleanup remain owner-side. No APK retrieval or physical-device test is claimed.
- Changed code/test files: `mayra-av/src/main/java/ai/mayra/app/aviator/ui/AviatorMonitorScreen.kt`, `mayra-av/src/test/java/ai/mayra/app/aviator/ui/BrowserLifecyclePolicyTest.kt`. Required documentation files synchronized in this checkpoint: `START_HERE.md`, `docs/MAYRA_ROADMAP.md`, `docs/backups/MAYRA_LATEST_SNAPSHOT.md`, `docs/MAYRA_CHANGELOG.md`, `docs/AVIATOR_IMPLEMENTATION_LOG.md`.
- Risks: lifecycle observer still requires owner-device validation; `pauseTimers()` affects all WebViews in the process (Mayra AV currently owns one). Repository source remains Public. Exact redirect chain remains unverified, so the StarkBet HTTPS allowlist is unchanged. No betting automation, future-round prediction, credential/session-token capture or private endpoint access was introduced.
- Next single task: inspect the fresh exact-head Aviator push/PR runs for the compile correction, regression test, lint, APK assembly and manifest audit. If green, resolve owner-only APK retrieval/privacy before planning device acceptance; do not use any legacy APK.

## 2026-12-23 — Reliable, idempotent WebView lifecycle ownership

- Exact parent source at task start: `9d304ce0a5e3143ea7190e2a1a927e12234520f7`. PR #17 was open, Draft, unmerged, base `ce3b25630601c40575a76137d6285110d2512c74`. Parent exact-head Aviator push `51195118104` / job `158124232116` and PR `51195126589` / job `158125259278` completed SUCCESS. Both completed compile, the eight selected focused test classes, lint, APK assembly and isolated package/permission audit. Both artifact lists were empty. Governance, Android CI and J1–J4 PR checks on that parent were successful.
- Protected refs were refreshed before coding: `main` is `ce3b25630601c40575a76137d6285110d2512c74`; compare `main...backup/pre-aviator-rebuild-2026-12-20` was identical (0 ahead/behind, no changed files). Repository visibility remains Public.
- Bounded task: remove the fragile cast from Compose `LocalContext.current` to `LifecycleOwner`, and prevent duplicate `onPause/pauseTimers` and `onResume/resumeTimers` calls for paired Android lifecycle events.
- Acceptance: bind to `LocalLifecycleOwner.current`; declare `lifecycle-runtime-compose:2.8.7` explicitly; apply pause/resume only when the internal paused state actually changes; preserve observer removal and WebView disposal; cover duplicate pause/stop and start/resume sequences in JVM tests; leave URL allowlist, cookies, provider access, manifest and permissions unchanged.
- Implemented:
  - `AviatorMonitorScreen.kt`: use the Compose lifecycle owner rather than casting a Context wrapper; lifecycle observer now consumes stateful transitions and is always registered/removed through a non-null lifecycle.
  - `BrowserLifecyclePolicy.kt`: add a pure state transition result so repeated ON_PAUSE/ON_STOP and ON_START/ON_RESUME events do not invoke WebView lifecycle methods twice.
  - `BrowserLifecyclePolicyTest.kt`: add duplicate-event and unrelated-event state-preservation regression coverage.
  - `mayra-av/build.gradle.kts`: explicitly declare `androidx.lifecycle:lifecycle-runtime-compose:2.8.7`.
- Source commits: `097ff16ada1fe27f46bb8bde34bcca9613d74a92`, `f0201d84aa2bcc766dc79d8685007ea5c416fffe`, `d184475882ee80d7e96963da243bb585c9318359`, `83d08009114ad607bd3cfd85f6269eb175cd6ba2`, `478e6a68d23f64b7bdf1ea59754a434d28e60181`.
- Full compare against parent `9d304ce...` reviewed: exactly four files changed — `mayra-av/build.gradle.kts` (+1); `AviatorMonitorScreen.kt` (8 additions, 4 deletions); `BrowserLifecyclePolicy.kt` (+25); `BrowserLifecyclePolicyTest.kt` (+38). No workflow selector change was needed because the existing dedicated CI already runs this test class. No legacy module/workflow, protected ref, PR state, host allowlist, manifest or permission was changed.
- No local Gradle command was run; this connector session has no local Android SDK/Gradle runtime. Parent CI success does not validate these new changes. New exact-head compile, all eight focused test classes, lint, APK assembly and package/permission audit remain pending.
- Current dedicated Aviator workflow deliberately uploads no APK while repository visibility is Public; latest exact-head artifacts are empty. Do not use legacy Android CI artifacts. No owner-device install or physical test is claimed.
- Risks: lifecycle state transitions and WebView timer behavior still need physical owner-device validation; `pauseTimers()` is process-wide (Mayra AV currently owns one WebView). Repository source remains publicly visible. Exact StarkBet redirect chain remains unverified; HTTPS host allowlist remains unchanged.
- Next single task: inspect the new exact-head Aviator push/PR CI logs and artifact lists. If green, the next gate is owner-side repository privacy/historical artifact cleanup and a safe owner-only APK retrieval path before device acceptance.


## 2026-12-23 — Browser lifecycle owner scope correction

- Starting exact PR #17 / branch HEAD: `e213f44fc60cd172364cc9892b16869c8936ac98`; PR #17 was Open, Draft, unmerged and mergeable. Repository visibility remains Public.
- Protected branch comparisons against baseline `ce3b25630601c40575a76137d6285110d2512c74`: `main` identical (0 ahead/behind); `backup/pre-aviator-rebuild-2026-12-20` identical (0 ahead/behind). No protected ref or legacy workflow was modified.
- Exact-head Aviator Push run `51206743603` / job `158163688192` and PR run `51206750284` / job `158163940261` both failed at `:mayra-av:compileDebugKotlin`: unresolved `lifecycleOwner` at `AviatorMonitorScreen.kt:343-344`. APK identity/permission audit was skipped. PR-associated unrelated legacy J1/J2 failures are not part of Mayra AV and were not modified.
- Root cause: `lifecycleOwner` was declared in the parent `AviatorMonitorScreen` composable, but referenced from the separate `BrowserPanel` composable where it was out of scope.
- Fix: remove the unused parent declaration and obtain `LocalLifecycleOwner.current` inside `BrowserPanel`, at the same composition scope as its `DisposableEffect`. Existing Lifecycle dependency and pause/resume policy remain unchanged.
- Regression coverage: added `repeatedBackgroundCyclesEachPauseAndResumeOnce` to `BrowserLifecyclePolicyTest`, checking two complete background/foreground cycles and duplicate event suppression.
- Implementation commits: source `3cae7f776135c38276167b55bf2ee96fb9eef00f`; test `ac2eb48995e5b92250d34e45ed3f65fad649696f`. Documentation synchronization follows on this same branch. Expected validation command is the dedicated workflow's existing Gradle sequence: `:mayra-av:compileDebugKotlin :mayra-av:lintDebug :mayra-av:assembleDebug`, then `:mayra-av:testDebugUnitTest` with the eight existing focused classes plus `BrowserLifecyclePolicyTest`; no local Gradle command was run in this environment.
- Acceptance criteria: exact-head push and PR Aviator workflows must compile; all nine focused test classes pass; lint, APK assembly, package identity and exact permission audit pass. Until those exact-head results arrive, all remain Pending.
- No HTTPS allowlist, WebView navigation, cookies/session behavior, app permissions, provider access, betting behavior, repository visibility, PR state or legacy module/workflow changed. No APK artifact is expected from this public-repository workflow; owner-only retrieval and physical-device testing remain blocked.
- Next single task: inspect exact-head Aviator CI logs. If green, proceed to a non-overlapping browser lifecycle/privacy acceptance review; if failed, fix only the evidenced failure.
