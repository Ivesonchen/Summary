import java.util.*;

class Solution {
    public int[] findUniqueCommonLine(String[] lines1, String[] lines2) {
        Map<String, Integer> count1 = new HashMap<>();
        Map<String, Integer> count2 = new HashMap<>();
        Map<String, Integer> index2 = new HashMap<>();

        for (int i = 0; i < lines1.length; i++) {
            count1.put(lines1[i], count1.getOrDefault(lines1[i], 0) + 1);
        }

        for (int i = 0; i < lines2.length; i++) {
            count2.put(lines2[i], count2.getOrDefault(lines2[i], 0) + 1);
            if (!index2.containsKey(lines2[i])) {
                index2.put(lines2[i], i);
            }
        }

        for (int i = 0; i < lines1.length; i++) {
            String line = lines1[i];
            if (count1.get(line) == 1 && count2.getOrDefault(line, 0) == 1) {
                return new int[] {i, index2.get(line)};
            }
        }

        return new int[] {-1, -1};
    }
}
