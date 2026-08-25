package com.example.it213ss11.bai4;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class Bai4Controller {

    private final PromptRegistryService promptRegistryService;

    public Bai4Controller(
            PromptRegistryService promptRegistryService
    ) {
        this.promptRegistryService = promptRegistryService;
    }

    @GetMapping("/api/bai4/prompt")
    public String getPrompt() {

        Map<String, Object> variables = Map.of(
                "user_name", "Nguyen Van A",
                "current_balance", "15000000",
                "bank_policy",
                "Han muc chuyen khoan 100 trieu/ngay"
        );

        return promptRegistryService.getPrompt(
                "banking_transfer_prompt",
                variables
        );
    }
}