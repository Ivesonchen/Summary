import java.util.*;
import java.util.stream.Collectors;

class Solution {
    private int getCostBetween(String from, String to) {
        int c1 = checkpointToInt(from);
        int c2 = checkpointToInt(to);
        return Math.abs(c2 - c1) * 10;
    }

    private int checkpointToInt(String ckpt) {
        for (int i = 0; i < ckpt.length(); i++) {
            if (Character.isDigit(ckpt.charAt(i))) {
                try {
                    return Integer.parseInt(ckpt.substring(i));
                } catch (NumberFormatException e) {
                    // Handle potential parsing errors
                    return 0;
                }
            }
        }
        return 0;
    }

    public List<String> calculateFees(List<String> logEntries) {
        List<String> feeResults = new ArrayList<>();

        // 1. Parse the log entries into LogEntry objects
        List<LogEntry> parsedLogs = new ArrayList<>();
        for (String entry : logEntries) {
            String[] parts = entry.split(",");
            if (parts.length != 3) {
                continue; // Skip invalid entries
            }

            String license = parts[0].trim();
            String checkpoint = parts[1].trim();
            long timestamp;

            try {
                timestamp = Long.parseLong(parts[2].trim());
            } catch (NumberFormatException e) {
                continue; // Skip entries with invalid timestamps
            }
            parsedLogs.add(new LogEntry(license, checkpoint, timestamp));
        }

        // 2. Group logs by license
        Map<String, List<LogEntry>> carLogsMap = new HashMap<>();
        for (LogEntry entry : parsedLogs) {
            carLogsMap.computeIfAbsent(entry.license, k -> new ArrayList<>()).add(entry);
        }

        // 3. Sort each car's logs by timestamp
        for (Map.Entry<String, List<LogEntry>> kv : carLogsMap.entrySet()) {
            List<LogEntry> carLog = kv.getValue();
            carLog.sort(Comparator.comparingLong(e -> e.timestamp));
        }

        // 4. Calculate fees
        Map<String, Integer> carFees = new HashMap<>();
        for (Map.Entry<String, List<LogEntry>> kv : carLogsMap.entrySet()) {
            String license = kv.getKey();
            List<LogEntry> carLog = kv.getValue();
            int totalFee = 0;

            // If there's only one record, no travel between checkpoints is possible.
            // Depending on requirements, handle this case accordingly.
            for (int i = 1; i < carLog.size(); i++) {
                String fromCkpt = carLog.get(i - 1).checkpoint;
                String toCkpt = carLog.get(i).checkpoint;
                totalFee += getCostBetween(fromCkpt, toCkpt);
            }

            carFees.put(license, totalFee);
        }

        // 5. Prepare results
        for (Map.Entry<String, Integer> entry : carFees.entrySet()) {
            feeResults.add("License: " + entry.getKey() + ", Fee: " + entry.getValue());
        }

        return feeResults;
    }
}

class LogEntry {
    String license;
    String checkpoint;
    long timestamp;

    public LogEntry(String license, String checkpoint, long timestamp) {
        this.license = license;
        this.checkpoint = checkpoint;
        this.timestamp = timestamp;
    }
}
