import java.util.*;
import java.math.*;
import java.util.regex.*;

class Solution {
    public List<List<String>> top10FrequentWords(String s) {
        // Extract words using regex - only English letters
        Matcher matcher = Pattern.compile("[a-zA-Z]+").matcher(s);
        List<String> words = new ArrayList<>();
        while (matcher.find()) {
            words.add(matcher.group().toLowerCase());
        }

        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        // Build a min heap for top 10
        PriorityQueue<Map.Entry<String, Integer>> topk = new PriorityQueue<>(
            10,
            (a, b) -> a.getValue().equals(b.getValue())
                ? a.getKey().compareTo(b.getKey())
                : Integer.compare(b.getValue(), a.getValue())
        );

        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            topk.offer(entry);
        }

        List<Map.Entry<String, Integer>> sorted = new ArrayList<>();
        int count = 0;
        while (!topk.isEmpty() && count < 10) {
            sorted.add(topk.poll());
            count++;
        }

        // Sort lexicographically if counts are equal
        sorted.sort((a, b) -> {
            int cmp = Integer.compare(b.getValue(), a.getValue());
            return cmp != 0 ? cmp : a.getKey().compareTo(b.getKey());
        });

        List<List<String>> result = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : sorted) {
            result.add(Arrays.asList(entry.getKey(), String.valueOf(entry.getValue())));
        }
        return result;
    }
}
