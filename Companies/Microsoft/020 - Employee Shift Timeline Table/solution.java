import java.util.*;

class Shift {
    String name;
    int startTime;
    int endTime;

    Shift(String name, int startTime, int endTime) {
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
    }
}

class Event {
    int time;
    String name;
    boolean isStart;

    Event(int time, String name, boolean isStart) {
        this.time = time;
        this.name = name;
        this.isStart = isStart;
    }
}

class Interval {
    int startTime;
    int endTime;
    Set<String> people;

    Interval(int startTime, int endTime, Set<String> people) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.people = people;
    }
}

public class Solution {

    public List<List<String>> processShifts(List<List<String>> schedules) {
        List<Shift> shifts = new ArrayList<>();
        for (List<String> row : schedules) {
            String name = row.get(0);
            int startTime = Integer.parseInt(row.get(1));
            int endTime = Integer.parseInt(row.get(2));
            shifts.add(new Shift(name, startTime, endTime));
        }

        // Preserve input name order
        List<String> nameOrderList = new ArrayList<>();
        Set<String> nameSet = new HashSet<>();
        for (Shift shift : shifts) {
            if (!nameSet.contains(shift.name)) {
                nameSet.add(shift.name);
                nameOrderList.add(shift.name);
            }
        }

        List<Event> events = new ArrayList<>();
        for (Shift shift : shifts) {
            events.add(new Event(shift.startTime, shift.name, true));
            events.add(new Event(shift.endTime, shift.name, false));
        }

        events.sort((a, b) -> {
            if (a.time != b.time)
                return Integer.compare(a.time, b.time);
            return Boolean.compare(!a.isStart, !b.isStart); // end events before start events
        });

        int prevTime = -1;
        Set<String> currentPeople = new HashSet<>();
        List<Interval> intervals = new ArrayList<>();

        for (Event event : events) {
            if (prevTime != -1 && prevTime != event.time) {
                intervals.add(new Interval(prevTime, event.time, new HashSet<>(currentPeople)));
            }

            if (event.isStart) {
                currentPeople.add(event.name);
            } else {
                currentPeople.remove(event.name);
            }

            prevTime = event.time;
        }

        List<List<String>> result = new ArrayList<>();
        for (Interval interval : intervals) {
            if (interval.people.isEmpty())
                continue;

            List<String> row = new ArrayList<>();
            row.add(String.valueOf(interval.startTime));
            row.add(String.valueOf(interval.endTime));
            for (String name : nameOrderList) {
                if (interval.people.contains(name)) {
                    row.add(name);
                }
            }
            result.add(row);
        }

        return result;
    }
}
