import java.util.*;
import java.math.*;

class Solution {
    public int daysToCompleteTasks(int[] intervals, int goal) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]); // [taskIdx, finishedDay]

        for (int i = 0; i < intervals.length; i++) {
            pq.offer(new int[]{i, 1});
        }
        int days = 1, finishedTasks = 0;

        while (finishedTasks < goal) {
            int[] pair = pq.poll();
            finishedTasks++;
            days = pair[1];
            int taskIdx = pair[0];

            // Push the same task back with its next available day (currentDay + interval)
            pq.offer(new int[]{taskIdx, days + intervals[taskIdx]});

        }

        return days;
    }
}
