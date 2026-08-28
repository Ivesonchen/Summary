class Solution {
    public int countDropped(int[] requestsTime) {
        int dropped = 0;

        for (int i = 0; i < requestsTime.length; i++) {
            int currentTime = requestsTime[i];

            // Rule 1: More than 3 requests in the same second.
            if (i >= 3 && currentTime == requestsTime[i - 3]) {
                dropped++;
                continue;
            }

            // Rule 2: More than 20 requests within any 10-second window.
            if (i >= 20 && currentTime - requestsTime[i - 20] < 10) {
                dropped++;
                continue;
            }

            // Rule 3: More than 60 requests within any 60-second window.
            if (i >= 60 && currentTime - requestsTime[i - 60] < 60) {
                dropped++;
            }
        }

        return dropped;
    }
}
