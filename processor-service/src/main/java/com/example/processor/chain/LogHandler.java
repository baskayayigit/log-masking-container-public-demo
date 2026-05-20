package com.example.processor.chain;

import com.example.processor.model.ProcessingContext;

public interface LogHandler {
    void setNext(LogHandler next);
    void handle(ProcessingContext context);
}
