import java.util.*;

class State {
    int ax, ay, bx, by;

    State(int ax, int ay, int bx, int by) {
        this.ax = ax;
        this.ay = ay;
        this.bx = bx;
        this.by = by;
    }

    public String getKey() {
        return ax + "," + ay + "," + bx + "," + by;
    }
}

public class Solution {

    public boolean canBothReachDestinations(int N, int M, char[][] grid) {
        Queue<State> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        int ax = -1, ay = -1, bx = -1, by = -1, aDestX = -1, aDestY = -1, bDestX = -1, bDestY = -1;
        int[][] directions = { {-1, 0}, {1, 0}, {0, -1}, {0, 1}, {0, 0} };

        // Locate initial and destination positions
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                switch (grid[i][j]) {
                    case 'a': ax = i; ay = j; break;
                    case 'b': bx = i; by = j; break;
                    case 'A': aDestX = i; aDestY = j; break;
                    case 'B': bDestX = i; bDestY = j; break;
                }
            }
        }

        State startState = new State(ax, ay, bx, by);
        queue.offer(startState);
        visited.add(startState.getKey());

        while (!queue.isEmpty()) {
            State current = queue.poll();

            if (current.ax == aDestX && current.ay == aDestY &&
                current.bx == bDestX && current.by == bDestY) {
                return true;
            }

            for (int[] moveA : directions) {
                int nax = current.ax + moveA[0];
                int nay = current.ay + moveA[1];
                if (!isValid(nax, nay, N, M) || grid[nax][nay] == '#') {
                    nax = current.ax;
                    nay = current.ay;
                }

                for (int[] moveB : directions) {
                    int nbx = current.bx + moveB[0];
                    int nby = current.by + moveB[1];
                    if (!isValid(nbx, nby, N, M) || grid[nbx][nby] == '#') {
                        nbx = current.bx;
                        nby = current.by;
                    }

                    if (nax == nbx && nay == nby) continue; // same cell
                    if (nax == current.bx && nay == current.by &&
                        nbx == current.ax && nby == current.ay) continue; // swapped

                    State next = new State(nax, nay, nbx, nby);
                    String key = next.getKey();
                    if (visited.contains(key)) continue;

                    visited.add(key);
                    queue.offer(next);
                }
            }
        }
        return false;
    }

    public boolean isValid(int x, int y, int N, int M) {
        return x >= 0 && x < N && y >= 0 && y < M;
    }
}
