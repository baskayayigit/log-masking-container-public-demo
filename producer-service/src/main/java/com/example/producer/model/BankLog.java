package com.example.producer.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BankLog(String tc, String email, String ip, String eventType, BigDecimal amount,
                      String channel, LocalDateTime timestamp, String level) {}
