import java.util.*;
import java.math.*;

class Solution {
    public int searchIndex(String pattern, String str) {
        if (pattern.isEmpty() && str.isEmpty()) {
            return 0;
        }
        
        if (pattern.isEmpty() || str.isEmpty()) {
            return -1;
        }

        String[] strs = pattern.split("\\*");
        List<String> list = new ArrayList<>();
        for (String s : strs) {
            if (s.length() > 0) {
                list.add(s);
            }
        }

        int start = 0;
        int result = -1;

        for (int i = 0; i < list.size(); i++) {
            String substr = list.get(i);
            start = canFind(substr, start, str);
            if (start < 0) {
                return -1;
            }
            if (i == 0) {
                result = start;
            }
            start += 1; // For next substring, searching from next character
        }

        return pattern.charAt(0) == '*' ? 0 : result;
    }

    public int canFind(String substr, int start, String str) {
        return str.substring(start).indexOf(substr);
    }
}
