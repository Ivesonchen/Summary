import java.util.Arrays;

class Solution {
    public int[][] explodeBubbles(int[][] bubbles) {
        int rows = bubbles.length;
        int columns = bubbles[0].length;

        boolean[][] shouldExplode = new boolean[rows][columns];
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        // Mark all bubbles before removing any of them.
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                int color = bubbles[row][column];
                int sameNeighbors = 0;

                for (int[] direction : directions) {
                    int nextRow = row + direction[0];
                    int nextColumn = column + direction[1];

                    if (nextRow >= 0 && nextRow < rows
                            && nextColumn >= 0 && nextColumn < columns
                            && bubbles[nextRow][nextColumn] == color) {
                        sameNeighbors++;
                    }
                }

                if (sameNeighbors >= 2) {
                    shouldExplode[row][column] = true;

                    for (int[] direction : directions) {
                        int nextRow = row + direction[0];
                        int nextColumn = column + direction[1];

                        if (nextRow >= 0 && nextRow < rows
                                && nextColumn >= 0 && nextColumn < columns
                                && bubbles[nextRow][nextColumn] == color) {
                            shouldExplode[nextRow][nextColumn] = true;
                        }
                    }
                }
            }
        }

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (shouldExplode[row][column]) {
                    bubbles[row][column] = 0;
                }
            }
        }

        // Compact each column downward.
        for (int column = 0; column < columns; column++) {
            int writeRow = rows - 1;

            for (int row = rows - 1; row >= 0; row--) {
                if (bubbles[row][column] != 0) {
                    bubbles[writeRow][column] = bubbles[row][column];
                    writeRow--;
                }
            }

            while (writeRow >= 0) {
                bubbles[writeRow][column] = 0;
                writeRow--;
            }
        }

        return bubbles;
    }
}
