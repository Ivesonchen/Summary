import java.util.*;
import java.math.*;

class Solution {

    int timeToMinutes(String timeStr) {
        String[] parts = timeStr.split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);
        return hours * 60 + minutes;
    }

    String minutesToTime(int minutes) {
        int hours = minutes / 60;
        int mins = minutes % 60;
        return String.format("%02d:%02d", hours, mins);
    }

    public String findEarliestSlot(String[] events, int k) {
        
        if (events == null || events.length == 0) {
            return k <= 1440 ? "00:00" : "-1";  // 1440 mins = 24 hours
        }
        
        // Extract and convert all busy intervals to minutes
        List<int[]> busyIntervals = new ArrayList<>();
        for (String event : events) {
            String[] parts = event.split("\\s+");
            int startTime = timeToMinutes(parts[2]);
            int endTime = timeToMinutes(parts[3]);
            busyIntervals.add(new int[]{startTime, endTime});
        }
        
        busyIntervals.sort(Comparator.comparingInt(a -> a[0]));
        
        // Merge overlapping or adjacent intervals
        List<int[]> mergedIntervals = new ArrayList<>();
        int currentStart = busyIntervals.get(0)[0];
        int currentEnd = busyIntervals.get(0)[1];
        for (int i = 1; i < busyIntervals.size(); i++) {
            int nextStart = busyIntervals.get(i)[0];
            int nextEnd = busyIntervals.get(i)[1];
            if (nextStart <= currentEnd + 1) {
                currentEnd = Math.max(currentEnd, nextEnd);
            } else {
                mergedIntervals.add(new int[]{currentStart, currentEnd});
                currentStart = nextStart;
                currentEnd = nextEnd;
            }
        }
        mergedIntervals.add(new int[]{currentStart, currentEnd});
        
        if (mergedIntervals.get(0)[0] >= k) {
            return "00:00";
        }
        
        // Check gaps between merged intervals
        for (int i = 1; i < mergedIntervals.size(); i++) {
            int prevEnd = mergedIntervals.get(i - 1)[1];
            currentStart = mergedIntervals.get(i)[0];
            int freeDuration = currentStart - prevEnd - 1;
            if (freeDuration >= k) {
                return minutesToTime(prevEnd + 1);
            }
        }
        
        // Check if there's enough time at the end of the day
        int lastEnd = mergedIntervals.get(mergedIntervals.size() - 1)[1];
        if (1439 - lastEnd >= k) {
            return minutesToTime(lastEnd + 1);
        }
        
        return "";
    }
}
