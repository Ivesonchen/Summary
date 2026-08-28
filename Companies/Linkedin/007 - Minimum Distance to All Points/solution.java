import java.util.*;
import java.math.*;

class Solution {
    public int[] findMinDistancePoint(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new int[] {0, 0};
        }

        int n = nums.length;
        int medianIndex = n / 2; // For odd n, this is the median; for even n, either median works

        // Use Quickselect to find the median
        int minPoint = quickSelect(nums, 0, n - 1, medianIndex);

        // Calculate total distance
        int totalDistance = 0;
        for (int num : nums) {
            totalDistance += Math.abs(minPoint - num);
        }

        return new int[] {minPoint, totalDistance};
    }

    private int quickSelect(int[] nums, int left, int right, int k) {
        if (left == right) {
            return nums[left];
        }

        int pivotIndex = partition(nums, left, right);

        if (k == pivotIndex) {
            return nums[k];
        } else if (k < pivotIndex) {
            return quickSelect(nums, left, pivotIndex - 1, k);
        } else {
            return quickSelect(nums, pivotIndex + 1, right, k);
        }
    }

    private int partition(int[] nums, int left, int right) {
        // Choose the rightmost element as pivot
        int pivot = nums[right];
        int i = left - 1;

        for (int j = left; j < right; j++) {
            if (nums[j] <= pivot) {
                i++;
                swap(nums, i, j);
            }
        }

        swap(nums, i + 1, right);
        return i + 1;
    }
    
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
