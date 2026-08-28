public class Solution {
    public int maximizeCustomers(int initialAmount, int[] transactions) {
        int n = transactions.length;
        int maxCustomers = 0;
        int balance = initialAmount;
        int start = 0;

        for (int end = 0; end < n; end++) {
            balance += transactions[end];

            while (balance < 0 && start <= end) {
                balance -= transactions[start];
                start++;
            }

            maxCustomers = Math.max(maxCustomers, end - start + 1);
        }

        return maxCustomers;
    }
}
