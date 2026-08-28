import java.util.*;
import java.math.*;

class Solution {    
    // Memoization map to store results of subproblems in dfs recursion
    private Map<String, Boolean> memo = new HashMap<>();

    public boolean matchParanthesis(int i, int j, int width, String regex, String str) {
        // Ensure there is enough length in str to match the group
        if (i + width > str.length()) {
            return false;
        }
        for (int k = 0; k < width; k++) {
            // Check for mismatch: if current regex char is not '.' and does not equal str's char
            if (regex.charAt(j + k + 1) != '.' && regex.charAt(j + k + 1) != str.charAt(i + k)) {
                return false;
            }
        }
        return true;
    }

    public int getWidth(String regex, int start) {
        int i = start;
        // Move until a closing ')' is encountered
        while (regex.charAt(i) != ')') {
            i++;
        }
        return i - start;
    }

    public boolean dfs(int i, int j, String regex, String str) {
        String key = i + "," + j;
        if (memo.containsKey(key)) return memo.get(key);

        // Base case: both string and pattern have been fully matched
        if (i >= str.length() && j >= regex.length()) {
            return true;
        }
        // Pattern exhausted but string remains unmatched
        if (j >= regex.length()) {
            return false;
        }

        boolean result = false;
        if (regex.charAt(j) != '(') {
            boolean isMatch = i < str.length() && (str.charAt(i) == regex.charAt(j) || regex.charAt(j) == '.');

            if (j + 1 < regex.length() && regex.charAt(j + 1) == '*') {
                // Two possibilities:
                // 1. Skip the character and '*' in the pattern (zero occurrences).
                // 2. If there is a match, consume one character from str and try matching again.
                return dfs(i, j + 2, regex, str) || (isMatch && dfs(i + 1, j, regex, str));
            }

            if (isMatch) {
                return dfs(i + 1, j + 1, regex, str);
            }

        } else {
            int width = getWidth(regex, j + 1);
            if (width != 0) {
                // First try skipping the entire group along with any '*' following it.
                // Note: +3 accounts for '(' + group content + ')' and the '*' following it.
                if (dfs(i, j + width + 3, regex, str)) {
                    return true;
                }

                // Then try matching the expression
                boolean isParanthesisExpressionMatch = matchParanthesis(i, j, width, regex, str);
                if (isParanthesisExpressionMatch && dfs(i + width, j, regex, str)) {
                    return true;
                }
            } else {
                return dfs(i, j + 3, regex, str); // Skip "()"
            }
        }


        memo.put(key, result);
        return result;
    }

    public String[] regexPatternMatching(String regex, String[] arr) {
        String[] retArr = new String[arr.length];

        for (int i = 0; i < arr.length; i++) {
            memo.clear(); // Clear memo for each string
            if (dfs(0, 0, regex, arr[i])) {
                retArr[i] = "YES";
            } else {
                retArr[i] = "NO";
            }
        }

        return retArr;
    }
}
