import java.util.*;

class Solution {
    public List<Integer> detectAbuse(
            String[] comments,
            List<String> abuseWords,
            List<String> transformMapKey,
            List<List<String>> transformMapVals) {

        // Build transformation map
        Map<Character, List<Character>> transformMap = buildTransformMap(transformMapKey, transformMapVals);

        // Insert all abuse words into the trie
        Trie trie = new Trie();
        for (String word : abuseWords) {
            trie.insert(word.toLowerCase());
        }

        List<Integer> result = new ArrayList<>();

        // Check each comment
        for (int index = 0; index < comments.length; index++) {
            String comment = comments[index].toLowerCase();
            if (containsAbuse(comment, trie, transformMap)) {
                result.add(index);
            }
        }

        return result;
    }

    private Map<Character, List<Character>> buildTransformMap(List<String> keys, List<List<String>> vals) {
        Map<Character, List<Character>> map = new HashMap<>();
        for (int i = 0; i < keys.size(); i++) {
            String keyStr = keys.get(i).toLowerCase();
            if (keyStr.isEmpty()) continue;
            char keyChar = keyStr.charAt(0);

            map.putIfAbsent(keyChar, new ArrayList<>());

            for (String mapped : vals.get(i)) {
                if (!mapped.isEmpty()) {
                    map.get(keyChar).add(mapped.toLowerCase().charAt(0));
                }
            }
        }
        return map;
    }

    private boolean containsAbuse(String comment, Trie trie, Map<Character, List<Character>> transformMap) {
        int n = comment.length();
        for (int i = 0; i < n; i++) {
            if (trie.matchesFrom(comment, i, transformMap)) {
                return true;
            }
        }
        return false;
    }
}

// Classic Trie
class Trie {

    static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        boolean isEnd = false;
    }

    private final TrieNode root = new TrieNode();

    // Insert an abuse word into the trie
    public void insert(String word) {
        TrieNode node = root;
        for (char ch : word.toCharArray()) {
            node = node.children.computeIfAbsent(ch, k -> new TrieNode());
        }
        node.isEnd = true;
    }

    public boolean matchesFrom(String text, int start, Map<Character, List<Character>> transformMap) {
        return dfs(text, start, root, transformMap);
    }

    private boolean dfs(String text, int pos, TrieNode node, Map<Character, List<Character>> transformMap) {
        if (node.isEnd) return true;
        if (pos >= text.length()) return false;

        char c = text.charAt(pos);
        List<Character> candidates = new ArrayList<>();

        // Add transformations if available
        if (transformMap.containsKey(c)) {
            candidates.addAll(transformMap.get(c));
        }

        // If it's already a letter, add itself
        if (Character.isLetter(c)) {
            candidates.add(c);
        }

        for (char realChar : candidates) {
            if (node.children.containsKey(realChar)) {
                if (dfs(text, pos + 1, node.children.get(realChar), transformMap)) {
                    return true;
                }
            }
        }

        return false;
    }
}
