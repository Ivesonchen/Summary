import java.util.*;
import java.math.*;

class Solution {
    public int numberOfIdleDrives(int[][] coordinates) {
    // Map to store the minimum and maximum y-values for each unique x-coordinate
    Map<Integer, int[]> xMinMax = new HashMap<>();
    // Map to store the minimum and maximum x-values for each unique y-coordinate
    Map<Integer, int[]> yMinMax = new HashMap<>();

    // Iterate through each coordinate point
    for (int i = 0; i < coordinates.length; i++) {
        int xVal = coordinates[i][0];
        int yVal = coordinates[i][1];

        // If the x-coordinate is not yet in the map, initialize it with default min and max values
        xMinMax.putIfAbsent(xVal, new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE});
        // Similarly, initialize the y-coordinate in its map if not present
        yMinMax.putIfAbsent(yVal, new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE});

        // Update the min and max y-values for this x-coordinate
        int[] minMax = xMinMax.get(xVal);
        minMax[0] = Math.min(minMax[0], yVal); 
        minMax[1] = Math.max(minMax[1], yVal);  

        // Update the min and max x-values for this y-coordinate
        minMax = yMinMax.get(yVal);
        minMax[0] = Math.min(minMax[0], xVal);  
        minMax[1] = Math.max(minMax[1], xVal); 
    }

    // Use a set to collect unique endpoints represented as "x:y"
    Set<String> set = new HashSet<>();

    // For each unique x-coordinate, add both its min and max y endpoints to the set
    for (Map.Entry<Integer, int[]> entry : xMinMax.entrySet()) {
        set.add(entry.getKey() + ":" + entry.getValue()[0]); 
        set.add(entry.getKey() + ":" + entry.getValue()[1]); 
    }

    // For each unique y-coordinate, add both its min and max x endpoints to the set
    for (Map.Entry<Integer, int[]> entry : yMinMax.entrySet()) {
        set.add(entry.getValue()[0] + ":" + entry.getKey());
        set.add(entry.getValue()[1] + ":" + entry.getKey());
    }

    // The number of idle drives is calculated as:
    // Total number of points minus the number of unique endpoints identified.
    return coordinates.length - set.size();
    }
}
