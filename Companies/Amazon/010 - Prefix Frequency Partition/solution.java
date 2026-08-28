import java.util.*;
import java.math.*;

class Solution {
    public int countValidPartitions(String s) {
        int n = s.length();

        // Build prefix frequency matrix
        int[][] prefix = new int[n + 1][26];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i].clone();
            prefix[i + 1][s.charAt(i) - 'A']++;
        }

        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i != 0) {
                continue;
            }

            boolean valid = true;
            for (int blockStart = i; blockStart < n; blockStart += i) {
                for (int c = 0; c < 26; c++) {
                    int blockFreq = prefix[blockStart + i][c] - prefix[blockStart][c];
                    if (blockFreq != prefix[i][c]) {
                        valid = false;
                        break;
                    }
                }
                if (!valid) {
                    break;
                }
            }

            if (valid) {
                count++;
            }
        }

        return count;
    }
}
