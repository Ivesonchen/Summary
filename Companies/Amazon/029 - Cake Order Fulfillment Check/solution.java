public class Solution {

    public int getCompletedOrders(int[] stock, int[][] orders) {
        int completedOrders = 0;
        for (int[] order : orders) {
            // Check if we can fully fulfill the order
            boolean canFulfill = true;
            for (int i = 0; i < 3; i++) {
                if (stock[i] < order[i]) {
                    canFulfill = false;
                    break;
                }
            }
            // Deduct stock for all requested cake types, up to available stock
            for (int i = 0; i < 3; i++) {
                int deduction = Math.min(order[i], stock[i]);
                stock[i] -= deduction;
            }
            if (canFulfill) {
                completedOrders++;
            }
        }
        return completedOrders;
    }
}
