//LogFileProcessor-Coordinates the entire process
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LogFileProcessor {
    private final LogEntryParser parser = new LogEntryParser();//processor needs to validate and parse each raw log line.
    private final BruteForceDetector detector = new BruteForceDetector();//to track failed login attempts and detect brute-force patterns.
    //handling the task for LogAnalyzerApp
    public LogAnalysisSummary process(String inputFile, String outputFile)
            throws IOException {
        LogAnalysisSummary summary = new LogAnalysisSummary();//to track the statistics collected while processing server.log

        try (
            BufferedReader reader = new BufferedReader(new FileReader(inputFile));//server.log is opened
            SecurityReportWriter reportWriter = new SecurityReportWriter(outputFile)//object for security_report.txt
        ) {
            reportWriter.writeHeader();
            String line;

            while ((line = reader.readLine()) != null) {
                summary.incrementTotalLines();
                
                if (line.isBlank()) {
                    summary.incrementBlankLines();
                    continue;
                }
                 //LogFileProcessor reads one nonblank line from server.log passes it to parse()
                LogEntry entry = parser.parse(line);//to parse the line

                if (entry == null) {
                    summary.incrementMalformedLines();
                    reportWriter.writeMalformedRecord(line);
                    continue;
                }

                summary.incrementValidLines();

                if (entry.isError()) {
                    summary.incrementErrorEntries();
                }

                if (entry.isFailedLogin()) {
                    summary.incrementFailedLoginEvents();
					//BruteForceDetector work begins
                    boolean alertGenerated =
                        detector.recordFailedLogin(entry.getIpAddress());

                    if (alertGenerated) {
                        summary.incrementAlertsTriggered();
                        reportWriter.writeAlert(entry);
                    }
                } else if (entry.isSuccessfulLogin()) {
                    summary.incrementSuccessfulLoginEvents();
                    detector.recordSuccessfulLogin(entry.getIpAddress());
                }
            }

            reportWriter.writeSummary(summary);//to write final summary
        }//resources(reader,reportWriter) closed 

        return summary;
    }
}
