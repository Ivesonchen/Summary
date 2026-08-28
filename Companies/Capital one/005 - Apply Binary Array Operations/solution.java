import java.util.*;
import java.math.*;

class Solution {
    public String applyBinaryArrayOperations(int[] arr, String[] ops) {
        for (String op : ops) {
            String[] parts = op.split(" ");
            int type = Integer.parseInt(parts[0]);

            if (type == 1) {
                // find leftmost 0 and set to 1
                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] == 0) {
                        arr[i] = 1;
                        break;
                    }
                }
            } else if (type == 2) {
                int idx = Integer.parseInt(parts[1]);
                arr[idx] = 0;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int val : arr) {
            sb.append(val);
        }

        return sb.toString();
    }
}
