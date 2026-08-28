import java.util.*;

class Pixel {
    int x, y;

    public Pixel(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

/*
 * Black box implementation for the relation between pixels
 */
class Relation {
    private final List<List<Pixel>> objectLists;

    public Relation(List<List<Pixel>> pixels) {
        this.objectLists = new ArrayList<>(pixels);
    }

    boolean isSameObject(Pixel p1, Pixel p2) {
        for (List<Pixel> object : objectLists) {
            boolean p1Exists = false;
            boolean p2Exists = false;

            for (Pixel p : object) {
                if (p.x == p1.x && p.y == p1.y) {
                    p1Exists = true;
                }
                if (p.x == p2.x && p.y == p2.y) {
                    p2Exists = true;
                }
                if (p1Exists && p2Exists) {
                    return true;
                }
            }
        }
        return false;
    }
}

public class Solution {
    private final Relation relation;

    public Solution(List<List<Pixel>> pixels) {
        this.relation = new Relation(pixels);
    }

    int countObjects(char[][] grid) {
        int rows = grid.length;
        if (rows == 0)
            return 0;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];
        int count = 0;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (visited[row][col] || grid[row][col] == '_')
                    continue;

                Pixel start = new Pixel(row, col);
                count++;

                Queue<Pixel> queue = new LinkedList<>();
                visited[row][col] = true;
                queue.offer(start);

                while (!queue.isEmpty()) {
                    Pixel curr = queue.poll();
                    for (int[] d : new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                        int newRow = curr.x + d[0];
                        int newCol = curr.y + d[1];

                        if (newRow < 0 || newCol < 0 || newRow >= rows || newCol >= cols || visited[newRow][newCol]
                                || grid[newRow][newCol] == '_') {
                            continue;
                        }

                        Pixel neighbor = new Pixel(newRow, newCol);
                        if (relation.isSameObject(curr, neighbor)) {
                            visited[newRow][newCol] = true;
                            queue.offer(neighbor);
                        }
                    }
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
    }

    public static void test1() {
        // Test 1:
        // Input pin grid:
        /*
         * [
         *   ['_','*','*','*','_'],
         *   ['_','_','*','*','_'],
         *   ['_','_','*','*','_'],
         *   ['_','*','*','_','_']
         * ]
         */
        // Underlying grid (for understanding):
        /*
         * [
         *   ['_','X','X','X','_'],
         *   ['_','_','X','Y','_'],
         *   ['_','_','Y','Y','_'],
         *   ['_','Z','Z','_','_']
         * ]
         */
        System.out.println("===== Test 1 =====");
        List<List<Pixel>> pixels1 = List.of(
                List.of(new Pixel(0, 1), new Pixel(0, 2), new Pixel(0, 3), new Pixel(1, 2)), // X object
                List.of(new Pixel(1, 3), new Pixel(2, 2), new Pixel(2, 3)), // Y object
                List.of(new Pixel(3, 1), new Pixel(3, 2)) // Z object
        );

        Solution solution1 = new Solution(pixels1);
        char[][] board1 = {
            {'_','*','*','*','_'},
            {'_','_','*','*','_'},
            {'_','_','*','*','_'},
            {'_','*','*','_','_'}
        };
        int res1 = solution1.countObjects(board1);
        System.out.println(res1); // Expected: 3
    }

    public static void test2() {
        // Test 2:
        // Input pin grid:
        /*
         * [
         *   ['*','*','_','*','*','_','*'],
         *   ['*','_','_','*','_','_','*'],
         *   ['_','*','*','_','*','*','_'],
         *   ['_','*','_','_','*','_','_'],
         *   ['*','*','_','*','*','_','*']
         * ]
         */
        // Underlying grid (for understanding):
        /*
         * [
         *   ['A','A','_','B','B','_','C'],
         *   ['A','_','_','B','_','_','C'],
         *   ['_','D','D','_','E','E','_'],
         *   ['_','D','_','_','E','_','_'],
         *   ['F','F','_','G','G','_','H']
         * ]
         */
        System.out.println("===== Test 2 =====");
        List<List<Pixel>> pixels2 = List.of(List.of(new Pixel(0, 0), new Pixel(0, 1), new Pixel(1, 0)), // A object
                List.of(new Pixel(0, 3), new Pixel(0, 4), new Pixel(1, 3)), // B object
                List.of(new Pixel(0, 6), new Pixel(1, 6)), // C object
                List.of(new Pixel(2, 1), new Pixel(2, 2), new Pixel(3, 1)), // D object
                List.of(new Pixel(2, 4), new Pixel(2, 5), new Pixel(3, 4)), // E object
                List.of(new Pixel(4, 0), new Pixel(4, 1)), // F object
                List.of(new Pixel(4, 3), new Pixel(4, 4)), // G object
                List.of(new Pixel(4, 6)) // H object
        );

        Solution solution2 = new Solution(pixels2);
        char[][] board2 = {
            {'*','*','_','*','*','_','*'},
            {'*','_','_','*','_','_','*'},
            {'_','*','*','_','*','*','_'},
            {'_','*','_','_','*','_','_'},
            {'*','*','_','*','*','_','*'}
        };
        int res2 = solution2.countObjects(board2);
        System.out.println(res2); // Expected: 8
    }

    public static void test3() {
        // Test 3:
        // Input pin grid:
        /*
         * [
         *   ['*','*','_','_','_'],
         *   ['_','*','_','*','_'],
         *   ['_','_','_','*','*'],
         *   ['_','*','*','*','_']
         * ]
         */
        // Underlying grid (for understanding):
        /*
         * [
         *   ['D','D','_','_','_'],
         *   ['_','D','_','F','_'],
         *   ['_','_','_','F','F'],
         *   ['_','G','G','G','_']
         * ]
         */
        System.out.println("===== Test 3 =====");
        List<List<Pixel>> pixels3 = List.of(List.of(new Pixel(0, 0), new Pixel(0, 1), new Pixel(1, 1)), // D object
                List.of(new Pixel(1, 3), new Pixel(2, 3), new Pixel(2, 4)), // F object
                List.of(new Pixel(3, 1), new Pixel(3, 2), new Pixel(3, 3)) // G object
        );

        Solution solution3 = new Solution(pixels3);
        char[][] board3 = {
            {'*','*','_','_','_'},
            {'_','*','_','*','_'},
            {'_','_','_','*','*'},
            {'_','*','*','*','_'}
        };
        int res3 = solution3.countObjects(board3);
        System.out.println(res3); // Expected: 3
    }

    public static void test4() {
        // Test 4:
        // Input pin grid:
        /*
         * [
         *   ['*','*'],
         *   ['*','*']
         * ]
         */
        // Underlying grid (for understanding):
        /*
         * [
         *   ['H','H'],
         *   ['H','H']
         * ]
         */
        System.out.println("===== Test 4 =====");
        List<List<Pixel>> pixels4 = List.of(
            List.of(new Pixel(0, 0), new Pixel(0, 1), new Pixel(1, 0), new Pixel(1, 1)) // H object
        );

        Solution solution4 = new Solution(pixels4);
        char[][] board4 = {
            {'*','*'},
            {'*','*'}
        };
        int res4 = solution4.countObjects(board4);
        System.out.println(res4); // Expected: 1
    }

    public static void test5() {
        // Test 5:
        // Input pin grid:
        /*
         * [
         *   ['*','_'],
         *   ['_','*']
         * ]
         */
        // Underlying grid (for understanding):
        /*
         * [
         *   ['I','_'],
         *   ['_','J']
         * ]
         */
        System.out.println("===== Test 5 =====");
        List<List<Pixel>> pixels5 = List.of(List.of(new Pixel(0, 0)), // I object
                List.of(new Pixel(1, 1)) // J object
        );

        Solution solution5 = new Solution(pixels5);
        char[][] board5 = {
            {'*','_'},
            {'_','*'}
        };
        int res5 = solution5.countObjects(board5);
        System.out.println(res5); // Expected: 2
    }

    public static void test6() {
        // Test 6:
        // Input pin grid:
        /*
         * [
         *   ['_','_','_'],
         *   ['_','_','_'],
         *   ['_','_','_']
         * ]
         */
        // Underlying grid (for understanding):
        /*
         * [
         *   ['_','_','_'],
         *   ['_','_','_'],
         *   ['_','_','_']
         * ]
         */
        System.out.println("===== Test 6 =====");
        List<List<Pixel>> pixels6 = List.of(); // No objects

        Solution solution6 = new Solution(pixels6);
        char[][] board6 = {
            {'_','_','_'},
            {'_','_','_'},
            {'_','_','_'}
        };
        int res6 = solution6.countObjects(board6);
        System.out.println(res6); // Expected: 0
    }
}
