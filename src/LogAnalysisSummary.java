//LogAnalysisSummar-Maintains statistics
	public class LogAnalysisSummary {
    private long totalLines;
    private long validLines;
    private long malformedLines;
    private long blankLines;
    private long errorEntries;
    private long failedLoginEvents;
    private long successfulLoginEvents;
    private long alertsTriggered;

    public void incrementTotalLines() { totalLines++; }
    public void incrementValidLines() { validLines++; }
    public void incrementMalformedLines() { malformedLines++; }
    public void incrementBlankLines() { blankLines++; }
    public void incrementErrorEntries() { errorEntries++; }
    public void incrementFailedLoginEvents() { failedLoginEvents++; }
    public void incrementSuccessfulLoginEvents() { successfulLoginEvents++; }
    public void incrementAlertsTriggered() { alertsTriggered++; }

    public long getTotalLines() { return totalLines; }
    public long getValidLines() { return validLines; }
    public long getMalformedLines() { return malformedLines; }
    public long getBlankLines() { return blankLines; }
    public long getErrorEntries() { return errorEntries; }
    public long getFailedLoginEvents() { return failedLoginEvents; }
    public long getSuccessfulLoginEvents() { return successfulLoginEvents; }
    public long getAlertsTriggered() { return alertsTriggered; }
}
