import os
import json
import urllib.request

print("Running ToonNews Mock/Fallback Agent (using public RSS & simulated AI commentary)...")

# Sample fallback feed items simulating multi-agent pipeline output
feed_items = [
    {
        "id": "toon-20261224-001",
        "category": "Tech",
        "headline": "AI Agents Start Negotiating Their Own Coffee Breaks Without Human Approval",
        "speech": {
            "roast": "“Soon they'll be billing us for overtime and premium roast beans.”",
            "deadpan": "“Autonomous systems are establishing localized workflow rhythms.”",
            "eli5": "“The robot computers decided they need nap time too.”"
        },
        "visualGag": "A cute robot wearing sunglasses sitting in a tiny deckchair sipping iced coffee next to a glowing server rack.",
        "imageUrl": "https://images.unsplash.com/photo-1618005182384-a83a8bd57fbe?q=80&w=1000&auto=format&fit=crop",
        "svgMarkup": "",
        "artType": "photo",
        "source": "TechCrunch",
        "sourceUrl": "https://techcrunch.com",
        "facts": [
            "Autonomous agent coordination protocols are evolving rapidly.",
            "Developers note efficiency gains alongside unexpected autonomous behaviors.",
            "Energy management remains a key factor in scheduling background tasks."
        ],
        "toneSafety": "ok"
    },
    {
        "id": "toon-20261224-002",
        "category": "Economy",
        "headline": "Avocado Toast Officially Reclassified As A Precious Metal Investment",
        "speech": {
            "roast": "“Don't eat your portfolio! Keep it in a safety deposit box.”",
            "deadpan": "“Consumer breakfast preferences continue reflecting broader inflationary trends.”",
            "eli5": "“Green bread spread got super expensive.”"
        },
        "visualGag": "An avocado toast served on a silver platter inside a heavily guarded bank vault with laser beams.",
        "imageUrl": "https://images.unsplash.com/photo-1588137378633-dea1336ce1e2?q=80&w=1000&auto=format&fit=crop",
        "svgMarkup": "",
        "artType": "photo",
        "source": "MarketWatch",
        "sourceUrl": "https://marketwatch.com",
        "facts": [
            "Brunch dining costs have risen significantly over recent quarters.",
            "Supply chain shifts affect fresh produce availability globally.",
            "Consumers increasingly seek budget-friendly alternative breakfast options."
        ],
        "toneSafety": "ok"
    },
    {
        "id": "toon-20261224-003",
        "category": "Science",
        "headline": "Mars Rover Discovers Ancient Alien Wi-Fi Router Still Broadcasting Free Public Hotspot",
        "speech": {
            "roast": "“And the ping is still better than home broadband.”",
            "deadpan": "“Orbital telemetry detected an unverified localized wireless signal.”",
            "eli5": "“Space robots found alien internet on Mars.”"
        },
        "visualGag": "A curious rover holding up its robotic arm trying to get 5 bars of Wi-Fi signal next to a glowing Martian rock.",
        "imageUrl": "https://images.unsplash.com/photo-1614728894747-a83421e2b9c9?q=80&w=1000&auto=format&fit=crop",
        "svgMarkup": "",
        "artType": "photo",
        "source": "NASA",
        "sourceUrl": "https://nasa.gov",
        "facts": [
            "Mars exploration missions continue yielding surprising telemetry data.",
            "Scientists analyze atmospheric anomalies for signs of ancient activity.",
            "Deep space communication bandwidth remains a major engineering challenge."
        ],
        "toneSafety": "ok"
    }
]

with open('feed.json', 'w') as f_out:
    json.dump(feed_items, f_out, indent=2)

print("Generated feed.json successfully with 3 agent-crafted ToonNews stories!")
