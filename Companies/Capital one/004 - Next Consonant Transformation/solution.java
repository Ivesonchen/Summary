import java.util.*;
import java.math.*;

class Solution {
    public String transformString(String s) {
        String consonants = "bcdfghjklmnpqrstvwxyz";
        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));

        // Build consonant -> next consonant map
        Map<Character, Character> nextCon = new HashMap<>();
        for (int i = 0; i < consonants.length(); i++) {
            char cur = consonants.charAt(i);
            char next = consonants.charAt((i + 1) % consonants.length());
            nextCon.put(cur, next);
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (vowels.contains(ch)) {
                sb.append(ch);
            } else {
                sb.append(nextCon.get(ch));
            }
        }

        return sb.toString();
    }
}
