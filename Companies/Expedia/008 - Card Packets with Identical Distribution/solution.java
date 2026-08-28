import java.util.*;

class Solution {
    public int cardPackets(int[] cardTypes) {
        int maxVal = 0;
        for (int count : cardTypes) {
            if (count > maxVal) {
                maxVal = count;
            }
        }

        int upperBound = Math.max(2, maxVal);
        int best = Integer.MAX_VALUE;

        for (int p = 2; p <= upperBound; p++) {
            int total = 0;
            
            for (int count : cardTypes) {
                int remainder = count % p;
                if (remainder != 0) {
                    total = total + (p - remainder);
                }
                if (total >= best) {
                    break;
                }
            }
            if (total < best) {
                best = total;
            }
        }

        return best;
    }
}
