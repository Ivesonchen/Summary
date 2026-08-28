import java.util.*;
import java.math.*;

public class Solution {

        public List<String> t9WordMatching(String[] words, String phone) {
        // Create character to digit mapping (inverted from digit to letters)
        Map<Character, Character> charMap = new HashMap<>();
        charMap.put('a', '2');
        charMap.put('b', '2');
        charMap.put('c', '2');
        charMap.put('d', '3');
        charMap.put('e', '3');
        charMap.put('f', '3');
        charMap.put('g', '4');
        charMap.put('h', '4');
        charMap.put('i', '4');
        charMap.put('j', '5');
        charMap.put('k', '5');
        charMap.put('l', '5');
        charMap.put('m', '6');
        charMap.put('n', '6');
        charMap.put('o', '6');
        charMap.put('p', '7');
        charMap.put('q', '7');
        charMap.put('r', '7');
        charMap.put('s', '7');
        charMap.put('t', '8');
        charMap.put('u', '8');
        charMap.put('v', '8');
        charMap.put('w', '9');
        charMap.put('x', '9');
        charMap.put('y', '9');
        charMap.put('z', '9');
        charMap.put(' ', '0');

        // Create inverted index: digit sequence -> list of words
        Map<String, List<String>> idxMap = new HashMap<>();

        for (String word : words) {
            String digits = toDigits(word, charMap);
            if (!idxMap.containsKey(digits)) {
                idxMap.put(digits, new ArrayList<>());
            }
            idxMap.get(digits).add(word);
        }

        String phoneStr = skipOnes(phone);

        return idxMap.getOrDefault(phoneStr, new ArrayList<>());
    }

    // Convert a word to its T9 digit sequence
    private String toDigits(String word, Map<Character, Character> charMap) {
        StringBuilder result = new StringBuilder();
        for (char c : word.toCharArray()) {
            Character digitChar = charMap.get(c);
            if (digitChar != null) {
                result.append(digitChar);
            }
        }
        return result.toString();
    }

    // Remove all '1' digits from phone number since they don't map to any letters
    private String skipOnes(String phone) {
        StringBuilder result = new StringBuilder();
        for (char c : phone.toCharArray()) {
            if (c != '1') {
                result.append(c);
            }
        }
        return result.toString();
    }
}
