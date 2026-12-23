# Mayra AI — Decision Log

Last updated: 2026-08-04

This log preserves important product and architecture decisions. Newer entries may supersede older ones, but history is not deleted.

## Decision format

Each entry records: decision, reason, consequences, validation state and supersession status.

---

## ADR-001 — One user-facing application

**Status:** Accepted

Mayra must present one launcher icon and one coherent app. Library, Memory, Provider, History and Device controls remain internal screens. Separate packages may exist only for CI/device testing.

---

## ADR-002 — Local-first, cloud-optional intelligence

**Status:** Accepted; local LLM pending

Mayra must retain offline commands, memory, documents, reminders and device actions without an API key. Cloud providers are optional intelligence boosters.

---

## ADR-003 — Remote providers are text-only

**Status:** Implemented

A remote conversational provider may produce response text but cannot directly execute device actions or write personal memory.

---

## ADR-004 — Trusted memory attribution is structured metadata

**Status:** Implemented; supersedes visible marker design

Memory keys used in a response travel through `MayraAssistantResponse.usedPersonalMemoryKeys`, not hidden strings embedded in visible text.

---

## ADR-005 — Review-first call and message handoffs

**Status:** Implemented for current action layer

Outgoing call and message commands open Android’s dialer/composer after resolution and confirmation. Advanced incoming-call control will use official Phone roles.

---

## ADR-006 — Mayra-owned reminders use WorkManager

**Status:** Implemented

Mayra persists reminders locally and schedules through WorkManager, with Complete, Snooze, follow-up and reboot/update recovery.

---

## ADR-007 — Confirmation tokens are exact, expiring and process-local

**Status:** Implemented

Sensitive actions use one-time tokens bound to the exact action and short expiry. Raw tokens are not persisted across process death.

---

## ADR-008 — Provider credentials use Android Keystore protection

**Status:** Implemented

API credentials are encrypted with an Android Keystore-backed key and are never stored in source control or ordinary settings.

---

## ADR-009 — Jarvis availability uses official Android Assistant role

**Status:** Device-proven foundation

Always-available Mayra is built around `VoiceInteractionService` / Android Digital Assistant role and `VoiceInteractionSession`, not a general overlay or unrestricted permanently running microphone service.

Motorola evidence proves Mayra can be selected as the target device’s Digital assistant and invoked through the configured Power-button assistant trigger.

---

## ADR-010 — Advanced call control uses official Phone/Call Screening roles

**Status:** Accepted; implementation gated

Caller announce, answer, reject, silence, mute and speaker operations use a complete default Phone/InCallService runtime where supported. Call Screening is an optional fast screening/identification layer, not the mechanism for waiting on a spoken owner decision.

---

## ADR-011 — Cellular AI answering/recording is not assumed

**Status:** Accepted constraint

Mayra will not claim it can inject AI speech into, or secretly record/transcribe, arbitrary SIM-call audio through standard public Android APIs.

---

## ADR-012 — Personal Owner Mode does not mean zero safeguards

**Status:** Accepted

The app may streamline routine actions for its single owner, but broad destructive operations, credential handling and irreversible changes retain clear guards.

---

## ADR-013 — Documentation is part of every feature

**Status:** Accepted and CI-enforced

Meaningful code/architecture work must update the roadmap and rolling snapshot; affected blueprint/idea/decision/changelog records must also be synchronized.

---

## ADR-014 — Owner APKs require stable signing

**Status:** Implemented foundation; secret setup and upgrade test pending

Personal Alpha and repeated engineering APKs intended for owner-device upgrades should use one stable signing certificate supplied through protected secrets. Hosted-runner debug certificates are temporary and must not be presented as update-compatible.

---

## ADR-015 — First launch uses one minimal owner setup

**Status:** Implemented; trusted full-app device validation pending

The final Mayra app will present a small first-launch setup: essential runtime permissions, Android Assistant activation, then Start Mayra. Android may still show its own mandatory system dialogs.

---

## ADR-016 — J1 Assistant proof uses a zero-permission isolated APK

**Status:** Device-proven for selection/unlocked invocation; lifecycle completion pending

Assistant-role compatibility is tested separately from the full sensitive-capability app.

**Decision:** `ai.mayra.app.j1` contains only Assistant activation/status and VoiceInteraction service/session/orb foundations and requests zero Android permissions.

**Consequences:** dedicated CI rejects every permission, extra launcher and unrelated feature/background component; Play Protect/signature checks are never bypassed.

---

## ADR-017 — J2 voice proof is isolated from J1

**Status:** Core device accepted; privacy/TTS candidate CI-green

J1 remains the zero-permission proof baseline. Real invocation-time voice uses the separate engineering package `ai.mayra.app.j2`.

J2 requests exactly `RECORD_AUDIO` and excludes internet, contacts, notifications, reminders, WorkManager/Room/background listeners and the full Mayra runtime. The core voice path is physically proven on Motorola; CI #136 adds privacy/TTS progress without broadening the action boundary.

---

## ADR-018 — Android SpeechRecognizer is invocation-time STT, not the wake-word engine

**Status:** Accepted and implemented in J2 foundation

`SpeechRecognizer.createOnDeviceSpeechRecognizer()` is used only for a short visible/invoked assistant session when Android reports on-device recognition available.

It stops on result/error/cancel/hide/destroy and is never looped continuously in the always-running `VoiceInteractionService`.

---

## ADR-019 — Assistant UI must always have a bounded exit

**Status:** Device-proven

Every visible Mayra assistant session must be dismissible through reliable Android navigation and direct surface interaction. Back, orb tap, label tap and outside/root tap call `hide()`. Session hide/destroy stops recognition, keep-awake state and animations.

---

## ADR-020 — Production wake phrase uses a dedicated local KWS engine

**Status:** Preflight complete; benchmark only

The production `Mayra` wake phrase will use a dedicated lightweight local keyword-spotting engine, not an endless Android SpeechRecognizer loop.

`sherpa-onnx` is the first benchmark candidate because it has Android/offline keyword-spotting support, but it is not selected until false-accept, false-reject, latency, memory, battery and lock-screen tests pass on the Motorola.

Power-button Digital assistant invocation remains the permanent fallback.

---

## ADR-021 — Local conversational brain is benchmarked before model selection

**Status:** Preflight complete; benchmark only

The first Android runtime direction to evaluate is LiteRT-LM. Qwen3-1.7B is an initial model candidate, not a final model decision.

The model stays outside privileged trust boundaries: deterministic Mayra routing continues to own actions, reminders, memory writes and document grounding. A local model failure must fall back to the deterministic local engine.

Model distribution should use a separately versioned/checksummed downloadable asset rather than blindly inflating the base APK.

---

## ADR-022 — Default Phone role is requested only after complete call runtime exists

**Status:** Accepted; owner-facing role request blocked

Mayra will not expose `Make Mayra default Phone` until a complete Dialer/Incoming/Ongoing call UI, InCallService lifecycle, answer/reject/hang-up, mute, audio endpoint routing, lost-role handling and emergency fallback are already CI-green.

Voice call commands are deterministic typed commands, not direct free-form LLM execution.

---

## ADR-023 — AI caller message-taking uses supported telephony routing

**Status:** Accepted constraint; architecture research only

For `Mayra talks to caller and takes a message`, the preferred architecture is carrier call forwarding to a Mayra-controlled VoIP/telephony endpoint, a Mayra-owned VoIP number, or another explicitly supported carrier voicemail path.

The app does not pretend ordinary InCallService grants remote SIM-call audio capture/injection. Privacy, disclosure, retention and backend reliability must be defined before real deployment.

---

## ADR-024 — Notification intelligence is explicit and local-first

**Status:** Preflight complete

Notification intelligence uses Android Notification Access / `NotificationListenerService`, not Accessibility scraping. Sensitive notifications such as OTP, banking, authentication and security content are excluded from autonomous actions and broad cloud processing by default.

Owner controls include enable/disable and app exclusions. Raw notification content is not kept indefinitely by default.

---

## ADR-025 — App automation uses supported APIs/intents before Accessibility

**Status:** Preflight complete

Workflow execution priority is official Android APIs/roles → documented app/provider API → standard intents/deep links → user-visible handoff.

Any future Accessibility workflow must be narrow, deterministic and individually reviewed. A free-form LLM cannot become a generic screen-tapping engine, and authentication/payment/security flows are excluded.

---

## ADR-026 — Trusted owner distribution uses stable signing plus a trusted update channel

**Status:** Architecture accepted; operational setup pending

Repeated owner installs require one stable private signing identity. The preferred full-app owner test channel is Google Play Internal Testing once Play Console/signing setup is complete; a controlled owner-signed APK remains a recovery/test option.

A→B install-over-install data-retention proof is mandatory. Play Protect is never disabled or bypassed. Ephemeral CI debug signing must never be labeled stable/update-compatible.

---

## ADR-027 — On-device speech support and language support are separate capabilities

**Status:** Device-proven and implemented

Android reporting `SpeechRecognizer.isOnDeviceRecognitionAvailable()` does not prove that the implicit/default speech language is installed or supported. Motorola J2 device testing proved this distinction.

Mayra uses explicit bounded locale negotiation and Android 13+ support probing; there is no silent cloud STT fallback or continuous retry loop.

---

## ADR-028 — Locked speech is private and J2 voice actions remain confirmation-only

**Status:** CI #136 green; Motorola privacy/TTS retest pending

When Android reports the device locked, Mayra may show a generic listening state but must not display or speak transcript-derived/private content before unlock. This uses normal keyguard state detection only.

The current speaking engine is offline-first Android TTS with preferred voice order Hindi India → English India → English US → another offline voice. A custom neural TTS model is a future benchmark rather than a dependency for the Assistant foundation.

J2 may understand app/reminder intent and speak confirmation-oriented wording, but it does not execute those actions or claim they succeeded. Execution will be connected only through the existing typed Mayra action/confirmation runtime after the voice bridge is device-proven.

Small physical checks should be consolidated into meaningful regression rounds when safe so owner testing overhead does not stall feature progress.

---

## ADR-029 — Mayra natural voice is free/offline, pluggable and license-gated

**Status:** Accepted; benchmark foundation implemented

The desired primary Mayra voice must not depend on a paid TTS API, subscription or per-character billing. After a voice pack is installed, normal synthesis should work locally/offline.

The Assistant depends on the `MayraSpeechOutput` contract rather than directly on Android `TextToSpeech`. `MayraOfflineTtsSpeaker` remains the zero-cost reliability fallback while neural engines are evaluated.

Sherpa-ONNX is the preferred first Android neural inference runtime because it supports offline Android TTS and is Apache-2.0. A Hindi VITS/Piper `Priyamvada Medium` pack is useful as the first phone-sized quality benchmark (~63.5 MB), but it is explicitly `BENCHMARK_ONLY`: its enclosing voice repository is labeled MIT while the model card cites a CC BY-NC-SA 4.0 dataset. Free download is not treated as production redistribution approval.

Indic Parler-TTS and IndicF5 remain quality/research candidates, not immediate Mayra dependencies, because their current mobile cost/workflow is materially heavier.

No neural pack is promoted until exact model hash/version/license, Hindi/Hinglish quality, latency, RAM, storage, battery, thermal, dismissal and lock-screen privacy all pass on the Motorola. J2 does not gain Internet merely to fetch a model; the first model experiment must stay isolated and explicit.


---

## ADR-030 — Isolate Aviator Smart Monitor as a separate experimental package

**Status:** Accepted for draft implementation; release/promotion pending

The Aviator Smart Monitor is staged on `rebuild/aviator-smart-monitor` as a separate application ID `ai.mayra.aviator`, while retaining the Mayra AI display label. The pre-rebuild repository state is preserved on `backup/pre-aviator-rebuild-2026-12-20`; the default branch is not replaced by this draft.

The first scope is an HTTPS StarkBet browser, locally recorded round history, descriptive rolling-window and sequence diagnostics, and a SHA-256 check of a revealed server seed against a pre-round commitment. It must not claim that past outcomes or a one-way commitment reveal the next crash point. It must not place bets, capture credentials, bypass access controls or scrape private endpoints. Automatic capture may be considered only through a documented/permissioned provider interface or approved visible-data method. Promotion requires green CI/governance, physical-device validation, privacy review and explicit owner approval.


---

## ADR-031 — Aviator Monitor is personal-use only; no publication or distribution

**Status:** Accepted by owner on 2026-12-20

Mayra AI Aviator Smart Monitor exists solely for the owner's personal use. App-store publication, public downloads, APK/AAB distribution, external testers, marketing, monetization, multi-user features and external sharing are out of scope. Build artifacts are for the owner's own install and verification only. Any change to this scope requires explicit owner approval.

Execution is task-gated: define acceptance criteria, inspect, plan, implement one coherent change, test, review, update the implementation log/roadmap/snapshot/START_HERE and record exact evidence before moving to the next task.

The repository was observed as public on the decision date. App non-publication does not make source private; the owner must change repository visibility to Private in GitHub settings if source confidentiality is required. No visibility change is implied by this ADR.


---

## ADR-AVIATOR-001 — Separate Mayra AV identity and strict project isolation

**Status:** Accepted by owner — 2026-12-20

The personal Aviator monitor is named **Mayra AV**. Its Android application ID remains `ai.mayra.aviator`; only the user-visible app label and in-app heading change. Active work is restricted to `rebuild/aviator-smart-monitor` and Draft PR #17. The legacy Mayra AI/Jarvis project, its `main` branch, workflows and app are out of scope and must not be modified.

**Reason:** Owner explicitly wants Mayra AV Aviator developed independently without changes to the older Mayra AI project.

**Validation:** Manifest and Aviator screen label updated. Build/device verification pending.


---

## ADR-032 — Separate Gradle application module for Mayra AV

**Status:** Implemented in Draft branch; automated validation pending (2026-12-21)

Mayra AV now owns a dedicated `:mayra-av` Android application module with application ID `ai.mayra.aviator`, its own manifest, theme/resources, source files and focused unit tests. The existing `:app` module's Gradle build file and main manifest are restored byte-for-byte from the protected `main` baseline; its source and all legacy workflows remain unchanged. Kotlin package `ai.mayra.app.*` is retained to avoid unnecessary package refactoring, while the new module manifest uses fully qualified component names. Only the dedicated Aviator workflow targets `:mayra-av`. This architecture is not accepted as complete until exact-head CI proves both legacy and Aviator package/launcher/permission isolation.

- Implementation source commit: `28e31b82cf04b70eb1d4e5e7e3a0a77dfe21ebd2` (module migration and legacy theme/resource preservation). This documentation synchronization follows that source checkpoint; exact-head CI is required on the resulting branch head.
