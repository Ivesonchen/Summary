class Solution {
    int maxNum = 0;

    public int findMaxNumber(int[] digits) {
        // Start backtracking from index 0, with current number 0 and count 0
        backtrack(digits, 0, 0, 0);
        return maxNum;
    }

    private void backtrack(int[] digits, int index, int currentNum, int count) {
        // If we've selected between 1 and 3 digits, update maxNum
        if (count > 0 && count <= 3) {
            if (currentNum > maxNum) {
                maxNum = currentNum;
            }
        }

        // If we've selected 3 digits, we cannot select more
        if (count == 3) {
            return;
        }

        // Iterate through the remaining digits
        for (int i = index; i < digits.length; i++) {
            // Include the current digit and recurse
            int newNum = currentNum * 10 + digits[i];
            backtrack(digits, i + 1, newNum, count + 1);
        }
    }
}
