import java.util.*;
import java.math.*;

class Solution {
    public int countReversingTriples(List<Integer> array) {
        int count = 0;
        for (int i = 1; i < array.size() - 1; i++) {
            int left = 0;
            int right = 0;
            for (int j = 0; j < i; j++) {
                if (array.get(j) > array.get(i)) {
                    left++;
                }
            }
            for (int k = i + 1; k < array.size(); k++) {
                if (array.get(k) < array.get(i)) {
                    right++;
                }
            }
            count += left * right;
        }
        return count;
    }
}
