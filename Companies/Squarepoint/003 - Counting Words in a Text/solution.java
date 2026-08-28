import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> countWordsInText(String text) {
        Map<String, Integer> wordCount = new HashMap<>();

        for (String word : text.toLowerCase().split(" ")) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        Map<Integer, List<String>> freqGroups = new HashMap<>();

        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            String word = entry.getKey();
            Integer count = entry.getValue();
            freqGroups.computeIfAbsent(count, k -> new ArrayList<>()).add(word);
        }

        List<List<String>> result = new ArrayList<>();
        int totalWords = 0;

        List<Integer> sortedCounts = new ArrayList<>(freqGroups.keySet());
        sortedCounts.sort(Collections.reverseOrder());

        for (int count : sortedCounts) {
            List<String> words = freqGroups.get(count);
            Collections.sort(words);

            // A frequency group must be taken whole or skipped entirely.
            if (totalWords + words.size() > 3) {
                break;
            }

            for (String word : words) {
                result.add(Arrays.asList(word, String.valueOf(count)));
            }

            totalWords += words.size();

            if (totalWords == 3) {
                break;
            }
        }

        return result;
    }
}
