import java.util.*;
import java.math.*;

class Solution {
    public double jaccardSimilarity(String s1, String s2) {
        Set<String> set1 = new HashSet<>(Arrays.asList(s1.split(" ")));
        Set<String> set2 = new HashSet<>(Arrays.asList(s2.split(" ")));

        int intersectionCount = 0;

        // Count common words manually
        for (String word : set1) {
            if (set2.contains(word)) {
                intersectionCount++;
            }
        }

        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);

        if (union.isEmpty()) return 1.0;

        return Math.round((double) intersectionCount / union.size() * 100.0) / 100.0;
    }
}
