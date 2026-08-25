package com.example.it213ss11.bai4;

import com.langfuse.LangfuseClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PromptRegistryService {

    private static final Logger log =
            LoggerFactory.getLogger(PromptRegistryService.class);

    private static final long CACHE_TTL_MILLIS = 60_000;

    private static final String DEFAULT_FALLBACK_PROMPT = """
            Bạn là trợ lý RikkeiPay.

            Quy tắc:
            1. Luôn xác minh thông tin giao dịch trước khi xử lý.
            2. Không tiết lộ thông tin bảo mật của khách hàng.
            3. Không tự ý thực hiện giao dịch nếu thiếu thông tin bắt buộc.
            4. Trả lời ngắn gọn, rõ ràng và lịch sự.
            """;

    private final LangfuseClient langfuseClient;

    private final Map<String, CacheEntry> cache =
            new ConcurrentHashMap<>();

    public PromptRegistryService(LangfuseClient langfuseClient) {
        this.langfuseClient = langfuseClient;
    }

    public String getPrompt(
            String promptName,
            Map<String, Object> variables
    ) {

        long start = System.currentTimeMillis();

        // ==========================
        // TẦNG 1 + 2: CACHE
        // ==========================

        CacheEntry cached = cache.get(promptName);

        if (cached != null && !cached.isExpired()) {

            log.info(
                    "Prompt cache HIT: name={}, latency={}ms",
                    promptName,
                    System.currentTimeMillis() - start
            );

            return compileVariables(
                    cached.prompt(),
                    variables
            );
        }

        // ==========================
        // TẦNG 1: REMOTE FETCH
        // ==========================

        try {

            log.info(
                    "Prompt cache MISS - fetching from Langfuse: {}",
                    promptName
            );

            String prompt = fetchFromLangfuse(promptName);

            cache.put(
                    promptName,
                    new CacheEntry(
                            prompt,
                            System.currentTimeMillis()
                    )
            );

            log.info(
                    "Prompt fetched successfully: name={}, latency={}ms",
                    promptName,
                    System.currentTimeMillis() - start
            );

            return compileVariables(prompt, variables);

        } catch (Exception e) {

            // ==========================
            // TẦNG 3: FALLBACK
            // ==========================

            log.warn(
                    "Unable to fetch prompt from Langfuse: {}. "
                            + "Using fallback prompt.",
                    e.getMessage()
            );

            return compileVariables(
                    DEFAULT_FALLBACK_PROMPT,
                    variables
            );
        }
    }

    /**
     * Gọi Langfuse Prompt Registry.
     *
     * Phần implementation cụ thể phụ thuộc version
     * của langfuse-java SDK đang sử dụng.
     */
    private String fetchFromLangfuse(String promptName) {

        /*
         * Ví dụ logic:
         *
         * var prompt = langfuseClient
         *      .getPrompt(promptName, "production");
         *
         * return prompt.getPrompt();
         *
         * Hãy thay bằng API chính xác của version SDK
         * trong project.
         */

        throw new UnsupportedOperationException(
                "Implement according to installed Langfuse SDK version"
        );
    }

    // ==========================
    // TẦNG 4: COMPILE VARIABLES
    // ==========================

    private String compileVariables(
            String prompt,
            Map<String, Object> variables
    ) {

        if (variables == null || variables.isEmpty()) {
            return prompt;
        }

        String result = prompt;

        for (Map.Entry<String, Object> entry : variables.entrySet()) {

            String placeholder =
                    "{{" + entry.getKey() + "}}";

            String value =
                    entry.getValue() == null
                            ? ""
                            : String.valueOf(entry.getValue());

            result = result.replace(
                    placeholder,
                    value
            );
        }

        return result;
    }

    private record CacheEntry(
            String prompt,
            long createdAt
    ) {

        boolean isExpired() {
            return System.currentTimeMillis()
                    - createdAt
                    > CACHE_TTL_MILLIS;
        }
    }
}