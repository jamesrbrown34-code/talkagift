# Gift Capture App — Product & Design Spec (V1)

## 1. Product Summary

A local-first Android app that allows users to capture gift ideas instantly using voice or text, organise them by person and occasion, and optionally search for purchase options via affiliate links.

**Core value:** Capture a gift idea in under 3 seconds, without friction.

## 2. Core Principles (Non-Negotiable)

- ⚡ **Speed first** — faster than Notes app
- 🔒 **Local-first** — all data stored on device
- 🎤 **Voice-first UX** — primary interaction is speaking
- 🧠 **Light intelligence** — parse, don’t over-engineer AI
- 🚫 **No ads in capture flow**
- 🎯 **Monetisation only at purchase intent**

## 3. Primary User Flow

### Entry Points

- Home screen widget (primary)
- App icon (opens directly into capture)
- Android share menu (optional V1.1)

### Capture Flow

1. User taps widget
2. Recording starts immediately
3. User speaks: _“Mum birthday slippers around 30 quid”_
4. App transcribes and parses into structured fields
5. User sees editable preview:
   - Person
   - Event
   - Gift
   - Budget
6. User taps:
   - ✅ Save
   - ✏️ Edit (optional)

**Target:** < 3 seconds total interaction

## 4. Screens & UX

### 4.1 Capture Screen

- Auto-start voice recording
- Live transcription display
- Parsed result shown immediately
- Editable chips/fields
- Save button (primary CTA)

### 4.2 Person List Screen

List of people. Each person row shows:

- Name
- Number of gifts
- Upcoming events (optional)

### 4.3 Gift List (per person)

List of gift ideas. Each row displays:

- Title
- Budget (optional)
- Event tag

### 4.4 Gift Detail Screen (Monetisation Surface)

Displays:

- Gift title
- Budget
- Notes (optional)

Section: **Find this gift**

- Button: Search on Amazon
- Button: Search on Google

Search query auto-generated from gift text.

## 5. Data Model (Room / SQLite)

### Person

- Id (PK)
- Name
- Aliases (comma-separated or separate table)

### Gift

- Id (PK)
- PersonId (FK)
- EventType (string or enum)
- Title (gift idea text)
- Budget (nullable)
- CreatedAt (timestamp)

**Optional (V1.1):** Event table if needed for extensibility.

## 6. Parsing Logic (Core Feature)

### Input

Speech-to-text string.

### Output

Structured `Gift` object.

### Parsing Steps

1. Normalize text
   - lowercase
   - remove punctuation
2. Extract budget
   - regex: `£?\d+`
   - keywords: “quid”, “pounds”
3. Extract event via keywords:
   - birthday
   - christmas / xmas
   - anniversary
   - default: “general”
4. Extract person
   - match against known people
   - fallback: create new person
5. Remaining text → gift title

### Requirements

- Must be fast (<100ms processing)
- Must be editable by user
- Never block saving

## 7. Search / Monetisation Logic

Triggered only in Gift Detail Screen.

### Query Generation

**Input:**

- Gift title
- Budget (optional)

**Output:**

- Search string (e.g. `women slippers under £30`)

### Actions

- Open external browser or in-app webview
- Affiliate links applied where possible

## 8. Architecture

### Tech Stack

- Kotlin
- Jetpack Compose
- Room DB
- Android SpeechRecognizer

### Layers

UI (Compose)
↓
ViewModel
↓
Domain (`ParserService`, `QueryBuilder`)
↓
Data (Room, Repository)

## 9. Performance Requirements

- App launch < 1 second
- Voice capture starts instantly
- Parsing < 100ms
- No blocking network calls

## 10. Privacy

- All data stored locally
- No account required
- No data sent to server
- External links only opened on user action

## 11. V1 Scope (Strict)

### Must Have

- Voice capture
- Parsing
- Save/edit gift
- Person grouping
- Gift detail view
- Search buttons (Amazon/Google)

### Nice to Have (if time permits)

- Manual text entry
- Budget parsing improvements
- Simple reminders

### Out of Scope (V1)

- Cloud sync
- Recommendations engine
- Social/sharing
- Complex budgeting
- AI models beyond basic parsing

## 12. Success Criteria

- User can capture a gift idea in < 3 seconds
- Parsing is “good enough” (>70% correct without edit)
- App feels faster than Notes app
- Users return to add multiple gifts

## 13. Future Extensions (Not V1)

- Learning parser (user-specific patterns)
- Calendar integration
- Backup/export
- “Ready to buy” state
- Improved query generation

## Final Product Definition

A fast, private, voice-first gift capture tool with optional purchase assistance.
