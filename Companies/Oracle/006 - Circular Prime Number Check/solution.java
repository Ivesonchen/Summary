import java.util.*;
import java.math.*;

class Solution {
    public boolean isCircularPrime(int n) {
        if (n < 2) return false;

        int len = digits(n);
        long base = (long) Math.pow(10, len - 1);
        long cur = n;

        for (int i = 0; i < len; i++) {
            if (!isPrime(cur)) return false;

            // Move head to tail
            long first = cur / base;
            long rest = cur % base;
            cur = rest * 10 + first;
        }
        return true;
    }

    private boolean isPrime(long x) {
        if (x < 2) return false;
        if (x == 2) return true;
        if (x % 2 == 0) return false;

        long limit = (long) Math.sqrt(x);
        for (long d = 3; d <= limit; d += 2) {
            if (x % d == 0) return false;
        }
        return true;
    }

    private int digits(int x) {
        return String.valueOf(x).length();
    }
}
