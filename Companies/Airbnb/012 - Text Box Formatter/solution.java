import java.util.*;
import java.math.*;

class Solution {
    private String repeat(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }

    public List<String> formatBox(List<String> sentences) {
        int maxLen = 0;
        for (String s : sentences)
            maxLen = Math.max(maxLen, s.length());

        String border = "+" + repeat("-", maxLen) + "+";
        List<String> res = new ArrayList<>();
        res.add(border);

        for (String s : sentences) {
            String line = "|" + s + repeat(" ", maxLen - s.length()) + "|";
            res.add(line);
            res.add(border);
        }
        return res;
    }
}
