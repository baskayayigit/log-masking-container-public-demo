package com.example.processor.chain;

import com.example.processor.model.ProcessingContext;
import com.example.processor.model.RawLog;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class AnonymizationHandler extends AbstractLogHandler {
    @Override
    protected void process(ProcessingContext context) {
        RawLog raw = context.getRawLog();
        if (raw == null) {
            return;
        }
        var processed = context.getProcessedLog();
        processed.setAnonUserId(sha256(raw.getTc() == null ? "unknown" : raw.getTc()));
        processed.setMaskedTc(maskTc(raw.getTc()));
        processed.setMaskedEmail(maskEmail(raw.getEmail()));
        processed.setMaskedIp(maskIp(raw.getIp()));
        processed.setEventType(raw.getEventType());
        processed.setAmount(raw.getAmount());
        processed.setChannel(raw.getChannel());
        processed.setTimestamp(raw.getTimestamp());
    }

    private String maskTc(String tc) {
        if (tc == null || tc.length() < 5) return "***";
        return tc.substring(0, 3) + "*****" + tc.substring(tc.length() - 2);
    }

    private String maskEmail(String email) {
        if (email == null || !email.contains("@")) return "***";
        String[] parts = email.split("@", 2);
        String first = parts[0].isEmpty() ? "*" : parts[0].substring(0, 1);
        return first + "***@" + parts[1];
    }

    private String maskIp(String ip) {
        if (ip == null) return "*.*.*.*";
        String[] parts = ip.split("\\.");
        if (parts.length != 4) return "*.*.*.*";
        return parts[0] + "." + parts[1] + ".*.*";
    }

    private String sha256(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(digest.digest(value.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 desteklenmiyor", e);
        }
    }
}
