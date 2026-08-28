import java.util.*;
import java.math.*;

class ConnectFour {
    private static final int ROWS = 6;
    private static final int COLS = 7;
    private String[][] board;

    public ConnectFour() {
        board = new String[ROWS][COLS];

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                board[i][j] = " ";
            }
        }
    }

    public String move(int col, String player) {
        // Find the lowest available row in the column
        int row = -1;
        for (int i = ROWS - 1; i >= 0; i--) {
            if (board[i][col].equals(" ")) {
                row = i;
                break;
            }
        }

        board[row][col] = player;

        if (checkWin(row, col, player)) {
            return player;
        }

        if (row == 0 && isBoardFull()) {
            return "DRAW";
        }

        return "PENDING";
    }

    private boolean checkWin(int row, int col, String player) {
        return checkDirection(row, col, player, 0, 1) || // horizontal
                checkDirection(row, col, player, 1, 0) || // vertical
                checkDirection(row, col, player, 1, 1) || // diagonal
                checkDirection(row, col, player, 1, -1); // anti-diagonal
    }

    private boolean checkDirection(int row, int col, String player, int deltaRow, int deltaCol) {
        int count = 1;

        // Check in positive direction
        int r = row + deltaRow;
        int c = col + deltaCol;
        while (r >= 0 && r < ROWS && c >= 0 && c < COLS && board[r][c].equals(player)) {
            count++;
            r += deltaRow;
            c += deltaCol;
        }

        // Check in negative direction
        r = row - deltaRow;
        c = col - deltaCol;
        while (r >= 0 && r < ROWS && c >= 0 && c < COLS && board[r][c].equals(player)) {
            count++;
            r -= deltaRow;
            c -= deltaCol;
        }

        return count >= 4;
    }

    private boolean isBoardFull() {
        for (int j = 0; j < COLS; j++) {
            if (board[0][j].equals(" ")) {
                return false;
            }
        }
        return true;
    }

    public String printBoard() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ROWS; i++) {
            sb.append("|");
            for (int j = 0; j < COLS; j++) {
                sb.append(board[i][j]).append("|");
            }
            if (i < ROWS - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
