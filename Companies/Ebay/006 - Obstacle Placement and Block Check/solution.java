import java.util.*;

class Solution {
    public String processOperations(List<List<Integer>> operations) {
        TreeSet<Integer> obstacles = new TreeSet<>();
        StringBuilder result = new StringBuilder();

        for (List<Integer> op : operations) {
            int type = op.get(0);
            if (type == 1) {
                obstacles.add(op.get(1));
            } else {
                int x = op.get(1);
                int size = op.get(2);
                // Check if any obstacle falls in [x - size, x - 1].
                Integer nearest = obstacles.floor(x - 1);
                if (nearest != null && nearest >= x - size) {
                    result.append('0');
                } else {
                    result.append('1');
                }
            }
        }

        return result.toString();
    }
}
