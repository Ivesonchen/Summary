import java.util.*;

class Solution {
    public String findBalancedNumbers(int[] p) {
        int n = p.length;
        int[] position = new int[n + 1];
        for (int i = 0; i < n; i++) {
            position[p[i]] = i;
        }

        StringBuilder answer = new StringBuilder();
        int minPos = n;
        int maxPos = -1;

        for (int k = 1; k <= n; k++) {
            int currentPos = position[k];
            minPos = Math.min(minPos, currentPos);
            maxPos = Math.max(maxPos, currentPos);

            if (maxPos - minPos + 1 == k) {
                answer.append('1');
            } else {
                answer.append('0');
            }
        }

        return answer.toString();
    }
}
