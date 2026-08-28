import java.util.*;
import java.math.*;

class Solution {
    private static final int LEFT = 0, TOP = 1, BOTTOM = 2, RIGHT = 3;

    public int[][] findRobotsPosition(char[][] board, int[] distance) {
        if (board.length == 0 || board[0].length == 0 || distance.length != 4) {
            return new int[0][0];
        }

        int rows = board.length, cols = board[0].length;
        List<int[]> result = new ArrayList<>();

        // Map to store distances for each robot at position (r, c)
        Map<String, int[]> map = new HashMap<>();

        // Array to keep track of the last 'X' seen from the top for each column
        int[] top = new int[cols];
        for (int j = 0; j < cols; j++) {
            top[j] = -1;
        }

        // First pass to calculate left and top distances
        for (int r = 0; r < rows; r++) {
            int left = -1;
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == 'O') {
                    int distanceLeft = Math.abs(c - left);
                    int distanceTop = Math.abs(r - top[c]);
                    map.put(r + "," + c, new int[]{distanceLeft, distanceTop, -1, -1});
                }

                if (board[r][c] == 'X') {
                    left = c;    // Update the last seen 'X' on the left
                    top[c] = r;  // Update the last seen 'X' on the top for this column
                }
            }
        }

        // Array to keep track of the last 'X' seen from the bottom for each column
        int[] bottom = new int[cols];
        for (int j = 0; j < cols; j++) {
            bottom[j] = rows;
        }

        // Second pass to calculate bottom and right distances
        for (int r = rows - 1; r >= 0; r--) {
            int right = cols;
            for (int c = cols - 1; c >= 0; c--) {
                if (board[r][c] == 'O') {
                    int distanceBottom = Math.abs(r - bottom[c]);
                    int distanceRight = Math.abs(c - right);

                    String key = r + "," + c;
                    if (map.containsKey(key)) {
                        int[] distances = map.get(key);
                        distances[BOTTOM] = distanceBottom;
                        distances[RIGHT] = distanceRight;

                        // Compare with the distance
                        if (distances[LEFT] == distance[LEFT] &&
                                distances[TOP] == distance[TOP] &&
                                distances[BOTTOM] == distance[BOTTOM] &&
                                distances[RIGHT] == distance[RIGHT]) {
                            result.add(new int[]{r, c});
                        }
                    }
                }

                if (board[r][c] == 'X') {
                    right = c;      // Update the last seen 'X' on the right
                    bottom[c] = r;  // Update the last seen 'X' on the bottom for this column
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
