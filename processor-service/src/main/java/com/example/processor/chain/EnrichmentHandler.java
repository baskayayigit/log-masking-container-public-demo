package com.example.processor.chain;

import com.example.processor.model.ProcessingContext;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class EnrichmentHandler extends AbstractLogHandler {
    private static final BigDecimal LARGE_TRANSFER_LIMIT = new BigDecimal("10000");

    @Override
    protected void process(ProcessingContext context) {
        var log = context.getProcessedLog();
        log.setSourceService("BANK_LOG_PRODUCER");
        log.setProcessedAt(LocalDateTime.now());

        if ("money_transfer".equalsIgnoreCase(log.getEventType()) && log.getAmount() != null &&
                log.getAmount().compareTo(LARGE_TRANSFER_LIMIT) >= 0) {
            log.setCategory("FINANCE");
            log.setRiskLevel("HIGH");
            log.setKeyword("LARGE_TRANSFER");
        } else if ("suspicious_transaction".equalsIgnoreCase(log.getEventType())) {
            log.setCategory("SECURITY");
            log.setRiskLevel("HIGH");
            log.setKeyword("SUSPICIOUS_ACTIVITY");
        } else if ("login_failed".equalsIgnoreCase(log.getEventType())) {
            log.setCategory("WARNING");
            log.setRiskLevel("MEDIUM");
            log.setKeyword("FAILED_LOGIN");
        } else if (log.getCategory() == null) {
            log.setCategory("INFO");
            log.setRiskLevel("LOW");
            log.setKeyword("NORMAL_ACTIVITY");
        }
    }
}
