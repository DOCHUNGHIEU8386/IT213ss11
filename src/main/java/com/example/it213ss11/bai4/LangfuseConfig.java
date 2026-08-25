package com.example.it213ss11.bai4;

import com.langfuse.LangfuseClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LangfuseConfig {

    @Bean
    public LangfuseClient langfuseClient(
            @Value("${langfuse.host}") String host,
            @Value("${langfuse.public-key}") String publicKey,
            @Value("${langfuse.secret-key}") String secretKey
    ) {
        return new LangfuseClient(
                host,
                publicKey,
                secretKey
        );
    }
}