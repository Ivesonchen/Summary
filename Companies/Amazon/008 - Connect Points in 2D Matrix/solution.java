import java.util.*;
import java.math.*;

public class UnboundMatrix {
    private Set<String> points;
    private Map<Integer, Set<Integer>> rowMap; // Map from row to columns
    private Map<Integer, Set<Integer>> colMap; // Map from column to rows

    public UnboundMatrix() {
        rowMap = new HashMap<>();
        colMap = new HashMap<>();
        points = new HashSet<>();
    }

    public void addPoint(int x, int y) {
        rowMap.putIfAbsent(x, new HashSet<>());
        rowMap.get(x).add(y);
        colMap.putIfAbsent(y, new HashSet<>());
        colMap.get(y).add(x);
        points.add(pointToString(new int[]{x, y}));
    }

    public boolean isConnected(int[] point1, int[] point2) {
        if(!points.contains(pointToString(point1)) || !points.contains(pointToString(point2))){
            return false;
        }
        return bfs(point1, point2) != -1;
    }

    public int getMinSteps(int[] start, int[] end) {
        if(!points.contains(pointToString(start)) || !points.contains(pointToString(end))){
            return -1;
        }
        return bfs(start, end);
    }

    private int bfs(int[] start, int[] end) {
        // Implement BFS
        Set<String> visited = new HashSet<>();
        Queue<int[]> queue = new LinkedList<>();

        queue.offer(start);
        visited.add(pointToString(start));

        int steps = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            // Process all nodes at current level
            for (int i = 0; i < size; i++) {
                int[] curr = queue.poll();
                if (curr[0] == end[0] && curr[1] == end[1]) {
                    return steps;
                }
                // Get neighbors
                for (int[] neighbor : getNeighbors(curr)) {
                    String key = pointToString(neighbor);
                    if (!visited.contains(key)) {
                        visited.add(key);
                        queue.offer(neighbor);
                    }
                }
            }
            steps++;
        }
        return -1;
    }

    private List<int[]> getNeighbors(int[] point) {
        List<int[]> neighbors = new ArrayList<>();
        int x = point[0], y = point[1];

        // Get all points in the same row
        Set<Integer> cols = rowMap.getOrDefault(x, Collections.emptySet());
        for (int col : cols) {
            if (col != y) {
                neighbors.add(new int[]{x, col});
            }
        }

        // Get all points in the same column
        Set<Integer> rows = colMap.getOrDefault(y, Collections.emptySet());
        for (int row : rows) {
            if (row != x) {
                neighbors.add(new int[]{row, y});
            }
        }
        return neighbors;
    }

    private String pointToString(int[] point) {
        return point[0] + "," + point[1];
    }
}
