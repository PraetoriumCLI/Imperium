package xyz.imperium.log;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class Log {
    private static final boolean DEBUG_ENABLED =
            Boolean.parseBoolean(
                    System.getProperty("imperium.debug"));
    private Log() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }
    public static void info(String message) {
        System.out.println("\u001B[37m[INFO ]\u001B[0m " + timestamp() + message);
    }

    public static void error(String message) {
        System.out.println("\u001B[31m[ERROR]\u001B[0m " + timestamp() + message);
    }

    public static void debug(String message) {
        if (DEBUG_ENABLED){
            System.out.println("\u001B[90m[DEBUG]\u001B[0m " + timestamp() + message);
        }
    }

    public static void warn(String message) {
        System.out.println("\u001B[33m[WARN ]\u001B[0m " + timestamp() + message);
    }

    public static void success(String message) {
        System.out.println("\u001B[32m[SUCCESS]\u001B[0m " + timestamp() + message);
    }

    public static void norm(String message) {
        System.out.println(message);
    }

    private static String timestamp() {
        return "[" + LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_TIME) + "]";
    }
}
