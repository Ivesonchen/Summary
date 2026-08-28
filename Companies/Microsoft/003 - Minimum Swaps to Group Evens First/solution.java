import java.util.*;
import java.math.*;

class Solution {
    public int minSwapsToGroupEvens(int[] nums) {
        int n = nums.length;

        // Count number of evens
        int evenCount = 0;
        for (int num : nums) {
            if (num % 2 == 0) {
                evenCount = evenCount + 1;
            }
        }
        // Count mismatches in first evenCount elements (should be all even)
        int mismatch = 0;
        for (int i = 0; i < evenCount; i++) {
            if (nums[i] % 2 != 0) {
                mismatch = mismatch + 1;
            }
        }

        return mismatch;
    }
}
