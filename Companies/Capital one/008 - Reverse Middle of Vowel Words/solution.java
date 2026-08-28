import java.util.*;
import java.math.*;

class Solution {
    public String[] reverseMiddleOfVowelWords(String[] text) {
        String[] result = new String[text.length];
        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));

        for (int i = 0; i < text.length; i++) {
            String word = text[i];
            char first = Character.toLowerCase(word.charAt(0));
            char last = Character.toLowerCase(word.charAt(word.length() - 1));

            if (vowels.contains(first) && vowels.contains(last) && word.length() > 2) {
                String middle = word.substring(1, word.length() - 1);
                StringBuilder reversed = new StringBuilder(middle).reverse();
                result[i] = word.charAt(0) + reversed.toString() + word.charAt(word.length() - 1);
            } else {
                result[i] = word;
            }
        }

        return result;

    }
}
