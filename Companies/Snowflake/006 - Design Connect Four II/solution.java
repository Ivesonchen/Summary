import java.util.*;

class ConnectFourBoard {
    private final char[][] board;
    private final int rows;
    private final int cols;
    private final int[] nextEmptyRow;

    public ConnectFourBoard(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.board = new char[rows][cols];
        this.nextEmptyRow = new int[cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                board[r][c] = '0';
            }
        }

        for (int c = 0; c < cols; c++) {
            nextEmptyRow[c] = rows - 1;
        }
    }

    public char[][] drop(char color, int col) {
        int targetRow = nextEmptyRow[col];

        if (targetRow >= 0) {
            board[targetRow][col] = color;
            nextEmptyRow[col] = targetRow - 1;
        }

        char[][] snapshot = new char[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                snapshot[r][c] = board[r][c];
            }
        }

        return snapshot;
    }
}
