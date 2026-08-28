import java.util.*;
import java.math.*;

public class Solution {
    public String smallestNumber(int[] digits) {
        int[] freq = new int[10];
        for (int digit : digits) {
            freq[digit] = freq[digit] + 1;
        }

        StringBuilder result = new StringBuilder();
        for (int digit = 0; digit <= 9; digit++) {
            while (freq[digit] > 0) {
                freq[digit] = freq[digit] - 1;
                result.append(digit); // append digits in ascending order
            }
        }

        int index = 0;
        while (index < result.length() && result.charAt(index) == '0') {
            index = index + 1; // skip leading zeros
        }
        return (index == result.length()) ? "0" : result.substring(index);
    }
}
