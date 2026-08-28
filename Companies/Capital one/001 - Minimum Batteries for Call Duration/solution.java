import java.util.*;

class Solution {
    public int minBatteries(int callDuration, int[] usageDuration, int[] chargeTime) {
        int n = usageDuration.length;

        int[] usageTwice = new int[2 * n];
        int[] reqTwice = new int[2 * n];

        for (int i = 0; i < 2 * n; i++) {
            int idx = i % n;
            usageTwice[i] = usageDuration[idx];
            reqTwice[i] = usageDuration[idx] + chargeTime[idx];
        }

        long[] prefix = new long[2 * n + 1];
        for (int i = 0; i < 2 * n; i++) {
            prefix[i + 1] = prefix[i] + usageTwice[i];
        }

        int answer = n + 1;

        for (int start = 0; start < n; start++) {
            int maxReq = 0;

            for (int len = 1; len <= n; len++) {
                int end = start + len - 1;

                maxReq = Math.max(maxReq, reqTwice[end]);
                long sumUsage = prefix[end + 1] - prefix[start];

                long need = Math.min((long) callDuration, (long) maxReq);

                if (sumUsage >= need) {
                    answer = Math.min(answer, len);
                    break; 
                }
            }
        }

        return answer == n + 1 ? -1 : answer;
    }
}
