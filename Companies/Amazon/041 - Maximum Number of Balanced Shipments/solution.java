import java.util.*;
import java.math.*;

class Solution {
    public int maximumNumberOfBalancedShipments(int[] weights) {
        int maxWeight = Integer.MIN_VALUE;
        int shipments = 0;
        for (int weight : weights) {
            if (weight < maxWeight) {
                shipments++;  // End the current shipment and start a new one
                maxWeight = -1;  // Reset for the next shipment
            } else {
                maxWeight = Math.max(maxWeight, weight);  // Update the max weight
            }
        }
        // If the last parcel's weight is not the maximum, it can form a balanced shipment
        if (maxWeight != -1 && weights[weights.length - 1] != maxWeight) {
            shipments++;
        }
        return shipments;
     }
}
