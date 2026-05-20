package com.example.producer.service;

import com.example.producer.model.BankLog;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Component
public class BankLogGenerator {
    private final Random random = new Random();
    private final List<String> names = List.of("ali", "ayse", "mehmet", "zeynep", "deniz", "ece");
    private final List<String> events = List.of("login_success", "login_failed", "money_transfer", "suspicious_transaction", "password_change", "heartbeat");
    private final List<String> channels = List.of("mobile", "web", "atm", "branch");

    public BankLog generate() {
        String name = names.get(random.nextInt(names.size()));
        String tc = "196" + (10000000 + random.nextInt(89999999));
        String event = events.get(random.nextInt(events.size()));
        BigDecimal amount = "money_transfer".equals(event) || "suspicious_transaction".equals(event)
                ? new BigDecimal(500 + random.nextInt(75000))
                : BigDecimal.ZERO;
        String level = random.nextInt(12) == 0 ? "DEBUG" : "INFO";
        return new BankLog(
                tc,
                name + random.nextInt(1000) + "@gmail.com",
                "192.168." + random.nextInt(255) + "." + random.nextInt(255),
                event,
                amount,
                channels.get(random.nextInt(channels.size())),
                LocalDateTime.now(),
                level
        );
    }

    public BankLog generateProcessable() {
        BankLog log;
        do {
            log = generate();
        } while ("heartbeat".equalsIgnoreCase(log.eventType()) || "DEBUG".equalsIgnoreCase(log.level()));
        return log;
    }
}
