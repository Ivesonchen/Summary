import java.util.*;
import java.math.*;

class Solution {
    public String decode(String[] text) {
        int i = 0;
        String[] coords = text[i].substring(1, text[i].length() - 1).split(", ");
        int x = Integer.parseInt(coords[0]);
        int y = Integer.parseInt(coords[1]);

        List<String> board = new ArrayList<>();
        i++;
        while (i < text.length && !text[i].trim().isEmpty()) {
            board.add(0, text[i]); // reversely add the line
            i++;
        }

        return String.valueOf(board.get(y).charAt(x));
    }
}
