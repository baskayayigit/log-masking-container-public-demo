package com.example.processor.service;

import com.example.processor.chain.*;
import com.example.processor.model.ProcessingContext;
import com.example.processor.model.RawLog;

public class LogPipeline {
    private final LogHandler first;

    public LogPipeline(boolean optimized) {
        FilteringHandler filtering = new FilteringHandler(optimized);
        KvkkValidationHandler kvkk = new KvkkValidationHandler();
        AnonymizationHandler anonymization = new AnonymizationHandler();
        EnrichmentHandler enrichment = new EnrichmentHandler();
        ClassificationHandler classification = new ClassificationHandler();

        filtering.setNext(kvkk);
        kvkk.setNext(anonymization);
        anonymization.setNext(enrichment);
        enrichment.setNext(classification);
        this.first = filtering;
    }

    public ProcessingContext process(RawLog rawLog) {
        ProcessingContext context = new ProcessingContext(rawLog);
        first.handle(context);
        return context;
    }
}
