import java.util.*;

class Transaction {
    String txnId;
    String accountId;
    int amount;
    int timestamp;
    
    Transaction(String txnId, String accountId, int amount, int timestamp) {
        this.txnId = txnId;
        this.accountId = accountId;
        this.amount = amount;
        this.timestamp = timestamp;
    }
}

public class Solution {
    public Map<String, Object> processTransactions(List<String> transactions) {
        Map<String, Integer> accountBalances = new HashMap<>();
        
        List<Transaction> parsedTxns = new ArrayList<>();
        for (String transaction : transactions) {
            String[] parts = transaction.split(",");
            String txnId = parts[0];
            String accountId = parts[1];
            int amount = Integer.parseInt(parts[2]);
            int timestamp = Integer.parseInt(parts[3]);
            parsedTxns.add(new Transaction(txnId, accountId, amount, timestamp));
        }
        
        parsedTxns.sort(Comparator.comparingInt(x -> x.timestamp));
        
        // Process transactions
        for (Transaction txn : parsedTxns) {
            accountBalances.putIfAbsent(txn.accountId, 0);
            accountBalances.put(txn.accountId, accountBalances.get(txn.accountId) + txn.amount);
        }
        
        Map<String, Integer> nonZeroBalances = new HashMap<>();
        for (Map.Entry<String, Integer> entry : accountBalances.entrySet()) {
            if (entry.getValue() != 0) {
                nonZeroBalances.put(entry.getKey(), entry.getValue());
            }
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("balances", nonZeroBalances);
        return result;
    }

    public static void main(String[] args) {
        System.out.println("========== Test case 1: ==========");
        Map<String, Object> res1 = new Solution().processTransactions(List.of(
            "txn_01,user_A,1000,1",
            "txn_02,user_A,500,2",
            "txn_03,company_X,400,3",
            "txn_04,company_X,-400,4"
        ));
        System.out.println(res1);
        // Expected: 
        // {
        //   "balances": {
        //     "user_A": 1500
        //   }
        // }
        
        System.out.println("========== Test case 2: ==========");
        Map<String, Object> res2 = new Solution().processTransactions(List.of(
            "txn_05,alice,200,1",
            "txn_06,bob,300,2",
            "txn_07,alice,100,3"
        ));
        System.out.println(res2);
        // Expected:
        // {
        //   "balances": {
        //     "alice": 300,
        //     "bob": 300
        //   }
        // }
        
        System.out.println("========== Test case 3: ==========");
        Map<String, Object> res3 = new Solution().processTransactions(List.of(
            "txn_08,acc1,5000,10",
            "txn_09,acc2,-1500,5",
            "txn_10,acc1,-2000,15",
            "txn_11,acc3,7500,20",
            "txn_12,acc2,2000,8",
            "txn_13,acc1,-1500,12",
            "txn_14,acc3,-3000,25",
            "txn_15,acc4,10000,30",
            "txn_16,acc2,-500,18",
            "txn_17,acc4,-10000,35",
            "txn_18,acc1,500,22"
        ));
        System.out.println(res3);
        // Expected:
        // {
        //   "balances": {
        //     "acc1": 2000,
        //     "acc3": 4500
        //   }
        // }
        
        System.out.println("========== Test case 4: ==========");
        Map<String, Object> res4 = new Solution().processTransactions(List.of(
            "txn_19,zero1,1000,1",
            "txn_20,zero1,-1000,2",
            "txn_21,zero2,500,3",
            "txn_22,zero2,-500,4"
        ));
        System.out.println(res4);  // Expected: {"balances": {}}
    }
}
