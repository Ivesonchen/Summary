import java.util.*;

class Solution {
    public int getMinSteps(int[] current, int[] desired) {
        int n = current.length;

        Map<Integer, Integer> targetIndex = new HashMap<>();
        for (int i = 0; i < n; i++) {
            targetIndex.put(desired[i], i);
        }

        // Count the longest prefix of current whose positions in desired are strictly increasing.
        int matched = 0;
        int lastPos = -1;
        for (int i = 0; i < n; i++) {
            int pos = targetIndex.get(current[i]);
            if (pos > lastPos) {
                lastPos = pos;
                matched = matched + 1;
            } else {
                break;
            }
        }

        return n - matched;
    }
}
