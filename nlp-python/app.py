# app.py
from fastapi import FastAPI
from pydantic import BaseModel
from typing import List


# ① FastAPI アプリ本体
app = FastAPI(title="paper_searcher NLP API")


# ② 動作確認用の /health エンドポイント
@app.get("/health")
def health():
    return {"status": "OK - nlp-python"}


# ③ 根拠文抽出用の Pydantic モデル
class EvidenceRequest(BaseModel):
    paperId: str  
    question: str


class EvidenceSentence(BaseModel):
    sentence: str
    score: float


class EvidenceResponse(BaseModel):
    evidences: List[EvidenceSentence]


# ④ダミー実装の /extract-evidence
@app.post("/extract-evidence", response_model=EvidenceResponse)
def extract_evidence(req: EvidenceRequest):
    dummy = EvidenceSentence(
        sentence=f"Dummy evidence for paper {req.paperId} and question '{req.question}'",
        score=0.9,
    )
    return EvidenceResponse(evidences=[dummy])

