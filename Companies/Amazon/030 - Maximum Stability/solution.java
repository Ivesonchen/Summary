import java.util.*;
import java.math.*;

class Solution {
    public int maximumStability(int[] reliability, int[] availability) {
        int n = reliability.length;

        // Combine the arrays into a single 2D array: [ [reliability, availability], ... ]
        int[][] container = new int[n][2];
        for (int i = 0; i < n; i++) {
            container[i][0] = reliability[i];
            container[i][1] = availability[i];
        }

        // Sort by availability desc, if tie then by reliability desc
        Arrays.sort(container, new Comparator<int[]>() {
            @Override
            public int compare(int[] a, int[] b) {
                if (a[1] != b[1]) {
                    return b[1] - a[1]; // Descending order of availability
                } else {
                    return b[0] - a[0]; // Descending order of reliability
                }
            }
        });

        int curRelia = container[0][0], curAvail = container[0][1];
        int maxSta = curRelia * curAvail;

        for (int i = 1; i < n; i++) {
            curRelia += container[i][0];
            curAvail = container[i][1];
            maxSta = Math.max(maxSta, curRelia * curAvail);
        }

        return maxSta;

     }
}
