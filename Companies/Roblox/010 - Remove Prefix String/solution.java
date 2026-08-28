import java.util.*;
import java.math.*;

class TrieNode {
    Map<Character, TrieNode> children = new HashMap<>();
    boolean isEnd = false;
}

class Solution {
    public List<String> removePrefix(List<String> words) {
        TrieNode root = new TrieNode();

        // Insert all words into Trie
        for (String word : words) {
            TrieNode curr = root;
            for (char c : word.toCharArray()) {
                if (!curr.children.containsKey(c)) {
                    curr.children.put(c, new TrieNode());
                }
                curr = curr.children.get(c);
            }
            curr.isEnd = true;
        }

        List<String> result = new ArrayList<>();

        // Check each word if it's a prefix of any other word
        for (String word : words) {
            TrieNode curr = root;
            for (char c : word.toCharArray()) {
                curr = curr.children.get(c);
            }
            if (curr.children.isEmpty()) {
                result.add(word);
            }
        }

        return result;
    }
}
