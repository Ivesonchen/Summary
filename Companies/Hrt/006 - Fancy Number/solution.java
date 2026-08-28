import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> toBaseFour(int n) {
        if (n == 0) {
            return Arrays.asList(0);
        }

        List<Integer> digits = new ArrayList<>();
        int value = n;
        while (value > 0) {
            digits.add(value % 4);
            value /= 4;
        }

        Collections.reverse(digits);
        return digits;
    }

    public int countFancy(int n) {
        if (n <= 1) {
            return 0;
        }

        List<Integer> digits = toBaseFour(n);
        int size = digits.size();
        int total = 0;

        int length = 1;
        while (length < size) {
            total += 1 << (length - 1);
            length++;
        }

        if (digits.get(0) == 0) {
            return total;
        }
        if (digits.get(0) > 1) {
            return total + (1 << (size - 1));
        }

        int index = 1;
        while (index < size) {
            int digit = digits.get(index);
            int remain = size - index - 1;

            // Count choices that make the current prefix smaller than n.
            if (digit == 1) {
                total += 1 << remain;
            } else if (digit > 1) {
                total += 1 << (remain + 1);
                return total;
            }

            index++;
        }

        return total;
    }
}
