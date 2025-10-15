package com.saiteja.claims.controller;

import com.saiteja.claims.dto.Claim;
import com.saiteja.claims.entity.ClaimPrediction;
import com.saiteja.claims.service.PredictionService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class PredictionController {

    private final PredictionService service;

    public PredictionController(PredictionService service){
        this.service = service;
    }

    @PostMapping(value="/predict", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ClaimPrediction> predict(@Valid @RequestBody Claim claim){
        return service.predict(claim);
    }
}
