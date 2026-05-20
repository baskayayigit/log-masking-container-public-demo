package com.example.processor.formatter;

import com.example.processor.model.ProcessedLog;

import java.util.List;

public class HtmlLogFormatter implements LogFormatter {
    @Override
    public String format(List<ProcessedLog> logs) {
        StringBuilder html = new StringBuilder("<table><thead><tr><th>Anon User</th><th>Event</th><th>Category</th><th>Risk</th><th>Keyword</th></tr></thead><tbody>");
        for (ProcessedLog log : logs) {
            html.append("<tr><td>").append(escape(shortId(log.getAnonUserId()))).append("</td><td>")
                    .append(escape(log.getEventType())).append("</td><td>")
                    .append(escape(log.getCategory())).append("</td><td>")
                    .append(escape(log.getRiskLevel())).append("</td><td>")
                    .append(escape(log.getKeyword())).append("</td></tr>");
        }
        return html.append("</tbody></table>").toString();
    }

    @Override
    public String contentType() {
        return "text/html";
    }

    private String shortId(String value) {
        return value == null || value.length() < 12 ? value : value.substring(0, 12) + "...";
    }

    private String escape(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
