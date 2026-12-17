# Match Payment to Invoice

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/697697e35ed12b33b05f0f4b/practice?questionId=697699035ed12b33b05f0f4e |

## Problem

A payment reconciliation system manages two types of data: payments and invoices.

* **Payment Record:** Each payment is provided as a string in the format `"<paymentId>,<paymentAmount>,<memo>"`. The `memo` field is a note that may include a reference like `"paying off:{invoiceId}"`, indicating which invoice the payment is for.

* **Invoice Record:** Each invoice is given as a string in the format `"<invoiceId>,<invoiceAmount>,<dueDate>"`.

Given a single payment string and a list of invoice strings, implement a function to link the payment to the correct invoice and produce an event string in the following structure, using the corresponding `paymentId`, `paymentAmount`, `invoiceId`, and `dueDate`: `"<paymentId> paid <paymentAmount> for invoice <invoiceId> on date <dueDate>"`

Use the following logic to match the payment to an invoice:

1. **Memo Reference:** If the payment's `memo` includes `"paying off:<invoiceId>"`, extract the `invoiceId`. If this `invoiceId` matches one in the invoice list, generate the event string for that invoice.

2. **Amount Match:** If the memo does not reference an invoice, look for invoices with an amount equal to `paymentAmount`. If there are multiple matches, choose the one with the earliest `dueDate` (`"YYYY-MM-DD"` format). Generate the event string for this invoice if found.

3. **No Match:** If neither approach finds a matching invoice, return an empty string.

**Constraints:**

* 1 ≤ `payment.length` ≤ 200
* 0 ≤ `invoices.length` ≤ 10<sup>4</sup>
* `paymentAmount` and every `invoiceAmount` are positive integers.
* Each `invoiceId` is unique.
* There is **at most one** matching invoice for any given payment by the described rules.

**Example 1:**

> **Input:** payment = "PAY123,1000,paying off: INV123", invoices = ["INV111,500,2024-05-01", "INV123,1000,2024-06-01"]
> **Output:** "PAY123 paid 1000 for invoice INV123 on date 2024-06-01"
> **Explanation:** The memo contains "paying off: INV123" and invoice "INV123" exists, so the function returns the formatted string using its due date.

**Example 2:**

> **Input:** payment = "PAY456,500,partial payment", invoices = ["INV111,500,2024-05-01", "INV123,1000,2024-06-01", "INV222,500,2024-04-20"]
> **Output:** "PAY456 paid 500 for invoice INV222 on date 2024-04-20"

**Example 3:**

> **Input:** payment = "PAY999,200,unrelated", invoices = ["INV111,500,2024-05-01", "INV123,1000,2024-06-01"]
> **Output:** ""

## 推荐算法

**优先查备注指定的发票，否则按金额筛选最早到期项**

备注明确指定编号时，付款金额不参与选票，查不到该编号也不能改配同额发票。没有指定编号时才比较金额。日期为补零的年、月、日格式，字典序就是时间顺序。

输入总长 L，最长单条记录长 w。时间 O(L)，逐行拆分和保存候选的额外空间 O(w)。

## 伪代码

```text
把付款串最多切成三段，取付款号、整数金额和完整备注
在备注中找 paying off:，取标记后第一个非空白词作发票号
若提取到了编号
    扫描发票找同号记录，找到即选定，找不到就返回空字符串
否则扫描所有发票
    跳过金额不等的发票，只保留到期日最早的一张
若没有候选，返回空字符串
按「付款号 paid 付款金额 for invoice 发票号 on date 到期日」返回事件
```

## Solution

```java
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
```

## Signature

```java
public String matchPaymentToInvoice(String payment, String[] invoices)
```

## Test cases

**Case 1**

```
Input:    payment = "PAY123,1000,paying off: INV123"
Input:    invoices = ["INV111,500,2024-05-01", "INV123,1000,2024-06-01"]
Expected: "PAY123 paid 1000 for invoice INV123 on date 2024-06-01"
```

**Case 2**

```
Input:    payment = "PAY456,500,partial payment"
Input:    invoices = ["INV111,500,2024-05-01", "INV123,1000,2024-06-01", "INV222,500,2024-04-20"]
Expected: "PAY456 paid 500 for invoice INV222 on date 2024-04-20"
```

**Case 3**

```
Input:    payment = "PAY999,200,unrelated"
Input:    invoices = ["INV111,500,2024-05-01", "INV123,1000,2024-06-01"]
Expected: ""
```

**Case 4**

```
Input:    payment = "PAY777,1500,monthly payment"
Input:    invoices = ["INV501,1500,2024-07-15", "INV502,1500,2024-06-10", "INV503,1500,2024-08-01", "INV504,1500,2024-06-10", "INV505,2000,2024-05-01"]
Expected: "PAY777 paid 1500 for invoice INV502 on date 2024-06-10"
```

**Case 5**

```
Input:    payment = "PAY888,500,paying off: INV999 for services"
Input:    invoices = ["INV888,500,2024-01-01", "INV999,2000,2024-03-15", "INV777,500,2023-12-31"]
Expected: "PAY888 paid 500 for invoice INV999 on date 2024-03-15"
```

**Case 6**

```
Input:    payment = "PAY111,1000,payment"
Input:    invoices = []
Expected: ""
```

**Case 7**

```
Input:    payment = "PAY222,750,paying off: INV404"
Input:    invoices = ["INV101,750,2024-02-01", "INV102,750,2024-03-01"]
Expected: ""
```

**Case 8**

```
Input:    payment = "PAY333,3000,general payment"
Input:    invoices = ["INV001,3000,2024-12-25"]
Expected: "PAY333 paid 3000 for invoice INV001 on date 2024-12-25"
```
