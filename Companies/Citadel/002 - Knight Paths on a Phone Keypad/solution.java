import java.util.*;
import java.math.*;

class Solution {
    private Map<Integer, int[]> _knightMoves = new HashMap<Integer, int[]>() {{
        put(0, new int[]{4, 6});
        put(1, new int[]{6, 8});
        put(2, new int[]{7, 9});
        put(3, new int[]{4, 8});
        put(4, new int[]{0, 3, 9});
        put(5, new int[]{}); // Digit 5 has no valid moves
        put(6, new int[]{0, 1, 7});
        put(7, new int[]{2, 6});
        put(8, new int[]{1, 3});
        put(9, new int[]{2, 4});
    }};

    private void dfs(int currentDigit, int remainingMoves, String currentPath, int end, List<String> allPaths) {
        if (remainingMoves == 0) {
            if (currentDigit == end) {
                allPaths.add(currentPath);
            }
            return;
        }

        for (int nextDigit : _knightMoves.get(currentDigit)) {
            dfs(nextDigit, remainingMoves - 1, currentPath + nextDigit, end, allPaths);
        }
    }

    public List<String> knightPathsOnKeypad(int start, int end, int moves) {
        List<String> allPaths = new ArrayList<>();
        dfs(start, moves, String.valueOf(start), end, allPaths);
        return allPaths;
    }
}
