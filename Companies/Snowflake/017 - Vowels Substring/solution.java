import java.util.*;
import java.math.*;

class Solution {
    public int vowelSubstring(String s) {
        // Define vowels and initialize dictionary to keep track of last seen positions.
        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));
        Map<Character, Integer> lastSeen = new HashMap<>();
        for (char v : vowels) {
            lastSeen.put(v, -1);
        }

        // lastInvalid records the index of the most recent non-vowel.
        int lastInvalid = -1;
        int result = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (vowels.contains(ch)) {
                lastSeen.put(ch, i);
                // Check if all vowels have been seen since the last invalid character.
                int minLast = Collections.min(lastSeen.values());
                if (minLast > lastInvalid) {
                    // The minimal last seen index among vowels determines the earliest start
                    // for a valid substring ending at position i.
                    result += (minLast - lastInvalid);
                }
            } else {
                lastInvalid = i;
            }
        }

        return result;
    }
}
