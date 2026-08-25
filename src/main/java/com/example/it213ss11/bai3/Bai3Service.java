package com.example.it213ss11.bai3;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class Bai3Service {

    private static final Logger log =
            LoggerFactory.getLogger(Bai3Service.class);

    public String processTransaction() {

        log.info("Service - Processing RikkeiPay transaction");

        return "Transaction processed successfully";
    }
}