import java.util.*;

class Solution {
    public boolean isAccepted(String input) {
        int state = 1;

        for (char c : input.toCharArray()) {
            if (c == 'b') {
                state = state % 3 + 1;
            }
        }

        return state == 3;
    }
}
