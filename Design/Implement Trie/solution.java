/**
 * Implement Trie (Prefix Tree)
 *
 * Implement a trie with insert, search and startsWith.
 *   void insert(String word)
 *   boolean search(String word)      - true only for a complete inserted word
 *   boolean startsWith(String prefix)
 *
 * 思路：每个节点有 26 个孩子（对应 a-z）和一个 isWord 标记。
 * 从根开始按字符逐层下降，缺哪个孩子就新建。
 * search 和 startsWith 的唯一区别是：前者走到末尾后还要检查 isWord，
 * 后者只要能走到就行。
 * 所有操作只和单词长度有关，与已插入单词的数量无关。
 *
 * Time  O(L) per operation, where L is the word length.
 * Space O(totalCharacters * 26)
 */
public class Trie {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord = false;
    }

    private final TrieNode root = new TrieNode();

    public void insert(String word) {
        TrieNode current = root;
        for (int i = 0; i < word.length(); i++) {
            int childIndex = word.charAt(i) - 'a';
            if (current.children[childIndex] == null) {
                current.children[childIndex] = new TrieNode();
            }
            current = current.children[childIndex];
        }
        current.isWord = true;
    }

    public boolean search(String word) {
        TrieNode node = walkDown(word);
        return node != null && node.isWord;
    }

    public boolean startsWith(String prefix) {
        return walkDown(prefix) != null;
    }

    private TrieNode walkDown(String text) {
        TrieNode current = root;
        for (int i = 0; i < text.length(); i++) {
            int childIndex = text.charAt(i) - 'a';
            if (current.children[childIndex] == null) {
                return null;
            }
            current = current.children[childIndex];
        }
        return current;
    }
}
