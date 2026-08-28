import java.util.*;
import java.math.*;

class Solution {
    public List<String> splitByBigram(String text, List<String> dictionary) {
        Set<String> bigramSet = new HashSet<>(dictionary);
        List<String> result = new ArrayList<>();

        String[] words = text.split(" ");
        int i = 0;

        while (i < words.length) {
            // Check if a valid bigram starts at current position
            if (i + 1 < words.length) {
                String bigram = words[i] + " " + words[i + 1];
                if (bigramSet.contains(bigram)) {
                    result.add(bigram);
                    i += 2; // Skip the next word as it's part of the bigram
                    continue;
                }
            }
            result.add(words[i]);
            i++;
        }

        return result;
    }
}
