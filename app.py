import re
from fastapi import FastAPI
from pydantic import BaseModel
from transformers import pipeline
from fastapi.middleware.cors import CORSMiddleware

# Create FastAPI app
app = FastAPI()

# Allow React frontend
origins = [
    "http://localhost:3000",
    "http://127.0.0.1:3000"
]

app.add_middleware(
    CORSMiddleware,
    allow_origins=origins,
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

# Load Fake News Detection Model
classifier = pipeline(
    "text-classification",
    model="mrm8488/bert-tiny-finetuned-fake-news-detection"
)

# Request schema
class NewsRequest(BaseModel):
    text: str


# Detect suspicious words
def extract_keywords(text):
    words = re.findall(r'\b\w+\b', text.lower())

    suspicious_words = [
        "shocking",
        "secret",
        "exposed",
        "truth",
        "breaking",
        "urgent",
        "hidden",
        "must"
    ]

    return list(set([w for w in words if w in suspicious_words]))


# Root route
@app.get("/")
def home():
    return {"message": "Fake News Detection API Running"}


# Analyze news route
@app.post("/analyze")
def analyze_news(request: NewsRequest):

    result = classifier(request.text)[0]

    label = result["label"]
    confidence = result["score"] * 100

    # Model prediction
    prediction = "LIKELY REAL" if label == "LABEL_0" else "LIKELY FAKE"

    # Risk index for UI meter
    risk_index = round(100 - confidence, 2)

    return {
        "status": prediction,
        "risk_index": risk_index,
        "confidence": round(confidence, 2),
        "suspicious_words": extract_keywords(request.text)
    }