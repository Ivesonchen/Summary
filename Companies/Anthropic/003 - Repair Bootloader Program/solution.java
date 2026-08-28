import java.util.*;
import java.math.*;

class Solution {
    public int findLoopStart(String[] instructions) {
        boolean[] seen = new boolean[instructions.length];
        int index = 0;
        
        while (index < instructions.length && !seen[index]) {
            seen[index] = true;
            String[] parts = instructions[index].split(" ");
            String op = parts[0];
            int value = Integer.parseInt(parts[1]);

            if (op.equals("plus") || op.equals("next")) {
                index += 1;
            } else {
                index += value;
            }
        }

        if (index == instructions.length) {
            return -1;
        }

        return index;
    }
}
