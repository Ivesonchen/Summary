import java.util.*;
import java.math.*;

class Solution {
    public int[] countWindowDistinct(int[] nums, int k) {
        int[] res = new int[nums.length - k + 1];
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < k - 1; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for (int i = k - 1, j = 0; i < nums.length; i++, j++) {
            int n = nums[i]; // Element to add to the window
            map.put(n, map.getOrDefault(n, 0) + 1);
            res[j] = map.size();

            int m = nums[j]; // Element to remove from the window
            map.put(m, map.get(m) - 1);
            if(map.get(m) == 0){
                map.remove(m);
            }
        }

        return res;
    }
}
