import java.util.*;
import java.math.*;

class Solution {
    public boolean canForm(char[][] blocks, String target) {
        int m = blocks.length;
        int n = target.length();

        if (n > m) return false;  // Not enough blocks to cover all characters

        // Map each letter A–Z to the list of block indices that contain it
        List<Integer>[] charToBlocks = new List[26];
        for (int i = 0; i < 26; i++) {
            charToBlocks[i] = new ArrayList<>();
        }
        
        for (int i = 0; i < m; i++) {
            for (char c : blocks[i]) {
                charToBlocks[c - 'A'].add(i);
            }
        }

        boolean[] used = new boolean[m];
        return dfs(0, blocks, target, used, charToBlocks);
    }
    
    private boolean dfs(int pos, char[][] blocks, String target, boolean[] used, List<Integer>[] charToBlocks) {
        if (pos == target.length()) {
            return true; // All characters matched
        }

        char c = target.charAt(pos);
        for (int blockIdx : charToBlocks[c - 'A']) {
            if (!used[blockIdx]) {
                used[blockIdx] = true;
                if (dfs(pos + 1, blocks, target, used, charToBlocks)) {
                    return true;
                }
                used[blockIdx] = false; // backtrack
            }
        }
        return false;
    }
}
