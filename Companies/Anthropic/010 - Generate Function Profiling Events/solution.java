import java.util.*;
import java.math.*;

class Solution {
    public List<String> stackEvents(List<String> samples) {
        List<String> events = new ArrayList<>();
        List<String> prevStack = new ArrayList<>();

        for (String sample : samples) {
            String[] parts = sample.split(":", 2);
            String time = parts[0];
            String stackTrace = parts.length > 1 ? parts[1] : "";

            List<String> currStack = new ArrayList<>();
            if (!stackTrace.isEmpty()) {
                String[] frames = stackTrace.split("->");
                for (String frame : frames) {
                    currStack.add(frame);
                }
            }

            // Find common prefix length
            int len = 0;
            while (len < prevStack.size() && len < currStack.size()
                    && prevStack.get(len).equals(currStack.get(len))) {
                len++;
            }

            // Generate end events for functions that disappeared
            for (int i = prevStack.size() - 1; i >= len; i--) {
                events.add("end:" + time + ":" + prevStack.get(i));
            }

            // Generate start events for new functions
            for (int i = len; i < currStack.size(); i++) {
                events.add("start:" + time + ":" + currStack.get(i));
            }

            prevStack = currStack;
        }

        return events;
    }
}
