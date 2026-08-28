import java.util.*;
import java.math.*;

class Solution {
    public int[] arrayGeneratorService(int[] arr, String state, int m) {
        List<Integer> result = new ArrayList<>();
        char[] stateArray = state.toCharArray();
        int n = arr.length;

        for (int operation = 0; operation < m; operation++) {
            // Find the largest available element
            int maxAvailable = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                if (stateArray[i] == '1') {
                    maxAvailable = Math.max(maxAvailable, arr[i]);
                }
            }

            // Append the largest available element to result
            result.add(maxAvailable);

            // Update the state array
            List<Integer> list_idx = new ArrayList<>();
            for (int i = 1; i < n; i++) {
                if (stateArray[i] == '0' && stateArray[i - 1] == '1') {
                    list_idx.add(i);
                }
            }
            for(int idx:list_idx) stateArray[idx]='1';
        }
        return result.stream().mapToInt(Integer::intValue).toArray();
     }
}
