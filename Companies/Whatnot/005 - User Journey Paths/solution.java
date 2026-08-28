import java.util.*;

class TrieNode {
    int count;
    Map<String, TrieNode> children;

    TrieNode() {
        count = 0;
        children = new TreeMap<>();
    }
}

class Solution {
    public List<String> buildActionSummary(List<List<String>> logs) {
        Map<String, List<List<String>>> userMap = new HashMap<>();
        for (List<String> entry : logs) {
            String userId = entry.get(0);
            userMap.putIfAbsent(userId, new ArrayList<>());
            userMap.get(userId).add(entry);
        }

        TrieNode root = new TrieNode();
        for (List<List<String>> entries : userMap.values()) {
            entries.sort((a, b) -> Long.compare(
                Long.parseLong(a.get(1)),
                Long.parseLong(b.get(1))
            ));
            TrieNode node = root;
            for (List<String> entry : entries) {
                String action = entry.get(2);
                node.children.putIfAbsent(action, new TrieNode());
                node = node.children.get(action);
                node.count = node.count + 1;
            }
        }

        List<String> result = new ArrayList<>();
        dfs(root, 0, result);
        return result;
    }

    private void dfs(TrieNode node, int depth, List<String> result) {
        for (Map.Entry<String, TrieNode> e : node.children.entrySet()) {
            StringBuilder sb = new StringBuilder();
            // Depth 0 has no prefix. Deeper nodes use 2d dots followed by "> ".
            for (int i = 0; i < depth * 2; i = i + 1) {
                sb.append('.');
            }
            if (depth > 0) {
                sb.append("> ");
            }
            sb.append(e.getKey()).append(" (").append(e.getValue().count).append(")");
            result.add(sb.toString());
            dfs(e.getValue(), depth + 1, result);
        }
    }
}
