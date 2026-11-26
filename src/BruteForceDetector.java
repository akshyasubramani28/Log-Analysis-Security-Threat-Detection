//BruteForceDetector-Detects repeated failed logins
import java.util.HashMap;
import java.util.Map;

public class BruteForceDetector {
    private final Map<String, Integer> failedAttemptsByIp = new HashMap<>();
    private static final int BRUTE_FORCE_THRESHOLD = 3;

    public boolean recordFailedLogin(String ipAddress) {
        int count = failedAttemptsByIp.getOrDefault(ipAddress, 0);
        if (count >= BRUTE_FORCE_THRESHOLD) return false;

        count++;
        failedAttemptsByIp.put(ipAddress, count);
        return count == BRUTE_FORCE_THRESHOLD;
    }

    public void recordSuccessfulLogin(String ipAddress) {
        failedAttemptsByIp.remove(ipAddress);
    }
}
/*FAILED:
1. entry.getIpAddress() retrieves 172.16.25.88 from the LogEntry object.
2. That IP address is passed to recordFailedLogin() in BruteForceDetector.
3. The detector checks the existing failed-attempt count for that IP.
4. It updates the count and returns either true or false.
5. The returned boolean is stored in alertGenerated.
SUCCESSFUL:
1. entry.isFailedLogin() returns false.
2. Java checks the else if condition.
3. entry.isSuccessfulLogin() returns true.
4. successfulLoginEvents increases by one.
5. detector.recordSuccessfulLogin(entry.getIpAddress()) is called.*/