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

1. **Foundation and data integrity — implemented, CI verification pending:** app identity, browser shell, manual history, local persistence, descriptive statistics, diagnostics, seed-commitment check, validation policy and unit tests.
2. **Exact-head automated validation — next:** compile, targeted unit tests, lint, manifest/permission audit, governance and artifact verification. Fix failures before proceeding.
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
