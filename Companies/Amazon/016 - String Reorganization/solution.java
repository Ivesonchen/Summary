import java.util.*;

public class Solution {
    public List<String> reorganizeString(String s) {
        int n = s.length();
        if (n == 0) return Collections.emptyList();

        // Early impossibility check
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        for (int f : freq) {
            if (f > (n + 1) / 2) {
                return Collections.emptyList();
            }
        }

        // Prepare for backtracking
        char[] chars = s.toCharArray();
        Arrays.sort(chars);

        boolean[] used = new boolean[n];
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();

        backtrack(chars, used, current, result);
        return result;
    }

    private void backtrack(char[] chars, boolean[] used, StringBuilder current, List<String> result) {
        if (current.length() == chars.length) {
            result.add(current.toString());
            return;
        }

        for (int i = 0; i < chars.length; i++) {
            if (used[i]) continue;
            // Skip duplicates at this level
            if (i > 0 && chars[i] == chars[i - 1] && !used[i - 1]) continue;
            // Prevent adjacent identical characters
            if (current.length() > 0 && current.charAt(current.length() - 1) == chars[i]) continue;

            used[i] = true;
            current.append(chars[i]);

            backtrack(chars, used, current, result);

            current.deleteCharAt(current.length() - 1);
            used[i] = false;
        }
    }
}
