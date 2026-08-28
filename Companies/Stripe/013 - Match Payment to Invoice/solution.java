public class Solution {
    public String matchPaymentToInvoice(String payment, String[] invoices) {
        String[] paymentParts = payment.split(",", 3);
        String paymentId = paymentParts[0];
        int paymentAmount = Integer.parseInt(paymentParts[1]);
        String memo = paymentParts[2];

        // Check if memo contains invoice ID
        String memoInvoiceId = extractInvoiceId(memo);

        if (memoInvoiceId != null) {
            for (String invoice : invoices) {
                String[] parts = invoice.split(",");
                String invoiceId = parts[0];
                if (invoiceId.equals(memoInvoiceId)) {
                    String dueDate = parts[2];
                    return formatResult(paymentId, paymentAmount, invoiceId, dueDate);
                }
            }
            return "";
        }

        // Match by amount and earliest due date
        String matchedId = null;
        String earliestDueDate = null;
        int matchedAmount = 0;

        for (String invoice : invoices) {
            String[] parts = invoice.split(",");
            String invoiceId = parts[0];
            int amount = Integer.parseInt(parts[1]);
            String dueDate = parts[2];

            if (amount == paymentAmount) {
                if (earliestDueDate == null || dueDate.compareTo(earliestDueDate) < 0) {
                    earliestDueDate = dueDate;
                    matchedId = invoiceId;
                    matchedAmount = amount;
                }
            }
        }

        if (matchedId != null) {
            return formatResult(paymentId, matchedAmount, matchedId, earliestDueDate);
        }

        return "";
    }

    private String extractInvoiceId(String memo) {
        String marker = "paying off:";
        int index = memo.indexOf(marker);
        if (index < 0) {
            return null;
        }

        String tail = memo.substring(index + marker.length()).trim();
        if (tail.isEmpty()) {
            return null;
        }

        int end = 0;
        while (end < tail.length() && !Character.isWhitespace(tail.charAt(end))) {
            end = end + 1;
        }
        return tail.substring(0, end);
    }

    private String formatResult(String paymentId, int amount, String invoiceId, String dueDate) {
        return paymentId + " paid " + amount + " for invoice " + invoiceId + " on date " + dueDate;
    }
}
