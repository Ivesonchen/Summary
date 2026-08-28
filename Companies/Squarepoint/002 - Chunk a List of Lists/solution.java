import java.util.*;
import java.math.*;

class Solution {
    public List<List<Integer>> bufferStream(List<List<Integer>> data, int k) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> buffer = new ArrayList<>();

        for (List<Integer> chunk : data) {
            for (Integer value : chunk) {
                buffer.add(value);

                if (buffer.size() == k) {
                    result.add(buffer);
                    buffer = new ArrayList<>();
                }
            }
        }

        if (!buffer.isEmpty()) {
            result.add(buffer);
        }

        return result;
    }
}
