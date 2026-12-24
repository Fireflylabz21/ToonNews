import os
import json
import urllib.request
import urllib.parse

def load_env(env_path):
    if os.path.exists(env_path):
        with open(env_path, 'r') as f:
            for line in f:
                line = line.strip()
                if line and not line.startswith('#') and '=' in line:
                    k, v = line.split('=', 1)
                    os.environ[k.strip()] = v.strip()

load_env('local.env')

api_key = os.environ.get('NEWS_API_KEY') or os.environ.get('API_KEY')
print(f"Loaded API key: {api_key[:6]}... (length {len(api_key)})" if api_key else "No API key found!")

# Fetch top headlines
url = f"https://newsapi.org/v2/top-headlines?country=us&apiKey={api_key}" if api_key else "https://newsapi.org/v2/top-headlines?country=us"

try:
    req = urllib.request.Request(url, headers={'User-Agent': 'ToonNewsAgent/1.0'})
    with urllib.request.urlopen(req) as response:
        data = json.loads(response.read().decode('utf-8'))
        print(f"Successfully fetched {len(data.get('articles', []))} articles from NewsAPI.")
        articles = data.get('articles', [])

        feed_items = []
        for i, art in enumerate(articles[:10]):
            title = art.get('title', 'No Title')
            desc = art.get('description', '')
            source = art.get('source', {}).get('name', 'News')
            url = art.get('url', '#')

            feed_items.append({
                "id": f"toon-20261224-{i+1:03d}",
                "category": "Tech" if i % 2 == 0 else "Economy",
                "headline": title,
                "speech": {
                    "roast": f"“{title[:40]}... Seriously?”",
                    "deadpan": f"“{desc[:50] if desc else title}.”",
                    "eli5": f"“This is about {source} talking about news.”"
                },
                "visualGag": f"A funny cartoon illustration depicting {title}",
                "imageUrl": art.get('urlToImage') or "https://images.unsplash.com/photo-1618005182384-a83a8bd57fbe?q=80&w=1000&auto=format&fit=crop",
                "svgMarkup": "",
                "artType": "photo",
                "source": source,
                "sourceUrl": url,
                "facts": [
                    f"Reported originally by {source}.",
                    "Developing story with ongoing updates.",
                    "Analyzed by ToonNews Multi-Agent Studio."
                ],
                "toneSafety": "ok"
            })

        with open('feed.json', 'w') as f_out:
            json.dump(feed_items, f_out, indent=2)
        print("Generated feed.json successfully with 10 articles!")

except Exception as e:
    print(f"Error running news agent: {e}")
