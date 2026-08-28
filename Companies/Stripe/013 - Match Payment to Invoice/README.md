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
