import java.util.*;
import java.math.*;

class Solution {
    public int getRedundantSubstrings(String word, int a, int b) {
        int n = word.length();
        int[] scores = new int[n];
        int[] prefixSum = new int[n + 1];
        Map<Integer, Integer> map = new HashMap<>();
        int count = 0;

        for (int i = 0; i < n; i++) {
            char c = word.charAt(i);
            if (isVowel(c)) {
                scores[i] = a;
            } else {
                scores[i] = b;
            }
        }

        // Calculate cumulative sum based on scores array
        for (int i = 1; i <= n; i++) {
            prefixSum[i] = prefixSum[i - 1] + scores[i - 1];
        }

        // Find redundant substrings using cumulative sums
        for (int i = 0; i <= n; i++) {
            int other = prefixSum[i] - i;
            if (map.containsKey(other)) {
                count += map.get(other);
            }
            map.put(other, map.getOrDefault(other, 0) + 1);
        }

        return count;
    }

    private boolean isVowel(char c) {
        return "aeiou".indexOf(c) != -1;
    }
}
