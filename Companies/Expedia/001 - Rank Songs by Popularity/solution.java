import java.util.*;

class Solution {
    public int[] rankSongs(int[][] pref) {
        int n = pref.length;
        int m = pref[0].length;

        int[][] pos = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int rank = 0; rank < m; rank++) {
                pos[i][pref[i][rank]] = rank;
            }
        }

        int[] beats = new int[m];
        for (int x = 0; x < m; x++) {
            for (int y = x + 1; y < m; y++) {
                int prefXOverY = 0;
                for (int i = 0; i < n; i++) {
                    if (pos[i][x] < pos[i][y]) {
                        prefXOverY = prefXOverY + 1;
                    }
                }

                // tie (exactly half) goes to smaller id; since x < y, x wins on tie
                boolean xBeatsY = prefXOverY * 2 >= n;

                if (xBeatsY) {
                    beats[x] = beats[x] + 1;
                } else {
                    beats[y] = beats[y] + 1;
                }
            }
        }

        Integer[] order = new Integer[m];
        for (int i = 0; i < m; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> {
            if (beats[a] != beats[b]) {
                return beats[b] - beats[a];
            }
            return a - b;
        });

        int[] result = new int[m];
        for (int i = 0; i < m; i++) {
            result[i] = order[i];
        }
        return result;
    }
}
