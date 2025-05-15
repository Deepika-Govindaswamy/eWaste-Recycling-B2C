package com.sheffield.ewaste.ordernumbergenerator;

import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class OrderNumberGeneratorService {
    private final SecureRandom random = new SecureRandom();
    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    public String generate(String prefix) {
        String ts = LocalDateTime.now().format(dtf);
        int suf = random.nextInt(9000) + 1000;
        return prefix + ts + suf;
    }
}