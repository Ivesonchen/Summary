import java.util.*;

class Transaction {
    String id;
    long fee;
    long size;

    Transaction(String id, long fee, long size) {
        this.id = id;
        this.fee = fee;
        this.size = size;
    }
}

public class Solution {
    public List<String> mineBlock(String[] transactionIds, int[] fees, int[] sizes, int blockSize) {
        int n = transactionIds.length;
        Transaction[] txs = new Transaction[n];
        for (int i = 0; i < n; i = i + 1) {
            txs[i] = new Transaction(transactionIds[i], fees[i], sizes[i]);
        }

        // tie-break: higher fee → smaller size → smaller id.
        Arrays.sort(txs, (a, b) -> {
            // Compare "fee/size" ratios using cross multiplication to avoid floating point
            long crossA = a.fee * b.size;
            long crossB = b.fee * a.size;

            if (crossA != crossB) return crossA > crossB ? -1 : 1;
            if (a.fee != b.fee) return a.fee > b.fee ? -1 : 1;
            if (a.size != b.size) return a.size < b.size ? -1 : 1;
            return a.id.compareTo(b.id);
        });

        List<String> result = new ArrayList<>();
        long remaining = blockSize;
        for (Transaction tx : txs) {
            if (tx.size <= remaining) {
                result.add(tx.id);
                remaining = remaining - tx.size;
            }
        }
        return result;
    }
}
