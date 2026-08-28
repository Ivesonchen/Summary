# Reconstruct Billing Status

| Field | Value |
| --- | --- |
| Company | Reddit |
| Difficulty | MEDIUM |
| Topics | SIMULATION, DESIGN |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/reddit/coding-questions/69499eb489ec36a1b1e2c13e/practice?questionId=69499ed489ec36a1b1e2c13f |

## Problem

An advertising platform lost its primary database that stored advertisers' current billing status. Fortunately, the system still retains a complete historical log of all financial transactions. Your task is to reconstruct the final billing status for each user using this transaction history.

You are given a 2D list of unordered `transactions`, where each element represents a single transaction made by one user. Each transaction may record an ad delivery charge, a payment, or both. Some monetary fields may be missing (provided as `""`) and should be ignored.

Each transaction record is in the format: `[<transactionId>, <userId>, <adDeliveryPennies>, <paymentPennies>, <transactionTimestamp>]`

* `transactionId`: A unique transaction identifier.
* `userId`: String, unique identifier of the user (e.g., `"u1"`, `"u2"`) 
* `adDeliveryPennies`: The ad delivery cost in pennies, or an empty string `""` if not present.
* `paymentPennies`: The payment amount in pennies, or an empty string `""` if not present.
* `transactionTimestamp`: The transaction time, represented as a string integer.

For each user, compute two totals starting from `0`:

* `totalAdDeliveryPennies`: The total ad delivery cost in pennies.
* `totalPaymentPennies`: The total payment amount in pennies.

After processing all transactions, return each user's final billing status in the following format:`[<userId>, <totalAdDeliveryPennies>, <totalPaymentPennies>]`. The output list should be ordered by `userId` in **ascending** lexicographic order.

**Constraints**

* 1 ≤ `transactions.length` ≤ 10⁵
* Each transaction contains exactly 5 elements.
* `adDeliveryPennies` and `paymentPennies` are either empty strings or strings representing non-negative integers.

**Example 1:**

> **Input:**
> transactions =
> [
>   ["t1", "u1", "1000", "", "1"],
>   ["t2", "u1", "1000", "", "2"],
>   ["t3", "u1", "", "500", "3"],
>   ["t4", "u1", "1000", "500", "4"]
> ]
> **Output:** [["u1", "3000", "1000"]]
> **Explanation:** All transactions belong to the same user with userId "u1". After processing all transactions, the final ad delivery total is $3000 (1000 + 1000 + 1000), and the final payment total is $1000 (500 + 500).

**Example 2:**

> **Input:**
> transactions =
> [
>   ["t1", "u1", "500", "", "1"],
>   ["t2", "u2", "300", "", "2"],
>   ["t3", "u1", "", "200", "3"],
>   ["t4", "u2", "", "100", "4"]
> ]
>
> **Output:** [["u1", "500", "200"], ["u2", "300", "100"]]

**Example 3:**

> **Input:**
> transactions =
> [
>   ["t1", "u1", "5000", "1000", "1"],
>   ["t2", "u2", "3000", "", "2"],
>   ["t3", "u3", "", "2000", "3"],
>   ["t4", "u1", "2500", "", "4"],
>   ["t5", "u2", "", "1500", "5"],
>   ["t6", "u3", "4000", "3000", "6"],
>   ["t7", "u1", "1500", "500", "7"],
>   ["t8", "u2", "2000", "1000", "8"],
>   ["t9", "u3", "3500", "", "9"],
>   ["t10", "u1", "", "2000", "10"]
> ]
>
> **Output:** [["u1", "9000", "3500"], ["u2", "5000", "2500"], ["u3", "7500", "5000"]]

## Signature

```java
public List<List<String>> processTransactions(List<List<String>> transactions)
```

## Test cases

**Case 1**

```
Input:    transactions = [["t1", "u1", "1000", "", "1"], ["t2", "u1", "1000", "", "2"], ["t3", "u1", "", "500", "3"], ["t4", "u1", "1000", "500", "4"]]
Expected: [["u1", "3000", "1000"]]
```

**Case 2**

```
Input:    transactions = [["t1", "u1", "500", "", "1"], ["t2", "u2", "300", "", "2"], ["t3", "u1", "", "200", "3"], ["t4", "u2", "", "100", "4"]]
Expected: [["u1", "500", "200"], ["u2", "300", "100"]]
```

**Case 3**

```
Input:    transactions = [["t1", "u1", "5000", "1000", "1"], ["t2", "u2", "3000", "", "2"], ["t3", "u3", "", "2000", "3"], ["t4", "u1", "2500", "", "4"], ["t5", "u2", "", "1500", "5"], ["t6", "u3", "4000", "3000", "6"], ["t7", "u1", "1500", "500", "7"], ["t8", "u2", "2000", "1000", "8"], ["t9", "u3", "3500", "", "9"], ["t10", "u1", "", "2000", "10"]]
Expected: [["u1", "9000", "3500"], ["u2", "5000", "2500"], ["u3", "7500", "5000"]]
```

**Case 4**

```
Input:    transactions = [["t1", "u1", "1000", "500", "4"], ["t2", "u1", "", "500", "3"], ["t3", "u1", "1000", "", "2"], ["t4", "u1", "1000", "", "1"]]
Expected: [["u1", "3000", "1000"]]
```

**Case 5**

```
Input:    transactions = [["t1", "u2", "", "1000", "8"], ["t2", "u1", "2500", "", "4"], ["t3", "u3", "4000", "3000", "6"], ["t4", "u1", "5000", "1000", "1"], ["t5", "u2", "3000", "", "2"], ["t6", "u1", "1500", "500", "7"], ["t7", "u3", "", "2000", "3"], ["t8", "u2", "", "1500", "5"], ["t9", "u3", "3500", "", "9"], ["t10", "u1", "", "2000", "10"]]
Expected: [["u1", "9000", "3500"], ["u2", "3000", "2500"], ["u3", "7500", "5000"]]
```
