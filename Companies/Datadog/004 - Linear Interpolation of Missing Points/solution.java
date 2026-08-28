import java.util.*;
import java.math.*;

class Solution {
    public List<List<Integer>> interpolatePoints(List<List<Integer>> points, int interval) {
        List<List<Integer>> res = new ArrayList<>();

        for (int i = 0; i < points.size() - 1; i++) {
            int x1 = points.get(i).get(0);
            int y1 = points.get(i).get(1);
            int x2 = points.get(i + 1).get(0);
            int y2 = points.get(i + 1).get(1);

            // always include the left endpoint
            if (i == 0) {
                res.add(Arrays.asList(x1, y1));
            }

            int dx = x2 - x1;
            int dy = y2 - y1;

            int cur_x = x1 + interval;
            while (cur_x < x2) {
                double ratio = (double)(cur_x - x1) / dx;
                double cur_y = y1 + ratio * dy;
                res.add(Arrays.asList(cur_x, (int)cur_y));
                cur_x = cur_x + interval;
            }

            // include the right endpoint
            res.add(Arrays.asList(x2, y2));
        }

        return res;
    }
}
