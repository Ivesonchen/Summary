class Solution {
    public boolean isPermutation(int[] nums) {
        int n = nums.length;
        int i = 0;

        while (i < n) {
            int x = nums[i];

            if (x == i) {
                i++;
            } else if (x < 0 || x >= n) {
                return false;
            } else if (nums[x] == x) {
                return false;
            } else {
                int temp = nums[i];
                nums[i] = nums[x];
                nums[x] = temp;
            }
        }

        return true;
    }
}
