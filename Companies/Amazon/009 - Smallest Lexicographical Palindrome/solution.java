import java.util.*;
import java.math.*;

class Solution {
    public String findEncryptedPassword(String s) {
        // Array to count occurrences of each character
        int[] arr = new int[26];
        for (char c : s.toCharArray()) {
            arr[c - 'a']++;
        }

        // Initialize the left, middle, and right parts
        StringBuilder left = new StringBuilder();
        String middle = "";
        StringBuilder right = new StringBuilder();

        for (int i = 0; i < 26; i++) {
            if (arr[i] == 0) continue;
            char ch = (char) (i + 'a');
            if (arr[i] % 2 != 0) {
                middle = String.valueOf(ch); // Set the middle character for odd occurrences
                arr[i]--;
            }
            // Add half of the characters to the left and the other half to the right
            for (int j = 0; j < arr[i] / 2; j++) {
                left.append(ch);
                right.insert(0, ch);
            }
        }

        // Concatenate left, middle, and right to form the smallest palindrome
        return left.toString() + middle + right.toString();
    }
}
