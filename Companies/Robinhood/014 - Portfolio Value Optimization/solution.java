import java.util.*;
import java.math.*;

class Solution {
    public double portValOptimization(int m, List<List<String>> sec) {
        // Preprocess data
        List<double[]> secClean = new ArrayList<>();
        for (List<String> s : sec) {
            String id = s.get(0);
            double spot = Double.parseDouble(s.get(1));
            double sell = Double.parseDouble(s.get(2));
            double cnt = Double.parseDouble(s.get(3));
            double ratio = sell / spot;
            if (ratio > 1) {
                secClean.add(new double[]{spot, sell, cnt, ratio});
            }
        }

        // sort by ratio (element at index 3) in descending order
        Collections.sort(secClean, new Comparator<double[]>() {
            public int compare(double[] a, double[] b) {
                return Double.compare(b[3], a[3]);
            }
        });

        double rslt = 0;
        double mVal = m; // using a double variable for m to support fractional calculations
        for (double[] s : secClean) {
            double mUnits = mVal / s[0];
            if (mUnits > s[2]) {
                mVal -= s[2] * s[0];
                rslt += s[2] * s[1];
            } else {
                rslt += mUnits * s[1];
                return rslt;
            }
        }
        return rslt + mVal;
    }
}
