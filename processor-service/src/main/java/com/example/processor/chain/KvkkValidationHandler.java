package com.example.processor.chain;

import com.example.processor.model.ProcessingContext;
import com.example.processor.model.RawLog;

public class KvkkValidationHandler extends AbstractLogHandler {
    @Override
    protected void process(ProcessingContext context) {
        RawLog log = context.getRawLog();
        boolean missing = log == null || isBlank(log.getTc()) || isBlank(log.getEmail()) ||
                isBlank(log.getIp()) || isBlank(log.getEventType());
        if (missing) {
            context.setInvalid(true);
            context.getProcessedLog().setCategory("ERROR");
            context.getProcessedLog().setRiskLevel("HIGH");
            context.getProcessedLog().setKeyword("MALFORMED_LOG");
            context.getProcessedLog().setStatusMessage("Eksik veya bozuk log ERROR olarak isaretlendi.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
