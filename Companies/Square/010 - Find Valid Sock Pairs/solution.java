import java.util.*;

public class Solution {
    public List<List<Integer>> pairSocks(int[] ids, String[] colors, String[] feet) {
        if (ids == null || ids.length == 0) {
            return new ArrayList<>();
        }

        // Key: color, Value: A list containing two lists: index 0 for left, index 1 for right.
        Map<String, List<List<Integer>>> socksByColor = new HashMap<>();

        // Group socks by color and then by foot.
        for (int i = 0; i < ids.length; i = i + 1) {
            String color = colors[i];
            int id = ids[i];
            String foot = feet[i];

            List<List<Integer>> socksOfColor = socksByColor.get(color);
            if (socksOfColor == null) {
                socksOfColor = new ArrayList<>();
                socksOfColor.add(new ArrayList<>());
                socksOfColor.add(new ArrayList<>());
                socksByColor.put(color, socksOfColor);
            }

            if (foot.equals("left")) {
                socksOfColor.get(0).add(id);
            } else {
                socksOfColor.get(1).add(id);
            }
        }

        List<List<Integer>> result = new ArrayList<>();

        // Iterate through the grouped socks to form pairs.
        for (List<List<Integer>> socksOfColor : socksByColor.values()) {
            List<Integer> leftSocks = socksOfColor.get(0);
            List<Integer> rightSocks = socksOfColor.get(1);

            // The number of pairs is the minimum of the counts of left and right socks.
            int numPairs = Math.min(leftSocks.size(), rightSocks.size());

            for (int i = 0; i < numPairs; i = i + 1) {
                result.add(Arrays.asList(leftSocks.get(i), rightSocks.get(i)));
            }
        }

        return result;
    }
}
