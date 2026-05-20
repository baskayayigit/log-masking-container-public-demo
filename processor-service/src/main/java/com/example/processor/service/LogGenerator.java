package com.example.processor.service;

import com.example.processor.model.RawLog;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

public class LogGenerator {
    private final Random random = new Random(42);
    private final List<String> events = List.of("login_success", "login_failed", "money_transfer", "suspicious_transaction", "password_change", "heartbeat");
    private final List<String> channels = List.of("mobile", "web", "atm", "branch");

    public RawLog next() {
        RawLog log = new RawLog();
        int userNo = 100000 + random.nextInt(899999);
        log.setTc("19612" + userNo);
        log.setEmail("user" + userNo + "@bank.com");
        log.setIp("192.168." + random.nextInt(255) + "." + random.nextInt(255));
        String event = events.get(random.nextInt(events.size()));
        log.setEventType(event);
        log.setAmount(new BigDecimal(random.nextInt(80000)));
        log.setChannel(channels.get(random.nextInt(channels.size())));
        log.setTimestamp(LocalDateTime.now());
        log.setLevel(random.nextInt(10) == 0 ? "DEBUG" : "INFO");
        return log;
    }
}
