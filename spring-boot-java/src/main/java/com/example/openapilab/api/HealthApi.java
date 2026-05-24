package com.example.openapilab.api;

import com.example.openapilab.dto.HealthResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;

@Tag(name = "Health", description = "サービスの疎通確認 API")
public interface HealthApi {

    @Operation(
        operationId = "getHealth",
        summary = "API のヘルスチェック",
        description = "API が利用可能な状態かどうかを返します。この API は認証不要です。",
        responses = @ApiResponse(responseCode = "200", description = "API は正常です")
    )
    @SecurityRequirements
    @GetMapping("/health")
    HealthResponse getHealth();
}
