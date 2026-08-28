import java.util.*;

class Solution {
    public int[] itemsSort(int[] items) {
        Map<Integer, Integer> freq = new HashMap<>();

        for (int item : items) {
            freq.put(item, freq.getOrDefault(item, 0) + 1);
        }

        List<Integer> values = new ArrayList<>(freq.keySet());
        values.sort((a, b) -> {
            int freqCompare = Integer.compare(freq.get(a), freq.get(b));
            if (freqCompare != 0) {
                return freqCompare;
            }
            return Integer.compare(a, b);
        });

        int[] result = new int[items.length];
        int index = 0;
        for (int value : values) {
            int count = freq.get(value);
            for (int i = 0; i < count; i = i + 1) {
                result[index] = value;
                index = index + 1;
            }
        }

        return result;
    }
}
