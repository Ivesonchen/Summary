class Solution {

    public int minTimeDiff(int n, int e1, int t1, int e2, int c) {
        // binary search: find last k where elevator time <= stair time 
        int lo = 1;
        int hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            int diff = computeDiff(mid, n, e1, t1, e2, c);
            if (diff <= 0) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }

        // check both sides of the crossover
        int best = Math.abs(computeDiff(lo, n, e1, t1, e2, c));
        if (lo + 1 <= n) {
            best = Math.min(best, Math.abs(computeDiff(lo + 1, n, e1, t1, e2, c)));
        }

        return best;
    }

    private int computeDiff(int k, int n, int e1, int t1, int e2, int c) {
        int elevatorTime = k * t1;
        int currEnergy = k * e1;
        int stairTime = 0;
        int stairFloors = n - k;

        for (int i = 0; i < stairFloors; i++) {
            if (currEnergy <= 0) {
                return Integer.MIN_VALUE / 2;
            }
            stairTime = stairTime + (c + currEnergy - 1) / currEnergy;
            currEnergy = currEnergy - e2;
        }

        return elevatorTime - stairTime;
    }
}
