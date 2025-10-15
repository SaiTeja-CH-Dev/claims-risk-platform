package com.saiteja.claims.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class Claim {
    @NotNull
    private String claimId;
    @NotNull
    private String memberId;
    @Positive
    private double amount;
    private String diagnosisCode;
    private String providerType;
    private int priorClaimsCount;
    private boolean outOfNetwork;

    // getters & setters
    public String getClaimId(){ return claimId; }
    public void setClaimId(String id){ this.claimId = id; }

    public String getMemberId(){ return memberId; }
    public void setMemberId(String id){ this.memberId = id; }

    public double getAmount(){ return amount; }
    public void setAmount(double a){ this.amount = a; }

    public String getDiagnosisCode(){ return diagnosisCode; }
    public void setDiagnosisCode(String d){ this.diagnosisCode = d; }

    public String getProviderType(){ return providerType; }
    public void setProviderType(String p){ this.providerType = p; }

    public int getPriorClaimsCount(){ return priorClaimsCount; }
    public void setPriorClaimsCount(int c){ this.priorClaimsCount = c; }

    public boolean isOutOfNetwork(){ return outOfNetwork; }
    public void setOutOfNetwork(boolean o){ this.outOfNetwork = o; }
}
