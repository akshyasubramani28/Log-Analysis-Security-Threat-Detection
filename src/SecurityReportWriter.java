//SecurityReportWriter-Collects and writes report data
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SecurityReportWriter implements AutoCloseable {
    private final BufferedWriter writer;
    private final List<LogEntry> alerts = new ArrayList<>();
    private final List<String> malformedRecords = new ArrayList<>();

    public SecurityReportWriter(String outputFile) throws IOException {
        writer = new BufferedWriter(new FileWriter(outputFile));
    }
    //writes the report heading
    public void writeHeader() throws IOException {
        writer.write("=================================");
        writer.newLine();
        writer.write("LOG ANALYSIS SECURITY REPORT");
        writer.newLine();
        writer.write("=================================");
        writer.newLine();
    }
    //collects the log entry that triggered a security alert
    public void writeAlert(LogEntry entry) {
        alerts.add(entry);
    }
    //collects invalid log lines
    public void writeMalformedRecord(String rawLine) {
        malformedRecords.add(rawLine);
    }
    //writes the final statistics, alerts and malformed records into the report.
    public void writeSummary(LogAnalysisSummary summary) throws IOException {
        writer.newLine();
        writer.write("SUMMARY");
        writer.newLine();
        writer.write("Total Lines: " + summary.getTotalLines());
        writer.newLine();
        writer.write("Valid Records: " + summary.getValidLines());
        writer.newLine();
        writer.write("Malformed Records: " + summary.getMalformedLines());
        writer.newLine();
        writer.write("Blank Lines: " + summary.getBlankLines());
        writer.newLine();
        writer.write("Error Entries: " + summary.getErrorEntries());
        writer.newLine();
        writer.write("Failed Login Events: " + summary.getFailedLoginEvents());
        writer.newLine();
        writer.write("Successful Login Events: " + summary.getSuccessfulLoginEvents());
        writer.newLine();
        writer.write("Alerts Triggered: " + summary.getAlertsTriggered());
        writer.newLine();

        writer.newLine();
        writer.write("=================================");
        writer.newLine();
        writer.write("SECURITY ALERTS");
        writer.newLine();
        writer.write("=================================");
        writer.newLine();

        if (alerts.isEmpty()) {
            writer.write("No alerts detected.");
            writer.newLine();
        } else {
            for (LogEntry entry : alerts) {
                writer.write("Brute-force pattern detected");
                writer.newLine();
                writer.write("IP Address: " + entry.getIpAddress());
                writer.newLine();
                writer.write("Timestamp: " + entry.getTimestamp());
                writer.newLine();
                writer.newLine();
            }
        }

        writer.newLine();
        writer.write("=================================");
        writer.newLine();
        writer.write("MALFORMED RECORDS");
        writer.newLine();
        writer.write("=================================");
        writer.newLine();

        if (malformedRecords.isEmpty()) {
            writer.write("No malformed records.");
            writer.newLine();
        } else {
            for (String rawLine : malformedRecords) {
                writer.write(rawLine);
                writer.newLine();
            }
        }

        writer.newLine();
        writer.write("END OF REPORT");
        writer.newLine();
        writer.flush();
    }

    @Override
    public void close() throws IOException {
        writer.close();
    }
}
/*Input:
- Output filename through its constructor.
- LogEntry objects that triggered alerts.
- Invalid raw log lines.
- LogAnalysisSummary containing the final statistics.
Working:
- Creates/opens the output report file.
- Collects alerts and malformed records.
- Writes the statistics, alerts and malformed records into the report.
- Flushes and closes the writer.
Output: A text report file containing the analysis results.*/