package com.example.openapilab.controller;

import com.example.openapilab.api.HealthApi;
import com.example.openapilab.dto.HealthResponse;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
public class HealthController implements HealthApi {

    @Override
    public HealthResponse getHealth() {
        return new HealthResponse("ok", Instant.now());
    }
}
