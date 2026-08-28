import java.util.*;
import java.math.*;

class Solution {
    public String itoa(int value) {
        if (value == 0) {
            return "0";
        }

        List<Character> chars = new ArrayList<>();
        long number = value;

        if (number < 0) {
            chars.add('-');
            number = -number;
        }

        List<Character> digits = new ArrayList<>();
        while (number > 0) {
            digits.add((char)('0' + (number % 10)));
            number /= 10;
        }

        int left = 0;
        int right = digits.size() - 1;
        while (left < right) {
            char temp = digits.get(left);
            digits.set(left, digits.get(right));
            digits.set(right, temp);
            left++;
            right--;
        }

        chars.addAll(digits);
        
        StringBuilder result = new StringBuilder();
        for (char c : chars) {
            result.append(c);
        }
        return result.toString();
    }
}
