package com.example.processor.chain;

import com.example.processor.model.ProcessingContext;

import java.math.BigDecimal;

public class ClassificationHandler extends AbstractLogHandler {
    @Override
    protected void process(ProcessingContext context) {
        var log = context.getProcessedLog();
        if ("password_change".equalsIgnoreCase(log.getEventType())) {
            log.setCategory("SECURITY");
            log.setRiskLevel("MEDIUM");
            log.setKeyword("PASSWORD_CHANGE");
        }
        if ("money_transfer".equalsIgnoreCase(log.getEventType()) && log.getAmount() != null &&
                log.getAmount().compareTo(new BigDecimal("50000")) >= 0) {
            log.setCategory("FINANCE");
            log.setRiskLevel("HIGH");
            log.setKeyword("CRITICAL_TRANSFER");
        }
    }
}
