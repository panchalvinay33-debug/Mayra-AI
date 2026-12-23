# Aviator Monitor — Implementation Log

## Batch 1 — Foundation
- Added a lightweight application process and a dedicated Aviator monitor launcher activity.
- Changed the new app's application ID to ai.mayra.aviator while retaining the Mayra AI display name.
- Replaced the legacy manifest entry points with a single monitor launcher and INTERNET-only permission.
- Added a StarkBet HTTPS WebView surface.
- Added manual completed-round entry and local persistence capped at 2,000 records.
- Added deterministic average, median, threshold-frequency and multiplier-bucket analysis.
- Added unit tests for empty history and representative multiplier samples.
- Added a dedicated Android CI workflow for rebuild/** branches.
- Preserved the pre-rebuild source on backup/pre-aviator-rebuild-2026-12-20.

## Not yet claimed
- No successful Android CI result or APK is claimed until GitHub Actions reports a green run.
- No physical-device test has been performed in this batch.
- Round outcomes are not being captured automatically; current history is manual.
- No next-round prediction, auto-betting or wager automation is implemented.


## Batch 2 — Deeper diagnostics and fairness checks
- Added rolling last-20/last-50 historical frequencies for results at or above 2x.
- Added current and longest below-2x streak metrics.
- Added adjacent-round Pearson correlation, bucket entropy and above/below-2x run count as descriptive diagnostics.
- Added a Fairness tab that checks a revealed server seed against a pre-round SHA-256 commitment.
- Added known-vector and mismatch unit tests for the SHA-256 verifier.
- Extended CI's targeted unit-test list to include all three Aviator test classes.

## Statistical and cryptographic limitations
- A streak, correlation or entropy value is not a signal that the next result is due to change.
- A server-seed SHA-256 commitment is a one-way commitment; it does not expose the seed before the round.
- The commitment check validates the revealed seed against the saved hash. It does not predict the result or fully reconstruct the crash multiplier.
- Automatic round capture remains unimplemented pending a documented and permitted data interface or provider-approved visible capture method.
- Build/test status must be read from the latest GitHub Actions run; source commits alone do not prove a successful build.


## Batch 3 — Input and persistence hardening
- Added one shared round-record policy for multiplier parsing, finite/range checks, timestamp validation, newest-first normalization and the 2,000-record storage cap.
- Reused the same parser for the Analysis tab's Add-button enablement and save action, preventing UI/storage validation drift.
- Hardened history loading to skip malformed JSON array entries individually and normalize legacy/corrupt records rather than accepting invalid multipliers or timestamps.
- Added unit coverage for suffix/whitespace parsing, malformed and non-finite values, lower/upper bounds, invalid persisted records, ordering, storage cap and same-timestamp distinct rounds.
- Added the new policy test class to the dedicated Aviator CI test selection.
- Validation status for this batch: pending the latest exact-head GitHub Actions compile/test/lint run. No APK or physical-device pass is claimed.


## Batch 4 — Embedded browser privacy clarity
- Added an in-app notice explaining that Mayra does not read or separately save passwords, while Android WebView may retain the website's own session cookies.
- Corrected the product plan so it does not imply that website session state is never persisted.
- This is a disclosure improvement; it does not disable website cookies or change login behavior.
- Latest exact-head CI validation remains pending.


## Batch 5 — Personal-use scope and project operating rules (2026-12-20)
- Owner clarified that Mayra AI Aviator Monitor is solely for personal use; publication, app-store submission, distribution, external sharing, marketing, monetization and multi-user product work are out of scope.
- Added `docs/PRIVATE_OWNER_USE_CHARTER.md` as the binding scope, privacy and work-discipline record.
- Replaced `START_HERE.md` with an Aviator-branch handover that identifies the active branch, baseline, reading order, current verification caveats and immediate next actions.
- Aligned README and product plan with the personal-only objective and added owner-device acceptance criteria.
- Required one-task-at-a-time completion: inspect → plan → implement → test → review diff → update records → record evidence → next task.
- Repository visibility was observed as public; no visibility change was made. The owner must switch it to Private in GitHub settings if source confidentiality is required.
- Documentation commit SHAs are recorded in GitHub history; exact latest head and CI must be re-checked after this documentation batch.


## Batch 6 — Smart browser and real-data feasibility research (2026-12-20)
- Inspected the current `AviatorMonitorScreen.kt`: browser is currently a basic WebView with URL field, Go/Reload, host filter, JS/DOM storage and a generic page-finished status. Address bar is not synchronized to navigations; back/forward, progress, robust error states, tabs and source-aware capture are not implemented.
- Confirmed the code hardcodes `https://starkbetwebsite.com/`. Public search did not reliably establish this as the owner's actual StarkBet domain. Exact URL confirmation is a blocker before changing host allowlisting or enabling login.
- Researched Spribe's public fairness description and Aviator flow. Pre-round SHA-256 commitment is not the future multiplier; completed-round fairness UI can expose revealed inputs and hashes. Public material reviewed does not provide a sufficiently authoritative game-specific multiplier mapping for us to claim full independent result reproduction.
- Added `docs/SMART_BROWSER_AND_REAL_DATA_RESEARCH.md` with browser architecture, data-source priority, privacy boundaries, data-quality model and acceptance gates.
- Updated product plan with staged browser and real-data architecture.
- No scraping, private endpoint probing, browser permission expansion, auto-betting or code changes were made in this research batch.
- Next blocker: owner to confirm the exact public StarkBet URL used personally. Then implement browser hardening in a bounded, tested task.


## Batch 7 — Owner URL confirmation (2026-12-20)
- Owner supplied `https://starkbetwebsite.com/` and confirmed it opens normally in Chrome.
- Recorded the base URL only; tracking/referral query parameters from the supplied link are intentionally not retained.
- This confirms the owner's starting URL, not downstream redirect ownership or authorization for automated data access. Independent web access to the domain was unavailable, so the redirect chain remains unverified.
- Kept the existing HTTPS exact-domain/subdomain restriction; no additional hosts were allowlisted and no login/data-capture behavior was added.
- Next bounded task: implement browser navigation/progress/error/lifecycle hardening, then verify redirects on the owner's device before any allowlist expansion.


## Batch 8 — Mayra AV rename and browser navigation hardening (2026-12-20)
- Owner renamed the Aviator-only app to **Mayra AV** and explicitly restricted active work to this branch/project. Legacy Mayra AI/Jarvis app, main branch, workflows and other branches are out of scope and were not edited.
- Changed Android launcher label in the Aviator manifest and in-app heading to Mayra AV. Kept application ID `ai.mayra.aviator` unchanged to avoid unnecessary package identity changes.
- Added WebView Back/Forward controls and Android system Back handling; added Stop/Reload/Home controls.
- Added address-bar synchronization on page start/finish, page title display, and WebChromeClient loading progress.
- Added main-frame network and HTTP error messages. TLS certificate errors now fail closed by cancelling the navigation.
- Kept the HTTPS allowlist restricted to `starkbetwebsite.com` and its subdomains; no new redirect hosts, capture scripts, private endpoint access or automated round collection were added.
- Updated README, private-use charter, product plan, decision log, changelog, roadmap, latest snapshot and START_HERE to record Mayra AV naming and strict separation from legacy Mayra AI.
- Validation status: source changes committed, but exact final-head CI/compile/lint and physical-device browser verification are still pending. Do not mark this batch as passed until those checks complete.

- Updated the dedicated Aviator CI identity assertion to expect the new `Mayra AV` launcher label and renamed its private build artifact to `mayra-av-aviator-debug`; this prevents the previous Mayra AI label assertion from failing the renamed app.

- Extracted StarkBet URL validation into pure-JVM `StarkBetUrlPolicy`, enforcing HTTPS, the owner-confirmed host/subdomain boundary, no embedded user-info and only default/443 ports. Added unit tests for accepted URLs, lookalike domains, insecure schemes, credential injection and unexpected ports; added the new test class to Aviator CI.
- The browser now uses the same tested URL policy for manually entered navigation and WebView top-level redirects.

- Navigation guard now applies only to top-level navigations; embedded third-party game frames/resources are not treated as browser address-bar destinations. This avoids breaking a game embedded in the approved site while preserving the top-level HTTPS host restriction.

## Batch 9 — Exact-head CI diagnosis and first repair (2026-12-20)

- Rechecked branch head `cf9e8a986e3a391ada551207368820119fca243c`, PR #17 and the completed exact-head workflow runs before making changes.
- Aviator Monitor CI run `50660097121` failed at `:app:compileDebugUnitTestKotlin`. Main Kotlin compilation, debug APK assembly and lint completed successfully inside the job; the unit-test source did not compile, so APK identity verification and artifact upload were skipped.
- Android CI run `50660097129` also compiled the governed variants successfully, then failed at the same unit-test compilation errors in `RoundRecordPolicyTest.kt` lines 11–13: nullable `Double?` values were passed to JUnit's three-argument `assertEquals` overload. Updated those assertions to unwrap values after the parser's known-valid test inputs.
- Project Governance run `50660097079` failed because the validator required the legacy title `# Mayra AI — START HERE` and legacy-only headings, while this branch intentionally uses a Mayra AV handover. Updated the validator to recognize the Mayra AV entry point and check its own charter, plan, implementation log and ordered work sections, while retaining the legacy validation path for legacy START_HERE documents.
- These repairs are committed on the active feature branch only. They have not yet been validated by a new exact-head CI run.
- Isolation audit: the branch still changes the shared `:app` module's main manifest and application ID relative to `main`. The legacy manifest contains Mayra AI launcher, HOME, voice, recognition, notification and boot components; the Mayra AV manifest replaces these with its own launcher and INTERNET permission. Although `main` itself remains unchanged, merging the current PR would replace shared app configuration. This is a merge blocker, not a verified isolated build.
- No merge, release, distribution, or changes to `main` were made. Next: validate the two repairs, then design a separate Mayra AV Gradle module/build path that leaves the legacy `:app` module's source, manifest, application ID and workflows intact.
- Exact-head evidence: Aviator CI `50660097121` FAILURE; Android CI `50660097129` FAILURE; Governance `50660097079` FAILURE; Owner Alpha Preflight `50660097021` SUCCESS. No verified APK artifact or device test is claimed.


## Architecture isolation checkpoint — 2026-12-21

- Parent source audited: `c3fb04732dfe9aee2d559a7636bd1802c04d204d`; PR #17 was open, Draft and unmerged before this checkpoint.
- Added independent Gradle application module `:mayra-av` with application ID `ai.mayra.aviator`, Mayra AV label, its own manifest/theme/resources, Aviator-only Kotlin sources and five focused unit-test classes.
- Restored `app/build.gradle.kts` and `app/src/main/AndroidManifest.xml` byte-for-byte to the protected `main` baseline blobs. Existing `:app` source and legacy workflows were not edited.
- Included `:mayra-av` in `settings.gradle.kts`; updated only `.github/workflows/aviator-monitor-ci.yml` to build/test/audit/upload the dedicated module. Existing Android/J1/J2/J3/J4 workflows were not edited.
- Dedicated APK audit requires package `ai.mayra.aviator`, label `Mayra AV`, exactly one launcher (`ai.mayra.app.AviatorMonitorActivity`), INTERNET permission and no additional declared permissions.
- Validation requires new exact-head CI. No local Gradle runtime, owner device or APK inspection is available through this connector session; CI/device acceptance is not yet complete.
- Risk: Kotlin package names intentionally remain `ai.mayra.app.*` while application ID is `ai.mayra.aviator`; manifest components are fully qualified. CI must prove this contract.
- Next task: inspect exact-head Aviator, Android and Governance CI; resolve module/manifest failures before further feature work.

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



## 2026-12-23 — Confirmed website session and site-data clearing

- Starting exact source HEAD: `650d5494e67f6c7a2c47d98b1bf3dc6347231711`. Before coding, PR #17 was Open, Draft, unmerged, head `650d5494e67f6c7a2c47d98b1bf3dc6347231711`, base `ce3b25630601c40575a76137d6285110d2512c74`. `main` and `backup/pre-aviator-rebuild-2026-12-20` both resolved to that same base SHA. Repository visibility is Public.
- Exact-head parent validation: Aviator push run `51134549525`, job `157915679585`, SUCCESS; Aviator PR run `51134574452`, job `157915744574`, SUCCESS. Both completed the combined compile/test/lint/assemble and isolated APK identity/permission audit steps. Both artifact lists were empty. PR Governance `51134574706`, Android CI `51134574501`, J1 `51134574850`, J2 `51134574492`, J3 `51134574524`, J4 `51134574449` also completed SUCCESS on the same parent SHA.
- Bounded task: implement an explicit owner-confirmed clear-site-data control for the single-tab WebView, as required by the Smart Browser research and product plan.
- Acceptance: destructive action requires a confirmation dialog; cancel makes no deletion; confirm clears WebView cookies/cache/history/form data and deletes WebStorage only for origins accepted by the existing HTTPS host policy; no cookie/token values are read or logged; approved host allowlist and provider navigation behavior remain unchanged; unit tests cover approved, unrelated, insecure and lookalike origins.
- Implementation: added “Clear website session and site data” with a confirmation dialog. On confirmation, the WebView stops, cache/history/form data are cleared, local WebStorage is deleted only for origins accepted by `StarkBetUrlPolicy`, and Android CookieManager removes cookies stored by Mayra AV WebViews. The browser returns to the fixed START_URL after cookie cleanup completes. The dialog explains that sign-in may be required again.
- Added `StarkBetSiteDataPolicy.allowedOrigins` and `StarkBetSiteDataPolicyTest` with two regression tests. CookieManager only exposes app-WebView-wide cookie removal; this is disclosed in the confirmation copy. WebStorage deletion remains limited to the approved host/subdomains.
- Changed code files: `AviatorMonitorScreen.kt`, new `StarkBetSiteDataPolicy.kt`, new `StarkBetSiteDataPolicyTest.kt`. HTTPS allowlist, provider access, manifest, permissions, betting behavior and legacy modules/workflows were not changed.
- Local Gradle commands were not run because this connector session has no local Android/Gradle runtime. New exact-head CI must verify compilation, all focused tests, lint, APK assembly and identity/permission audit. Do not mark the new change green before the new exact-head Aviator runs complete.
- No downloadable APK is available from the parent exact-head runs: both artifact lists were empty. No physical-device checks were performed.
- Risks: CookieManager removal affects cookies across WebViews owned by this Android app, not only one hostname; Mayra AV currently owns one WebView. WebStorage cleanup is limited to exact approved host/subdomains. The public repository remains a source-confidentiality risk; no settings change or historical artifact deletion was performed.
- Protected refs at task start: `main` and `backup/pre-aviator-rebuild-2026-12-20` both `ce3b25630601c40575a76137d6285110d2512c74`. PR #17 remains Draft/unmerged. No protected refs or legacy workflows were written.
- Next single task after exact-head CI: review WebView background/foreground lifecycle and ensure media/network activity pauses safely when Mayra AV is backgrounded; keep the host allowlist unchanged until redirect destinations are independently verified.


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
