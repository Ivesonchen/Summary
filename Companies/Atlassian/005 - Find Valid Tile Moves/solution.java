import java.util.*;

class Solution {
    public List<List<String>> findValidTileMoves(List<String> start, List<String> end) {
        String startKey = encode(start);
        String endKey = encode(end);

        if (startKey.equals(endKey)) {
            return Collections.singletonList(new ArrayList<>(start));
        }

        if (!sameCounts(start, end)) {
            return new ArrayList<>();
        }

        Map<String, String> parent = new HashMap<>();
        Queue<List<String>> queue = new ArrayDeque<>();

        queue.offer(new ArrayList<>(start));
        parent.put(startKey, null);

        while (!queue.isEmpty()) {
            List<String> cur = queue.poll();
            String curKey = encode(cur);

            for (List<String> next : getNeighbors(cur)) {
                String nextKey = encode(next);

                if (parent.containsKey(nextKey)) {
                    continue;
                }

                parent.put(nextKey, curKey);

                if (nextKey.equals(endKey)) {
                    return buildPath(parent, endKey);
                }

                queue.offer(next);
            }
        }

        return new ArrayList<>();
    }

    private boolean sameCounts(List<String> start, List<String> end) {
        Map<String, Integer> count = new HashMap<>();

        for (String tile : start) {
            count.put(tile, count.getOrDefault(tile, 0) + 1);
        }

        for (String tile : end) {
            count.put(tile, count.getOrDefault(tile, 0) - 1);
        }

        for (int value : count.values()) {
            if (value != 0) {
                return false;
            }
        }

        return true;
    }

    private List<List<String>> getNeighbors(List<String> board) {
        List<List<String>> neighbors = new ArrayList<>();
        int n = board.size();

        for (int i = 0; i < n; i++) {
            String tile = board.get(i);

            if (tile.equals("R")) {
                if (i + 1 < n && board.get(i + 1).equals("_")) {
                    neighbors.add(swapped(board, i, i + 1));
                }

                if (i + 2 < n 
                        && board.get(i + 1).equals("B") 
                        && board.get(i + 2).equals("_")) {
                    neighbors.add(swapped(board, i, i + 2));
                }
            }

            if (tile.equals("B")) {
                if (i - 1 >= 0 && board.get(i - 1).equals("_")) {
                    neighbors.add(swapped(board, i, i - 1));
                }

                if (i - 2 >= 0 
                        && board.get(i - 1).equals("R") 
                        && board.get(i - 2).equals("_")) {
                    neighbors.add(swapped(board, i, i - 2));
                }
            }
        }

        return neighbors;
    }

    private List<String> swapped(List<String> board, int i, int j) {
        List<String> next = new ArrayList<>(board);
        next.set(i, board.get(j));
        next.set(j, board.get(i));
        return next;
    }

    private String encode(List<String> board) {
        return String.join(",", board);
    }

    private List<List<String>> buildPath(Map<String, String> parent, String endKey) {
        LinkedList<List<String>> path = new LinkedList<>();

        String cur = endKey;
        while (cur != null) {
            path.addFirst(new ArrayList<>(Arrays.asList(cur.split(","))));
            cur = parent.get(cur);
        }

        return path;
    }
}
