# Mayra AI — Aviator Smart Monitor

An Android Kotlin + Jetpack Compose app for opening StarkBet's HTTPS Aviator page and reviewing locally recorded round history.

## Current foundation
- StarkBet in-app browser
- Manual recording of completed multipliers
- On-device history storage (up to 2,000 rounds)
- Average, median, threshold frequencies and distribution buckets
- Unit tests for the statistics engine

## Safety and accuracy
Mayra AI does not place bets or automate wagers. Historical statistics are descriptive only and cannot reliably predict the next round of an independent random game. The first build does not scrape hidden endpoints or store betting credentials.

## Start here
Read START_HERE.md and docs/AVIATOR_PRODUCT_PLAN.md.

## Build
- JDK 17
- Android SDK 35
- Gradle 8.9
- Application ID: ai.mayra.aviator
