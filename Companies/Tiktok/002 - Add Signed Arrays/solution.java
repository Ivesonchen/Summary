import java.util.*;
import java.math.*;

class Solution {
    public int addSignedArrays(char[] num1, char[] num2) {
        return parseArray(num1) + parseArray(num2);
    }

    private int parseArray(char[] num) {
        int result = 0;
        int startIndex = 0;
        boolean isNegative = false;

        // Check for negative sign
        if (num[0] == '-') {
            isNegative = true;
            startIndex = 1;
        }

        // Parse digits from left to right
        for (int i = startIndex; i < num.length; i++) {
            result = result * 10 + (num[i] - '0');
        }

        if (isNegative) {
            return -result;
        } else {
            return result;
        }
    }

}
