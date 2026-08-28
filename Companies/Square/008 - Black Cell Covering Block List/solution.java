import java.util.*;

public class Solution {
    public List<List<String>> findCoveringBlocks(int m, int n, int[][] coordinates) {
        List<List<String>> result = new ArrayList<>();

        for (int[] coord : coordinates) {
            int row = coord[0];
            int col = coord[1];
            List<String> blockTops = new ArrayList<>();

            // top-left 
            if (row < m - 1 && col < n - 1) {
                blockTops.add(row + ", " + col);
            }

            // top-right 
            if (row < m - 1 && col > 0) {
                blockTops.add(row + ", " + (col - 1));
            }

            // bottom-left 
            if (row > 0 && col < n - 1) {
                blockTops.add((row - 1) + ", " + col);
            }

            // bottom-right 
            if (row > 0 && col > 0) {
                blockTops.add((row - 1) + ", " + (col - 1));
            }

            result.add(blockTops);
        }

        return result;
    }
}
