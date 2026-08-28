import java.util.*;
import java.math.*;

class Solution {
    public String nextPalindrome(String n) {
        int len = n.length();

        // Corner case: For n is all 9's like "999"
        if (n.chars().allMatch(c -> c == '9')) {
            return "1" + "0".repeat(len - 1) + "1";
        }

        // Get the left half (including middle for odd length)
        String leftHalf = n.substring(0, (len + 1) / 2);

        // Generate palindrome from left half
        String palindrome = generatePalindrome(leftHalf, n);

        // If generated palindrome is greater than n, return it
        if (Long.parseLong(palindrome) > Long.parseLong(n)) {
            return palindrome;
        }

        // Otherwise, increment the left half and generate new palindrome
        leftHalf = String.valueOf(Long.parseLong(leftHalf) + 1);
        return generatePalindrome(leftHalf, n);
    }

    private String generatePalindrome(String half, String n) {
        if (n.length() % 2 == 0) {
            return half + new StringBuilder(half).reverse().toString();
        } else {
            return half + new StringBuilder(half.substring(0, half.length() - 1)).reverse().toString();
        }
    }
}
