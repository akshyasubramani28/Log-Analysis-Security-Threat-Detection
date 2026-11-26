
// LogEntry - Represents one valid log record
public class LogEntry {

    private final String timestamp;
    private final String logLevel;
    private final String ipAddress;
    private final String message;
    private final String rawLine;

    // Constructor called inside LogEntryParser
    public LogEntry(String timestamp, String logLevel,
                    String ipAddress, String message,
                    String rawLine) {
        this.timestamp = timestamp;
        this.logLevel = logLevel;
        this.ipAddress = ipAddress;
        this.message = message;
        this.rawLine = rawLine;
    }

    // Getter methods
    public String getTimestamp() {
        return timestamp;
    }

    public String getLogLevel() {
        return logLevel;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public String getMessage() {
        return message;
    }

    public String getRawLine() {
        return rawLine;
    }

    // Checks whether the log level is ERROR
    public boolean isError() {
        return "ERROR".equalsIgnoreCase(logLevel);
    }

    // Checks for an exact failed-login event token
    public boolean isFailedLogin() {
        return containsEventToken("FAILED_LOGIN");
    }

    // Checks for an exact successful-login event token
    public boolean isSuccessfulLogin() {
        return containsEventToken("SUCCESSFUL_LOGIN");
    }

    // Checks individual tokens instead of matching substrings
    private boolean containsEventToken(String eventName) {
        if (message == null || message.isBlank()) {
            return false;
        }

        for (String token : message.trim().split("\\s+")) {
            if (eventName.equals(token)) {
                return true;
            }
        }

        return false;
    }
}
