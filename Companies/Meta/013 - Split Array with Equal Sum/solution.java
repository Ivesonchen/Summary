import java.util.*;
import java.math.*;

class Solution {
    public int findSplitIndex(int[] array) {
        int totalSum = 0;
        for (int num : array) {
            totalSum += num;
        }
        if (totalSum % 2 != 0) return -1;

        int leftSum = 0;
        for (int i = 0; i < array.length; i++) {
            leftSum += array[i];
            if (leftSum == totalSum / 2) {
                return i;
            }
        }

        return -1;
    }
}
