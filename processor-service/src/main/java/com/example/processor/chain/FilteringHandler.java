package com.example.processor.chain;

import com.example.processor.model.ProcessingContext;
import com.example.processor.model.RawLog;

public class FilteringHandler extends AbstractLogHandler {
    private final boolean earlyFilter;

    public FilteringHandler(boolean earlyFilter) {
        this.earlyFilter = earlyFilter;
    }

    @Override
    protected void process(ProcessingContext context) {
        RawLog log = context.getRawLog();
        if (log == null) {
            context.setInvalid(true);
            return;
        }
        boolean discardable = "DEBUG".equalsIgnoreCase(log.getLevel()) || "heartbeat".equalsIgnoreCase(log.getEventType());
        if (earlyFilter && discardable) {
            context.setFiltered(true);
            context.setFilterReason("Gereksiz DEBUG veya heartbeat logu filtrelendi.");
        }
    }
}
