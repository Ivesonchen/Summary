import java.util.*;
import java.math.*;

class Solution {
    public List<List<Integer>> splitStayCombinations(List<List<Integer>> listings, int start, int end) {
        int n = listings.size();

        List<Set<Integer>> availableDays = new ArrayList<>();
        for (List<Integer> listing : listings) {
            availableDays.add(new HashSet<>(listing));
        }

        int[] prefixEnd = new int[n];
        int[] suffixStart = new int[n];
        for (int i = 0; i < n; i++) {
            prefixEnd[i] = computePrefixEnd(availableDays.get(i), start, end);
            suffixStart[i] = computeSuffixStart(availableDays.get(i), start, end);
        }

        // Check single listings first
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (prefixEnd[i] >= end) {
                result.add(Arrays.asList(i));
            }
        }
        
        if (!result.isEmpty()) {
            return result;
        }

        // Create list of (listingId, prefixEnd) and sort by prefixEnd descending
        List<int[]> prefixList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (prefixEnd[i] >= start) { // Valid prefix
                prefixList.add(new int[] {i, prefixEnd[i]});
            }
        }
        prefixList.sort((a, b) -> Integer.compare(b[1], a[1])); // Sort by prefixEnd descending

        Set<List<Integer>> splitOptions = new HashSet<>();

        for (int j = 0; j < n; j++) {
            if (suffixStart[j] <= end) {
                int threshold = suffixStart[j] - 1;

                for (int[] prefix : prefixList) {
                    int i = prefix[0];
                    int prefixEndVal = prefix[1];

                    if (prefixEndVal < threshold) {
                        break; // Since sorted descending, no more valid options
                    }

                    if (i != j) {
                        // Ensure indices are sorted in ascending order
                        List<Integer> option = Arrays.asList(Math.min(i, j), Math.max(i, j));
                        splitOptions.add(option);
                    }
                }
            }
        }

        result.addAll(splitOptions);
        return result;
    }

    // Find maximum x such that listing covers [requestStart, x] contiguously
    private int computePrefixEnd(Set<Integer> availableDays, int requestStart, int requestEnd) {
        if (!availableDays.contains(requestStart)) {
            return requestStart - 1; // Cannot cover requestStart
        }

        // Scan forward from requestStart until we find a gap or reach requestEnd
        int current = requestStart;
        while (current <= requestEnd && availableDays.contains(current)) {
            current++;
        }
        return current - 1; // Last day we could cover
    }

    // Find minimum y such that listing covers [y, requestEnd] contiguously
    private int computeSuffixStart(Set<Integer> availableDays, int requestStart, int requestEnd) {
        if (!availableDays.contains(requestEnd)) {
            return requestEnd + 1; // Cannot cover requestEnd
        }

        // Scan backward from requestEnd until we find a gap or reach requestStart
        int current = requestEnd;
        while (current >= requestStart && availableDays.contains(current)) {
            current--;
        }
        return current + 1; // First day we could cover
    }
}
