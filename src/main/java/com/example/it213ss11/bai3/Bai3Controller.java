package com.example.it213ss11.bai3;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Bai3Controller {

    private static final Logger log =
            LoggerFactory.getLogger(Bai3Controller.class);

    private final Bai3Service bai3Service;

    public Bai3Controller(Bai3Service bai3Service) {
        this.bai3Service = bai3Service;
    }

    @GetMapping("/api/bai3/test")
    public String testTracing() {

        log.info("Controller - Received tracing test request");

        String result = bai3Service.processTransaction();

        log.info("Controller - Transaction completed");

        return result;
    }
}