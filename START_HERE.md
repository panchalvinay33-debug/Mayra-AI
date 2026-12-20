# Mayra AI — Aviator Smart Monitor

Current work branch: rebuild/aviator-smart-monitor  
Pre-rebuild backup: backup/pre-aviator-rebuild-2026-12-20  
App label: Mayra AI  
Application ID: ai.mayra.aviator  
Current milestone: Foundation — browser + manual history + descriptive analysis

## Product scope
This branch repurposes the Mayra AI repository into an Android Aviator companion. The first milestone provides:
- embedded HTTPS StarkBet browser;
- local manual entry of completed multipliers;
- local history storage;
- average, median, historical threshold frequencies and distribution buckets;
- tests for statistical calculations.

It intentionally does not place bets, automate wagers, scrape hidden/private endpoints, store credentials, or claim to predict the next round.

## Important
Read docs/AVIATOR_PRODUCT_PLAN.md before changing scope. Statistics describe entered historical outcomes only; they are not next-round predictions.

## Build
- JDK 17
- Android SDK 35
- Gradle 8.9 (CI)
- Android application ID: ai.mayra.aviator
- Android namespace: ai.mayra.app

## Legacy project safety
The pre-rebuild repository state is preserved on backup/pre-aviator-rebuild-2026-12-20. Do not delete that branch or the protected historical baselines. This working branch is not merged into main; promotion requires successful CI and explicit owner approval.
