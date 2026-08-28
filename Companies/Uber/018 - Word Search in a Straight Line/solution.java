import java.util.*;
import java.math.*;

class Solution {
    public boolean wordSearch(String[][] board, String word) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return false;
        }
        
        int numRows = board.length;
        int numCols = board[0].length;
        int wordLen = word.length();
        
        // Directions: Right, Left, Down, Up, Down-Right, Down-Left, Up-Right, Up-Left
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
        
        for (int r = 0; r < numRows; r++) {
            for (int c = 0; c < numCols; c++) {
                if (board[r][c].equals(String.valueOf(word.charAt(0)))) {
                    for (int[] direction : directions) {
                        int dr = direction[0];
                        int dc = direction[1];
                        
                        // Check if the word can be formed in this direction
                        boolean found = true;
                        for (int k = 1; k < wordLen; k++) {
                            int nextR = r + k * dr;
                            int nextC = c + k * dc;
                            
                            if (!(nextR >= 0 && nextR < numRows && nextC >= 0 && nextC < numCols && board[nextR][nextC].equals(String.valueOf(word.charAt(k))))) {
                                found = false;
                                break;
                            }
                        }
                        
                        if (found) {
                            return true;
                        }
                    }
                }
            }
        }
        
        return false;
    }
}
