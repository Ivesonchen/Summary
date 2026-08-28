import java.util.*;
import java.math.*;

class Solution {
    public int maxConsecutiveOnServers(String serverStates, int k) {
        int maxConsecutiveOnes = 0;
        int left = 0;
        int groupCount = 0; // Counts independent groups of '0's in the current window

        for (int right = 0; right < serverStates.length(); right++) {
            char currentChar = serverStates.charAt(right);

            // If no flips are allowed, reset the window each time a '0' is encountered.
            if (k == 0) {
                if (currentChar == '0') {
                    left = right + 1;
                }
            } else {
                // For k > 0, detect the start of a new group of zeros
                if (currentChar == '0' && (right == 0 || serverStates.charAt(right - 1) == '1')) {
                    groupCount++;
                }
                // If the number of zero groups exceeds k, shrink the window
                while (groupCount > k) {
                    if (serverStates.charAt(left) == '0' && (left == 0 || serverStates.charAt(left - 1) == '1')) {
                        groupCount--;
                    }
                    left++;
                }
            }
            // Update the maximum length for the current window
            maxConsecutiveOnes = Math.max(maxConsecutiveOnes, right - left + 1);
        }
        return maxConsecutiveOnes;
    }
}
