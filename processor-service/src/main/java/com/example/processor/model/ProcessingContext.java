package com.example.processor.model;

public class ProcessingContext {
    private final RawLog rawLog;
    private final ProcessedLog processedLog = new ProcessedLog();
    private boolean filtered;
    private boolean invalid;
    private String filterReason;

    public ProcessingContext(RawLog rawLog) {
        this.rawLog = rawLog;
    }

    public RawLog getRawLog() { return rawLog; }
    public ProcessedLog getProcessedLog() { return processedLog; }
    public boolean isFiltered() { return filtered; }
    public void setFiltered(boolean filtered) { this.filtered = filtered; }
    public boolean isInvalid() { return invalid; }
    public void setInvalid(boolean invalid) { this.invalid = invalid; }
    public String getFilterReason() { return filterReason; }
    public void setFilterReason(String filterReason) { this.filterReason = filterReason; }
}
