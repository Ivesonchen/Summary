import java.util.*;
import java.math.*;

class Solution {
    public int minOperations(String str) {
        int ops = 0;
        int n = str.length();
        for (int i = 1; i < n; i++) {
            if (str.charAt(i) == str.charAt(i - 1)) {
                ops++;
                i++;  // skip the next character so we don't double-count within the same run
            }
        }
        return ops;
    }
}
