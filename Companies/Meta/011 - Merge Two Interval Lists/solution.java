import java.util.*;
import java.math.*;

class Solution {
    public int[][] mergeLists(int[][] list1, int[][] list2) {
        int i = 0, j = 0;
        List<int[]> result = new ArrayList<>();

        // Process both lists until all elements are processed
        while (i < list1.length || j < list2.length) {
            int[] curr;

            // Determine which list to take the next interval from
            if (i == list1.length) {
                curr = list2[j];
                j++;
            } else if (j == list2.length) {
                curr = list1[i];
                i++;
            } else if (list1[i][0] < list2[j][0]) {
                curr = list1[i];
                i++;
            } else {
                curr = list2[j];
                j++;
            }

            // Merge the current interval with the last interval in the result if they overlap
            if (!result.isEmpty() && result.get(result.size() - 1)[1] >= curr[0]) {
                int[] lastMerged = result.get(result.size() - 1);
                lastMerged[1] = Math.max(lastMerged[1], curr[1]);
            } else {
                result.add(curr);
            }
        }

        return result.toArray(new int[result.size()][]);
    }

}
