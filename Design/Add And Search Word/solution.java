/**
 * Add and Search Word - Data Structure Design (Word Dictionary)
 *
 * Design a data structure that supports adding new words and searching for a
 * word, where the search string may contain '.' as a wildcard matching any
 * single letter.
 *
 *   void addWord(String word)
 *   boolean search(String word)
 *
 * 思路：Trie + DFS。
 * 普通字符照常沿着对应的孩子往下走；遇到 '.' 时无法确定走哪条分支，
 * 就对当前节点的全部 26 个孩子分别递归尝试，任何一条成功即返回 true。
 * 这就是 Trie 上的回溯搜索。
 *
 * Time  addWord O(L); search O(L) with no wildcards, O(26^d * L) worst case
 *       where d is the number of '.' characters.
 * Space O(totalCharacters * 26)
 */
public class WordDictionary {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord = false;
    }

    private final TrieNode root = new TrieNode();

    public void addWord(String word) {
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
        return searchFrom(root, word, 0);
    }

    private boolean searchFrom(TrieNode node, String word, int index) {
        if (node == null) {
            return false;
        }
        if (index == word.length()) {
            return node.isWord;
        }

        char currentChar = word.charAt(index);
        if (currentChar != '.') {
            return searchFrom(node.children[currentChar - 'a'], word, index + 1);
        }

        for (TrieNode child : node.children) {
            if (searchFrom(child, word, index + 1)) {
                return true;
            }
        }
        return false;
    }
}
