import java.util.*;

public class Solution {
    public int maxRectangleArea(int[][] points) {
        Set<String> pointSet = new HashSet<>();
        for (int[] point : points) {
            pointSet.add(point[0] + "," + point[1]);
        }

        int maxArea = 0;

        // Check all pairs of points as potential diagonal corners
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                int x1 = points[i][0];
                int y1 = points[i][1];
                int x2 = points[j][0];
                int y2 = points[j][1];

                if (x1 == x2 || y1 == y2) {
                    continue;
                }

                String corner1 = x1 + "," + y2;
                String corner2 = x2 + "," + y1;

                if (pointSet.contains(corner1) && pointSet.contains(corner2)) {
                    int area = Math.abs(x2 - x1) * Math.abs(y2 - y1);
                    maxArea = Math.max(maxArea, area);
                }
            }
        }

        return maxArea;
    }
}
