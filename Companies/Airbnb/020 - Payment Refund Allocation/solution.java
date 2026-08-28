import java.util.*;
import java.math.*;

class Payment {
    String id;
    String paymentType;
    String timestamp;
    int amount;

    Payment(String id, String paymentType, String timestamp, int amount) {
        this.id = id;
        this.paymentType = paymentType;
        this.timestamp = timestamp;
        this.amount = amount;
    }
}

class Refund {
    String id;
    String linkedPaymentId;
    String timestamp;
    int amount;

    Refund(String id, String linkedPaymentId, String timestamp, int amount) {
        this.id = id;
        this.linkedPaymentId = linkedPaymentId;
        this.timestamp = timestamp;
        this.amount = amount;
    }
}

class Solution {
    public List<List<String>> allocateRefunds(List<List<String>> transactions, int refundAmount) {
        Map<String, Payment> payments = new HashMap<>();
        Map<String, List<Refund>> refunds = new HashMap<>();

        for (List<String> transaction : transactions) {
            if ("PAYMENT".equals(transaction.get(1))) {
                Payment payment = new Payment(transaction.get(0), // id
                        transaction.get(2), // paymentType
                        transaction.get(4), // timestamp
                        Integer.parseInt(transaction.get(5)) // amount
                );
                payments.put(payment.id, payment);
            } else if ("REFUND".equals(transaction.get(1))) {
                Refund refund = new Refund(transaction.get(0), // id
                        transaction.get(3), // linkedPaymentId
                        transaction.get(4), // timestamp
                        Integer.parseInt(transaction.get(5)) // amount
                );
                if (!refunds.containsKey(refund.linkedPaymentId)) {
                    refunds.put(refund.linkedPaymentId, new ArrayList<>());
                }
                refunds.get(refund.linkedPaymentId).add(refund);
            }
        }

        // Calculate available refund amounts for each payment
        Map<String, Integer> availableAmounts = new HashMap<>(); // Key: payment id, Value: available amount
        List<Payment> availablePayments = new ArrayList<>();

        for (Payment payment : payments.values()) {
            int totalRefunded = 0;
            if (refunds.containsKey(payment.id)) {
                for (Refund refund : refunds.get(payment.id)) {
                    totalRefunded += refund.amount;
                }
            }
            int availableAmount = payment.amount - totalRefunded;
            if (availableAmount > 0) {
                availableAmounts.put(payment.id, availableAmount);
                availablePayments.add(payment);
            }
        }

        // Sort by payment type priority, then by timestamp
        availablePayments.sort((a, b) -> {
            int priorityA = getPaymentTypePriority(a.paymentType);
            int priorityB = getPaymentTypePriority(b.paymentType);
            if (priorityA != priorityB) {
                return Integer.compare(priorityA, priorityB);
            }
            
            return b.timestamp.compareTo(a.timestamp);
        });

        // Allocate refunds
        List<List<String>> result = new ArrayList<>();
        int remainingRefund = refundAmount;

        for (Payment payment : availablePayments) {
            if (remainingRefund <= 0)
                break;

            int availableAmount = availableAmounts.get(payment.id);
            int refundFromThisPayment = Math.min(remainingRefund, availableAmount);
            result.add(Arrays.asList(payment.id, String.valueOf(refundFromThisPayment)));
            remainingRefund -= refundFromThisPayment;
        }

        return result;
    }

    private int getPaymentTypePriority(String paymentType) {
        switch (paymentType) {
        case "CREDIT":
            return 1;
        case "CREDIT_CARD":
            return 2;
        case "PAYPAL":
            return 3;
        default:
            return Integer.MAX_VALUE;
        }
    }
}
