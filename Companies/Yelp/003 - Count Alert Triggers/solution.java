import java.util.*;
import java.math.*;

class Solution {
    public int countAlerts(List<Integer> errors, int threshold, int duration, double percent) {
        int alertCount = 0;
        int aboveThreshold = 0;

        // Initialize the first window
        for (int i = 0; i < duration; i++) {
            if (errors.get(i) > threshold) {
                aboveThreshold++;
            }
        }

        // Check if first window triggers alert
        if ((double) aboveThreshold / duration >= percent) {
            alertCount++;
        }

        // Slide the window
        for (int i = duration; i < errors.size(); i++) {
            if (errors.get(i - duration) > threshold) {
                aboveThreshold--;
            }

            if (errors.get(i) > threshold) {
                aboveThreshold++;
            }
            
            if ((double) aboveThreshold / duration >= percent) {
                alertCount++;
            }
        }

        return alertCount;
    }

}
