import java.util.*;

class KVStore {
    private Map<String, Integer> map;
    private TrieNode root;

    private static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        Integer value = null; // holds value if this node marks end of a key
    }

    public KVStore() {
        // fast exact-key lookups
        map = new HashMap<>();
        // trie for prefix-based searches
        root = new TrieNode();
    }

    public void set(String key, int value) {
        if (map.containsKey(key)) {
            throw new RuntimeException("Key '" + key + "' already exists.");
        }
        map.put(key, value);
        insertTrie(key, value);
    }

    public int get(String key) {
        return map.getOrDefault(key, -1);
    }

    public void update(String key, int value) {
        if (!map.containsKey(key)) {
            throw new RuntimeException("Key '" + key + "' not found.");
        }
        map.put(key, value);
        TrieNode node = findNode(key);
        node.value = value;
    }

    public void deleteKey(String key) {
        if (!map.containsKey(key)) {
            return;
        }
        map.remove(key);
        TrieNode node = findNode(key);
        if (node != null) {
            node.value = null; // logical deletion in trie
        }
    }

    public List<Integer> prefixSearch(String prefix) {
        TrieNode node = findNode(prefix);
        if (node == null) {
            return new ArrayList<>();
        }
        List<Integer> out = new ArrayList<>();
        collect(node, out);
        return out;
    }

    private void insertTrie(String key, int value) {
        TrieNode node = root;
        for (char ch : key.toCharArray()) {
            node.children.putIfAbsent(ch, new TrieNode());
            node = node.children.get(ch);
        }
        node.value = value;
    }

    private TrieNode findNode(String s) {
        TrieNode node = root;
        for (char ch : s.toCharArray()) {
            node = node.children.get(ch);
            if (node == null) {
                return null;
            }
        }
        return node;
    }

    private void collect(TrieNode node, List<Integer> out) {
        if (node.value != null) {
            out.add(node.value);
        }
        for (TrieNode child : node.children.values()) {
            collect(child, out);
        }
    }
}
