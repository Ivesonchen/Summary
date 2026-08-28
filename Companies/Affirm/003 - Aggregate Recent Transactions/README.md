# Aggregate Recent Transactions

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/6a629dc3190ed618c6e6b221/practice?questionId=6a629dc8190ed618c6e6b223 |

## Problem

A payment platform maintains transaction records and periodically generates a summary of its recently completed transactions.

Each `transactions[i]` contains five strings in this order: `[amount, merchantId, status, userId, startTime]`.

* `amount` is a decimal string representing the transaction amount.
* `merchantId` identifies the merchant associated with the transaction.
* `status` is `"COMPLETED"`, `"PENDING"`, or `"FAILED"`.
* `userId` identifies the user associated with the transaction.
* `startTime` is the transaction's start time.

The summary is generated relative to `currentTime`. The whole-hour difference between a transaction's `startTime` and `currentTime` is defined by the provided helper function `TimeUtils.hoursBetween(startTime, currentTime)`.

Only transactions with status `"COMPLETED"` and a whole-hour difference from `0` to `23`, inclusive, are part of the summary. Transactions with any other status, or whose hour difference falls outside this range, are ignored.

Qualifying transactions are grouped by `merchantId` and whole-hour difference. If multiple qualifying transactions belong to the same merchant and have the same hour difference, their amounts are added together.

Return a JSON-like object from each merchant ID to another map containing its qualifying hour differences and the corresponding total transaction amounts. Merchants with no qualifying transactions are not included. The order of keys in both maps does not matter.

**Constraints:**

- 0 ≤ `transactions.length` ≤ 10<sup>5</sup>.
- All transaction fields are non-empty strings.
- 1 ≤ `amount` ≤ 10<sup>9</sup>.
- Every `startTime` and `currentTime` is valid for `TimeUtils.hoursBetween`.
- The total amount in every merchant-hour group fits in a signed 32-bit integer.

**Example 1:**

> **Input:** transactions = [["20", "M1", "COMPLETED", "U1", "2025-12-01 01:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["5", "M1", "COMPLETED", "U2", "2025-12-01 02:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["100", "M1", "PENDING", "U3", "2025-12-01 03:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["7", "M2", "COMPLETED", "U4", "2025-12-01 23:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["9", "M2", "COMPLETED", "U5", "2025-11-30 23:00"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;currentTime = "2025-12-02 00:00"
> **Output:** {"M1": {22: 5, 23: 20}, "M2": {1: 7}}
> **Explanation:** The two completed transactions for "M1" have hour differences of 23 and 22, so they are included in separate groups. The pending transaction is excluded. For "M2", the transaction with an hour difference of 1 qualifies, while the transaction with an hour difference of 25 is outside the allowed range.

**Example 2:**

> **Input:** transactions = [["10", "M1", "COMPLETED", "U1", "2026-01-10 08:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["15", "M1", "COMPLETED", "U2", "2026-01-10 08:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["30", "M1", "FAILED", "U3", "2026-01-10 07:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["40", "M1", "COMPLETED", "U4", "2026-01-09 12:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["50", "M2", "COMPLETED", "U5", "2026-01-10 13:00"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;currentTime = "2026-01-10 12:00"
> **Output:** {"M1": {4: 25}}

**Example 3:**

> **Input:** transactions = [["8", "M1", "COMPLETED", "U1", "2026-03-05 10:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["9", "M1", "COMPLETED", "U2", "2026-03-04 11:00"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["10", "M1", "COMPLETED", "U3", "2026-03-04 10:00"]],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;currentTime = "2026-03-05 10:00"
> **Output:** {"M1": {0: 8, 23: 9}}
