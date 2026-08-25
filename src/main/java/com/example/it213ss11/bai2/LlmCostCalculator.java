package com.example.it213ss11.bai2;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class LlmCostCalculator {

    private static final BigDecimal MILLION = BigDecimal.valueOf(1_000_000);

    private static final BigDecimal GEMINI_2_5_FLASH_INPUT_PRICE =
            new BigDecimal("0.075");

    private static final BigDecimal GEMINI_2_5_FLASH_OUTPUT_PRICE =
            new BigDecimal("0.300");

    private LlmCostCalculator() {
        // Utility class
    }

    public static BigDecimal calculateCost(
            long inputTokens,
            long outputTokens,
            String model
    ) {
        if (inputTokens < 0 || outputTokens < 0) {
            throw new IllegalArgumentException(
                    "Token count cannot be negative"
            );
        }

        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException(
                    "Model cannot be null or blank"
            );
        }

        BigDecimal inputCost;
        BigDecimal outputCost;

        switch (model.toLowerCase()) {
            case "gemini-2.5-flash" -> {
                inputCost = BigDecimal.valueOf(inputTokens)
                        .multiply(GEMINI_2_5_FLASH_INPUT_PRICE)
                        .divide(MILLION, 12, RoundingMode.HALF_UP);

                outputCost = BigDecimal.valueOf(outputTokens)
                        .multiply(GEMINI_2_5_FLASH_OUTPUT_PRICE)
                        .divide(MILLION, 12, RoundingMode.HALF_UP);
            }

            default -> throw new IllegalArgumentException(
                    "Unsupported model: " + model
            );
        }

        return inputCost
                .add(outputCost)
                .setScale(8, RoundingMode.HALF_UP);
    }

    public static String formatCost(BigDecimal cost) {
        if (cost == null) {
            throw new IllegalArgumentException(
                    "Cost cannot be null"
            );
        }

        return "$" + cost.setScale(8, RoundingMode.HALF_UP).toPlainString();
    }
}