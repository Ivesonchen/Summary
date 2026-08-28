import java.util.*;
import java.math.*;

class Solution {
    public int maxTasks(int[][] tasks) {
        if (tasks == null || tasks.length == 0) {
            return 0;
        }
        
        // Sort tasks based on end time
        Arrays.sort(tasks, (a, b) -> Integer.compare(a[1], b[1]));
        
        int count = 1; 
        int endTime = tasks[0][1];
        
        // Iterate through sorted tasks and include non-overlapping ones
        for (int i = 1; i < tasks.length; i++) {
            if (tasks[i][0] >= endTime) {
                count++;
                endTime = tasks[i][1];
            }
        }
        
        return count;

     }
}
