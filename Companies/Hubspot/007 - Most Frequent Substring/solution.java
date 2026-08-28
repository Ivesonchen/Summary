import java.util.*;
import java.math.*;

class Solution {    
    public String getMaxFrequentSubstring(String s, int n) {
        if (s == null) {
            return "";
        }

        int len = s.length();
        if (n <= 0 || n > len) {
            return "";
        }

        HashMap<String, Integer> frequencyMap = new HashMap<>();
        String ans = "";
        int maxCount = 0;
        int limit = len - n;

        // count all substrings of length n
        for (int i = 0; i <= limit; i++) {
            String sub = s.substring(i, i + n);
            Integer cur = frequencyMap.get(sub);
            if (cur == null) {
                frequencyMap.put(sub, 1);
                cur = 1;
            } else {
                int newVal = cur + 1;
                frequencyMap.put(sub, newVal);
                cur = newVal;
            }
            // update answer with frequency and lexicographic tie-break
            if (cur > maxCount) {
                maxCount = cur;
                ans = sub;
            } else if (cur == maxCount) {
                if (ans.isEmpty()) {
                    ans = sub;
                } else {
                    if (sub.compareTo(ans) < 0) {
                        ans = sub;
                    }
                }
            }
        }
        
        return ans;
    }
}
