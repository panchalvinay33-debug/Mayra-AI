# Mayra AV — Aviator Smart Monitor

## Product purpose and audience

A personal Android utility for the owner only. It opens the owner's chosen StarkBet Aviator page, records completed round multipliers locally, and provides transparent descriptive diagnostics and fairness-input checks. It is not a public product or service.

## Non-goals

- No Google Play or other app-store publication.
- No APK/AAB distribution, public download, external testers, marketing, monetization or multi-user features.
- No auto-betting, wager placement, payment flows or transaction automation.
- No hidden/private endpoint access, undocumented scraping, access-control bypass or anti-bot evasion.
- No claim that historical outcomes reliably predict the next round.

## Current technical scope

- Display name: Mayra AV
- Application ID: `ai.mayra.aviator`
- Kotlin + Jetpack Compose
- HTTPS-only StarkBet WebView shell
- Manual local completed-round history, capped at 2,000 records
- Average, median, historical threshold frequencies and multiplier buckets
- Rolling-window frequencies, streaks, lag-one correlation, bucket entropy and runs diagnostics
- SHA-256 comparison of a revealed server seed against a pre-round commitment, when the required inputs are available
- Local-first storage; no Mayra-managed account credential collection

The website may retain its own login/session cookies in Android WebView. Mayra AV does not separately read or store the password, but this distinction must remain explicit.

## Statistical boundary

Descriptive metrics explain the supplied sample; they are not next-round probabilities. A commitment hash is one-way and does not reveal the unrevealed seed. Any future predictive hypothesis must be specified in advance, tested on a genuinely held-out sample, compared against a suitable baseline, calibrated, and reported with uncertainty and false-positive rates. No prediction feature is considered useful unless it demonstrates reproducible out-of-sample value.

## Staged plan and gates

1. **Foundation and data integrity — implemented; parent exact-head CI green, latest lifecycle changes pending revalidation:** app identity, browser shell, manual history, local persistence, descriptive statistics, diagnostics, seed-commitment check, validation policy and unit tests.
2. **Exact-head automated validation — parent green; rerun required after latest lifecycle changes:** compile, targeted unit tests, lint, manifest/permission audit, governance and artifact verification. Fix failures before proceeding.
3. **Owner-device verification — blocked on gate 2:** install privately on the owner's device; verify launch, WebView, session notice, history save/load/clear, app restart, offline/error handling and basic stability.
4. **Permitted history-capture feasibility — research only:** inspect public rules and documented provider interfaces. Do not probe private endpoints or bypass controls. If no approved method exists, retain manual entry.
5. **Data quality and statistical validation — only if a permitted data source exists:** timestamp integrity, duplicates, gaps, malformed values, sample size, out-of-sample testing and false-positive analysis.
6. **Personal-use hardening:** local data reset/export only if explicitly requested, privacy review, backup/recovery plan, performance and accessibility checks.

There is no publication or distribution stage.

## Personal-use acceptance criteria

- Installs and launches on the owner's device without replacing the legacy Mayra package.
- Requests only permissions justified by the implemented personal-use features.
- Round history remains local and survives restart; malformed data is handled safely.
- User can inspect and clear locally stored history.
- WebView is restricted to the intended HTTPS host and explains website-managed session persistence.
- No hidden API scraping, credential capture, bet placement or auto-betting.
- Tests, lint, build and governance pass on the exact candidate commit.
- Physical behavior is marked verified only after owner-device testing.
- Documentation is synchronized before a task is marked complete.

## Privacy and repository note

The repository was observed as public on 2026-12-20. App non-publication does not hide source code. The owner should switch repository visibility to Private if source confidentiality is required; this branch documentation update does not perform that setting change.


## Smart browser and real-data architecture

The browser is planned as a personal-use control centre, not just a WebView: verified exact-host navigation, URL/title synchronization, loading and error states, back/forward/reload/stop/home, safe external navigation, and explicit session/privacy controls. Tabs and bookmarks follow only after the single-tab lifecycle is stable.

Real-data discovery priority:
1. provider/operator documented or explicitly permissioned feed;
2. permitted extraction of completed-round fields visibly rendered in the user's game UI;
3. on-device OCR of visible history with confidence scoring and manual correction;
4. manual entry fallback.

Each observation must retain source, room/round ID where available, multiplier, timestamp, capture method, confidence and verification state. Deduplicate by stable round ID, detect gaps and preserve ambiguous values as unverified. Local-only storage remains default. No credentials, OTPs, cookies/tokens, payment details, private endpoints, anti-bot bypass, auto-betting or telemetry.

See `docs/SMART_BROWSER_AND_REAL_DATA_RESEARCH.md` for detailed stages and acceptance gates. Current blocker: the code hardcodes `https://starkbetwebsite.com/`; owner must confirm the exact public URL they use before the allowlist or login flow is changed.


## Android module isolation

Mayra AV is built in an independent `:mayra-av` application module. The legacy `:app` module retains the original `main` application ID, manifest, launcher, permissions, variants and workflow configuration. Mayra AV uses application ID `ai.mayra.aviator`; its source packages remain `ai.mayra.app.*` for continuity, with fully qualified manifest component names. Only the dedicated Aviator workflow builds and audits `:mayra-av`. No legacy workflow is changed.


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


## Confirmed WebView site-data control — 2026-12-23

- Implemented a deliberate confirmation before clearing the WebView session and site data. Confirmed cleanup removes app-WebView cookies, cache, history and form data, and deletes WebStorage only for origins accepted by the existing exact HTTPS StarkBet host policy.
- The confirmation explains sign-out consequences. CookieManager cleanup is app-WebView-wide because Android does not expose per-origin cookie removal; Mayra AV currently has a single WebView. No credentials or cookie values are read or logged.
- Automated validation on the new exact source SHA remains pending; device behavior is not verified until installed and tested on the owner's device.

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
