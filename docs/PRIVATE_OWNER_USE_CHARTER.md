# Mayra AV — Private Owner-Use Charter

**Status:** Owner-approved project direction  
**Effective date:** 2026-12-20  
**Applies to:** `rebuild/aviator-smart-monitor` and Draft PR #17; this charter applies only to Mayra AV Aviator and does not authorize changes to the legacy Mayra AI/Jarvis project

## 1. Purpose

Mayra AV Aviator Smart Monitor is being built solely for the owner's personal use on the owner's own device(s). It is a private utility project, not a commercial product, public app, service, or community release.

## 2. Explicit non-goals

Unless the owner explicitly changes this charter in writing, do not:
- publish to Google Play or any other app store;
- distribute APKs/AABs, invite testers, share builds, or provide public downloads;
- market, advertise, monetize, sell, license, or prepare a public launch;
- build multi-user accounts, social features, public dashboards, or general customer onboarding;
- spend time on store listings, release notes, screenshots, promotional assets, public support, or distribution infrastructure.

Build and test artifacts are for the owner's own installation and verification only.

## 3. Product priorities

1. Correctness and reliability over feature count.
2. Owner privacy and local data control.
3. Complete one bounded task before starting the next.
4. Test each change at the appropriate level before calling it complete.
5. Keep the app understandable and maintainable for future personal use.
6. Never represent historical game statistics as a guaranteed next-round prediction or betting edge.

## 4. Safety and data boundaries

- Do not implement automatic betting, wager placement, or financial transactions.
- Do not bypass site access controls, scrape private/undocumented endpoints, or defeat bot/security protections.
- Use only documented, public, or explicitly permissioned data interfaces.
- Do not collect or log passwords, payment data, session tokens, or unnecessary personal data.
- Explain that the embedded website may maintain its own WebView cookies/session; do not imply Mayra can prevent this unless it is actually configured and tested.
- Keep round history local by default. Any future export, sync, backup, or network transmission requires a documented owner decision and explicit opt-in.
- Do not add analytics, crash-reporting, telemetry, or third-party tracking without explicit owner approval.
- Do not claim a feature, test, build, or device result without evidence.

## 5. Work discipline — one task at a time

For each task:
1. State the exact objective and acceptance criteria.
2. Inspect the relevant source, existing behavior, and dependencies.
3. Record the plan and risks before implementation when the change is material.
4. Make the smallest coherent code change.
5. Add or update tests for normal, boundary, malformed, and failure cases as relevant.
6. Run the narrow tests first, then required compile/lint/CI checks.
7. Inspect the diff and verify that unrelated behavior was not changed.
8. Update all applicable project records.
9. Mark the task complete only when its acceptance criteria and evidence are recorded.
10. Then select the next task.

If a test fails, stop feature expansion and diagnose/fix the failure first. Pending is not passed. A CI pass is not a physical-device pass.

## 6. Required documentation system

The project must remain resumable without relying on chat history.

- `START_HERE.md`: first page on every resume; exact branch/head, current phase, current status, next action, and reading order.
- `docs/PRIVATE_OWNER_USE_CHARTER.md`: binding personal-use scope and safety rules.
- `docs/AVIATOR_PRODUCT_PLAN.md`: product requirements, constraints, staged roadmap, acceptance criteria.
- `docs/AVIATOR_IMPLEMENTATION_LOG.md`: chronological record of what changed, when, why, how, commit SHA, tests and results.
- `docs/MAYRA_ROADMAP.md`: task-level status and ordered remaining work.
- `docs/backups/MAYRA_LATEST_SNAPSHOT.md`: latest recovery/resume snapshot with exact source SHA and verified evidence.
- `docs/MAYRA_DECISIONS.md`: durable decisions and rationale.
- `docs/MAYRA_CHANGELOG.md`: user-visible and engineering milestones.

Every meaningful implementation batch must update the implementation log, roadmap, latest snapshot and START_HERE. Update the product plan, decisions and changelog whenever the change affects scope, architecture, privacy, UX or milestone status. Record dates in ISO format, commit SHAs, commands/workflows run, results, and anything not yet verified.

## 7. Branch and change control

- Active work branch: `rebuild/aviator-smart-monitor`.
- Draft PR: #17; it remains draft and unmerged unless the owner explicitly approves otherwise.
- Pre-rebuild source recovery branch: `backup/pre-aviator-rebuild-2026-12-20`.
- Default `main` is preserved; do not merge, overwrite, delete, or repurpose it without explicit owner approval.
- Do not create a public release or distribution artifact.
- Keep build artifacts private to the owner's own workflow; never attach them to a public release.

## 8. Repository privacy caveat

The GitHub repository was observed as **public** on 2026-12-20. That means source and documentation on GitHub may be viewable by others even though the app itself is not being published. No visibility change has been made as part of this documentation update. The owner should change repository visibility to Private in GitHub settings if the source itself must not be shared; verify the setting afterwards. Never put credentials or personal data in this repository regardless of visibility.

## 9. Definition of done

A task is done only when:
- implementation matches the stated objective;
- relevant automated tests pass;
- required build/lint/manifest/privacy checks pass;
- device-dependent behavior is physically tested when applicable;
- the diff is reviewed;
- documentation reflects the exact final state;
- remaining limitations and next step are explicit.

No publication, store submission, external sharing, or multi-user launch is part of the definition of done.
