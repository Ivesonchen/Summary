import java.util.*;
import java.math.*;

class Solution {
    public List<String> calculateTaskTimes(String[][] logs) {
        Map<String, Integer> totalTimePerTask = new HashMap<>();
        Stack<String> stack = new Stack<>();
        int lastTimestamp = 0;

        // Sort logs by timestamp
        Arrays.sort(logs, (a, b) -> {
            int t1 = Integer.parseInt(a[2]);
            int t2 = Integer.parseInt(b[2]);
            return Integer.compare(t1, t2);
        });

        for (String[] log : logs) {
            String taskName = log[0];
            String action = log[1];
            int timestamp = Integer.parseInt(log[2]);

            if (action.equals("enter")) {
                if (!stack.isEmpty()) {
                    String task = stack.peek();
                    int duration = timestamp - lastTimestamp;
                    totalTimePerTask.put(task, totalTimePerTask.getOrDefault(task, 0) + duration);
                }
                stack.push(taskName);
                lastTimestamp = timestamp;
            } else if (action.equals("exit")) {
                if (!stack.isEmpty()) {
                    String task = stack.pop();
                    int duration = timestamp - lastTimestamp;
                    totalTimePerTask.put(task, totalTimePerTask.getOrDefault(task, 0) + duration);
                    lastTimestamp = timestamp;
                }
            }
        }

        // Prepare the result
        List<String> result = new ArrayList<>();
        List<String> taskNames = new ArrayList<>(totalTimePerTask.keySet());
        Collections.sort(taskNames);

        for (String task : taskNames) {
            int time = totalTimePerTask.get(task);
            result.add(task + ": " + time);
        }

        return result;
    }
}
