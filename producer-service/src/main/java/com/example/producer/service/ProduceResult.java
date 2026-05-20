package com.example.producer.service;

public record ProduceResult(int requestedCount, int sentCount, int failedCount) {}
