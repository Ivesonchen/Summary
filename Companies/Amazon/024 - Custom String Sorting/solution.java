import java.util.*;
import java.math.*;

class Solution {
    public String[] prioritizedSorting(String customOrder, String[] words) {
        // Create a mapping for the order of each character
        Map<Character, Integer> orderMap = new HashMap<>();
        for (int i = 0; i < customOrder.length(); i++) {
            orderMap.put(customOrder.charAt(i), i);
        }

        // Sort the strings based on the custom order
        Arrays.sort(words, ((s1, s2) -> {
            for (int i = 0; i < Math.min(s1.length(), s2.length()); i++) {
                int pos1 = orderMap.getOrDefault(s1.charAt(i), -1);
                int pos2 = orderMap.getOrDefault(s2.charAt(i), -1);
                if (pos1 != pos2) {
                    return Integer.compare(pos1, pos2);
                }
            }
            return Integer.compare(s1.length(), s2.length());
        }));

        return words;
    }
}
