import java.util.*;
import java.math.*;

class Solution {
    public List<String> formatNewspaper(List<List<String>> paragraphs, List<String> aligns, int width) {
        List<String> result = new ArrayList<>();
        String border = "*".repeat(width + 2);

        result.add(border);

        for (int i = 0; i < paragraphs.size(); i++) {
            List<String> words = paragraphs.get(i);
            String align = aligns.get(i);
            List<String> lines = packLines(words, width);

            for (String line : lines) {
                int padding = width - line.length();
                String content;
                if (align.equals("LEFT")) {
                    content = line + " ".repeat(padding);
                } else {
                    content = " ".repeat(padding) + line;
                }
                result.add("*" + content + "*");
            }
        }

        result.add(border);
        return result;
    }

    private List<String> packLines(List<String> words, int width) {
        List<String> lines = new ArrayList<>();
        int start = 0;

        while (start < words.size()) {
            int lineLen = words.get(start).length();
            int end = start + 1;

            while (end < words.size()) {
                int nextLen = lineLen + 1 + words.get(end).length();
                if (nextLen > width) {
                    break;
                }
                lineLen = nextLen;
                end = end + 1;
            }

            StringBuilder sb = new StringBuilder();
            for (int i = start; i < end; i++) {
                if (i > start) {
                    sb.append(" ");
                }
                sb.append(words.get(i));
            }
            lines.add(sb.toString());
            start = end;
        }

        return lines;
    }
}
