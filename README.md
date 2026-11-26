# Log Analysis and Security Threat Detection

A Java-based console application that analyzes server log files, validates log records, identifies repeated failed login attempts, and generates a security report.

## Features

- Reads server logs line by line.
- Validates timestamps, log levels, and IPv4 addresses.
- Identifies malformed and blank log records.
- Counts successful and failed login events.
- Tracks failed login attempts by IP address using a HashMap.
- Generates a security alert when an IP address reaches three failed login attempts without an intervening successful login.
- Generates a report containing analysis summaries, security alerts, and malformed records.

## Technologies Used

- Java
- Java Collections Framework (HashMap, ArrayList)
- Java Date and Time API
- File Handling (BufferedReader, BufferedWriter)
- Exception Handling

## Project Structure

```text
LogAnalyticsSystem/
├── README.md
├── .gitignore
├── server.log
└── src/
    ├── BruteForceDetector.java
    ├── LogAnalysisSummary.java
    ├── LogAnalyzerApp.java
    ├── LogEntry.java
    ├── LogEntryParser.java
    ├── LogFileProcessor.java
    └── SecurityReportWriter.java
```

## Requirements

- JDK 25 (used for compilation and testing).
- Command Prompt or terminal.

## How to Run

Open a terminal in the project root directory.

### Compile

```bash
javac -d out src/*.java
```

### Run

```bash
java -cp out LogAnalyzerApp
```

The application reads `server.log` from the project root and generates `security_report.txt` in the same location.

## Sample Log Format

```text
2026-11-26 09:00:00 [WARN] IP:192.168.1.10 FAILED_LOGIN user=admin
2026-11-26 09:01:00 [WARN] IP:192.168.1.10 FAILED_LOGIN user=admin
2026-11-26 09:02:00 [WARN] IP:192.168.1.10 FAILED_LOGIN user=admin
2026-11-26 09:03:00 [INFO] IP:192.168.1.20 SUCCESSFUL_LOGIN user=akshya
2026-11-26 09:04:00 [ERROR] IP:192.168.1.30 Database connection failed
```

## Detection Logic

The application tracks failed login events separately for each IP address.

When an IP address reaches three failed login attempts without an intervening successful login, a brute-force pattern alert is generated.

A successful login resets the failed-attempt count for that IP address.

## Limitations

- Processes existing log files rather than monitoring live traffic.
- Uses a fixed threshold of three failed login attempts.
- Does not implement time-based detection windows.
- Does not block IP addresses or prevent login attempts.
- Does not use a database or external security monitoring service.

This project is intended for learning and demonstrating Java programming, file processing, log validation, and basic security-event detection.