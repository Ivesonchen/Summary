class Solution {
    private static final int[][] DIRS = {{0, 1}, {1, 0}, {1, 1}};

    public int countMatches(char[][] matrix, String s) {
        int m = matrix.length;
        int n = matrix[0].length;
        int patternLen = s.length();

        int count = 0;

        for (int r = 0; r < m; r = r + 1) {
            for (int c = 0; c < n; c = c + 1) {
                if (matrix[r][c] != s.charAt(0)) {
                    continue;
                }

                for (int[] dir : DIRS) {
                    int dr = dir[0];
                    int dc = dir[1];

                    // Skip this direction if the full pattern would go out of bounds.
                    int endR = r + (patternLen - 1) * dr;
                    int endC = c + (patternLen - 1) * dc;
                    if (endR >= m || endC >= n) {
                        continue;
                    }

                    boolean matched = true;
                    for (int i = 0; i < patternLen; i = i + 1) {
                        if (matrix[r + i * dr][c + i * dc] != s.charAt(i)) {
                            matched = false;
                            break;
                        }
                    }
                    if (matched) {
                        count = count + 1;
                    }
                }
            }
        }

        return count;
    }
}
