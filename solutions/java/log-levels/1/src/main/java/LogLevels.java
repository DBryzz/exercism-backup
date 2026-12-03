public class LogLevels {
    public static String message(String logLine) {
        int startIndex = logLine.indexOf("]: ")+3;
        return logLine.substring(startIndex).stripTrailing().stripLeading();
    }

    public static String logLevel(String logLine) {
        int endIndex = logLine.indexOf("]: ");
        return logLine.substring(1, endIndex).toLowerCase();
    }

    public static String reformat(String logLine) {
        return message(logLine) + " (" + logLevel(logLine) + ")";
    }
}
