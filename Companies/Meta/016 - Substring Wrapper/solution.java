import java.util.*;
import java.math.*;

class Solution {
    public String wrapSubstrings(String s, List<String> elements) {
        Set<String> elementSet = new HashSet<>(elements);

        String[] words = s.split(" ");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            boolean matched = false; // Track if a match is found
            for (int i = 0; i < word.length(); i++) {
                for (int j = i + 1; j <= word.length(); j++) {
                    String substring = word.substring(i, j);
                    if (elementSet.contains(substring)) {
                        result.append(word, 0, i)
                                .append("[")
                                .append(substring)
                                .append("]")
                                .append(word.substring(j));
                        
                        matched = true;
                        break;
                    }
                }
                if (matched) break;
            }
            if (!matched) result.append(word); // If no match, append the original word
            result.append(" "); // Add a space after the word
        }

        return result.toString().trim();
    }
}
