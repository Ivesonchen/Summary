# Calculate Dasher Salary

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/67831497d0faf7ec64cc3ad5/practice?questionId=678314d4d0faf7ec64cc3ad6 |

## Problem

Assuming you are asked to calculate the total salary for a dasher based on their order delivery records. Each record is represented as a string list containing an `orderId`, a `timestamp`, and a `status`. The possible statuses are "ACCEPTED", "CANCELED", and "DELIVERED".

- When an order is "ACCEPTED", it marks the start of the delivery.
- If an order is "DELIVERED", the dasher earns a salary calculated from the "ACCEPTED" timestamp to the "DELIVERED" timestamp, multiplied by a given `salaryRate`.
- If an order is "CANCELED", the dasher receives a fixed compensation of `5`. Canceled orders do not qualify for double pay.

Additionally, there are specific time periods during which the dasher's earnings are doubled. These periods are provided as a list of `[start_time, end_time]` ranges.

You can assume all records are valid, and for the same order, the "DELIVERED" or "CANCELED" timestamp is always greater than the "ACCEPTED" timestamp.

**Constraints:**
- 1 <= number of `records` <= `$$10^5$$`
- 1 <= number of `doublePayPeriods` <= `$$10^4$$`
- 1 <= `timestamp` <= `$$10^5$$`
- `salaryRate` is a positive integer.

**Example 1:**
> **Input:** records = [["order-1", "10", "ACCEPTED"],["order-2", "13", "ACCEPTED"], ["order-1", "15", "DELIVERED"],["order-3", "18", "ACCEPTED"],["order-2", "20", "CANCELED"], ["order-3", "22", "DELIVERED"]], doublePayPeriods = [[10, 20]], salaryRate = 1
>**Output:** 21
> **Explanation:** 
> - "order-1": Duration = 15 - 10 = 5. Entire duration is within [10,20], so pay = 5 * 1 * 2 = 10.
> - "order-2": Canceled, dasher got fixed compensation = 5.
> - "order-3": Duration = 22 - 18 = 4. Overlaps with [10,20] from 18 to 20 (2 units). Normal pay = 4 * 1 = 4. Double pay for 2 units: 2 * 1 = 2. Total for "order-3" = 4 + 2 = 6.
> - Total salary = 10 + 5 + 6 = 21.

**Example 2:**
> **Input:** records = [["order-3", "26", "ACCEPTED"],["order-1", "10", "ACCEPTED"],["order-1", "15", "DELIVERED"],["order-2", "18", "ACCEPTED"],["order-2", "25", "DELIVERED"]], doublePayPeriods = [[12, 14],[20, 22]], salaryRate = 3
> **Output:** 48

**Example 3:** 
>**Input:** records = [["order-1", "5", "ACCEPTED"],["order-1", "8", "DELIVERED"],["order-2", "2", "ACCEPTED"],["order-2", "4", "CANCELED"]], doublePayPeriods = [[6, 9]], salaryRate = 2
>**Output:** 15

## Signature

```java
public int calculateSalary(List<List<String>> records, List<List<Integer>> doublePayPeriods, int salaryRate)
```

## Test cases

**Case 1**

```
Input:    records = [["order-1", "10", "ACCEPTED"], ["order-2", "13", "ACCEPTED"], ["order-1", "15", "DELIVERED"], ["order-3", "18", "ACCEPTED"], ["order-2", "20", "CANCELED"], ["order-3", "22", "DELIVERED"]]
Input:    doublePayPeriods = [[10, 20]]
Input:    salaryRate = 1
Expected: 21
```

**Case 2**

```
Input:    records = [["order-3", "26", "ACCEPTED"], ["order-1", "10", "ACCEPTED"], ["order-1", "15", "DELIVERED"], ["order-2", "18", "ACCEPTED"], ["order-2", "25", "DELIVERED"]]
Input:    doublePayPeriods = [[12, 14], [20, 22]]
Input:    salaryRate = 3
Expected: 48
```

**Case 3**

```
Input:    records = [["order-1", "5", "ACCEPTED"], ["order-1", "8", "DELIVERED"], ["order-2", "2", "ACCEPTED"], ["order-2", "4", "CANCELED"]]
Input:    doublePayPeriods = [[6, 9]]
Input:    salaryRate = 2
Expected: 15
```
