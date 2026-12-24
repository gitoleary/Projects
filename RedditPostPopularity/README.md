# RedditPostPopularity

Tracks how the popularity of a single Reddit post changes over time. The script
opens the post in Chrome (via Selenium), reads the upvote and comment counts,
appends them to `track.txt`, and redraws two live matplotlib plots (upvotes and
comments) every ~20 seconds.

## Requirements

- Python 3
- Google Chrome and a matching [ChromeDriver](https://chromedriver.chromium.org/)
- Python packages: see `requirements.txt`

```bash
pip install -r requirements.txt
```

Selenium is pinned below 4.3 because the script uses `find_element_by_*` and
passes the driver path positionally, both removed in newer releases.

## Configuration

Edit these in `RedditPostPopularity.py` before running:

| Setting | What to put there |
|---|---|
| `WEB_DRIVER` | Path to your ChromeDriver executable |
| `driver.get("REDDIT POST URL")` | URL of the post to track |
| XPath in `find_element_by_xpath` | Contains the post ID (`vote-arrows-t3_<id>`); change it to match your post |
| Class name in `find_element_by_class_name` | Reddit's generated comment-count class; it changes over time, so re-inspect the page if the lookup fails |

## Run

```bash
python RedditPostPopularity.py
```

Each sample is appended to `track.txt` as `index | upvotes | comments`. Stop the
script with `Ctrl+C`. Delete `track.txt` to start a fresh run.

## Known limitations

- Reddit's markup changes often, so the selectors may need updating.
- Counts shown as e.g. `1.2k` are converted by a simple text replacement.
- The loop runs until interrupted.
