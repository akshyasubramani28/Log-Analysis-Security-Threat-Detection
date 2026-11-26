//LogAnalyzerApp-Starts the application
import java.io.IOException;

public class LogAnalyzerApp {
	//Starting point
    public static void main(String[] args) {
        String inputFile = "server.log";//The log file.
        String outputFile = "security_report.txt";//The report file.

        LogFileProcessor processor = new LogFileProcessor();//Because LogAnalyzerApp needs the processor to handle the actual log analysis

        try {
            LogAnalysisSummary summary = processor.process(inputFile, outputFile);//handling of task is stimulated 
            //diplays final statics
            System.out.println("Log analysis completed.");
            System.out.println("Total Lines: " + summary.getTotalLines());
            System.out.println("Valid Records: " + summary.getValidLines());
            System.out.println("Malformed Records: " + summary.getMalformedLines());
            System.out.println("Blank Lines: " + summary.getBlankLines());
            System.out.println("Alerts Triggered: " + summary.getAlertsTriggered());

        } catch (IOException e) {
            System.out.println("File processing failed: " + e.getMessage());
        }
    }
}
