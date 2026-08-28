import java.util.List;

class Solution {
    public String gameWinner(List<List<String>> board, List<Integer> move, String player) {
        int m = board.size();
        int n = m > 0 ? board.get(0).size() : 0;
        int x = move.get(0);
        int y = move.get(1);
        board.get(x).set(y, player);

        // 2. Directions: (dx, dy) pairs for right, down, down-right, up-right
        int[][] directions = {
            {0, 1},
            {1, 0},
            {1, 1},
            {-1, 1}
        };

        // 3. For each direction, count consecutive pieces
        for (int[] dir : directions) {
            int dx = dir[0], dy = dir[1];
            int count = 1; // include the newly placed piece
            for (int sign : new int[]{1, -1}) {
                int i = x + dx * sign;
                int j = y + dy * sign;
                while (i >= 0 && i < m &&
                       j >= 0 && j < n &&
                       board.get(i).get(j).equals(player)) {
                    count++;
                    i += dx * sign;
                    j += dy * sign;
                }
            }
            if (count >= 4) {
                return player;
            }
        }

        return "";
    }
}
