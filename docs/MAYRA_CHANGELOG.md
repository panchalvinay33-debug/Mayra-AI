# Mayra AI — Changelog

This changelog records meaningful user-visible and engineering milestones. It does not replace Git history.

## Unreleased — J5 AI-native Home foundation

- Added a separate `MayraLauncherActivity` so Android Home rendering is independent from the normal chat/activity surface.
- Declared `MAIN + HOME + DEFAULT` qualification for the Mayra Home surface while keeping exactly one normal `CATEGORY_LAUNCHER` app entry.
- Added user-consent `ROLE_HOME` request where the Android role is available.
- Added searchable launchable-app discovery and direct app launching.
- Added deterministic case-insensitive app-search tests by label/package.
- Added an `Ask Mayra` bridge into the existing normal Mayra experience.
- Added an explicit Android Home-settings switch/restore path so the owner can return to another launcher.
- The J5 Home rendering path intentionally does not initialize the local LLM, cloud provider, memory or privileged action engine.
- Hardened Android package audits so Personal Alpha and minified Release must contain `MayraLauncherActivity` plus HOME/DEFAULT categories while retaining exactly one normal app LAUNCHER entry.
- Exact J5 source `6d5e773df2ef822b50061ffee2851d8f5d8b3e9a` passed Android #2384, J1 #493, J2 #389, J3 #211, J4 #162 and Governance #565.
- Preserved the exact CI-green checkpoint as `backup/j5-home-contract-ci-green-2026-08-05` and immutable snapshot `docs/backups/MAYRA_SNAPSHOT_2026-08-05_J5_HOME_CONTRACT_CI_GREEN.md`.
- Motorola test artifact: Android #2384 Personal Alpha ID `8919388343`; extracted APK SHA-256 `1ec6be33cb0c484552668145c48690094df3e44a0cb0cef613e28c1f88283096`.
- J5 is now `DEVICE_VERIFY`, not yet a protected promoted baseline. Physical default-HOME, reboot, app access, switch-back, AI-failure independence and resource evidence remain required.

## Unreleased — J4 quality/operability harness

- Repaired the Room/KSP multi-variant schema race by isolating transient Room schema generation and serializing governed variant builds.
- Protected exact recovery source `e72488a6f6dceb24950f9b0f574ae223d52bd8bb` as `baseline/mayra-0.2.1-j4-ci-recovery-green-134` after Android #2356, J1 #465, J2 #361, J3 #183, J4 #134 and Governance #537 all passed.
- Added longer Hindi/Hinglish/English quality prompts plus explicit safety-boundary and uncertainty prompts.
- Added 10-prompt sequential local-brain stress benchmarking.
- Added response character count, approximate-token count, total latency and clearly labelled rough throughput estimates.
- Added isolated `:localbrain` process PSS, Java heap and native heap telemetry.
- Added explicit process-bounded generation cancellation: only the isolated localbrain process is killed/rebound so the outer UI survives.
- Quality engineering source `862450933da3700d4d1559e09ebde910a4185914` passed Android #2364, J1 #473, J2 #369, J3 #191, J4 #142 and Governance #545.
- J4 #142 runtime APK artifact ID `8918003689`; audit artifact ID `8918004266`.
- Motorola quality/RAM/thermal/background/lock/Airplane evidence remains required before production conversational-brain promotion.

## Unreleased — Free offline neural voice benchmark foundation

- Motorola CI #136 physically speaks Mayra replies through Android offline TTS; owner reports the voice is understandable but too robotic for the desired final Mayra experience.
- Added `MayraSpeechOutput` so the Assistant can swap speech engines without rewriting the voice-session logic.
- `MayraOfflineTtsSpeaker` now implements that contract and remains the zero-cost fallback.
- Added `MayraVoicePackPolicy` with explicit `APPROVED`, `BENCHMARK_ONLY` and `BLOCKED` license gates; a freely downloadable model is not automatically production-eligible.
- Added unit tests preventing the first Hindi Piper/VITS benchmark model from being treated as production-approved while its model card cites a non-commercial dataset.
- Added `docs/feasibility/MAYRA_NEURAL_TTS_PREFLIGHT.md` covering free/offline requirements, sherpa-onnx runtime choice, model/license cautions and Motorola performance gates.
- Added `docs/testing/MAYRA_NEURAL_TTS_BENCHMARK.md` with fixed Hindi/Hinglish phrases and latency/RAM/storage/thermal/privacy/stability measurements.
- Sherpa-ONNX is the preferred first Android neural runtime candidate; no neural binary/dependency has yet been promoted into the normal J2 path.
- Hindi Priyamvada Medium (~63.5 MB) is benchmark-only; Indic Parler-TTS and IndicF5 remain later quality/research candidates.
- No paid TTS API, subscription or per-character billing is accepted as the primary Mayra voice architecture.

## Unreleased — J2 lock-screen privacy + offline spoken reply

- Accepted the device-proven J2 core voice foundation: Digital assistant role, Motorola Power-button invocation, on-device Hindi/Hinglish/English recognition, direct dismissal, 20-cycle stability, already-locked invocation and owner-reported reboot/no-speech/rapid interaction checks.
- Implemented keyguard-aware privacy rendering so recognized/private transcript is not shown while the device is locked.
- Reworked lock-screen layout spacing to remove the observed Mayra-label/transcript overlap from CI #106.
- Added offline-first Android TTS with preferred voice order Hindi India → English India → English US → another offline voice.
- Added deterministic local spoken responses for greeting, time, capability, reminder and app-open intent.
- Preserved J2 safety boundary: app/reminder requests are understood but not executed and Mayra does not falsely claim success.
- Added recognizer/TTS lifecycle cleanup on hide/destroy.
- Added tests for greeting, deterministic time reply, no fake action success and private unknown-transcript classification.
- Exact application source `ef179cf4cb2395af2647be21dbacea6fb3c7cb62` passed J2 #136, J1 #239, Android CI #2131 and Governance #312.
- Promoted protected CI baseline `baseline/mayra-0.2.1-j2-privacy-tts-green-136`.
- Artifact `mayra-j2-voice-apk-136`, ID `8868518898`, APK SHA-256 `b2d129b2b40d8c2aef7eef21f1acf087daf0600224fd5ce4366b38f4aefad1d0`.
- Device verification remains required for the repaired lock-screen privacy behavior and audible voice quality before full J2 `DEVICE_VERIFIED` promotion.

## Unreleased — J2 Motorola speech-locale repair

- Motorola device testing proved J2 can install, obtain microphone permission, report on-device recognition available, become the selected Digital assistant and launch a mic-active Mayra Assistant session.
- The first real transcript attempt returned `Speech language unavailable` instead of a transcript.
- Root cause: the CI #18 request relied on an implicit/default speech language even though on-device recognizer availability does not guarantee that language model is available.
- Added `MayraSpeechLocalePolicy` with finite locale order: device locale → `hi-IN` → `en-IN` → `en-US`.
- Added explicit recognition language/language-preference extras.
- Language-not-supported/language-unavailable errors now retry the next bounded locale only; there is no endless listener/retry loop and no silent cloud STT fallback.
- Added unit tests for locale order, duplicate removal and blank device locale.
- Device failure and repair are recorded in `docs/testing/MAYRA_J2_MOTOROLA_ACCEPTANCE.md`.

Validation state: fresh J2/J1/Android/Governance CI pending; replacement owner APK must not be shared until green.

## Unreleased — J1 Motorola proof and J2 invocation-time voice

- Motorola Android 16 physically accepted `Mayra J1 Assistant Test` as the selected Digital assistant.
- Configuring the Motorola Power-button Digital assistant action successfully invoked Mayra’s `VoiceInteractionSession` while unlocked.
- Device screenshot proved the animated Mayra orb/session renders over the current screen.
- Back navigation and phone lock were confirmed to dismiss the J1 session.
- Device testing exposed that the first orb had no direct tap/outside dismiss listener.
- Added bounded session exits: orb tap, label tap, root/outside tap and Back call `hide()`; hide/destroy stop animation and keep-awake state.
- Hardened repeat-show behavior so the orb animation restarts cleanly after a previous hide.
- Added J2 voice feasibility preflight under Issue #14.
- Added isolated `j2VoiceTest` package `ai.mayra.app.j2`.
- J2 requests only `RECORD_AUDIO` and removes internet, contacts, notifications, reminders, WorkManager, Room and unrelated full-app/background components.
- Added a bounded voice-session state model for permission, on-device availability, preparing, listening, partial transcript, processing, heard text and errors.
- Added invocation-time `SpeechRecognizer.createOnDeviceSpeechRecognizer()` wrapper; no continuous recognizer loop.
- J2 stops recognition on hide/cancel/destroy and never claims a wake phrase is implemented.
- Added dedicated J2 CI to compile, unit-test, lint, assemble and audit the one-permission/component boundary.
- Added secret-backed owner-signing compatibility to J1/J2 where owner signing secrets are configured.

Verified application baseline: J2 #18, J1 #122, Android CI #2013 and Governance #194 on `ef809bbdaca80f3b953483499dc03de8e091339f`; protected as `baseline/mayra-0.2.1-j2-voice-green-18`.

## Unreleased — Play Protect recovery and zero-permission J1 test

- Recorded the Motorola Play Protect block against the full sideloaded Personal Alpha.
- Stopped treating the full debug-signed Personal Alpha as the correct J1 installation path.
- Added a dedicated `j1AssistantTest` package: `ai.mayra.app.j1`.
- The J1 package contains only Assistant activation/status and Android VoiceInteraction service/session/recognition foundations.
- Removed chat, provider, contacts, reminders, notification listener, boot recovery, document and memory screens from J1.
- Added dedicated CI that hard-fails on any requested permission, extra launcher or forbidden component.
- J1 run #16 fixed an API-29 onboarding lint guard.
- J1 run #22 exposed AndroidX-inherited WorkManager/Startup permissions/components and hardened the manifest boundary.
- J1 run #38 proved ProfileInstaller still survived final manifest merging; the final audit was tightened until #44 passed.
- J1 #44 became the first verified zero-permission package baseline.
- Activation repair #56 added visible diagnostics; Motorola-route #68 corrected J1 metadata and used the proven Default Apps → Digital assistant path.
- Full Mayra remains on the stable owner-signing / trusted-distribution track.

## Unreleased — Simplified owner setup and stable updates

- Recorded the Motorola install failure where Personal Alpha #1851 could not update an older `ai.mayra.app.alpha` signed by another temporary CI debug certificate.
- Added a stable secret-backed owner signing configuration for Personal Alpha and engineering variants where configured.
- Added a dedicated `Stable Owner Alpha` GitHub workflow that requires protected signing secrets, verifies certificate provenance and records APK SHA-256.
- Added a small first-launch setup for the full owner app.
- Added install-over-install data-retention testing requirements.

## Jarvis Mode foundation and recovery hardening

- Added Android Assistant-role architecture foundation.
- Added `VoiceInteractionService`, session service and assistant metadata foundation.
- Added animated Mayra voice-session orb foundation.
- Added RecognitionService shell for future wake-word/speech pipeline.
- Declared lock-screen assistant-session support.
- Added governance, pinpoint audit, test matrix, rollback playbook and protected baselines.

Verified Jarvis J1 code baseline: Android CI #1851 and Project Governance #32 green on `0d9435adb92b425bfb47a710d4f4516a6aaac398`.

## 0.2.1 — Owner Alpha hardening

- Scoped permission UX and removed misleading exact-reminder readiness.
- Provider changes rebuild Mayra live without restart.
- Confirmation expiry is surfaced before stale execution.
- Added minified/R8 final release audit and environment-only signing scaffold.
- Fixed reminder follow-up, reboot delay and app-opening routing.
- Version bumped to 0.2.1 / code 4.

Verified baseline: Android CI #1795.

## 0.2.0 — Personal Alpha

- Added owner-device Personal Alpha package and capability audit.
- Added Responses-compatible HTTPS provider and Android Keystore credential protection.
- Added review-first dialer/message handoffs.
- Added persistent reminders with Complete, Snooze, follow-up and reboot recovery.
- Added one user-facing launcher across Chat, Library, Memory, Provider and History.
- Added typed personal-memory attribution outside visible assistant text.

Verified milestone: Android CI #1753; superseded by 0.2.1.

## Document and memory foundation

- Added TXT/PDF/DOCX import, extraction, indexing, search, summaries and grounded answers.
- Added freshness/health tooling and protected personal-memory lifecycle.
- Added typed routing, capability gates, confirmation and activity history.

## Initial foundation

- Created Kotlin/Jetpack Compose Android application.
- Added stateful chat, replaceable assistant boundary, speech-to-text, text-to-speech and local deterministic assistant.


## 2026-12-20 — Parallel Mayra AI Aviator Smart Monitor draft

- Preserved the prior Mayra source on `backup/pre-aviator-rebuild-2026-12-20` and staged a separate branch plus Draft PR #17.
- Added an isolated app identity `ai.mayra.aviator` with the Mayra AI display name.
- Added StarkBet HTTPS browser shell, local manual round history and descriptive statistics.
- Added rolling-window/streak/correlation/entropy diagnostics and a SHA-256 server-seed commitment checker.
- Added targeted unit tests and a dedicated Android CI workflow.
- No APK/device success is claimed until exact-head CI and physical validation pass. No automatic capture, next-round prediction or bet automation is implemented.


## 2026-12-20 — Personal-use-only scope established
- Owner confirmed Mayra AI Aviator Monitor is solely for personal use, not publication or sharing.
- Added binding private owner-use charter and synchronized the active handover, README, product plan, implementation log, roadmap, latest snapshot and decisions.
- Established one-task-at-a-time completion gates and mandatory evidence/documentation updates.
- Recorded that GitHub repository visibility is currently public and requires a separate owner action to make source private.


## 2026-12-20 — Mayra AV Aviator rename and browser hardening

- Owner renamed the personal Aviator utility to **Mayra AV**. Android launcher label and in-app heading now use Mayra AV; application ID remains `ai.mayra.aviator` to preserve package identity.
- Added browser Back/Forward controls, Android Back navigation, Stop/Reload/Home, page title and address synchronization, loading progress, main-frame network/HTTP error messages, and fail-closed TLS certificate handling.
- Kept navigation restricted to HTTPS `starkbetwebsite.com` and its subdomains; no new redirect hosts or automatic data capture were added.
- Scope explicitly excludes the legacy Mayra AI/Jarvis application. Only `rebuild/aviator-smart-monitor` and Draft PR #17 are in scope.
- Automated build/test and physical-device validation are pending; this is not yet marked as a verified browser release.

## 2026-12-20 — CI failure diagnosis and Mayra AV governance repair

- Diagnosed Aviator/Android CI failures to nullable values in valid-input assertions in `RoundRecordPolicyTest.kt`; repaired assertions by unwrapping known-valid parse results.
- Diagnosed Governance failure to a hard-coded legacy Mayra AI START_HERE title; updated the validator to support the Mayra AV branch handover without removing the legacy validation path.
- Audited the branch diff against `main` and identified a merge-blocking isolation risk: shared `:app` manifest/application ID are replaced on the feature branch. A dedicated Mayra AV module is required before merge.
- All repairs are on `rebuild/aviator-smart-monitor`; new CI evidence is pending. No legacy `main` change, merge, APK distribution or device pass is claimed.


## 2026-12-21 — Mayra AV Gradle isolation checkpoint

- Added dedicated `:mayra-av` application module and moved Aviator-only sources/tests out of shared `:app`.
- Restored `:app` Gradle configuration and main manifest from exact `main` baseline blobs.
- Added dedicated module manifest/theme and updated only Aviator Monitor CI to build and audit the isolated APK.
- CI, artifact and owner-device acceptance remain pending; no install-ready APK is claimed.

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


## 2026-12-23 — Mayra AV confirmed website session clearing

- Added an explicit confirmation dialog for clearing the embedded site's session and site data.
- Confirmed cleanup removes WebView cookies/cache/history/form data; WebStorage deletion is restricted to origins accepted by the existing HTTPS StarkBet host policy.
- Added `StarkBetSiteDataPolicy` and two regression tests for approved and rejected origins.
- Exact-head CI for this new change is pending; no APK artifact or physical-device verification is claimed.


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

## 2026-12-23 — WebView lifecycle reliability
- Bind browser pause/resume observation to Compose's explicit LifecycleOwner rather than a Context cast.
- Make paired Android pause/stop and start/resume events idempotent to avoid duplicate WebView lifecycle calls.
- Add regression tests for duplicate events and declare the lifecycle Compose dependency explicitly.
- Exact-head CI for this change is pending; no APK artifact or device validation is claimed.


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
