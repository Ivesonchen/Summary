import java.util.*;

class Solution {
    public int finalIndex(int[] nums, int index, int x) {
        // Store all indices for each value in sorted order.
        Map<Integer, TreeSet<Integer>> valueToIndices = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            TreeSet<Integer> bucket = valueToIndices.get(nums[i]);
            if (bucket == null) {
                bucket = new TreeSet<>();
                valueToIndices.put(nums[i], bucket);
            }
            bucket.add(i);
        }

        int currentIndex = index;
        int currentHeight = nums[index];
        boolean goingLeft = true;

        while (true) {
            int target = currentHeight + 1;
            TreeSet<Integer> candidates = valueToIndices.get(target);
            if (candidates == null) {
                break;
            }

            // Pick the closest valid index in the current direction.
            Integer nextIndex;
            if (goingLeft) {
                nextIndex = candidates.lower(currentIndex);
            } else {
                nextIndex = candidates.higher(currentIndex);
            }
            
            if (nextIndex == null) {
                break;
            }

            currentIndex = nextIndex;

            // Update from the previous currentHeight
            currentHeight = currentHeight + x;
            goingLeft = !goingLeft;
        }

        return currentIndex;
    }
}
