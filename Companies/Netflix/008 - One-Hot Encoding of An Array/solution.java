import java.util.*;

public class Solution {
    public int[][] oneHotEncode(int[] arr) {
        // Collect unique elements and sort them
        Set<Integer> set = new HashSet<>();
        for (int num : arr) {
            set.add(num);
        }
        List<Integer> uniqueList = new ArrayList<>(set);
        Collections.sort(uniqueList);

        // Map unique values to their column indices
        Map<Integer, Integer> valToIdx = new HashMap<>();
        int idx = 0;
        for (int val : uniqueList) {
            valToIdx.put(val, idx);
            idx = idx + 1;
        }
        int colCount = uniqueList.size();
        int rowCount = arr.length;

        // Fill one-hot matrix
        int[][] res = new int[rowCount][colCount];
        for (int i = 0; i < rowCount; i = i + 1) {
            int col = valToIdx.get(arr[i]);
            res[i][col] = 1;
        }
        return res;
    }
}
