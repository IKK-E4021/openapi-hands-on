package com.example.openapilab.controller

import com.example.openapilab.api.HealthApi
import com.example.openapilab.dto.HealthResponse
import org.springframework.web.bind.annotation.RestController
import java.time.Instant

@RestController
class HealthController : HealthApi {

    override fun getHealth(): HealthResponse =
        HealthResponse(status = "ok", checkedAt = Instant.now())
}
