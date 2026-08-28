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
                int closeIndex = findMatchingBrace(text, idx);
                String inner = text.substring(idx + 1, closeIndex);

                if (inner.contains(", plural,")) {
                    result.append(parsePlural(inner, map));
                } else {
                    result.append(map.get(inner));
                }

                idx = closeIndex + 1;
            } else {
                result.append(text.charAt(idx));
                idx = idx + 1;
            }
        }

        return result.toString();
    }

    private int findMatchingBrace(String text, int openIndex) {
        int depth = 0;
        for (int j = openIndex; j < text.length(); j++) {
            if (text.charAt(j) == '{') {
                depth = depth + 1;
            } else if (text.charAt(j) == '}') {
                depth = depth - 1;
                if (depth == 0) {
                    return j;
                }
            }
        }
        return -1;
    }

    private String parsePlural(String inner, Map<String, String> map) {
        int commaIndex = inner.indexOf(',');
        String varName = inner.substring(0, commaIndex).trim();
        String countValue = map.get(varName);
        int count = Integer.parseInt(countValue);

        int oneStart = inner.indexOf("one{");
        String oneContent = extractBracedContent(inner, oneStart + 3);

        int otherStart = inner.indexOf("other{");
        String otherContent = extractBracedContent(inner, otherStart + 5);

        String chosenForm = (count == 1) ? oneContent : otherContent;
        return chosenForm.replace("#", countValue);
    }

    private String extractBracedContent(String text, int openBraceIndex) {
        int closeIndex = findMatchingBrace(text, openBraceIndex);
        return text.substring(openBraceIndex + 1, closeIndex);
    }
}
