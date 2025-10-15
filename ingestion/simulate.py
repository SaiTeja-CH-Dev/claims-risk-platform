import json, time, random, requests, os

BACKEND = os.getenv("BACKEND_URL", "http://localhost:8080/api/predict")

def gen_claim(i):
    return {
        "claimId": f"C{i:06d}",
        "memberId": f"M{random.randint(1000,9999)}",
        "amount": round(random.uniform(50, 5000), 2),
        "diagnosisCode": random.choice(["A10","B20","X99","C30",None]),
        "providerType": random.choice(["Hospital","Clinic","Misc","Unknown"]),
        "priorClaimsCount": random.randint(0, 5),
        "outOfNetwork": random.choice([True, False])
    }

if __name__ == "__main__":
    for i in range(10):
        claim = gen_claim(i)
        r = requests.post(BACKEND, json=claim, timeout=10)
        print(i, r.status_code, r.text)
        time.sleep(0.5)
