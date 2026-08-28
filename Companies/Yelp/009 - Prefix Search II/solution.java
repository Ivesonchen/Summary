import java.util.*;
import java.math.*;

class TrieNode {
    Map<Character, TrieNode> children = new HashMap<>(); // Key: character, Value: child node
    TreeMap<Integer, Set<Integer>> bizMap = new TreeMap<>(); // Key: occurrence index, Value: set of business IDs at that index
}

public class QuerySystem {
    private TrieNode root;
    private String[] bizNames;

    public QuerySystem(String[] bizNames) {
        this.bizNames = bizNames;
        root = new TrieNode();
        buildTrie();
    }

    public List<String> query(String prefix) {
        List<String> result = new ArrayList<>();
        String lowerPrefix = prefix.toLowerCase();
        TrieNode node = root;

        for (char c : lowerPrefix.toCharArray()) {
            if (!node.children.containsKey(c)) {
                return result; // prefix not found
            }
            node = node.children.get(c);
        }

        // The bizMap is already sorted by index
        for (Set<Integer> businessIds : node.bizMap.values()) {
            for (Integer id : businessIds) {
                result.add(bizNames[id]);
            }
        }

        return result;
    }

    private void buildTrie() {
        for (int id = 0; id < bizNames.length; id++) {
            String name = bizNames[id];
            String lowerName = name.toLowerCase();
            
            // Track the earliest occurrence of each unique prefix for this business
            Map<String, Integer> prefixEarliestPos = new HashMap<>();
            
            // Split the business name into words
            String[] words = lowerName.split("\\s+");
            
            for (String word : words) {
                // Get starting index of the word in the business name
                int index = lowerName.indexOf(word);
                
                // Generate all prefixes of this word
                for (int i = 1; i <= word.length(); i++) {
                    String prefix = word.substring(0, i);
                    // Keep only the earliest occurrence of each prefix
                    if (!prefixEarliestPos.containsKey(prefix) || index < prefixEarliestPos.get(prefix)) {
                        prefixEarliestPos.put(prefix, index);
                    }
                }
            }
            
            // Now add all unique prefixes with their earliest indices to the trie
            for (Map.Entry<String, Integer> entry : prefixEarliestPos.entrySet()) {
                String prefix = entry.getKey();
                int minIndex = entry.getValue();
                
                TrieNode node = root;
                for (char c : prefix.toCharArray()) {
                    node = node.children.computeIfAbsent(c, k -> new TrieNode());
                }
                
                // Add business ID to the set at its minimum occurrence index
                node.bizMap.putIfAbsent(minIndex, new HashSet<>());
                node.bizMap.get(minIndex).add(id);
            }
        }
    }
}
