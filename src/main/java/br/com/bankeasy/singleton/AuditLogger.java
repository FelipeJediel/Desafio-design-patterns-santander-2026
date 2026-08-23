package br.com.bankeasy.singleton;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class AuditLogger {
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private AuditLogger() {
    }

    private static class Holder {
        private static final AuditLogger INSTANCE = new AuditLogger();
    }

    public static AuditLogger getInstance() {
        return Holder.INSTANCE;
    }

    public void log(String message) {
        System.out.printf("[%s] %s%n", LocalDateTime.now().format(FORMATTER), message);
    }
}
