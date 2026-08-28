import java.util.*;

class Solution {
    public int countMaximumDays(int[] lend, int[] payback) {
        int n = lend.length;
        int[][] lenders = new int[n][2];

        for (int i = 0; i < n; i++) {
            lenders[i][0] = lend[i];
            lenders[i][1] = payback[i];
        }

        Arrays.sort(lenders, (a, b) -> {
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[0], b[0]);
        });

        int currentDebt = 0;
        int days = 0;

        for (int[] lender : lenders) {
            if (lender[0] >= currentDebt) {
                currentDebt = lender[1];
                days++;
            }
        }

        return days;
    }
}
