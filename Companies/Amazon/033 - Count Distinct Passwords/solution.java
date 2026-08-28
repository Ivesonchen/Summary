import java.util.*;
import java.math.*;

class Solution {
    public int countDistinctPasswords(String password) {
        int n = password.length();
        Map<Character, Integer> charCount = new HashMap<>();

        // Count the occurrences of each character in the password
        for (char ch : password.toCharArray()) {
            charCount.put(ch, charCount.getOrDefault(ch, 0) + 1);
        }

        int total = 1;
        for (int count : charCount.values()) {
            total += count * (n - count);
            n -= count;
        }

        return total;
     }
}
