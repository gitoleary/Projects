# HandTrackingControl

Real-time hand tracking from a webcam using [MediaPipe Hands](https://google.github.io/mediapipe/solutions/hands.html) and OpenCV. The main script measures the distance between your thumb and index fingertips and shows it as a volume-style bar.

## Files

| File | Description |
|------|-------------|
| `HandTrackingMin.py` | Minimal demo: draws hand landmarks, highlights the thumb tip (landmark 4), prints landmark pixel positions and shows FPS. |
| `HandTrackingControl.py` | Draws a line between thumb tip (4) and index tip (8), displays their pixel distance and fills a bar as the fingers move apart or together. A red dot means the fingers are pinched (distance < 30 px). |

## Requirements

- Python 3.8+
- A webcam (the scripts open the default camera, index `0`)
- Packages in `requirements.txt` (`opencv-python`, `mediapipe`)

## Setup

```bash
python -m venv .venv
source .venv/bin/activate   # Windows: .venv\Scripts\activate
pip install -r requirements.txt
```

## Run

```bash
python HandTrackingControl.py
# or the minimal demo
python HandTrackingMin.py
```

A window titled "Image" opens with the camera feed. Neither script has a quit key yet: stop with `Ctrl+C` in the terminal.

## Notes

- The scripts use the legacy `mp.solutions` API, which newer MediaPipe releases may no longer ship. If it is missing, install an older version, e.g. `pip install "mediapipe<0.10.21"`.
- Planned: link the distance to system volume (e.g. with `pycaw` on Windows) and remove duplicated drawing code.
