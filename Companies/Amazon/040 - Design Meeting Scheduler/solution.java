import java.util.*;
import java.math.*;

class MeetingScheduler {
    private Map<String, List<int[]>> recordMap;

    public MeetingScheduler(List<String> roomList) {
        recordMap = new TreeMap<>(); // Use TreeMap to ensure rooms are sorted by alphabetical order
        for (String room : roomList) {
            recordMap.put(room, new ArrayList<>());
        }
    }

    public String schedule(int start, int end) {
        // Check each room in alphabetical order
        for (String room : recordMap.keySet()) {
            List<int[]> times = recordMap.get(room);

            // Use binary search to find the correct insertion point
            int insertPos = findInsertPosition(times, start, end);

            // Check if there is a conflict with the interval at insertPos-1
            if (insertPos > 0) {
                int[] prevInterval = times.get(insertPos - 1);
                if (prevInterval[1] > start) {
                    // conflict
                    continue;
                }
            }

            // Check if there is a conflict with the interval at insertPos
            if (insertPos < times.size()) {
                int[] nextInterval = times.get(insertPos);
                if (nextInterval[0] < end) {
                    // conflict
                    continue;
                }
            }

            // If no conflict, insert the new interval and return
            times.add(insertPos, new int[]{start, end});
            return room;
        }


        return ""; // No room is available
    }

    private int findInsertPosition(List<int[]> intervals, int start, int end) {
        int low = 0;
        int high = intervals.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int[] current = intervals.get(mid);

            // If the current interval starts after 'end', search left
            if (current[0] >= end) {
                high = mid - 1;
            }
            // If the current interval ends before 'start', search right
            else if (current[1] <= start) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }
        return low;
    }
}
