import java.util.*;
import java.math.*;

class Solution {
    // initialize position map
    private  Map<Character, int[]> positionMap = new HashMap<>();

    // Find path
    public String findPath(String word) {

        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        int idx = 0;
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 5 && idx < alphabet.length(); col++) {
                positionMap.put(alphabet.charAt(idx), new int[]{row, col});
                idx++;
            }
        }
        
        StringBuilder path = new StringBuilder();
        int[] currentPos = {0, 0};

        for (char target : word.toCharArray()) {
            int[] targetPos = positionMap.get(target);

            // first move top to bottom
            while (currentPos[0] < targetPos[0]) {
                path.append('D');
                currentPos[0]++;
            }
            while (currentPos[0] > targetPos[0]) {
                path.append('U');
                currentPos[0]--;
            }

            // then move left to right
            while (currentPos[1] < targetPos[1]) {
                path.append('R');
                currentPos[1]++;
            }
            while (currentPos[1] > targetPos[1]) {
                path.append('L');
                currentPos[1]--;
            }

            // arrive destination，mark it as '!'
            path.append('!');
        }

        return path.toString();
    }
}
