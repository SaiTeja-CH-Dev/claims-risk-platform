from fastapi import FastAPI
from pydantic import BaseModel
import numpy as np

app = FastAPI(title="ML Inference Service")

class Claim(BaseModel):
    claimId: str
    memberId: str
    amount: float
    diagnosisCode: str | None = None
    providerType: str | None = None
    priorClaimsCount: int = 0
    outOfNetwork: bool = False

def sigmoid(x):
    return 1/(1+np.exp(-x))

@app.post("/infer")
def infer(c: Claim) -> float:
    # Simple heuristic model for demo purposes
    risk = 0.0
    risk += 0.0008 * c.amount
    risk += 0.05 * c.priorClaimsCount
    risk += 0.2 if c.outOfNetwork else 0.0
    if c.diagnosisCode and c.diagnosisCode.startswith("X"):
        risk += 0.15
    if c.providerType and c.providerType.lower() in {"unknown","misc"}:
        risk += 0.1
    score = float(sigmoid(risk))
    return round(score, 4)
