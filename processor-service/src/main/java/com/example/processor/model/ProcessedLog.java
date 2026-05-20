package com.example.processor.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProcessedLog {
    private String anonUserId;
    private String maskedTc;
    private String maskedEmail;
    private String maskedIp;
    private String eventType;
    private BigDecimal amount;
    private String channel;
    private LocalDateTime timestamp;
    private String category;
    private String riskLevel;
    private String keyword;
    private String sourceService;
    private LocalDateTime processedAt;
    private String statusMessage;

    public String getAnonUserId() { return anonUserId; }
    public void setAnonUserId(String anonUserId) { this.anonUserId = anonUserId; }
    public String getMaskedTc() { return maskedTc; }
    public void setMaskedTc(String maskedTc) { this.maskedTc = maskedTc; }
    public String getMaskedEmail() { return maskedEmail; }
    public void setMaskedEmail(String maskedEmail) { this.maskedEmail = maskedEmail; }
    public String getMaskedIp() { return maskedIp; }
    public void setMaskedIp(String maskedIp) { this.maskedIp = maskedIp; }
    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }
    public String getSourceService() { return sourceService; }
    public void setSourceService(String sourceService) { this.sourceService = sourceService; }
    public LocalDateTime getProcessedAt() { return processedAt; }
    public void setProcessedAt(LocalDateTime processedAt) { this.processedAt = processedAt; }
    public String getStatusMessage() { return statusMessage; }
    public void setStatusMessage(String statusMessage) { this.statusMessage = statusMessage; }
}
