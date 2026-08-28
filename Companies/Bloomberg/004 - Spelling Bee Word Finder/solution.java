import java.util.*;
import java.math.*;

class Solution {
    public List<String> findWords(String requiredLetter, List<String> optionalLetters, List<String> dictionary) {
        Set<String> allowedLetters = new HashSet<>(optionalLetters);
        allowedLetters.add(requiredLetter);

        List<String> validWords = new ArrayList<>();
        for (String word : dictionary) {
            if (word.length() < 4) {
                continue;
            }

            if (!word.contains(requiredLetter)) {
                continue;
            }
            
            Set<String> wordLetters = new HashSet<>();
            for (char c : word.toCharArray()) {
                wordLetters.add(String.valueOf(c));
            }
            if (allowedLetters.containsAll(wordLetters)) {
                validWords.add(word);
            }
        }
        
        return validWords;
    }
}
