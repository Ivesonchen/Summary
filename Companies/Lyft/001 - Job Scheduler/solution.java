import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> jobScheduler(List<List<String>> jobs) {
        List<List<String>> result = new ArrayList<>();
        // Heap for busy machines: each element is (finish_time, machine_id)
        PriorityQueue<int[]> busyHeap = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });
        // Heap for available machines: stores machine_id (ensuring smallest id comes out first)
        PriorityQueue<Integer> availableHeap = new PriorityQueue<>();
        // Counter for machine numbers
        int machineCount = 0;

        for (List<String> job : jobs) {
            String jobId = job.get(0);
            String startStr = job.get(1);
            String durationStr = job.get(2);

            // Convert start time (HHMM) to minutes
            int hour = Integer.parseInt(startStr.substring(0, 2));
            int minute = Integer.parseInt(startStr.substring(2));
            int startTime = hour * 60 + minute;

            int duration = Integer.parseInt(durationStr);
            int finishTime = startTime + duration;

            // Move machines from busy_heap to available_heap if they are now free.
            while (!busyHeap.isEmpty() && busyHeap.peek()[0] <= startTime) {
                int[] busy = busyHeap.poll();
                int mId = busy[1];
                availableHeap.offer(mId);
            }

            // If an available machine exists, choose the one with the lowest machine id.
            int mId;
            if (!availableHeap.isEmpty()) {
                mId = availableHeap.poll();
            } else {
                // Otherwise, allocate a new machine.
                machineCount++;
                mId = machineCount;
            }

            // Record the assignment.
            List<String> assignment = new ArrayList<>();
            assignment.add(jobId);
            assignment.add("M" + mId);
            result.add(assignment);
            // Add the machine back into the busy_heap with its updated finish time.
            busyHeap.offer(new int[]{finishTime, mId});
        }
        return result;
    }
}
