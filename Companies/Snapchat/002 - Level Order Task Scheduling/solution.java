import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> parallelTaskOrder(List<List<String>> dependencies) {
        Map<String, List<String>> graph = new HashMap<>();
        Map<String, Integer> inDegree = new HashMap<>();

        for (List<String> dep : dependencies) {
            String from = dep.get(0);
            String to = dep.get(1);

            if (!graph.containsKey(from)) {
                graph.put(from, new ArrayList<>());
            }
            graph.get(from).add(to);

            if (!inDegree.containsKey(from)) {
                inDegree.put(from, 0);
            }
            if (!inDegree.containsKey(to)) {
                inDegree.put(to, 0);
            }
            int currentDegree = inDegree.get(to);
            inDegree.put(to, currentDegree + 1);
        }

        Set<String> allTasks = new HashSet<>();
        for (List<String> dep : dependencies) {
            allTasks.add(dep.get(0));
            allTasks.add(dep.get(1));
        }

        // Add tasks with no dependencies
        for (String task : allTasks) {
            if (!inDegree.containsKey(task)) {
                inDegree.put(task, 0);
            }
        }

        Queue<String> queue = new LinkedList<>();
        for (Map.Entry<String, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                queue.offer(entry.getKey());
            }
        }

        List<List<String>> result = new ArrayList<>();
        int processedCount = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<String> currentLevel = new ArrayList<>();

            // Process all tasks at current level
            for (int i = 0; i < levelSize; i++) {
                String task = queue.poll();
                currentLevel.add(task);
                processedCount++;

                // Process neighbors
                List<String> neighbors = graph.get(task);
                if (neighbors != null) {
                    for (String neighbor : neighbors) {
                        int currentNeighborDegree = inDegree.get(neighbor);
                        inDegree.put(neighbor, currentNeighborDegree - 1);
                        if (inDegree.get(neighbor) == 0) {
                            queue.offer(neighbor);
                        }
                    }
                }
            }

            Collections.sort(currentLevel);
            result.add(currentLevel);
        }

        if (processedCount != allTasks.size()) {
            return new ArrayList<>();
        }

        return result;
    }

   
}
