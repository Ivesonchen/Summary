import java.util.*;
import java.math.*;

class TrieNode {
    Map<Character, TrieNode> children;
    String category; // null if not end of word, category if end of word

    public TrieNode() {
        children = new HashMap<>();
        category = null;
    }
}

class Solution {
    private TrieNode root;

    public String highlightPhrases(String review, String[][] mapping) {
        buildTrie(mapping);

        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < review.length()) {
            String match = findLongestMatch(review, i);
            if (match != null) {
                // Found a valid match, perform replacement
                TrieNode current = root;
                for (char c : match.toLowerCase().toCharArray()) {
                    current = current.children.get(c);
                }

                String category = current.category;
                result.append("[").append(category).append("]{").append(match).append("}");
                i += match.length();
            } else {
                // No match found, add current character
                result.append(review.charAt(i));
                i++;
            }
        }

        return result.toString();
    }

    private void buildTrie(String[][] mapping) {
        root = new TrieNode();

        for (String[] entry : mapping) {
            String key = entry[0];
            String category = entry[1];

            TrieNode current = root;
            for (char c : key.toLowerCase().toCharArray()) {
                if (!current.children.containsKey(c)) {
                    current.children.put(c, new TrieNode());
                }
                current = current.children.get(c);
            }
            current.category = category;
        }
    }

    private String findLongestMatch(String review, int start) {
        TrieNode current = root;
        String longestMatch = null;

        // Check if start position is at word boundary
        if (!(start == 0 || !Character.isLetterOrDigit(review.charAt(start - 1)))) {
            return null;
        }

        for (int i = start; i < review.length(); i++) {
            char c = Character.toLowerCase(review.charAt(i));

            if (!current.children.containsKey(c)) {
                break;
            }
            current = current.children.get(c);

            // Check if this is end of a word in trie and at word boundary
            if (current.category != null
                    && ((i + 1) == review.length() || !Character.isLetterOrDigit(review.charAt(i + 1)))) {
                longestMatch = review.substring(start, i + 1);
            }
        }

        return longestMatch;
    }
}
