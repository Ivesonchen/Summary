import java.util.*;
import java.math.*;

class Task {
    String name;
    int deadline;
    int profit;

    public Task(String name, int deadline, int profit) {
        this.name = name;
        this.deadline = deadline;
        this.profit = profit;
    }
}


class Solution {
    public List<String> maximumRewards(String[][] tasks) {
        int n = tasks.length;
        if (n == 0)
            return new ArrayList<>();

        List<Task> taskList = new ArrayList<>();
        int maxDeadline = 0;

        for (String[] task : tasks) {
            String name = task[0];
            int deadline = Integer.parseInt(task[1]);
            int profit = Integer.parseInt(task[2]);
            taskList.add(new Task(name, deadline, profit));
            maxDeadline = Math.max(maxDeadline, deadline);
        }

        Collections.sort(taskList, (a, b) -> b.profit - a.profit);

        // Track which time slots are occupied and what task is scheduled
        String[] schedule = new String[maxDeadline + 1]; // 1-indexed
        boolean[] occupied = new boolean[maxDeadline + 1]; // 1-indexed

        // For each task, schedule as late as possible within its deadline
        for (Task task : taskList) {
            for (int time = task.deadline; time >= 1; time--) {
                if (!occupied[time]) {
                    occupied[time] = true;
                    schedule[time] = task.name;
                    break;
                }
            }
        }

        List<String> result = new ArrayList<>();
        for (int time = 1; time <= maxDeadline; time++) {
            if (schedule[time] != null) {
                result.add(schedule[time]);
            }
        }

        return result;
    }
}
