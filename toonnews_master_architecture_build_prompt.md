# ToonNews — Complete System Architecture & Master Build Prompt

A complete blueprint to build, automate, and deploy **ToonNews**: a bottomless, mobile-first cartoon & meme news feed powered by a multi-agent AI Creative Studio.

---

## 1. End-to-End System Architecture

```text
┌──────────────────────────────────────────────────────────────────────┐
│                   BACKEND AUTOMATION (Every 2–3 Hours)               │
│                  GitHub Actions Cron / Cloud Scheduler               │
│                                                                      │
│  [1. Fetcher Agent]  ──▶  raw_news.json (RSS / NewsAPI across 11     │
│                           categories)                                │
│         │                                                            │
│         ▼                                                            │
│  [2. Triage & Safety Agent]  (Gemini 2.5 Flash)                      │
│         • Deduplicates stories & picks top 12–15                     │
│         • Flags toneSafety: "ok" | "neutral-explainer" | "skip"      │
│         • Extracts 3 neutral, factual bullet points                  │
│         │                                                            │
│         ▼                                                            │
│  [3. Comedy Writer Agent]  (Claude Sonnet)                           │
│         • Writes punchy comic headline                               │
│         • Writes 3 speech-bubble voices: roast / deadpan / eli5      │
│         • Writes a concrete, textless visualGag metaphor             │
│         │                                                            │
│         ▼                                                            │
│  [4. Cartoon Artist Agent]                                           │
│         • Path A (Best Quality): Flux.1.1 Pro / Imagen 3             │
│           -> Uploads .webp to Cloudflare R2 / S3 -> imageUrl         │
│         • Path B (Zero Hosting): Claude Sonnet / Gemini Pro          │
│           -> Generates inline <svg viewBox="0 0 260 190">            │
│         │                                                            │
│         ▼                                                            │
│  [5. QA & Packager Script]                                           │
│         • Sanitizes SVG / validates imageUrl & JSON schema           │
│         • Writes static feed.json & publishes to CDN / GitHub Pages  │
└─────────────────────────────────┬────────────────────────────────────┘
                                  │ HTTPS (static JSON, cached)
                                  ▼
┌──────────────────────────────────────────────────────────────────────┐
│                  FRONTEND APP (Single-File HTML5 / PWA)              │
│                                                                      │
│  • Sticky Top Bar: Brand + Voice Dial (Roast/Deadpan/ELI5)           │
│                    + Mode Toggle (Stack / Masonry)                   │
│                    + 12 Horizontal Scroll Category Chips             │
│  • Stack Mode: Full-viewport (100dvh) vertical scroll-snap           │
│  • Masonry Mode: 2-column shortest-column-first free scroll          │
│  • Silent Infinite Prefetch: Appends batch at 2 viewports from end   │
│  • 3D Flip Card: Front (Cartoon + Speech Bubble + 4 Emoji Reactions  │
│                  + Share)  ⇄  Back (3-Bullet Facts + Source Link)    │
│  • 3-Tier Art Fallback: imageUrl -> sanitized svgMarkup -> template  │
└──────────────────────────────────────────────────────────────────────┘
```

---

## 2. Canonical Data Contract (`feed.json`)

Every card in the frontend expects an object matching this schema:

```json
[
  {
    "id": "toon-20261224-001",
    "category": "Economy",
    "headline": "Grocery Cart Full Of Three Items Quietly Crosses Luxury Status",
    "speech": {
      "roast": "“Sir, do you want financing on those avocados?”",
      "deadpan": "“Food prices remain elevated despite slower headline inflation.”",
      "eli5": "“The same snacks cost more coins than last year.”"
    },
    "visualGag": "A panicked shopper in a tuxedo at a supermarket checkout while a single avocado sits inside a velvet jewelry box under a spotlight.",
    "imageUrl": "https://cdn.example.com/toons/20261224-001.webp",
    "svgMarkup": "<svg viewBox=\"0 0 260 190\" xmlns=\"http://www.w3.org/2000/svg\">...</svg>",
    "artType": "chart",
    "source": "MarketBeat",
    "sourceUrl": "https://example.com/article",
    "facts": [
      "Household food baskets remain above pre-2020 norms.",
      "Energy and transport costs continue shaping retail pricing.",
      "Consumers are switching to store brands at record rates."
    ],
    "toneSafety": "ok"
  }
]
```

**Supported Categories (12):** `All`, `Politics`, `Tech`, `Economy`, `World`, `Sports`, `Pop Culture`, `Science`, `Health`, `Gaming`, `Travel`, `Climate`.

---

## 3. Recommended Tech Stack

| Layer | Recommended Choice | Why |
| :--- | :--- | :--- |
| **Frontend** | Single-file HTML5 + Tailwind CDN + Vanilla JS (upgradeable to PWA) | Instant link-opening on WhatsApp/X shares; zero build step |
| **Scheduler** | GitHub Actions (`cron: '0 */3 * * *'`) | Free, reliable, zero servers to maintain |
| **Triage & Safety LLM** | Gemini 2.5 Flash | Ultra-fast, near-zero cost, strict JSON adherence |
| **Comedy Writer LLM** | Claude Sonnet | Sharpest wit, fewer repetitive AI clichés |
| **Cartoon Art (Best)** | Flux.1.1 Pro / Google Imagen 3 | Crisp editorial cartoon look; generate **textless** images |
| **Image Hosting** | Cloudflare R2 | Zero egress fees for high-traffic image feeds |
| **Static Hosting** | Cloudflare Pages / Vercel / GitHub Pages | Free global CDN for `index.html` + `feed.json` |
| **Future Mobile App** | Capacitor (`npx cap add android/ios`) | Wraps the exact same HTML5 app into App Store / Play Store builds |

---

## 4. Master Prompt — Build the Frontend App (`index.html`)

Copy and paste this prompt into an AI coding assistant to regenerate or extend the **ToonNews** frontend:

```text
Act as a Senior Frontend App Engineer. Build a single, self-contained, mobile-first HTML5 web app named "ToonNews" in a single `index.html` file using Tailwind CSS (CDN), Google Fonts (`Bangers`, `Comic Neue`, `Inter`), and vanilla JavaScript.

CORE REQUIREMENTS:
1. Aesthetic: Bold editorial comic-strip theme — off-white paper background (#fffdf5), thick #18181b ink borders (3px), hard offset comic shadows (4px 4px 0 #18181b), and subtle halftone dot pattern backgrounds on art panels.
2. Sticky Top Bar:
   - Brand logo ("T!" badge + "ToonNews" title)
   - Tone/Voice selector dropdown: `Roast`, `Deadpan`, `ELI5` (live-updates all rendered speech bubbles without reloading the feed)
   - Feed Mode toggle: `Stack` (default) vs `Masonry`
   - Horizontally scrollable category chips (`All`, `Politics`, `Tech`, `Economy`, `World`, `Sports`, `Pop Culture`, `Science`, `Health`, `Gaming`, `Travel`, `Climate`) with no visible scrollbar.
3. Dual Feed Modes:
   - Stack (default): Full-viewport (`100dvh`) vertical swipe with CSS `scroll-snap-type: y mandatory` and `scroll-snap-stop: always`.
   - Masonry: 2-column mixed-ratio free-scroll grid using shortest-column-first balancing.
4. Frictionless Infinite Scroll:
   - NO "Load More" button, NO spinner, NO progress counter ("X of Y"), NO end state.
   - Silently prefetch and append a new batch when the user scrolls within 2 viewports of the bottom.
5. Card Features (3D Flip Card):
   - Front Face:
     - Category pill + Source attribution badge
     - Art slot supporting a 3-tier fallback:
       1) `imageUrl` (validated raster URL with `loading="lazy"` and error fallback)
       2) `svgMarkup` (sanitized inline SVG stripping `<script>`, `<foreignObject>`, inline `on*` handlers, and `javascript:`)
       3) Built-in inline SVG template matched by `artType`
     - Speech bubble displaying `speech[currentTone]`
     - Bold `Bangers` headline
     - 4 interactive emoji reactions (`😂`, `🔥`, `🤯`, `👏`) with live toggleable counts
     - Action row: `Facts ↺` button (flips card) and `Share` button (Web Share API with `execCommand('copy')` clipboard fallback + inline toast notification; never use `alert()`)
     - Double-tap on art panel triggers a tone-safe comic burst (`POW!`, `HAHA!`, `BOOM!`, `ZAP!` for normal categories; `WHOA!`, `WAIT...`, `NOTED!` for `World`, `Health`, `Climate`).
   - Back Face (Facts):
     - "Fact Check" badge, headline, 3-bullet neutral summary list, external source link (`target="_blank" rel="noopener noreferrer"`), and `Back to Toon ↺` button.
6. Data Loading:
   - Fetch `./feed.json` with `{ cache: 'no-store' }` on startup.
   - If offline or `feed.json` is unavailable, silently fall back to a built-in deck of 11 comic news stories covering every category.
7. Output clean, bug-free, complete HTML with no placeholders or missing DOM references.
```

---

## 5. Prompts for the Multi-Agent Backend Pipeline

### Agent 1 Prompt — Triage, Safety & Facts (Gemini 2.5 Flash)
```text
You are the Editorial Triage & Safety Director for ToonNews.
Given a list of raw news items, return a JSON array of up to 15 unique, high-interest stories balanced across categories.

Rules:
- Reject duplicates and low-substance clickbait.
- Set `toneSafety` to:
  - "skip" for mass tragedies, graphic violence, active grief, or sensitive crimes (exclude from output).
  - "neutral-explainer" for serious geopolitical, disaster, or public-health stories.
  - "ok" for tech, economy, sports, pop culture, science, gaming, travel, and lighthearted politics.
- For each kept story, extract exactly 3 concise, strictly neutral factual bullet points (`facts`).

Output valid JSON only. Schema per item:
{
  "id": "string",
  "category": "Politics|Tech|Economy|World|Sports|Pop Culture|Science|Health|Gaming|Travel|Climate",
  "rawHeadline": "string",
  "source": "string",
  "sourceUrl": "string",
  "facts": ["string", "string", "string"],
  "toneSafety": "ok|neutral-explainer"
}
```

### Agent 2 Prompt — Comedy Writer & Art Director (Claude Sonnet)
```text
You are the Lead Comedy Writer & Art Director for ToonNews, a sharp daily editorial cartoon app in the spirit of The New Yorker meets modern internet memes.

For each vetted news story provided:
1. Write a punchy, scroll-stopping `headline` (max 14 words, no clickbait).
2. Write 3 distinct speech-bubble captions (max 14 words each, wrapped in curly quotes):
   - `roast`: dry, witty satire (avoid clichés like "in this economy?" or "mostly vibes").
   - `deadpan`: understated, matter-of-fact irony.
   - `eli5`: playful, plain-English explanation.
   (If `toneSafety` is "neutral-explainer", keep all 3 tones respectful and informative—no jokes.)
3. Write `visualGag`: one concrete, funny visual scene description for an illustrator. NO text, NO labels, NO speech bubbles inside the scene. Use strong visual metaphors instead of generic sad faces or laptops.
4. Choose a fallback `artType` from: `chart|robot|globe|trophy|rocket|gamepad|leaf`.

Output valid JSON only matching the input array plus: `headline`, `speech`, `visualGag`, `artType`.
```

### Agent 3 Prompt — Cartoon Artist (Flux.1.1 Pro / Imagen 3)
```text
Single-panel editorial newspaper cartoon illustration, bold black ink outlines,
flat vibrant cel-shaded comic book colors, subtle halftone dot shading,
expressive exaggerated characters, clean off-white background.
Scene: {visualGag}.
Strictly no text, no speech bubbles, no letters, no captions, no watermarks.
```

---

## 6. Deployment Checklist
1. Host `index.html` and `feed.json` on **Cloudflare Pages** or **GitHub Pages**.
2. Set up a **GitHub Actions** workflow (`cron: '0 */3 * * *'`) that runs your Fetcher -> Agent 1 -> Agent 2 -> Agent 3 -> commits `feed.json` (and uploads `.webp` images to **Cloudflare R2** if using Path A).
3. Add a `manifest.json` + service worker later to make **ToonNews** installable as a **PWA** (Add to Home Screen).