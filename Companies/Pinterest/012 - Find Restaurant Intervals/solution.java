import java.util.*;
import java.math.*;

class Event {
    int time, delta;

    Event(int time, int delta) {
        this.time = time;
        this.delta = delta;
    }
}

class Solution {
    public List<List<String>> getAvailableIntervals(String open, String close, int capacity, List<List<String>> reservations) {
        int openMin = parseTime(open);
        int closeMin = parseTime(close);

        // Build events for reservation starts (+seats) and ends (-seats)
        List<Event> events = new ArrayList<>();
        for (List<String> r : reservations) {
            int start = parseTime(r.get(0));
            int end = parseTime(r.get(1));
            int seats = Integer.parseInt(r.get(2));
            events.add(new Event(start, seats));
            events.add(new Event(end, -seats));
        }

        // Sort events by time; frees (-delta) before occupies (+delta) at same time
        Collections.sort(events, (e1, e2) -> e1.time != e2.time ? e1.time - e2.time : e1.delta - e2.delta);

        // Collect all boundary times and sort them
        Set<Integer> timeSet = new HashSet<>();
        timeSet.add(openMin);
        timeSet.add(closeMin);
        for (Event e : events) {
            timeSet.add(e.time);
        }
        List<Integer> times = new ArrayList<>(timeSet);
        Collections.sort(times);

        List<List<String>> result = new ArrayList<>();
        int occupancy = 0;
        int idx = 0;

        // Sweep through each interval between consecutive time points
        for (int i = 0; i < times.size() - 1; i++) {
            int t = times.get(i);
            // Process all events occurring at current time
            while (idx < events.size() && events.get(idx).time == t) {
                occupancy += events.get(idx).delta;
                idx++;
            }
            int available = capacity - occupancy;
            int next = times.get(i + 1);
            if (t < next) {
                result.add(Arrays.asList(formatTime(t), formatTime(next), String.valueOf(available)));
            }
        }
        return result;
    }

    private int parseTime(String time) {
        String[] parts = time.split(":");
        return Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
    }

    private String formatTime(int minutes) {
        int h = minutes / 60;
        int m = minutes % 60;
        return String.format("%02d:%02d", h, m);
    }
}
