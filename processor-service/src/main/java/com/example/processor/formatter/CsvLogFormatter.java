package com.example.processor.formatter;

import com.example.processor.model.ProcessedLog;

import java.util.List;

public class CsvLogFormatter implements LogFormatter {
    @Override
    public String format(List<ProcessedLog> logs) {
        StringBuilder builder = new StringBuilder("anonUserId,maskedTc,maskedEmail,maskedIp,eventType,amount,category,riskLevel,keyword,processedAt\n");
        for (ProcessedLog log : logs) {
            builder.append(csv(log.getAnonUserId())).append(',')
                    .append(csv(log.getMaskedTc())).append(',')
                    .append(csv(log.getMaskedEmail())).append(',')
                    .append(csv(log.getMaskedIp())).append(',')
                    .append(csv(log.getEventType())).append(',')
                    .append(log.getAmount() == null ? "" : log.getAmount()).append(',')
                    .append(csv(log.getCategory())).append(',')
                    .append(csv(log.getRiskLevel())).append(',')
                    .append(csv(log.getKeyword())).append(',')
                    .append(log.getProcessedAt() == null ? "" : log.getProcessedAt())
                    .append('\n');
        }
        return builder.toString();
    }

    @Override
    public String contentType() {
        return "text/csv";
    }

    private String csv(String value) {
        if (value == null) return "";
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
