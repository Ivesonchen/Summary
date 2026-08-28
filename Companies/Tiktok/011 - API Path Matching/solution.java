import java.util.*;
import java.math.*;

class TrieNode {
    Map<String, TrieNode> children;
    String handler;

    TrieNode() {
        children = new HashMap<>();
        handler = null;
    }
}

public class APIMatchingSystem {

    private TrieNode root;

    public APIMatchingSystem() {
        root = new TrieNode();
    }

    public void registerPath(String path, String handler) {
        String[] segments = path.split("/");
        TrieNode current = root;

        for (String segment : segments) {
            if (!segment.isEmpty()) { 
                current.children.putIfAbsent(segment, new TrieNode());
                current = current.children.get(segment);
            }
        }
        current.handler = handler;
    }

    public String matchPath(String path) {
        String[] segments = path.split("/");
        TrieNode current = root;
        String lastMatch = "";

        for (String segment : segments) {
            if (!segment.isEmpty()) {
                if (current.children.containsKey(segment)) {
                    current = current.children.get(segment);
                    // Update lastMatch if current node has a function
                    if (current.handler != null) {
                        lastMatch = current.handler;
                    }
                } else {
                    break; // No more matching segments
                }
            }
        }

        return lastMatch;
    }

}
