import java.util.*;
import java.math.*;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

class CallRecord {
    String caller;
    long timestamp; // epoch seconds

    CallRecord(String caller, long timestamp) {
        this.caller = caller;
        this.timestamp = timestamp;
    }
}

class Solution {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public List<String> countSpamCallers(List<List<String>> calls, List<List<String>> reports, int window) {
        // Build map: receiver → sorted list of CallRecord (timestamp ascending)
        Map<String, List<CallRecord>> receiverCallRecordMap = new HashMap<>();
        for (List<String> call : calls) {
            String caller = call.get(0);
            String receiver = call.get(1);
            long ts = parseToEpochSeconds(call.get(2));

            if (!receiverCallRecordMap.containsKey(receiver)) {
                receiverCallRecordMap.put(receiver, new ArrayList<>());
            }
            receiverCallRecordMap.get(receiver).add(new CallRecord(caller, ts));
        }

        // Maintain the count of a caller linked to the spam reports
        Map<String, Integer> countMap = new HashMap<>();

        // Process each spam report in ascending order
        for (List<String> report : reports) {
            String reportedReceiver = report.get(0);
            long reportTs = parseToEpochSeconds(report.get(1));

            List<CallRecord> recs = receiverCallRecordMap.get(reportedReceiver);
            if (recs == null)
                continue;

            String bestCaller = null;
            long bestDiff = Long.MAX_VALUE;

            // Since recs is sorted by timestamp, we can stop checking
            for (CallRecord cr : recs) {
                long callTs = cr.timestamp;
                long diff = Math.abs(callTs - reportTs);
                if (diff <= window) {
                    if (diff < bestDiff) {
                        bestDiff = diff;
                        bestCaller = cr.caller;
                    }
                }
                // If this call is already beyond the acceptable window, no later call can match
                if (callTs > reportTs + window) {
                    break;
                }
            }

            if (bestCaller != null) {
                countMap.put(bestCaller, countMap.getOrDefault(bestCaller, 0) + 1);
            }
        }

        // Build result list
        List<String> result = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : countMap.entrySet()) {
            result.add(entry.getKey() + ":" + entry.getValue());
        }
        return result;
    }

    // Parses a timestamp string into epoch seconds (UTC).
    private long parseToEpochSeconds(String ts) {
        LocalDateTime dt = LocalDateTime.parse(ts, FORMATTER);
        return dt.toEpochSecond(ZoneOffset.UTC);
    }
}
