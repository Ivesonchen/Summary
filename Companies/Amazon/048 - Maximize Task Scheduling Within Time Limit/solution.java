import java.util.*;
import java.math.*;

public class Solution {
    public int[][] scheduleTasks(int n, int m, int[] tasks) {
        Arrays.sort(tasks);
        
        PriorityQueue<Slot> pq = new PriorityQueue<>((a, b) -> {
            if (a.nextAvailableTime == b.nextAvailableTime) {
                return a.machineId - b.machineId;
            }
            return a.nextAvailableTime - b.nextAvailableTime;
        });

        // Initialize all machine-slots
        for (int machineId = 0; machineId < n; machineId++) {
            for (int slotIndex = 0; slotIndex < m; slotIndex++) {
                pq.offer(new Slot(machineId, 0));
            }
        }

        List<int[]> schedule = new ArrayList<>();
        for (int duration : tasks) {
            Slot slot = pq.poll();

            // If we can fit the task before or at minute 60
            if (slot.nextAvailableTime + duration <= 60) {
                schedule.add(new int[]{slot.nextAvailableTime, slot.machineId});

                slot.nextAvailableTime += duration;
                pq.offer(slot);
            } else {
                break;
            }
        }
        
        int[][] result = new int[schedule.size()][2];
        for (int i = 0; i < schedule.size(); i++) {
            result[i] = schedule.get(i);
        }

        return result;
    }
}

class Slot {
    int machineId;
    int nextAvailableTime;

    public Slot(int machineId, int nextAvailableTime) {
        this.machineId = machineId;
        this.nextAvailableTime = nextAvailableTime;
    }
}
