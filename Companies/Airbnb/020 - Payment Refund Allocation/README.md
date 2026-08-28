# Payment Refund Allocation

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68b996908c4a0a9996afdd80/practice?questionId=68b996c98c4a0a9996afdd81 |

## Problem

A financial services company needs to process customer refunds. Given a list of past transactions and a total refund amount, implement a function that allocates this refund across various customer payments according to a specific set of business rules.

You are given a list of `transactions`, where each is a list of strings representing either a **payment** or a **refund**, in the format:

* **Payment**: `[<paymentId>, "PAYMENT", <paymentType>, "", <timestamp>, <amount>]`
* **Refund**: `[<refundId>, "REFUND", "", <linkedPaymentId>, <timestamp>, <amount>]`

> Payment transactions do not include `<linkedPaymentId>`, and refund transactions do not include `<paymentType>`. In these cases, the missing fields are represented as empty strings.

You are also given an integer, `refundAmount`, representing the total amount to be allocated.

Return a list of refund allocations. Each allocation is a list containing the `<paymentId>` and the `refundAmount` applied to it (e.g., `["p1", "50"]`).

The allocation must follow these rules in order:

1.  **Priority of Payment Type**: Refunds are allocated against payment types in a specific order: `"CREDIT"` payments first, then `"CREDIT_CARD"`, and finally `"PAYPAL"`.
2.  **Recency**: For payments with the same type, the **most recent** payment (by timestamp) must be refunded first.
3.  **Account for Prior Refunds**: The available balance for any payment must be calculated by subtracting all refunds already issued against it.
4.  **Full Allocation**: Each payment must be refunded in full before moving to the next in the priority order. You can only allocate up to the available balance of a payment.

**Constraints:**
* 1 ≤ `transactions.length` ≤ `$$10^4$$`
* `refundAmount` is a positive integer.
* The given `refundAmount` will not exceed the total available refundable amount.

**Example 1:**

> **Input:**
> transactions = \[\["p1", "PAYMENT", "CREDIT", "", "2023-01-15", "40"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["p2", "PAYMENT", "PAYPAL", "", "2023-01-10", "60"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["p3", "PAYMENT", "PAYPAL", "", "2023-01-20", "40"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["r1", "REFUND", "", "p1", "2023-01-16", "20"]],
> refundAmount = 50
>
> **Output:**
> \[\["p1", "20"], \["p3", "30"]]
>
> **Explanation:**
> Payment "p1" ("CREDIT") had an original amount of $40, but already received a refund of $20 ("r1"), leaving $20 refundable. Since "CREDIT" is the highest priority, allocate $20 to "p1" first. The remaining $30 refunds to the most recent "PAYPAL" payment ("p3").

**Example 2:**

> **Input:**
> transactions = \[["p1", "PAYMENT", "CREDIT", "", "2023-01-10", "40"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;\["p2", "PAYMENT", "PAYPAL", "", "2023-01-15", "60"]],
> refundAmount = 50
>
> **Output:**
> \[\["p1", "40"], \["p2", "10"]]

**Example 3:**

> **Input:**
> transactions = [\["p1", "PAYMENT", "PAYPAL", "", "2023-01-15", "100"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;\["p2", "PAYMENT", "CREDIT\_CARD", "", "2023-01-16", "80"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;\["p3", "PAYMENT", "CREDIT", "", "2023-01-17", "60"]],
> refundAmount = 150
>
> **Output:**
> \[\["p3", "60"], \["p2", "80"], \["p1", "10"]]

## Signature

```java
public List<List<String>> allocateRefunds(List<List<String>> transactions, int refundAmount)
```

## Test cases

**Case 1**

```
Input:    transactions = [["p1", "PAYMENT", "CREDIT", "", "2023-01-15", "40"], ["p2", "PAYMENT", "PAYPAL", "", "2023-01-10", "60"], ["p3", "PAYMENT", "PAYPAL", "", "2023-01-20", "40"], ["r1", "REFUND", "", "p1", "2023-01-16", "20"]]
Input:    refundAmount = 50
Expected: [["p1", "20"], ["p3", "30"]]
```

**Case 2**

```
Input:    transactions = [["p1", "PAYMENT", "CREDIT", "", "2023-01-10", "40"], ["p2", "PAYMENT", "PAYPAL", "", "2023-01-15", "60"]]
Input:    refundAmount = 50
Expected: [["p1", "40"], ["p2", "10"]]
```

**Case 3**

```
Input:    transactions = [["p1", "PAYMENT", "PAYPAL", "", "2023-01-15", "100"], ["p2", "PAYMENT", "CREDIT_CARD", "", "2023-01-16", "80"], ["p3", "PAYMENT", "CREDIT", "", "2023-01-17", "60"]]
Input:    refundAmount = 150
Expected: [["p3", "60"], ["p2", "80"], ["p1", "10"]]
```

**Case 4**

```
Input:    transactions = [["p1", "PAYMENT", "PAYPAL", "", "2023-01-10", "50"], ["p2", "PAYMENT", "PAYPAL", "", "2023-01-20", "50"], ["p3", "PAYMENT", "PAYPAL", "", "2023-01-15", "50"]]
Input:    refundAmount = 80
Expected: [["p2", "50"], ["p3", "30"]]
```

**Case 5**

```
Input:    transactions = [["p1", "PAYMENT", "CREDIT", "", "2023-01-10", "100"], ["r1", "REFUND", "", "p1", "2023-01-11", "30"]]
Input:    refundAmount = 70
Expected: [["p1", "70"]]
```

**Case 6**

```
Input:    transactions = [["p1", "PAYMENT", "CREDIT", "", "2023-01-10", "200"], ["p2", "PAYMENT", "CREDIT_CARD", "", "2023-01-12", "150"], ["p3", "PAYMENT", "PAYPAL", "", "2023-01-14", "100"], ["p4", "PAYMENT", "CREDIT", "", "2023-01-16", "120"], ["r1", "REFUND", "", "p1", "2023-01-11", "50"], ["r2", "REFUND", "", "p2", "2023-01-13", "25"]]
Input:    refundAmount = 300
Expected: [["p4", "120"], ["p1", "150"], ["p2", "30"]]
```

**Case 7**

```
Input:    transactions = [["p1", "PAYMENT", "PAYPAL", "", "2023-01-10", "100"], ["p2", "PAYMENT", "CREDIT", "", "2023-01-15", "200"]]
Input:    refundAmount = 0
Expected: []
```

**Case 8**

```
Input:    transactions = [["p1", "PAYMENT", "CREDIT_CARD", "", "2023-01-01", "1000"], ["p2", "PAYMENT", "CREDIT_CARD", "", "2023-01-02", "500"], ["r1", "REFUND", "", "p1", "2023-01-03", "999"], ["r2", "REFUND", "", "p2", "2023-01-04", "400"]]
Input:    refundAmount = 101
Expected: [["p2", "100"], ["p1", "1"]]
```
