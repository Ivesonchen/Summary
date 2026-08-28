import java.util.*;
import java.math.*;

class Solution {
    public List<Boolean> patternMatch(String pattern, List<String> words) {
        List<Boolean> result = new ArrayList<>();
        for (String word : words) {
            result.add(isMatch(pattern, word));
        }
        return result;
    }

    private boolean isMatch(String pattern, String word) {
        if (pattern.length() != word.length()) {
            return false;
        }

        Map<Character, Character> pToW = new HashMap<>();
        Map<Character, Character> wToP = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            char pChar = pattern.charAt(i);
            char wChar = word.charAt(i);

            // Check existing mapping from pattern to word
            if (pToW.containsKey(pChar)) {
                if (pToW.get(pChar) != wChar) {
                    return false;
                }
            } else {
                pToW.put(pChar, wChar);
            }

            // Check existing mapping from word to pattern
            if (wToP.containsKey(wChar)) {
                if (wToP.get(wChar) != pChar) {
                    return false;
                }
            } else {
                wToP.put(wChar, pChar);
            }
        }

        return true;
    }
}
