import java.util.*;
import java.math.*;

class Solution {
    public int minimumBoardLength(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        int left = 1;
        int right = arr[n - 1] - arr[0];
        int result = right;

        // Binary search for the minimum length of the boards
        while (left <= right) {
            int mid = (left + right) / 2;
            if (canCoverWithTwoBoards(arr, mid)) {
                result = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return result;
    }

    // Helper function to check if we can cover all holes with two boards of length l
    private boolean canCoverWithTwoBoards(int[] arr, int l) {
        int n = arr.length;
        int boardsUsed = 0;
        int i = 0;

        while (i < n && boardsUsed < 2) {
            boardsUsed++;
            int start = arr[i];
            // Place a board starting at arr[i] and extending to arr[i] + l
            while (i < n && arr[i] <= start + l) {
                i++;
            }
        }

        return i == n;
    }
}
