# Intelligent Claims Risk Scoring Platform

A minimal, production-inspired demo that mirrors a real enterprise setup:
- **Backend**: Java 17, Spring Boot 3 REST API (`/api/predict`) calling an ML inference service
- **ML Service**: FastAPI returning a risk score (0..1)
- **Storage**: PostgreSQL persists predictions
- **Messaging**: Kafka topic `claims.predictions` (producer stub)
- **Infra**: Docker Compose for local dev

## Run locally (Docker Compose)
```bash
docker compose build
docker compose up -d
```

## Test prediction
```bash
curl -X POST http://localhost:8080/api/predict   -H 'Content-Type: application/json'   -d '{
    "claimId": "C123",
    "memberId": "M9876",
    "amount": 1200.50,
    "diagnosisCode": "X42",
    "providerType": "Unknown",
    "priorClaimsCount": 2,
    "outOfNetwork": true
  }'
```

## Simulate traffic
```bash
python ingestion/simulate.py
```

## Notes
- For brevity, security (JWT, Cognito) is omitted here but easy to add via Spring Security.
- Replace the heuristic model with your real SageMaker endpoint by changing `ml-service` implementation or pointing `ML_URL` to AWS.
