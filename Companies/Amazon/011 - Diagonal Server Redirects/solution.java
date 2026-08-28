import java.util.*;

class Solution {
    public int[] determineLocation(int[][] locations, int[] redirectRecords) {
        Map<Integer, TreeSet<Integer>> mainDiag = new HashMap<>();
        Map<Integer, TreeSet<Integer>> antiDiag = new HashMap<>();

        // Group server x-values by diagonal key for nearest-neighbor lookup
        for (int[] loc : locations) {
            int x = loc[0], y = loc[1];
            mainDiag.putIfAbsent(x - y, new TreeSet<>());
            mainDiag.get(x - y).add(x);
            antiDiag.putIfAbsent(x + y, new TreeSet<>());
            antiDiag.get(x + y).add(x);
        }

        int ax = locations[0][0], ay = locations[0][1];

        // Mark starting server as visited before any redirections
        mainDiag.get(ax - ay).remove(ax);
        antiDiag.get(ax + ay).remove(ax);

        for (int dir : redirectRecords) {
            int nx = -1;
            int diagKey;

            if (dir == 1) {
                diagKey = ax - ay;
                TreeSet<Integer> set = mainDiag.get(diagKey);
                if (set != null && set.higher(ax) != null) {
                    nx = set.higher(ax);
                }
                if (nx != -1) {
                    int ny = nx - diagKey;
                    mainDiag.get(diagKey).remove(nx);
                    antiDiag.get(nx + ny).remove(nx);
                    ax = nx;
                    ay = ny;
                }
            } else if (dir == 2) {
                diagKey = ax + ay;
                TreeSet<Integer> set = antiDiag.get(diagKey);
                if (set != null && set.higher(ax) != null) {
                    nx = set.higher(ax);
                }
                if (nx != -1) {
                    int ny = diagKey - nx;
                    antiDiag.get(diagKey).remove(nx);
                    mainDiag.get(nx - ny).remove(nx);
                    ax = nx;
                    ay = ny;
                }
            } else if (dir == 3) {
                diagKey = ax + ay;
                TreeSet<Integer> set = antiDiag.get(diagKey);
                if (set != null && set.lower(ax) != null) {
                    nx = set.lower(ax);
                }
                if (nx != -1) {
                    int ny = diagKey - nx;
                    antiDiag.get(diagKey).remove(nx);
                    mainDiag.get(nx - ny).remove(nx);
                    ax = nx;
                    ay = ny;
                }
            } else {
                diagKey = ax - ay;
                TreeSet<Integer> set = mainDiag.get(diagKey);
                if (set != null && set.lower(ax) != null) {
                    nx = set.lower(ax);
                }
                if (nx != -1) {
                    int ny = nx - diagKey;
                    mainDiag.get(diagKey).remove(nx);
                    antiDiag.get(nx + ny).remove(nx);
                    ax = nx;
                    ay = ny;
                }
            }
        }

        return new int[]{ax, ay};
    }
}
