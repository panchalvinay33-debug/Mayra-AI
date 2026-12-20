# Mayra AV — START HERE

> **Read this file first whenever work starts or resumes.** This branch is the personal-use Mayra AV Aviator rebuild. The current source, exact CI evidence and the documents listed below are the project truth; do not rely on chat history alone.

Last synchronized: **2026-12-20**  
Active branch: `rebuild/aviator-smart-monitor`  
Current draft PR: [#17](https://github.com/panchalvinay33-debug/Mayra-AI/pull/17) — open, Draft, unmerged  
Previous baseline before Mayra AV browser hardening: `5c11596b07b660dbb27c81e072b59e3aa03c61d6`  
App display name: **Mayra AV**  
Application ID: `ai.mayra.aviator`  
Recovery branch: `backup/pre-aviator-rebuild-2026-12-20`

## 1. Binding project direction

**Project isolation:** Only Mayra AV Aviator is active. Do not modify the legacy Mayra AI/Jarvis application, its `main` branch, branches or workflows.

**Personal use only. Do not publish, distribute, market, monetize, or share the app/builds.** No Play Store or other app-store release, public download, external testers, or multi-user product work. See `docs/PRIVATE_OWNER_USE_CHARTER.md`; it overrides older generic release/distribution wording in legacy documents.

## 2. Read these records in order

1. `docs/PRIVATE_OWNER_USE_CHARTER.md` — binding personal-use scope, privacy and work discipline.
2. `docs/AVIATOR_PRODUCT_PLAN.md` — product requirements, boundaries and staged plan.
3. `docs/AVIATOR_IMPLEMENTATION_LOG.md` — chronological code changes and validation evidence.
4. `docs/MAYRA_ROADMAP.md` — task status and next gates.
5. `docs/backups/MAYRA_LATEST_SNAPSHOT.md` — exact recovery/resume snapshot.
6. `docs/MAYRA_DECISIONS.md` — accepted decisions and rationale.
7. `docs/MAYRA_CHANGELOG.md` — milestone history.

The older Mayra/Jarvis records describe the preserved legacy project and historical decisions; they are not the active product scope for this branch unless a decision explicitly says otherwise.

## 3. Current implementation baseline

Recorded in code through `5c11596b07b660dbb27c81e072b59e3aa03c61d6`:
- separate Android package `ai.mayra.aviator`, display label Mayra AV;
- Mayra AV display name, HTTPS StarkBet WebView browser shell with Back/Forward/Stop/Reload/Home, URL/title synchronization, loading progress and main-frame error handling;
- manual local round history (maximum 2,000 records);
- descriptive multiplier statistics and rolling/sequence diagnostics;
- SHA-256 revealed-seed vs saved-commitment check;
- shared multiplier validation, malformed-history hardening and tested StarkBet URL allowlist policy;
- privacy notice explaining that the website may retain its own WebView session cookies;
- targeted unit tests and a dedicated Aviator CI workflow.

Not yet claimed: automatic round capture, reliable next-round prediction, successful latest-head CI, APK/device validation, or any betting automation.

## 4. Current verification status

The exact-head CI audit found two concrete failures: Aviator/Android CI failed compiling nullable-value assertions in `RoundRecordPolicyTest.kt`, and Governance rejected this branch's Mayra AV START_HERE title because its validator expected the legacy Mayra AI title. Both have been repaired on the feature branch, but the repair commits still require fresh exact-head CI verification. Main Kotlin compilation, lint and debug APK assembly completed in the failed Aviator job; APK identity verification and artifact upload were skipped after test compilation failed.

A separate critical isolation gate is open: this branch still replaces the shared `:app` manifest and application ID. `main` itself remains unchanged, but merging this PR as-is would replace legacy app configuration. A separate Mayra AV Gradle module/build path is required before merge consideration. Physical-device verification remains pending.

## 5. Ordered work method

Work one bounded task at a time:
1. inspect current branch/head and exact workflow state;
2. read the relevant source and acceptance criteria;
3. record the task, reason, approach and risks;
4. implement the smallest coherent change;
5. add/update tests;
6. run targeted tests, compile, lint and relevant CI;
7. inspect the diff and verify no unrelated changes;
8. update implementation log, roadmap, latest snapshot and this file;
9. record exact commit SHA and evidence;
10. only then start the next task.

A failed check must be diagnosed before unrelated feature work. Pending is not passed. CI success is not physical-device success.

## 6. Smart browser / real-data research

Read `docs/SMART_BROWSER_AND_REAL_DATA_RESEARCH.md`. The current WebView is a browser now includes navigation controls and loading/error handling; it starts at `https://starkbetwebsite.com/`. The owner has confirmed this base URL opens normally in Chrome. The full redirect chain remains unverified; do not expand the host allowlist or add data capture until redirects and permissions are reviewed. Data-source order is documented/permissioned feed → permitted visible UI → reviewed OCR → manual fallback. Do not inspect private endpoints or promise future-round prediction.

## 7. Immediate next action

1. Re-check the current branch head after the two CI repair commits and run exact-head Aviator, Android and Governance checks.
2. Inspect Gradle module/source-set structure and prepare a dedicated `:mayra-av` module plan without editing legacy app source or workflows.
3. Restore the feature branch's shared `:app` manifest and application ID to the legacy values, then prove `:app` builds with its original launcher/components while `:mayra-av` builds as `ai.mayra.aviator` with only Mayra AV permissions/components.
4. Update all affected project records and review the complete diff before any further feature work.
5. Confirm an APK artifact exists before referring to one; install/test on the owner's Android device only after automated and isolation gates pass.
6. Keep the StarkBet exact-host restriction until redirects are reviewed; investigate round-history capture only through documented/public or explicitly permissioned interfaces.
7. Evaluate statistical claims only with reproducible out-of-sample testing; do not promise prediction.

## 8. Privacy warning — repository visibility

GitHub reported this repository as **public** on 2026-12-20. Not publishing the APK does **not** make the source private. If the source itself must not be visible to others, change the repository visibility to **Private** in GitHub settings and verify it. This branch update does not change repository visibility. Never commit passwords, tokens, payment data, private keys or session cookies.

## 9. Branch protection

Keep PR #17 Draft and unmerged. Keep `main` and the pre-rebuild backup unchanged. No public release, app-store submission, distribution or external sharing is authorized.
