class Solution {
    public int findLargestSubsetSize(int[] arr) {
        int[] bitCount = new int[31];

        for (int num : arr) {
            for (int i = 0; i < 31; i++) {
                if ((num & (1 << i)) != 0) {
                    bitCount[i]++;
                }
            }
        }

        int maxSize = 0;
        for (int count : bitCount) {
            if (count > maxSize) {
                maxSize = count;
            }
        }

        return maxSize;
    }
}
