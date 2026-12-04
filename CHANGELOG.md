# Changelog

All notable changes to WhisperFlow are documented here.

## [2.8] — English hard-lock + language fix

- **`English` setting fixed** — selecting `English` in Settings now works (previously 500'd: the picker's display name was forwarded verbatim to Groq, which only accepts ISO 639-1 codes). `Auto` behavior unchanged
- **English hard-lock** — with `English` selected, transcription routes to the LLM Gateway's `/api/v1/audio/translations` endpoint (Groq's English-lock) with `whisper-large-v3` pinned (turbo is rejected on that endpoint) and the language field omitted. Guarantees English output and stops cross-language hallucinations
- **All call sites covered** — the change lives in `WhisperApi.transcribeViaGateway()`, the single funnel for assistant, voice keyboard, IME input, and on-device engine paths
- **Baked owner defaults** — fresh installs now start with the owner's current settings instead of blank/code defaults: Mac server URL (`100.77.85.77`) + gateway (`:8068`), `English` + `LLM_GATEWAY` mode, Tasks on, Mac Continuity on (MAC chip default), manual stop, volume PTT off, live chunking off, `✅ Task: {text}` toast. Defaults are pinned in `SettingsDefaultsTest` so a future release can't silently revert them
- **Note** — gradle `versionName` follows the app's internal 1.x line (1.4 this release); this changelog follows the 2.x line. The drift predates this release (see [2.7]).

## [2.7] — Mac Continuity: overlay target selector + phone-to-Mac paste

- **📋 TASK / 🖥️ MAC chip selector** — appears above the waveform when the digital assistant overlay opens (long-press); picks the per-session routing target, persisted, MAC is the default
- **Mac Continuity routing** — with the MAC chip selected, the transcription is POSTed to the `mac-continuity` service (port 8101, derived from the unified server URL); the service appends every transcription to a text file and best-effort pastes it (⌘V) into the frontmost Mac app
- **Settings → Connections: Mac Continuity card** — master toggle, status dot, connection test; mutually exclusive with the Tasks / Streak / Assistant toggles in both directions
- **Fallback** — service unreachable → ⚠️ Mac unreachable toast + phone clipboard
- **Legacy preserved** — with Mac Continuity off, the overlay behaves exactly as before (chip row hidden, existing auto-routing)
- **Note** — gradle `versionName` follows the app's internal 1.x line (1.3 this release); this changelog follows the 2.x line. The drift predates this release (HEAD tagged v2.6 carried 1.0).

## [2.6] — Unified PI SERVER URL

- **Single base URL** — configure `serverUrl` once in Settings; all services (LLM Gateway :8068, Tasks :8058, Streak :8055, Assistant :8073, Auth :8100) derive their endpoints automatically from the same host
- **Connections tab decluttered** — removed individual URL fields for Tasks, Streak, and Assistant; toggles + status dots remain
- **PI SERVER card** — merged "Whisper Server" and "LLM Gateway" URL cards into one unified card visible for both GPU_SERVER and LLM_GATEWAY modes; shows derived gateway endpoint in LLM_GATEWAY mode
- **No more URL drift** — changing the server IP once propagates everywhere; eliminates the "wrong IP" class of connection failures


## [2.5] — Voice Keyboard Mode (Partial)

- **Voice Keyboard overlay** — `TYPE_ACCESSIBILITY_OVERLAY` top bar; does not use assistant session, avoids home-screen takeover
- **FocusTextInjector** — cached field node, gesture tap, `SET_TEXT` + paste fallbacks for accessibility text injection
- **WhisperInputBridge** — `InputConnection` path when WhisperFlow IME is active keyboard (guaranteed injection)
- **Assistant suppression** — `showSession()` blocked 2.5 s after voice keyboard trigger to prevent double-firing
- **Rambler** — voice-edit phrase cleanup via LLM Gateway (assistant + overlay)
- **Known limitation** — accessibility inject blocked on WhatsApp and most third-party apps; IME mode is the reliable workaround

## [2.4] — Sound & Haptic Refactoring

- **Independent Audio & Haptics** — separated Sound and Vibration feedback into independent toggles (removed mutual-exclusion lock)
- **Vibration Intensity Control** — 10%–100% haptic amplitude slider
- **Samsung Haptic Bypass** — resolved Samsung hardware override by substituting `createOneShot` with equivalent `createWaveform` patterns
- **DND/Mute Override** — coupled haptic effects to `AudioAttributes.USAGE_ALARM` so feedback works even with notifications muted

## [2.3] — Hardware PTT & Nature Animation

- **Configurable PTT** — true hardware Push-to-Talk via `WhisperAccessibilityService`; select Volume Up or Volume Down
- **Nature Animation Mode** — new "Tree of Life" amber branch animation growing from the power button lamp
- **Animation Speed Control** — 0.5x–3.0x speed multiplier
- **Global Audio Focus** — centralized `AudioManager` logic in `AudioRecorder` pauses/resumes background media automatically
- **Live Chunking Toggle** — persisted setting to disable real-time intermediate results

## [2.1] — On-Device Inference & Connections

- **On-Device Inference** — TFLite Whisper Tiny/Base/Small with HuggingFace download
- **Forced Language Tokens** — eliminates auto-detect failures on small models
- **Dual Live Chunking** — fire-and-forget for GPU, sequential for LOCAL (TFLite thread safety)
- **Connections System** — Tasks + Streak Tracker integrations via whisper-hook protocol
- **Assistant Stop Modes** — configurable SILENCE (auto) or MANUAL (power button)
- **Configurable Tuning** — chunk interval, silence timeout, hallucination threshold, toast template
- **GPU Activity Monitor** — real-time inference activity graph in Record tab
- **Model Management UI** — download/delete/select models in Settings
- **Galaxy Watch Companion** — Wear OS app with relay and direct GPU modes
- **TranscriptionEngine** — unified inference router with mode switching and activity tracking
- **Amplitude-Aware Hallucination Filter** — bypass filter when user actually spoke
- **Background Transcription** — assistant commits transcription even when dismissed mid-recording
- **Audio History** — last 50 entries with linked WAV files, playback, individual delete
- **Sound Feedback** — synthesized tones with cosine-interpolated envelopes + haptic patterns

## [1.0] — Initial Release

- GPU server transcription via Gradio API
- Live chunking with typewriter animation
- IME keyboard mode
- Assistant mode (long-press power)
- 13-language support
- Hallucination filtering
- WAV recording with history
