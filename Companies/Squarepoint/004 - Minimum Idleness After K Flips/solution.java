import java.util.*;
import java.math.*;

class Solution {
    public int findMinimumIdleness(String s, int k) {
        int lo = 1, hi = s.length();
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (can(s, k, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
    
    private boolean can(String s, int k, int L) {
        if (L == 1) {
            int mis1 = 0, mis2 = 0;
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
                if (ch != (i % 2 == 0 ? 'a' : 'b')) {
                    mis1++;
                }
                if (ch != (i % 2 == 0 ? 'b' : 'a')) {
                    mis2++;
                }
            }
            return Math.min(mis1, mis2) <= k;
        } else {
            int flips = 0;
            int i = 0;
            while (i < s.length()) {
                int j = i;
                while (j < s.length() && s.charAt(j) == s.charAt(i)) {
                    j++;
                }
                flips += (j - i) / (L + 1);
                if (flips > k) {
                    return false;
                }
                i = j;
            }
            return true;
        }
    }
}
