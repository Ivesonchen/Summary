import java.util.*;
import java.math.*;

class PathNode {
    String value;
    Map<String, PathNode> children;

    PathNode(String value) {
        this.value = value;
        this.children = new HashMap<>();
    }
}

class PathKeyValueStore {
    private PathNode root;

    public PathKeyValueStore() {
        root = new PathNode("root"); // Initialize the root path '/'
    }

    public String create(String path, String value) {
        if (path.equals("/") || path.isEmpty()) return "";

        String[] parts = path.split("/");
        PathNode current = root;
        for (int i = 1; i < parts.length - 1; i++) {
            if (!current.children.containsKey(parts[i])) {
                return "";
            }
            current = current.children.get(parts[i]);
        }

        String lastPart = parts[parts.length - 1];
        if (current.children.containsKey(lastPart)) {
            return "";
        }

        current.children.put(lastPart, new PathNode(value));
        return path;
    }

    public String set(String path, String value) {
        PathNode node = getNode(path);
        if (node == null) return "";
        node.value = value;
        return path;
    }

    public String get(String path) {
        PathNode node = getNode(path);
        if (node == null) return "";
        return node.value;
    }

    public String remove(String path) {
        if (path.equals("/") || path.isEmpty()) return "";

        String[] parts = path.split("/");
        PathNode current = root;
        for (int i = 1; i < parts.length - 1; i++) {
            if (!current.children.containsKey(parts[i])) {
                return "";
            }
            current = current.children.get(parts[i]);
        }
        String lastPart = parts[parts.length - 1];

        if (!current.children.containsKey(lastPart)) {
            return "";
        }

        PathNode target = current.children.get(lastPart);
        if (!target.children.isEmpty()) {
            return "";
        }

        current.children.remove(lastPart);
        return path;
    }

    private PathNode getNode(String path) {
        if (path.equals("/")) return root;

        String[] parts = path.split("/");
        PathNode current = root;
        for (int i = 1; i < parts.length; i++) {
            if (!current.children.containsKey(parts[i])) {
                return null;
            }
            current = current.children.get(parts[i]);
        }
        return current;
    }
}
