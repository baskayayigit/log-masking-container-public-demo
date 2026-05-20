package com.example.processor.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RawLog {
    private String tc;
    private String email;
    private String ip;
    private String eventType;
    private BigDecimal amount;
    private String channel;
    private LocalDateTime timestamp;
    private String level;

    public String getTc() { return tc; }
    public void setTc(String tc) { this.tc = tc; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getIp() { return ip; }
    public void setIp(String ip) { this.ip = ip; }
    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
}
