import java.util.*;

class Solution {
    public int makeArrayBitonic(int[] arr) {
        int totalSum = 0;
        for (int num : arr) {
            totalSum += num;
        }

        // Forward pass to clip the array
        int maxAllowed = 0;
        for (int i = 0; i < arr.length; i++) {
            maxAllowed++;
            if (arr[i] > maxAllowed) {
                arr[i] = maxAllowed; // Clip to the max allowed value
            } else {
                maxAllowed = arr[i]; // Update max allowed to the current value
            }
        }

        // Backward pass to clip the array in reverse
        maxAllowed = 0;
        for (int i = arr.length - 1; i >= 0; i--) {
            maxAllowed++;
            if (arr[i] > maxAllowed) {
                arr[i] = maxAllowed; // Clip to the max allowed value
            } else {
                maxAllowed = arr[i]; // Update max allowed to the current value
            }
        }

        // Find the maximum value in the processed array
        int peakValue = 0;
        for (int num : arr) {
            if (num > peakValue) {
                peakValue = num;
            }
        }

        // Return the minimum number of operations required
        return totalSum - (peakValue * peakValue);
    }
}
