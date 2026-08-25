package com.example.it213ss11.bai2;

import java.math.BigDecimal;
import java.util.Map;

public record TraceMetadata(
        String department,
        String environment,
        String userId,
        String sessionId,
        String model,
        BigDecimal estimatedCost
) {

    public Map<String, Object> toMap() {
        return Map.of(
                "department", department,
                "environment", environment,
                "userId", userId,
                "sessionId", sessionId,
                "model", model,
                "estimatedCost",
                estimatedCost.setScale(8)
        );
    }
}