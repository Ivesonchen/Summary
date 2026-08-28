import java.util.*;
import java.math.*;

class Solution {
    public boolean equalFrequency(String s) {
        Map<Character, Integer> charFreq = new HashMap<>();
        for (char c : s.toCharArray()) {
            charFreq.put(c, charFreq.getOrDefault(c, 0) + 1);
        }

        // Frequency of frequencies
        Map<Integer, Integer> freqCount = new HashMap<>();
        for (int freq : charFreq.values()) {
            freqCount.put(freq, freqCount.getOrDefault(freq, 0) + 1);
        }

        if (freqCount.size() == 1) {
            return true;
        }

        if (freqCount.size() > 2) {
            return false;
        }

        List<Map.Entry<Integer, Integer>> sortedEntries = new ArrayList<>(freqCount.entrySet());
        sortedEntries.sort(Map.Entry.comparingByKey());
        
        int f1 = sortedEntries.get(0).getKey();
        int c1 = sortedEntries.get(0).getValue();
        int f2 = sortedEntries.get(1).getKey();
        int c2 = sortedEntries.get(1).getValue();

        // A single character with frequency 1 can be removed.
        if (f1 == 1 && c1 == 1) {
            return true;
        }

        // One character's frequency is higher by 1.
        if (f2 == f1 + 1 && c2 == 1) {
            return true;
        }

        return false;
    }
}
