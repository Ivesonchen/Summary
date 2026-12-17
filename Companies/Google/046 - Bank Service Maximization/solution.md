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

## 推荐算法

**用滑动窗口找每个终点对应的最早可行起点**

一旦当前交易让余额为负，从这个起点就不可能服务到更后面。移走一段开头的交易直到余额恢复，移走的净额必为负，因此保留下来的每个旧前缀的余额也不会变小。这样既保证中途不透支，又不漏掉更长的可行段。

交易数为 n。每笔交易至多加入和移出各一次，时间 O(n)，额外空间 O(1)。

## 伪代码

```text
起点从第一个客户开始，用长整数保存初始余额，最大人数设为 0
从左到右尝试把下一个客户的带符号交易额加到余额里
    只要余额为负，就减去当前起点的交易额并把起点向右移
    此时从新起点到当前客户都能依次办理，空窗口长度按 0 计
    用当前窗口长度更新最大人数
返回最多能连续服务的客户数
```

## Solution

```java
public class Solution {
    public int maximizeCustomers(int initialAmount, int[] transactions) {
        int start = 0, best = 0;
        long balance = initialAmount;
        for (int end = 0; end < transactions.length; end++) {
            balance += transactions[end];
            while (balance < 0) {
                balance -= transactions[start++];
            }
            best = Math.max(best, end - start + 1);
        }
        return best;
    }
}
```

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
