//LogEntryParser-Validates timestamp, log level and IP address and parses log lines
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.time.format.DateTimeParseException;

public class LogEntryParser {
    private static final DateTimeFormatter FORMATTER =
        DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss")
            .withResolverStyle(ResolverStyle.STRICT);

    public LogEntry parse(String rawLine) {
        String[] parts = rawLine.trim().split("\\s+", 5);
        if (parts.length != 5) return null;

        String timestamp = parts[0] + " " + parts[1];
        String logLevel = parts[2];
        String ipField = parts[3];
        String message = parts[4];

        try {
            LocalDateTime.parse(timestamp, FORMATTER);
        } catch (DateTimeParseException e) {
            return null;
        }

        if (!logLevel.matches("\\[(INFO|WARN|ERROR)\\]")) return null;
        if (!ipField.startsWith("IP:")) return null;

        String ipAddress = ipField.substring(3);
        if (!isValidIPv4(ipAddress)) return null;
        //LogEntry object & calls the LogEntry constructor 
        return new LogEntry(
            timestamp,
            logLevel.substring(1, logLevel.length() - 1),
            ipAddress, message, rawLine
        );
    }

    private boolean isValidIPv4(String ipAddress) {
        String[] octets = ipAddress.split("\\.", -1);
        if (octets.length != 4) return false;

        for (String octet : octets) {
            if (!octet.matches("\\d{1,3}")) return false;
            int value = Integer.parseInt(octet);
            if (value < 0 || value > 255) return false;
        }
        return true;
    }
}
/*1.line contains the complete raw log entry.
  2.parser.parse(line) passes it to the parse() method in LogEntryParser.
  3.The parser splits the line into five parts.
  4.It validates the timestamp, log level and IP address.
  5.If everything is valid, it creates a LogEntry object using new LogEntry(...).
  6.It returns that object to LogFileProcessor.*/