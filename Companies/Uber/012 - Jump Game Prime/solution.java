import java.util.*;

class Solution {

    public int maxSumJump(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return nums[0];
        }

        // Find all primes in [0, n-1]
        boolean[] sieve = new boolean[n];
        Arrays.fill(sieve, true);
        sieve[0] = false;
        sieve[1] = false;
        for (int p = 2; (long) p * p < n; p++) {
            if (sieve[p]) {
                for (int mul = p * p; mul < n; mul += p) {
                    sieve[mul] = false;
                }
            }
        }

        // Collect valid jump sizes: primes whose last digit is 3, sorted ascending
        List<Integer> prime3List = new ArrayList<>();
        for (int v = 3; v < n; v++) {
            if (sieve[v] && v % 10 == 3) {
                prime3List.add(v);
            }
        }
        int[] prime3 = new int[prime3List.size()];
        for (int i = 0; i < prime3List.size(); i++) {
            prime3[i] = prime3List.get(i);
        }

        // dp[i] = max collected sum when landing on index i
        int[] dp = new int[n];
        int negInf = Integer.MIN_VALUE / 2;
        Arrays.fill(dp, negInf);
        dp[0] = nums[0];

        for (int i = 1; i < n; i++) {
            int best = dp[i - 1];

            for (int j = 0; j < prime3.length; j++) {
                int step = prime3[j];
                if (step > i) {
                    break; // All remaining steps are also too large
                }
                if (dp[i - step] > best) {
                    best = dp[i - step];
                }
            }

            dp[i] = best + nums[i];
        }

        return dp[n - 1];
    }
}
