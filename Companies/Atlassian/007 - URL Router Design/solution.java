import java.util.*;
import java.math.*;

class TrieNode {
    Map<String, TrieNode> children;
    String funcName;
    int wildcardCount;

    TrieNode() {
        children = new HashMap<>();
        funcName = "";
        wildcardCount = 0;
    }
}

class Trie {
    private TrieNode root;

    Trie() {
        root = new TrieNode();
    }

    private List<String> split(final String url, char delim) {
        List<String> result = new ArrayList<>();
        StringBuilder segment = new StringBuilder();
        
        for (int i = 0; i < url.length(); i++) {
            char c = url.charAt(i);
            if (c == delim) {
                result.add(segment.toString());
                segment.setLength(0);
            } else {
                segment.append(c);
            }
        }

        result.add(segment.toString());
        return result;
    }

    private TrieNode findBestMatch(TrieNode node, final List<String> segments, int index) {
        // Skip empty segments
        while (index < segments.size() && segments.get(index).isEmpty()) {
            index++;
        }

        if (index == segments.size()) {
            return !node.funcName.isEmpty() ? node : null;
        }

        String currSegment = segments.get(index);
        TrieNode bestMatch = null;

        // Try exact match first
        TrieNode exactChild = node.children.get(currSegment);
        if (exactChild != null) {
            TrieNode exactMatch = findBestMatch(exactChild, segments, index + 1);
            if (exactMatch != null) {
                bestMatch = exactMatch;
            }
        }

        // Try wildcard match
        if (node.children.containsKey("*")) {
            TrieNode wildcardMatch = findBestMatch(node.children.get("*"), segments, index + 1);
            if (wildcardMatch != null) {
                if (bestMatch == null || wildcardMatch.wildcardCount < bestMatch.wildcardCount) {
                    bestMatch = wildcardMatch;
                }
            }
        }

        return bestMatch;
    }


    void insert(String url, String funcName) {
        List<String> segments = split(url, '/');
        TrieNode curr = root;
        int wildcardCount = 0;

        for (String segment : segments) {
            if (segment.isEmpty()) {
                continue;
            }

            if (segment.equals("*")) {
                wildcardCount++;
            }

            // Avoid double lookup
            TrieNode next;
            TrieNode it = curr.children.get(segment);
            if (it == null) {
                next = new TrieNode();
                curr.children.put(segment, next);
            } else {
                next = it;
            }
            curr = next;
        }

        curr.funcName = funcName;
        curr.wildcardCount = wildcardCount;
    }

    String search(String url) {
        List<String> segments = split(url, '/');
        TrieNode bestMatch = findBestMatch(root, segments, 0);
        return bestMatch != null ? bestMatch.funcName : "";
    }
}

class UrlRouter {
    private Trie trie;

    public UrlRouter() {
        trie = new Trie();
    }

    public void put(String pattern, String funcName) {
        trie.insert(pattern, funcName);
    }

    public String get(String url) {
        return trie.search(url);
    }
}
