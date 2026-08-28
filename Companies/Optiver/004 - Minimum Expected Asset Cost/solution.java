import java.util.*;
import java.math.*;

class Solution {
    public double minExpectedCost(int n, int k, double a, double b, double p) {
        double[] prevDp = new double[k + 1];
        double expectedX = (a + b) / 2.0;
        double rangeLen = b - a;
        
        for (int i = 1; i <= n; i++) {
            double[] currDp = new double[k + 1];
            currDp[0] = expectedX + prevDp[0];
            
            for (int j = 1; j <= k; j++) {
                double costUse = p + prevDp[j - 1];
                double costKeepBase = prevDp[j];
                
                double threshold = costUse - costKeepBase;
                if (threshold <= a) {
                    currDp[j] = costUse;
                } else if (threshold >= b) {
                    currDp[j] = expectedX + costKeepBase;
                } else {
                    // Integrate min(X + costKeepBase, costUse) over [a, b]
                    double valKeep = (threshold * threshold - a * a) / 2.0 + costKeepBase * (threshold - a);
                    double valUse = costUse * (b - threshold);
                    currDp[j] = (valKeep + valUse) / rangeLen;
                }
            }
            
            prevDp = currDp;
        }
        
        return prevDp[k];
    }
}
