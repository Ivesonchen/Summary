import java.util.*;
import java.math.*;

public class Solution {

    public String findAnagram(String[] words, String s) {
        for (String word : words) {
            if (hasAnagramSubstring(word, s)) {
                return word;
            }
        }
        return "";
    }

    private boolean hasAnagramSubstring(String word, String s) {
        int wordLen = word.length();
        if (wordLen > s.length()) {
            return false;
        }

        // Get frequency array for the word
        int[] wordFreq = new int[26];
        for (char c : word.toCharArray()) {
            wordFreq[c - 'a']++;
        }

        int[] windowFreq = new int[26];

        for (int i = 0; i < wordLen; i++) {
            windowFreq[s.charAt(i) - 'a']++;
        }

        // Check if first window is an anagram
        if (Arrays.equals(wordFreq, windowFreq)) {
            return true;
        }

        // Slide the window through the rest of string
        for (int i = wordLen; i < s.length(); i++) {
            windowFreq[s.charAt(i) - 'a']++;

            windowFreq[s.charAt(i - wordLen) - 'a']--;

            if (Arrays.equals(wordFreq, windowFreq)) {
                return true;
            }
        }

        return false;
    }
}
