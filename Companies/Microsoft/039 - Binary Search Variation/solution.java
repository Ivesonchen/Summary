import java.util.*;
import java.math.*;

class Solution {
    public int binarySearch(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (array[mid] == target) {
                right = mid - 1;
            } else if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        // 1) If `left` is in range and is exactly the target:
        if (left < array.length && array[left] == target) {
            return left; 
        }
        
        // 2) Otherwise, `right` is our candidate for the largest <= target
        if (right >= 0) {
            return right;
        }
        
        // 3) If `right` is < 0, then every element in nums is > target => no valid "closest under"
        return -1;
    }
}
