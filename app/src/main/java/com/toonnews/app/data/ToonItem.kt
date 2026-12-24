package com.toonnews.app.data

import com.google.gson.annotations.SerializedName

data class SpeechVoices(
    @SerializedName("roast") val roast: String,
    @SerializedName("deadpan") val deadpan: String,
    @SerializedName("eli5") val eli5: String
)

data class ToonItem(
    @SerializedName("id") val id: String,
    @SerializedName("category") val category: String,
    @SerializedName("headline") val headline: String,
    @SerializedName("speech") val speech: SpeechVoices,
    @SerializedName("visualGag") val visualGag: String,
    @SerializedName("imageUrl") val imageUrl: String?,
    @SerializedName("svgMarkup") val svgMarkup: String?,
    @SerializedName("artType") val artType: String,
    @SerializedName("source") val source: String,
    @SerializedName("sourceUrl") val sourceUrl: String,
    @SerializedName("facts") val facts: List<String>,
    @SerializedName("toneSafety") val toneSafety: String,
    val isBookmarked: Boolean = false,
    // Interactive local state
    val reactions: MutableMap<String, Int> = mutableMapOf(
        "😂" to (12..340).random(),
        "🔥" to (10..280).random(),
        "🤯" to (5..190).random(),
        "👏" to (8..210).random()
    ),
    val activeReaction: MutableMap<String, Boolean> = mutableMapOf(),
    val isFlipped: Boolean = false
)

object FallbackToonRepository {
    val categories = listOf(
        "All", "Politics", "Tech", "Economy", "World", "Sports",
        "Pop Culture", "Science", "Health", "Gaming", "Travel", "Climate"
    )

    val fallbackToons = listOf(
        ToonItem(
            id = "toon-20261224-001",
            category = "Economy",
            headline = "Grocery Cart Full Of Three Items Quietly Crosses Luxury Status",
            speech = SpeechVoices(
                roast = "“Sir, do you want financing on those three avocados?”",
                deadpan = "“Food prices remain elevated despite slower headline inflation.”",
                eli5 = "“The same snacks cost more coins than last year.”"
            ),
            visualGag = "A panicked shopper in a tuxedo at a supermarket checkout while a single avocado sits inside a velvet jewelry box under a spotlight.",
            imageUrl = null,
            svgMarkup = """<svg viewBox="0 0 260 190" xmlns="http://www.w3.org/2000/svg"><rect width="260" height="190" fill="#fff9eb"/><circle cx="130" cy="95" r="70" fill="#fde047" opacity="0.4"/><rect x="80" y="60" width="100" height="70" rx="8" fill="none" stroke="#18181b" stroke-width="4"/><text x="130" y="100" font-family="sans-serif" font-weight="bold" font-size="28" fill="#18181b" text-anchor="middle">🥑 LUXURY</text></svg>""",
            artType = "chart",
            source = "MarketBeat",
            sourceUrl = "https://example.com/article",
            facts = listOf(
                "Household food baskets remain above pre-2020 norms.",
                "Energy and transport costs continue shaping retail pricing.",
                "Consumers are switching to store brands at record rates."
            ),
            toneSafety = "ok"
        ),
        ToonItem(
            id = "toon-20261224-002",
            category = "Tech",
            headline = "AI Assistant Politely Suggests You Go Outside And Touch Grass",
            speech = SpeechVoices(
                roast = "“You have queried ‘how to boil water’ 14 times today. Seek daylight.”",
                deadpan = "“Language model usage metrics indicate high daily screen-time correlation.”",
                eli5 = "“The robot told its human to take a walk outside.”"
            ),
            visualGag = "An oversized glowing robot holding a literal clump of sod and handing it to a pale coder wearing glowing VR goggles.",
            imageUrl = null,
            svgMarkup = """<svg viewBox="0 0 260 190" xmlns="http://www.w3.org/2000/svg"><rect width="260" height="190" fill="#f0fdf4"/><circle cx="130" cy="95" r="75" fill="#86efac" opacity="0.3"/><rect x="75" y="55" width="110" height="80" rx="12" fill="none" stroke="#18181b" stroke-width="4"/><text x="130" y="100" font-family="sans-serif" font-weight="bold" font-size="26" fill="#18181b" text-anchor="middle">🤖 🌱 GRASS</text></svg>""",
            artType = "robot",
            source = "Wired",
            sourceUrl = "https://example.com/article",
            facts = listOf(
                "Daily active interactions with generative assistants continue scaling upward.",
                "Ergonomists recommend regular physical breaks during long screen sessions.",
                "Virtual agent personalization is becoming more conversational and direct."
            ),
            toneSafety = "ok"
        ),
        ToonItem(
            id = "toon-20261224-003",
            category = "Politics",
            headline = "Endless Committee Hearing Concludes With Strongly Worded Sticky Note",
            speech = SpeechVoices(
                roast = "“After 400 hours of debate, the crisis has officially been highlighted in neon yellow.”",
                deadpan = "“Lawmakers passed a non-binding resolution urging further study.”",
                eli5 = "“The adults talked for hours and wrote a small reminder note.”"
            ),
            visualGag = "A giant podium with ten microphones, behind which rests a single oversized yellow sticky note reading 'We should look into this eventually'.",
            imageUrl = null,
            svgMarkup = """<svg viewBox="0 0 260 190" xmlns="http://www.w3.org/2000/svg"><rect width="260" height="190" fill="#fef08a"/><rect x="80" y="50" width="100" height="90" rx="6" fill="#facc15" stroke="#18181b" stroke-width="4"/><text x="130" y="100" font-family="sans-serif" font-weight="bold" font-size="24" fill="#18181b" text-anchor="middle">📝 MEMO</text></svg>""",
            artType = "chart",
            source = "CapitolHill News",
            sourceUrl = "https://example.com/article",
            facts = listOf(
                "Legislative committees reviewed over 12 proposals this session.",
                "Bipartisan consensus remains elusive on core infrastructure funding.",
                "Follow-up hearings are scheduled for the next legislative quarter."
            ),
            toneSafety = "ok"
        ),
        ToonItem(
            id = "toon-20261224-004",
            category = "Science",
            headline = "Mars Rover Discovers Ancient Martian Pebble That Looks Vaguely Disappointed",
            speech = SpeechVoices(
                roast = "“Millions of miles away, geological formations are still judging our life choices.”",
                deadpan = "“Spectographic analysis confirms high iron oxide content with incidental resemblance.”",
                eli5 = "“A space robot found a rock that has a grumpy face.”"
            ),
            visualGag = "A six-wheeled rover shining a high-beam flashlight on a frowning rock face on a dusty red landscape.",
            imageUrl = null,
            svgMarkup = """<svg viewBox="0 0 260 190" xmlns="http://www.w3.org/2000/svg"><rect width="260" height="190" fill="#ffedd5"/><circle cx="130" cy="95" r="70" fill="#fdba74" opacity="0.4"/><text x="130" y="100" font-family="sans-serif" font-weight="bold" font-size="28" fill="#18181b" text-anchor="middle">🪐 🪨</text></svg>""",
            artType = "rocket",
            source = "AstroDaily",
            sourceUrl = "https://example.com/article",
            facts = listOf(
                "Planetary rovers continue long-duration soil sampling missions.",
                "Pareidolia in geological photography is a frequent phenomenon in space exploration.",
                "Data transmission back to Earth takes approximately 14 minutes."
            ),
            toneSafety = "ok"
        ),
        ToonItem(
            id = "toon-20261224-005",
            category = "Gaming",
            headline = "Gamer Completes 100-Hour RPG Without Leaving Inventory Menu Once",
            speech = SpeechVoices(
                roast = "“He defeated the final dragon purely by suffocating it under 4,000 cheese wheels.”",
                deadpan = "“Inventory management efficiency set a new community speedrun benchmark.”",
                eli5 = "“The player won the whole game just by organizing their backpack.”"
            ),
            visualGag = "A glowing inventory screen overflowing with potions, swords, and 50 wheels of cheddar cheese while a tiny pixel dragon cries in the corner.",
            imageUrl = null,
            svgMarkup = """<svg viewBox="0 0 260 190" xmlns="http://www.w3.org/2000/svg"><rect width="260" height="190" fill="#e0f2fe"/><rect x="60" y="40" width="140" height="110" rx="8" fill="none" stroke="#18181b" stroke-width="4"/><text x="130" y="100" font-family="sans-serif" font-weight="bold" font-size="26" fill="#18181b" text-anchor="middle">🎮 CHEESE</text></svg>""",
            artType = "gamepad",
            source = "IGN+",
            sourceUrl = "https://example.com/article",
            facts = listOf(
                "Open-world RPG mechanics allow extreme player inventory stacking.",
                "Community challenges continue pushing unorthodox playthrough styles.",
                "Developer patches have historically addressed item-weight loopholes."
            ),
            toneSafety = "ok"
        ),
        ToonItem(
            id = "toon-20261224-006",
            category = "Health",
            headline = "New Study Confirms Drinking Water Solves 90% Of Minor Human Dramas",
            speech = SpeechVoices(
                roast = "“Turns out you weren't having an existential crisis, you were just a houseplant.”",
                deadpan = "“Hydration levels correlate strongly with cognitive stability and mood regulation.”",
                eli5 = "“Drinking a glass of water makes grumpy people feel better.”"
            ),
            visualGag = "A giant cartoon water glass wearing a doctor's stethoscope handing a prescription pad to an astonished human.",
            imageUrl = null,
            svgMarkup = """<svg viewBox="0 0 260 190" xmlns="http://www.w3.org/2000/svg"><rect width="260" height="190" fill="#ccfbf1"/><text x="130" y="100" font-family="sans-serif" font-weight="bold" font-size="28" fill="#18181b" text-anchor="middle">💧 90%</text></svg>""",
            artType = "chart",
            source = "Healthline",
            sourceUrl = "https://example.com/article",
            facts = listOf(
                "Daily recommended water intake varies by body weight and activity.",
                "Mild dehydration often manifests as fatigue or mild headaches.",
                "Clinical trials emphasize consistent hydration habits."
            ),
            toneSafety = "neutral-explainer"
        ),
        ToonItem(
            id = "toon-20261224-007",
            category = "Sports",
            headline = "Underdog Curling Team Wins Championship Through Pure Unwavering Polite Sweeping",
            speech = SpeechVoices(
                roast = "“They apologized to the granite stone every time it hit the bumper.”",
                deadpan = "“Precision tactical sweeping secured the decisive extra-end victory.”",
                eli5 = "“The team that swept the ice the cleanest won the gold medal.”"
            ),
            visualGag = "Two polite athletes wearing oversized winter sweaters enthusiastically sweeping the ice while saying 'After you!' to the curling stone.",
            imageUrl = null,
            svgMarkup = """<svg viewBox="0 0 260 190" xmlns="http://www.w3.org/2000/svg"><rect width="260" height="190" fill="#fae8ff"/><text x="130" y="100" font-family="sans-serif" font-weight="bold" font-size="28" fill="#18181b" text-anchor="middle">🥌 SWEEP</text></svg>""",
            artType = "trophy",
            source = "SportsCenter",
            sourceUrl = "https://example.com/article",
            facts = listOf(
                "Curling strategy combines tactical ice friction control with precision throws.",
                "International tournament participation has grown steadily over the decade.",
                "Team coordination and broom velocity dictate stone trajectory."
            ),
            toneSafety = "ok"
        ),
        ToonItem(
            id = "toon-20261224-008",
            category = "World",
            headline = "Global Summit On Time Zones Ends When Everyone Realizes What Time It Is",
            speech = SpeechVoices(
                roast = "“Delegates agreed that time is an illusion and scheduling is a polite fiction.”",
                deadpan = "“Standardized international synchronization remains an ongoing logistical challenge.”",
                eli5 = "“Clock time is confusing when everyone lives in different parts of the world.”"
            ),
            visualGag = "Twelve grandfathers clocks on a wall pointing in twelve completely different directions while diplomats scratch their heads.",
            imageUrl = null,
            svgMarkup = """<svg viewBox="0 0 260 190" xmlns="http://www.w3.org/2000/svg"><rect width="260" height="190" fill="#f1f5f9"/><text x="130" y="100" font-family="sans-serif" font-weight="bold" font-size="28" fill="#18181b" text-anchor="middle">🌍 CLOCK</text></svg>""",
            artType = "globe",
            source = "Global Wire",
            sourceUrl = "https://example.com/article",
            facts = listOf(
                "Time zones help align daylight hours with civil work schedules.",
                "Daylight saving adjustments continue to face legislative debates worldwide.",
                "UTC remains the primary reference standard for global communications."
            ),
            toneSafety = "neutral-explainer"
        ),
        ToonItem(
            id = "toon-20261224-009",
            category = "Pop Culture",
            headline = "Vintage 90s Tamagotchi Demands Emotional Support From 30-Year-Old Owner",
            speech = SpeechVoices(
                roast = "“You abandoned it in 1998, and now it requires therapy for abandonment.”",
                deadpan = "“Retro digital pets retain high nostalgia engagement among millennial demographic groups.”",
                eli5 = "“An old toy egg beeped until its grown-up owner gave it attention.”"
            ),
            visualGag = "An oversized neon egg keychain wearing a tiny psychiatrist's tie while shining a spotlight on a stressed adult.",
            imageUrl = null,
            svgMarkup = """<svg viewBox="0 0 260 190" xmlns="http://www.w3.org/2000/svg"><rect width="260" height="190" fill="#fee2e2"/><text x="130" y="100" font-family="sans-serif" font-weight="bold" font-size="28" fill="#18181b" text-anchor="middle">🐣 RETRO</text></svg>""",
            artType = "robot",
            source = "PopSugar",
            sourceUrl = "https://example.com/article",
            facts = listOf(
                "Retro toy re-releases have performed strongly in retail markets.",
                "Digital pet mechanics pioneered early portable virtual engagement.",
                "Battery longevity in vintage electronics requires periodic maintenance."
            ),
            toneSafety = "ok"
        ),
        ToonItem(
            id = "toon-20261224-010",
            category = "Travel",
            headline = "Airlines Introduce New Economy Tier Where Passengers Sit On Each Other's Laps",
            speech = SpeechVoices(
                roast = "“Next up: cargo hooks and standing room inside the overhead bins.”",
                deadpan = "“Passenger density optimization models continue to evolve in commercial aviation.”",
                eli5 = "“Airplanes are packing seats so tight people almost sit together.”"
            ),
            visualGag = "Four passengers stacked vertically in a single airplane row while a flight attendant calmly offers pretzels.",
            imageUrl = null,
            svgMarkup = """<svg viewBox="0 0 260 190" xmlns="http://www.w3.org/2000/svg"><rect width="260" height="190" fill="#e0f2fe"/><text x="130" y="100" font-family="sans-serif" font-weight="bold" font-size="28" fill="#18181b" text-anchor="middle">✈️ SEATS</text></svg>""",
            artType = "rocket",
            source = "AeroNews",
            sourceUrl = "https://example.com/article",
            facts = listOf(
                "Cabin seat pitch configurations remain a primary consumer complaint.",
                "Airlines balance fuel efficiency with passenger seating capacity.",
                "Regulatory standards dictate emergency evacuation row requirements."
            ),
            toneSafety = "ok"
        ),
        ToonItem(
            id = "toon-20261224-011",
            category = "Climate",
            headline = "Local Squirrel Hoards Entire Solar Farm Battery Thinking It Is A Giant Acorn",
            speech = SpeechVoices(
                roast = "“Energy independence achieved, though the squirrel is vibrating at 400 GHz.”",
                deadpan = "“Fauna interaction with renewable energy installations presents unique wildlife management hurdles.”",
                eli5 = "“A furry squirrel tried to hide a big green battery in the dirt.”"
            ),
            visualGag = "A determined squirrel trying to bury a massive solar lithium battery underneath a tiny pile of autumn leaves.",
            imageUrl = null,
            svgMarkup = """<svg viewBox="0 0 260 190" xmlns="http://www.w3.org/2000/svg"><rect width="260" height="190" fill="#ecfccb"/><text x="130" y="100" font-family="sans-serif" font-weight="bold" font-size="28" fill="#18181b" text-anchor="middle">🐿️ SOLAR</text></svg>""",
            artType = "leaf",
            source = "EcoWatch",
            sourceUrl = "https://example.com/article",
            facts = listOf(
                "Solar farm perimeters often intersect with local rodent and bird habitats.",
                "Renewable installations employ wildlife deterrence and habitat-friendly landscaping.",
                "Electrical infrastructure is shielded against animal interference."
            ),
            toneSafety = "ok"
        )
    )
}
