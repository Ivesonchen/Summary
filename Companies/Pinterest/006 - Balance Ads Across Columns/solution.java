import java.util.*;

public class Solution {
    public List<List<Integer>> arrangeAds(int[] heights) {
        List<Integer> leftColumn = new ArrayList<>();
        List<Integer> rightColumn = new ArrayList<>();
        int leftHeight = 0;
        int rightHeight = 0;

        for (int height : heights) {
            if (leftHeight <= rightHeight) {
                leftColumn.add(height);
                leftHeight += height;
            } else {
                rightColumn.add(height);
                rightHeight += height;
            }
        }

        return Arrays.asList(leftColumn, rightColumn);
    }
}
