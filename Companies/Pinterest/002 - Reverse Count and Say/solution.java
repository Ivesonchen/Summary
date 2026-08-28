import java.util.*;
import java.math.*;

class Solution {
    public List<String> findOriginals(String encoded) {
        List<String> results = new ArrayList<>();
        if (encoded == null || encoded.length() < 2) {
            return results;
        }

        backtrack(encoded, 0, new StringBuilder(), results);
        return results;
    }

    private void backtrack(String s, int index, StringBuilder builder, List<String> results) {
        if (index == s.length()) {
            results.add(builder.toString());
            return;
        }

        for (int countLen = 1; countLen <= 2; countLen++) {
            if (index + countLen >= s.length()) break;

            String countText = s.substring(index, index + countLen);
            if (countText.startsWith("0")) {
                continue;
            }

            int count = Integer.parseInt(countText);
            if (count < 1) {
                continue;
            }

            char digit = s.charAt(index + countLen);
            int prevLength = builder.length();
            for (int i = 0; i < count; i++) {
                builder.append(digit);
            }

            backtrack(s, index + countLen + 1, builder, results);

            builder.setLength(prevLength);
        }
    }
}
