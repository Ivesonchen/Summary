import java.util.*;
import java.math.*;

class Solution {
    public double findMedian(int[] nums) {
        int len = nums.length;

        if (len % 2 == 1) {
            return (double) search(nums, len / 2 + 1, Integer.MIN_VALUE, Integer.MAX_VALUE);
        } else {
            long first = search(nums, len / 2, Integer.MIN_VALUE, Integer.MAX_VALUE);
            long second = search(nums, len / 2 + 1, Integer.MIN_VALUE, Integer.MAX_VALUE);
            return (double) (first + second) / 2.0;
        }
    }

    // Binary search to find the k-th smallest element in the array. 
    private long search(int[] nums, int k, long left, long right) {
        if (left >= right) {
            return left;
        }

        long res = left;
        long mid = left + (right - left) / 2;
        int count = 0;

        // Count elements <= mid and track the maximum among them
        for (int num : nums) {
            if (num <= mid) {
                count++;
                res = Math.max(res, num);
            }
        }

        if (count == k) {
            return res;
        } else if (count < k) {
            return search(nums, k, Math.max(res + 1, mid + 1), right);
        } else {
            return search(nums, k, left, res);
        }
    }
}
