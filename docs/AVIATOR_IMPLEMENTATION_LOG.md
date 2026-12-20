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
