import java.util.*;
import java.math.*;

class TrieNode {
    TrieNode[] children;
    int times;

    public TrieNode() {
        children = new TrieNode[26];
        times = 0;
    }
}

class Solution {
    public List<String> findShortestUniquePrefix(List<String> words) {
        List<String> res = new ArrayList<>();

        // Build trie
        TrieNode root = new TrieNode();
        for (String word : words) {
            TrieNode cur = root;
            for (char c : word.toCharArray()) {
                if (cur.children[c - 'a'] == null) {
                    cur.children[c - 'a'] = new TrieNode();

                }
                cur = cur.children[c - 'a'];
                cur.times++;
            }
        }

        // Find shortest unique prefix
        for (String word : words) {
            TrieNode cur = root;
            StringBuilder prefix = new StringBuilder();
            for (char c : word.toCharArray()) {
                if (cur.children[c - 'a'] != null) {
                    prefix.append(c);
                    cur = cur.children[c - 'a'];
                    if (cur.times == 1) {
                        break;
                    }
                }
            }

            res.add(prefix.toString());
        }

        return res;
    }
}
