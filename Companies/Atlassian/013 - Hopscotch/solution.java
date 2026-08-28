import java.util.*;
import java.math.*;

class Solution {
    public boolean canReachTarget(String[] s, int target) {
        int n = s.length;
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(0);
        visited[0] = true;

        while (!queue.isEmpty()) {
            int curr = queue.poll();

            if (curr == target) {
                return true;
            }

            // Parse moves from current position
            List<int[]> moves = parseMoves(s[curr]);

            for (int[] move : moves) {
                int direction = move[0]; // -1 for left, 1 for right
                int steps = move[1];
                int next = curr + direction * steps;

                // Check bounds and if not obstacle and not visited
                if (next >= 0 && next < n && !s[next].equals("X") && !visited[next]) {
                    visited[next] = true;
                    queue.offer(next);
                }
            }
        }

        return false;
    }

    private List<int[]> parseMoves(String moveStr) {
        List<int[]> moves = new ArrayList<>();
        int i = 0;

        while (i < moveStr.length()) {
            char c = moveStr.charAt(i);

            if (c == 'L' || c == 'R') {
                int direction = (c == 'L') ? -1 : 1;
                i++;

                // Parse optional number after L/R
                int steps = 1; 
                if (i < moveStr.length() && Character.isDigit(moveStr.charAt(i))) {
                    int start = i;
                    while (i < moveStr.length() && Character.isDigit(moveStr.charAt(i))) {
                        i++;
                    }
                    steps = Integer.parseInt(moveStr.substring(start, i));
                }

                moves.add(new int[] {direction, steps});
            } else {
                i++; // skip unknown characters
            }
        }

        return moves;
    }
}
