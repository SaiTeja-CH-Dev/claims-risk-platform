package com.saiteja.claims.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class ClaimPrediction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String claimId;
    private double score;
    private boolean flagged;
    private Instant createdAt = Instant.now();

    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }

    public String getClaimId(){ return claimId; }
    public void setClaimId(String claimId){ this.claimId = claimId; }

    public double getScore(){ return score; }
    public void setScore(double score){ this.score = score; }

    public boolean isFlagged(){ return flagged; }
    public void setFlagged(boolean flagged){ this.flagged = flagged; }

    public Instant getCreatedAt(){ return createdAt; }
    public void setCreatedAt(Instant createdAt){ this.createdAt = createdAt; }
}
