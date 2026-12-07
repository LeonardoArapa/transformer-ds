from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
DATA_DIR = ROOT / "data" / "processed"
RESULTS_DIR = ROOT / "results"
MODEL_DIR = ROOT / "python" / "model_out"

DATASET = "AmazonScience/massive"
LOCALE = "es-ES"

INTENTS = [
    "alarm_set",
    "alarm_query",
    "alarm_remove",
    "weather_query",
    "play_music",
    "audio_volume_up",
    "audio_volume_down",
    "iot_hue_lightoff",
    "iot_hue_lighton",
    "calendar_set",
    "news_query",
    "general_greet",
]

MODEL_NAME = "distilbert-base-multilingual-cased"
MAX_LENGTH = 64
EPOCHS = 4
BATCH_SIZE = 32
LEARNING_RATE = 5e-5
SEED = 42
