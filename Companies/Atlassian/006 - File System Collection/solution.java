import java.util.*;

public class FileSystemStats {
    private int totalSize;
    private Map<String, Integer> collectionToSize;
    private Map<String, String> childToParent;
    private Map<String, List<String>> parentToChildren;

    public FileSystemStats(List<String> files) {
        this.totalSize = 0;
        this.collectionToSize = new HashMap<>();
        this.childToParent = new HashMap<>();
        this.parentToChildren = new HashMap<>();

        for (String file : files) {
            String[] parts = file.split(",");
            int fileSize = Integer.parseInt(parts[1]);
            totalSize = totalSize + fileSize;

            // Add file size to each collection it belongs to
            for (int i = 2; i < parts.length; i++) {
                String collection = parts[i];
                int currentSize = collectionToSize.getOrDefault(collection, 0);
                collectionToSize.put(collection, currentSize + fileSize);
            }
        }
    }

    public int getTotalSize() {
        return totalSize;
    }

    public List<String> getTopKCollections(int k) {
        Map<String, Integer> collectionToFinalSize = calculateFinalSizes();

        // Use min heap to maintain top K collections
        PriorityQueue<Map.Entry<String, Integer>> minHeap = new PriorityQueue<>((a, b) -> {
            if (a.getValue() != b.getValue()) {
                return a.getValue() - b.getValue();
            }
            // Reverse lex order for min heap (smaller should be removed first)
            return b.getKey().compareTo(a.getKey());
        });

        for (Map.Entry<String, Integer> entry : collectionToFinalSize.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // Extract and reverse to get descending order
        List<String> result = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            result.add(minHeap.poll().getKey());
        }
        Collections.reverse(result);
        return result;
    }

    public void setCollectionParents(List<String> collectionParents) {
        for (String relation : collectionParents) {
            String[] parts = relation.split(",");
            String child = parts[0];
            String parent = parts[1];
            childToParent.put(child, parent);

            if (!parentToChildren.containsKey(parent)) {
                parentToChildren.put(parent, new ArrayList<>());
            }
            parentToChildren.get(parent).add(child);
        }
    }

    private Map<String, Integer> calculateFinalSizes() {
        if (childToParent.isEmpty()) {
            return new HashMap<>(collectionToSize);
        }

        Map<String, Integer> collectionToFinalSize = new HashMap<>();
        Set<String> visited = new HashSet<>();

        // Calculate sizes for all collections with hierarchy
        for (String collection : collectionToSize.keySet()) {
            if (!visited.contains(collection)) {
                calculateSize(collection, visited, collectionToFinalSize);
            }
        }

        // Also process parent-only collections (those with no direct files)
        for (String parent : parentToChildren.keySet()) {
            if (!visited.contains(parent)) {
                calculateSize(parent, visited, collectionToFinalSize);
            }
        }

        return collectionToFinalSize;
    }

    private int calculateSize(String collection, Set<String> visited, Map<String, Integer> collectionToFinalSize) {
        if (visited.contains(collection)) {
            return collectionToFinalSize.get(collection);
        }

        visited.add(collection);
        int size = collectionToSize.getOrDefault(collection, 0);

        // Add sizes of all children recursively
        if (parentToChildren.containsKey(collection)) {
            for (String child : parentToChildren.get(collection)) {
                size = size + calculateSize(child, visited, collectionToFinalSize);
            }
        }

        collectionToFinalSize.put(collection, size);
        return size;
    }
}
