class Solution {
    private static final long MOD = 1_000_000_007L;

    public int countValidSchedules(int nProcesses, int nIntervals) {
        long exponent = nIntervals - 1;

        long powerTerm = modPow(nProcesses - 1, exponent, MOD);

        long result = (nProcesses * powerTerm) % MOD;
        return (int) result;
    }

    private long modPow(long base, long exp, long mod) {
        long result = 1L;
        base %= mod;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }
        return result;
    }
}
