class Solution {
    public int matchCyclicShift(int[] nums) {
        int n = nums.length;

        for (int t = 0; t < n; t++) {
            boolean isMatch = true;
            for (int i = 0; i < n; i++) {
                int newPosition = (i + t) % n;
                int expectedValue = n - newPosition;
                if (nums[i] != expectedValue) {
                    isMatch = false;
                    break;
                }
            }
            if (isMatch) {
                return t;
            }
        }

        return -1;
    }
}
