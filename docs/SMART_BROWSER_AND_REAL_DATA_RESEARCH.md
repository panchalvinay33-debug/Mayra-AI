# Smart Browser & Real-Data Feasibility Research

**Date:** 2026-12-20  
**Scope:** Personal-use Mayra AI Aviator Smart Monitor  
**Status:** Owner URL confirmed; navigation/error foundation and confirmed site-data clearing implemented; redirect verification and lifecycle/device validation pending

## Executive summary

The current Browser tab is a basic Android WebView shell, not yet a smart browser. It has a URL field, Go and Reload, HTTPS host filtering, JavaScript/DOM storage enabled for the game site, and a page-finished message. It has no address-bar synchronization, back/forward controls, tab management, progress/error/retry UX, source inspector, or round-data capture.

The current source hardcodes `https://starkbetwebsite.com/` and only permits that host and its subdomains. Public search did not establish that this is the user's actual/official StarkBet entry domain. Do not broaden the allowlist or enable login until the owner confirms the exact URL they use and the resulting redirects are reviewed.

## Provider/game facts found in public material

- Spribe's public Provably Fair description says the upcoming server seed is represented by a SHA-256 hash in game settings; after a completed round, the fairness window can show the server seed, player seeds, combined hash and result. See https://spribee.com/provably-fair/ .
- Spribe's Aviator page describes a shared multiplayer round and the first three bettors' client seeds being combined with the server seed, then hashed with SHA-512. It says the fairness view is available for completed rounds. It also says Spribe does not publish the exact formula mapping the SHA-512 hash to the multiplier on that page. See https://spribe.co.uk/aviator/ .
- Therefore the pre-round commitment is not the next multiplier. The one-way hash cannot be reversed to reveal the hidden server seed. Past results and streaks are not a dependable next-round signal.
- The exact data fields, room behavior, provider build, operator configuration, history retention and any authorized integration available on the owner's StarkBet instance remain unverified.

## Browser target architecture

### Phase A — safe browser foundation
1. Confirm exact owner-supplied StarkBet URL and redirect chain before changing the domain allowlist.
2. Centralize an exact HTTPS host allowlist; reject lookalike domains, non-HTTPS, file/content URLs and unexpected redirects.
3. Add proper address-bar synchronization, loading progress, page title, back/forward, reload, stop, home and clear-error/retry controls.
4. Add robust WebView lifecycle handling and explicit external-link behavior. Do not silently open arbitrary links.
5. Add a privacy/session panel: explain site-owned cookies; provide a deliberate clear-site-data action only after clear confirmation; never expose cookie/token values.
6. Add safe error states for DNS, TLS, offline, HTTP errors and unsupported navigation.
7. Consider tabs/bookmarks only after single-page navigation, lifecycle and session behavior are tested.
8. Do not add downloads, file chooser, popups, third-party tracking, analytics or broad permissions without a specific personal-use need and documented decision.

### Phase B — data-source discovery, in order of preference
1. Provider/operator documented API or written permissioned feed. Confirm terms, authentication, schema, rate limits and whether it contains completed public round outcomes.
2. Visible, user-authorized game UI data that the user can see in the WebView, if site terms and technical behavior permit. Extract only the displayed completed-round fields; do not inspect or call undocumented private endpoints, hidden websocket channels, internal APIs or authenticated backend routes.
3. On-device OCR of visible game history as a fallback. Require confidence scoring, user review for uncertain values, and deduplication. OCR must not capture account balances, payment details, chat identities or unrelated private data.
4. Manual entry remains the reliable fallback if no permitted automated source exists.

### Phase C — trusted round-data pipeline
Every observation should carry:
- source type and source domain;
- room/game identifier where visible;
- round identifier if visible;
- displayed multiplier;
- observation timestamp and timezone/clock source;
- capture method (documented feed, visible UI, OCR, manual);
- parse confidence and verification status;
- raw evidence reference only when privacy-safe and explicitly retained.

Data quality rules:
- deduplicate by stable round ID; do not silently merge equal multipliers;
- preserve source order and detect gaps/reordered history;
- validate multiplier bounds and timestamps;
- mark unverified/ambiguous observations; never treat OCR guesses as confirmed data;
- keep local by default; no sync or external transmission without explicit opt-in;
- provide user-visible correction and delete controls.

### Phase D — fairness verification
- Save the pre-round SHA-256 commitment only when the user explicitly records or the visible UI legitimately provides it.
- For a completed round, record the disclosed server seed and compare its SHA-256 with the saved pre-round commitment.
- Record player seeds and displayed combined SHA-512 only if exposed in the normal fairness UI and terms permit.
- Do not claim full multiplier reproduction until the provider's game-specific mapping algorithm is documented and independently tested. Hash/commitment matching is not a future prediction.

## Privacy and safety
- Never collect passwords, OTPs, payment details, session cookies, authorization headers or tokens.
- Never log WebView URLs containing sensitive query values.
- No auto-betting, auto-cashout, wager placement or account actions.
- No bypassing access controls, anti-bot controls, private endpoints or rate limits.
- No third-party telemetry or cloud sync without explicit owner approval.
- Keep data local and disclose exactly what is retained.

## Acceptance gates
1. Owner confirms the exact site URL. **DONE:** owner supplied the base URL and confirmed normal Chrome loading; redirect chain still needs review.
2. Browser domain and redirect allowlist is reviewed and tested.
3. Browser navigation/lifecycle/error/session tests pass.
4. A documented/permissioned source is identified, or a visible-UI/OCR method is proven permitted.
5. Captured samples are compared with the on-screen game history and manually audited.
6. Duplicate, missing, stale, malformed and low-confidence data tests pass.
7. Only then connect trusted records to analytics.

## Immediate blocker / owner input

The owner supplied `https://starkbetwebsite.com/` and confirmed that it opens the StarkBet site normally in Chrome. This confirms the owner-used starting URL, not the complete redirect chain, ownership of every downstream host, or permission for automated data access. The web checker could not independently load the domain. Keep the current exact-host restriction; do not add redirect hosts until observed and reviewed. Do not retain the tracking query parameters from the supplied link.

## Research references

- Spribe, Provably Fair: https://spribee.com/provably-fair/
- Spribe, Aviator information and fairness flow: https://spribe.co.uk/aviator/
- StarkBet search results include several distinct domains; public search alone is not sufficient to certify which domain belongs to the owner's account. Treat the user's own confirmed URL and provider/operator terms as the next evidence source.

## Current conclusion

Smart browsing and reliable collection of completed-round data are technically plausible in stages, but automatic capture is not yet proven. The first implementation task is not to scrape data: it is to verify the correct domain and harden the browser. Then investigate permissioned data access. No next-round prediction is promised or implied.


## 2026-12-23 implementation update

A confirmed clear-site-data action is now implemented in the Mayra AV Browser tab. It clears app-WebView cookies/cache/history/form data and deletes WebStorage only for origins accepted by the unchanged HTTPS allowlist. Android CookieManager cleanup is app-WebView-wide, so the dialog discloses the sign-out impact. Exact-head CI and owner-device verification remain pending. No redirect host was added and no automatic data capture was introduced.
