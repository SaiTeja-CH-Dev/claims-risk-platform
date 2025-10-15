package com.saiteja.claims.service;

import com.saiteja.claims.dto.Claim;
import com.saiteja.claims.entity.ClaimPrediction;
import com.saiteja.claims.repo.ClaimPredictionRepo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class PredictionService {

    private final WebClient webClient;
    private final ClaimPredictionRepo repo;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${ml.url:http://localhost:8000}")
    private String mlUrl;

    @Value("${kafka.topic:claims.predictions}")
    private String topic;

    public PredictionService(WebClient webClient, ClaimPredictionRepo repo, KafkaTemplate<String,String> kafkaTemplate){
        this.webClient = webClient;
        this.repo = repo;
        this.kafkaTemplate = kafkaTemplate;
    }

    public Mono<ClaimPrediction> predict(Claim claim){
        return webClient.post()
                .uri(mlUrl + "/infer")
                .bodyValue(claim)
                .retrieve()
                .bodyToMono(Double.class)
                .map(score -> {
                    ClaimPrediction cp = new ClaimPrediction();
                    cp.setClaimId(claim.getClaimId());
                    cp.setScore(score);
                    cp.setFlagged(score >= 0.7);
                    ClaimPrediction saved = repo.save(cp);
                    kafkaTemplate.send(topic, claim.getClaimId() + "," + score);
                    return saved;
                });
    }
}
