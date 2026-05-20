package com.example.processor.chain;

import com.example.processor.model.ProcessingContext;

public abstract class AbstractLogHandler implements LogHandler {
    private LogHandler next;

    @Override
    public void setNext(LogHandler next) {
        this.next = next;
    }

    @Override
    public void handle(ProcessingContext context) {
        process(context);
        if (next != null && !context.isFiltered()) {
            next.handle(context);
        }
    }

    protected abstract void process(ProcessingContext context);
}
