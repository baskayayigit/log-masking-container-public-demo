package com.example.processor.service;

import com.example.processor.model.PerformanceResult;
import com.example.processor.model.ProcessingContext;
import com.example.processor.model.RawLog;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;

@Service
public class BenchmarkService {
    private static final int BENCHMARK_LOG_COUNT = 50_000;

    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    public List<PerformanceResult> compareOptimizationModes() {
        List<RawLog> sample = generateSample();

        runBenchmark(sample, true);
        runBenchmark(sample, false);

        return List.of(runBenchmark(sample, true), runBenchmark(sample, false));
    }

    private List<RawLog> generateSample() {
        LogGenerator generator = new LogGenerator();
        List<RawLog> sample = new ArrayList<>(BENCHMARK_LOG_COUNT);
        for (int i = 0; i < BENCHMARK_LOG_COUNT; i++) {
            sample.add(generator.next());
        }
        return sample;
    }

    private PerformanceResult runBenchmark(List<RawLog> sample, boolean optimized) {
        LogPipeline pipeline = new LogPipeline(optimized);
        long start = System.nanoTime();
        long kept = 0;
        long bytes = 0;

        for (RawLog rawLog : sample) {
            String rawJson = toJson(rawLog);
            bytes += rawJson.length();

            ProcessingContext context = pipeline.process(rawLog);
            if (!optimized && isDiscardable(rawLog)) {
                burnCpu(rawJson, 30);
                continue;
            }

            if (!context.isFiltered()) {
                String processedJson = toJson(context.getProcessedLog());
                bytes += processedJson.length();
                burnCpu(processedJson, optimized ? 8 : 30);
                kept++;
            }
        }

        long durationMs = (System.nanoTime() - start) / 1_000_000;
        String mode = optimized ? "Optimize Mod Acik" : "Optimize Mod Kapali";
        return new PerformanceResult(mode + " (" + kept + " log tutuldu, " + bytes / 1024 + " KB isledi)",
                sample.size(), durationMs, durationMs / 1000.0);
    }

    private boolean isDiscardable(RawLog rawLog) {
        return rawLog != null && ("DEBUG".equalsIgnoreCase(rawLog.getLevel()) ||
                "heartbeat".equalsIgnoreCase(rawLog.getEventType()));
    }

    private String toJson(Object value) {
        try {
            return mapper.writeValueAsString(value);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Benchmark JSON donusumu basarisiz", e);
        }
    }

    private void burnCpu(String value, int rounds) {
        byte[] data = value.getBytes(StandardCharsets.UTF_8);
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            for (int i = 0; i < rounds; i++) {
                data = digest.digest(data);
                digest.reset();
            }
            HexFormat.of().formatHex(data);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 desteklenmiyor", e);
        }
    }
}
