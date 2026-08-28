import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Solution {

    private static final long HOURS_24_IN_SECONDS = 24L * 60 * 60;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public List<String> detectAbnormalUsers(List<List<String>> logs, String targetEvent, int k) {
        Map<String, List<Long>> userEventTimestamps = new HashMap<>();

        // Filter logs by targetEvent and group timestamps by userId
        for (List<String> log : logs) {
            String userId = log.get(0);
            String timestampStr = log.get(1);
            String event = log.get(2);

            if (!event.equals(targetEvent)) {
                continue;
            }

            LocalDateTime dateTime = LocalDateTime.parse(timestampStr, formatter);
            long epochSeconds = dateTime.toEpochSecond(ZoneOffset.UTC);

            if (!userEventTimestamps.containsKey(userId)) {
                userEventTimestamps.put(userId, new ArrayList<Long>());
            }

            userEventTimestamps.get(userId).add(epochSeconds);
        }

        List<String> abnormalUsers = new ArrayList<>();

        // Check each user's timestamps using a sliding window
        for (Map.Entry<String, List<Long>> entry : userEventTimestamps.entrySet()) {
            String userId = entry.getKey();
            List<Long> timestamps = entry.getValue();
            
            Collections.sort(timestamps);

            int left = 0;
            for (int right = 0; right < timestamps.size(); right++) {
                while (timestamps.get(right) - timestamps.get(left) > HOURS_24_IN_SECONDS) {
                    left++;
                }
                if (right - left + 1 > k) {
                    abnormalUsers.add(userId);
                    break;
                }
            }
        }

        return abnormalUsers;
    }
}
