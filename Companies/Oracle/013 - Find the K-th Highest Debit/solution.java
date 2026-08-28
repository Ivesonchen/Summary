import java.util.*;
import java.math.*;

class Solution {
    public int kthHighestDebt(String[][] transactions, int k) {
        // Map to track net balance: Positive (+) = Debt/Owe, Negative (-) = Credit/Lent
        Map<String, Integer> netDebt = new HashMap<>();

        for (String[] t : transactions) {
            String borrower = t[0], lender = t[1];
            int amount = Integer.parseInt(t[2]);

            // Update Borrower
            Integer b = netDebt.get(borrower);
            if (b == null) {
                b = 0;
            }
            netDebt.put(borrower, b + amount);

            // Update Lender
            Integer l = netDebt.get(lender);
            if (l == null) {
                l = 0;
            }
            netDebt.put(lender, l - amount);
        }

        TreeSet<Integer> positives = new TreeSet<>(Collections.reverseOrder());
        
        for (int debt : netDebt.values()) {
            if (debt > 0) {
                positives.add(debt);
            }
        }

        if (positives.size() < k) {
            return -1;
        }
        
        // Skip the top (k-1) values
        Iterator<Integer> it = positives.iterator();
        int skip = 1;
        while (skip < k) {
            it.next(); 
            skip = skip + 1;
        }
        
        return it.next();
    }
}
