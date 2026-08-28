import java.util.*;
import java.math.*;

class Solution {
    public int calculateTotalWaitingTime(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int n = arr.length;
        int[] remainingTimes = new int[n];
        System.arraycopy(arr, 0, remainingTimes, 0, n);
        
        int[] completionTimes = new int[n];
        boolean[] isCompleted = new boolean[n];
        int completedTasks = 0;
        int currentTime = 0;
        
        while (completedTasks < n) {
            for (int i = 0; i < n; i++) {
                if (remainingTimes[i] > 0) {
                    // Process this task for one hour
                    currentTime++;
                    remainingTimes[i]--;
                    
                    // If task is completed now
                    if (remainingTimes[i] == 0) {
                        completionTimes[i] = currentTime;
                        completedTasks++;
                    }
                }
            }
        }
        
        // Calculate the total waiting time
        int totalWaitingTime = 0;
        for (int time : completionTimes) {
            totalWaitingTime += time;
        }
        
        return totalWaitingTime;
     }
}
