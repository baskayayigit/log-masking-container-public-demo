package com.example.processor.model;

public record StatsResponse(long totalLogs, long processedLogs, long filteredLogs, long riskyLogs, String producerStatus) {}
