package com.example.processor.service;

import com.example.processor.model.PerformanceResult;
import com.example.processor.model.ProcessedLog;
import com.example.processor.model.ProcessingContext;
import com.example.processor.model.RawLog;
import com.example.processor.model.StatsResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogService {
    private final LogStore logStore;
    private final StatsService statsService;
    private final BenchmarkService benchmarkService;

    public LogService(LogStore logStore, StatsService statsService, BenchmarkService benchmarkService) {
        this.logStore = logStore;
        this.statsService = statsService;
        this.benchmarkService = benchmarkService;
    }

    public void accept(RawLog rawLog) {
        logStore.saveRaw(rawLog);
        ProcessingContext context = new LogPipeline(true).process(rawLog);
        if (context.isFiltered()) {
            logStore.incrementFiltered();
            return;
        }
        logStore.saveProcessed(context.getProcessedLog());
    }

    public void clearAll() {
        logStore.clear();
    }

    public List<RawLog> rawLogs() {
        return logStore.rawLogs();
    }

    public List<ProcessedLog> processedLogs(String category) {
        return logStore.processedLogs(category);
    }

    public StatsResponse stats() {
        return statsService.currentStats();
    }

    public List<PerformanceResult> benchmark() {
        return benchmarkService.compareOptimizationModes();
    }
}
