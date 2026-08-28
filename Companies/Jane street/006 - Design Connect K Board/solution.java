import java.util.*;

class ConnectKGame {
    private final int k;
    private final Map<Integer, List<Character>> columns;

    public ConnectKGame(int k) {
        this.k = k;
        this.columns = new HashMap<>();
    }

    public String move(char player, int column) {
        if (!columns.containsKey(column)) {
            columns.put(column, new ArrayList<>());
        }
        columns.get(column).add(0, player); // index 0 = height 0; existing pieces shift up

        char opponent = (player == 'B') ? 'R' : 'B';

        boolean playerWins = checkVertical(player, column) || checkAnyHorizontal(player, column)
                || checkAnyDiagonal(player, column);

        // Vertical omitted: shifting can't newly form a vertical run for the opponent.
        boolean opponentWins = checkAnyHorizontal(opponent, column) || checkAnyDiagonal(opponent, column);

        if (playerWins && opponentWins) {
            return "DRAW";
        }
        if (playerWins) {
            return player + " WINS";
        }
        if (opponentWins) {
            return opponent + " WINS";
        }
        return "NO WINNER";
    }

    public String printBoard() {
        if (columns.isEmpty()) {
            return "";
        }
        int minCol = Collections.min(columns.keySet());
        int maxCol = Collections.max(columns.keySet());
        int maxHeight = 0;
        for (List<Character> colPieces : columns.values()) {
            maxHeight = Math.max(maxHeight, colPieces.size() - 1);
        }

        StringBuilder sb = new StringBuilder();
        for (int h = maxHeight; h >= 0; h--) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            for (int col = minCol; col <= maxCol; col++) {
                sb.append(getPiece(col, h));
            }
        }
        return sb.toString();
    }

    private boolean checkVertical(char player, int col) {
        List<Character> colPieces = columns.get(col);
        if (colPieces.size() < k) {
            return false;
        }
        for (int h = 0; h < k; h++) {
            if (colPieces.get(h) != player) {
                return false;
            }
        }
        return true;
    }

    private boolean checkAnyHorizontal(char player, int col) {
        int colHeight = columns.get(col).size();
        for (int h = 0; h < colHeight; h++) {
            if (checkHorizontal(player, col, h)) {
                return true;
            }
        }
        return false;
    }

    private boolean checkHorizontal(char player, int centerCol, int height) {
        int count = 0;
        for (int col = centerCol - k + 1; col <= centerCol + k - 1; col++) {
            if (getPiece(col, height) == player) {
                count++;
                if (count >= k) {
                    return true;
                }
            } else {
                count = 0;
            }
        }
        return false;
    }

    private boolean checkAnyDiagonal(char player, int col) {
        int colHeight = columns.get(col).size();
        for (int h = 0; h < colHeight; h++) {
            if (checkDiagonalLine(player, col, h, 1)) {
                return true;
            }
            if (checkDiagonalLine(player, col, h, -1)) {
                return true;
            }
        }
        return false;
    }

    private boolean checkDiagonalLine(char player, int centerCol, int height, int dh) {
        int count = 0;
        for (int i = -(k - 1); i <= k - 1; i++) {
            int h = height + i * dh;
            if (h < 0) {
                count = 0;
                continue;
            }
            if (getPiece(centerCol + i, h) == player) {
                count++;
                if (count >= k)
                    return true;
            } else {
                count = 0;
            }
        }
        return false;
    }

    private char getPiece(int col, int height) {
        List<Character> colPieces = columns.get(col);
        if (colPieces == null || height >= colPieces.size()) {
            return '.';
        }
        return colPieces.get(height);
    }
}
