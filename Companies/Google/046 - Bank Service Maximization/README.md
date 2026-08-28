# Bank Service Maximization

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | TWO_POINTER, SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/67637136cc8f5deed53ccd72/practice?questionId=6763722dcc8f5deed53ccd73 |

## Problem

Consider a bank with an initial amount of money and a series of transactions. Each transaction is represented as an integer in an array: positive values indicate deposits and negative values indicate withdrawals. The bank can choose which customer to serve first and can skip any number of customers initially. However, once the bank starts serving, it must continue sequentially until serving a customer becomes impossible due to insufficient balance.  

Maximize the total number of customers the bank can serve.

**Constraints:**
- The initial amount is a non-negative integer.
- Transactions array contains integers that can be positive or negative.
- The bank must serve customers sequentially once started.

**Example 1:**
> **Input:** initialAmount = 1, transactions = [1, -3, 5, -2, 1]
**Output:** 3 
**Explanation:** Starting with the deposit of `5`: 1 + 5 = 6, 6 - 2 = 4, 4 + 1 = 5. Three customers served.

**Example 2:**
> **Input:** initialAmount = 5, transactions = [-2, -3, -1, -4]
**Output:** 2
**Explanation:** Starting from the beginning, the bank can serve two customers: 5 - 2 = 3, 3 - 3 = 0.

**Example 3:**
> **Input:** initialAmount = 10, transactions = [5, -6, 3, -2, 4]
**Output:** 5

## Signature

```java
public int maximizeCustomers(int initialAmount, int[] transactions)
```

## Test cases

**Case 1**

```
Input:    initialAmount = 1
Input:    transactions = [1, -3, 5, -2, 1]
Expected: 3
```

**Case 2**

```
Input:    initialAmount = 5
Input:    transactions = [-2, -3, -1, -4]
Expected: 2
```

**Case 3**

```
Input:    initialAmount = 10
Input:    transactions = [5, -6, 3, -2, 4]
Expected: 5
```

**Case 4**

```
Input:    initialAmount = 0
Input:    transactions = [-1, -2, -3]
Expected: 0
```

**Case 5**

```
Input:    initialAmount = 3
Input:    transactions = [2, -2, 2, -2, 2]
Expected: 5
```
