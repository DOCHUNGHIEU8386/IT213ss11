package com.example.it213ss11.bai1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TracingTestController {

    @GetMapping("/api/bai1/test-tracing")
    public String testTracing() {
        return "RikkeiPay Assistant - OpenTelemetry tracing is working!";
    }
}