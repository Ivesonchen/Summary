import java.util.*;
import java.math.*;

class Solution {
    public List<String> getAllIntervals(String start, String end) {
        // Map days to their corresponding order in the week
        Map<String, Integer> dayMap = new HashMap<>();
        dayMap.put("Mon", 0);
        dayMap.put("Tue", 1);
        dayMap.put("Wed", 2);
        dayMap.put("Thu", 3);
        dayMap.put("Fri", 4);
        dayMap.put("Sat", 5);
        dayMap.put("Sun", 6);

        int totalWeekMinutes = 7 * 24 * 60;

        // Convert start and end datetime to total minutes since week start
        int startMinutes = convertToMinutes(start, dayMap);
        int endMinutes = convertToMinutes(end, dayMap);

        List<String> result = new ArrayList<>();

        // Calculate the difference considering the week cycle
        int current = (startMinutes + 1) % totalWeekMinutes;
        while (current != (endMinutes + 1) % totalWeekMinutes) {
            if (isInterval(startMinutes, current)) {
                result.add(convertToTimeString(current));
            }
            if (current == endMinutes) {
                break;
            }
            current = (current + 1) % totalWeekMinutes;
        }

        return result;
    }

    private boolean isInterval(int start, int current) {
        int diff = current - start;
        if (diff < 0) {
            diff += 7 * 24 * 60;
        }
        return diff % 5 == 0;
    }

    private int convertToMinutes(String datetime, Map<String, Integer> dayMap) {
        String[] parts = datetime.split(" ");
        String day = parts[0];
        String time = parts[1];
        String period = parts[2];

        String[] timeParts = time.split(":");
        int hour = Integer.parseInt(timeParts[0]);
        int minute = Integer.parseInt(timeParts[1]);

        if (period.equals("PM") && hour != 12) {
            hour += 12;
        }
        if (period.equals("AM") && hour == 12) {
            hour = 0;
        }

        return dayMap.get(day) * 24 * 60 + hour * 60 + minute;
    }

    private String convertToTimeString(int totalMinutes) {
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        int dayIndex = totalMinutes / (24 * 60) % 7;
        int minutesInDay = totalMinutes % (24 * 60);
        int hour = minutesInDay / 60;
        int minute = minutesInDay % 60;

        String period = "AM";
        if (hour >= 12) {
            period = "PM";
            if (hour > 12) {
                hour -= 12;
            }
        }
        if (hour == 0) {
            hour = 12;
        }

        return String.format("%s %02d:%02d %s", days[dayIndex], hour, minute, period);
    }
}
