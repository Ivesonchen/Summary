import java.util.*;
import java.math.*;

class Solution {
    public String translate(String text, List<String> keys, List<String> values) {
        Map<String, String> map = new HashMap<>();
        for (int i = 0; i < keys.size(); i++) {
            map.put(keys.get(i), values.get(i));
        }

        StringBuilder result = new StringBuilder();
        int idx = 0;

        while (idx < text.length()) {
            if (text.charAt(idx) == '{') {
                int j = idx + 1;
                while (text.charAt(j) != '}') {
                    j = j + 1;
                }

                String varName = text.substring(idx + 1, j);
                result.append(map.get(varName));
                idx = j + 1;
            } else {
                result.append(text.charAt(idx));
                idx = idx + 1;
            }
        }

        return result.toString();

    }
}
