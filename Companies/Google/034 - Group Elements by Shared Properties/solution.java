import java.util.*;

class UnionFind {
    private Map<String, String> parent;

    public UnionFind(List<String> ids) {
        parent = new HashMap<>();
        for (String id : ids) {
            parent.put(id, id);
        }
    }

    public String find(String x) {
        if (!parent.get(x).equals(x)) {
            parent.put(x, find(parent.get(x))); // Path compression
        }
        return parent.get(x);
    }

    public void union(String x, String y) {
        String rootX = find(x);
        String rootY = find(y);
        if (!rootX.equals(rootY)) {
            parent.put(rootX, rootY);
        }
    }

    public Map<String, List<String>> getGroups() {
        Map<String, List<String>> groups = new HashMap<>();
        for (String id : parent.keySet()) {
            String rootId = find(id);
            groups.computeIfAbsent(rootId, k -> new ArrayList<>()).add(id);
        }
        return groups;
    }
}

class Solution {
    public List<List<String>> findDuplicates(String[][] data) {
        // Extract all IDs
        List<String> ids = new ArrayList<>();
        for (String[] row : data) {
            ids.add(row[0]);
        }

        // Initialize UnionFind with all IDs
        UnionFind uf = new UnionFind(ids);

        // Map each property to the list of element IDs that have it
        Map<String, List<String>> propertyMap = new HashMap<>();
        for (String[] row : data) {
            String id = row[0];
            for (int i = 1; i < row.length; i++) {
                String prop = row[i];
                propertyMap
                        .computeIfAbsent(prop, k -> new ArrayList<>())
                        .add(id);
            }
        }

        // Union elements that share properties
        for (List<String> samePropIds : propertyMap.values()) {
            for (int i = 1; i < samePropIds.size(); i++) {
                uf.union(samePropIds.get(0), samePropIds.get(i));
            }
        }

        // Collect groups of duplicates
        Map<String, List<String>> groupsMap = uf.getGroups();
        List<List<String>> duplicates = new ArrayList<>();
        for (List<String> group : groupsMap.values()) {
            // Convert each group to a List instead of a Set
            duplicates.add(new ArrayList<>(group));
        }

        return duplicates;
    }
}
