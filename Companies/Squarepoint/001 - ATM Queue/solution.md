# ATM Queue

| Field | Value |
| --- | --- |
| Company | Squarepoint |
| Difficulty | EASY |
| Topics | QUEUE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/squarepoint/coding-questions/69bf14e321f6ab4226963da1/practice?questionId=69bf17cc21f6ab4226963dc2 |

## Problem

There are `n` people standing in a queue at an ATM.

You are given an integer array `amounts`, where `amounts[i]` is the amount of money the `$$(i+1)^{\text{th}}$$` person wants to withdraw, and an integer `k`, which is the maximum amount the ATM allows in one turn.

During each turn, the person at the front of the queue withdraws **at most** `k` dollars. If they still need more money, they move to the back of the queue. Otherwise, they leave the queue permanently.

Return an array containing the order in which people leave the queue. Each person should be identified by their original **1-based** position.

**Constraints:**
- 1 ≤ `amounts.length` ≤ `$$10^3$$`
- 1 ≤ `amounts[i]` ≤ `$$10^5$$`
- 1 ≤ `k` ≤ `$$10^5$$`

**Example 1:**
> **Input:** amounts = [2, 7, 4], k = 3
> **Output:** [1, 3, 2]
> **Explanation:**
> - Person 1 needs only one turn, so they leave first.
> - Person 2 and person 3 both return to the back of the queue after partial withdrawals.
> - Person 3 finishes before person 2, so the final order is [1, 3, 2].

**Example 2:**
> **Input:** amounts = [5], k = 3
> **Output:** [1]

**Example 3:**
> **Input:** amounts = [1, 2, 3, 4, 5], k = 1
> **Output:** [1, 2, 3, 4, 5]

## 推荐算法

**计算每人需要的轮数，再按轮数稳定排序**

不必逐次模拟重新排队。每轮还没离开的人都会按原顺序各取一次，所以一个人在哪一轮取完只取决于金额和单次限额。同一轮取完的人仍按原队列先后离开。

设有 n 人，金额列表支持常数时间下标访问。计算轮数与排序共需时间 O(n log(n + 1))，记录和输出空间 O(n)。

## 伪代码

```text
从队首到队尾依次读出金额，原始编号从 1 开始
    所需轮数 ← 金额除以单次限额 k 后向上取整
    按原顺序保存这一轮数和人员编号
只按轮数从少到多做稳定排序，轮数相同不打乱先后
取出排序后的原始编号，作为离队顺序返回
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> atm_queue(List<Integer> amounts, int k) {
        List<int[]> people = new ArrayList<>();

        for (int idx = 0; idx < amounts.size(); idx++) {
            int amount = amounts.get(idx);
            int turns = (amount + k - 1) / k;
            people.add(new int[]{turns, idx + 1});
        }

        people.sort((a, b) -> Integer.compare(a[0], b[0]));

        List<Integer> result = new ArrayList<>();
        for (int[] person : people) {
            result.add(person[1]);
        }

        return result;
    }
}
```

## Signature

```java
public List<Integer> atm_queue(List<Integer> amounts, int k)
```

## Test cases

**Case 1**

```
Input:    amounts = [2, 7, 4]
Input:    k = 3
Expected: [1, 3, 2]
```

**Case 2**

```
Input:    amounts = [5]
Input:    k = 3
Expected: [1]
```

**Case 3**

```
Input:    amounts = [1, 2, 3, 4, 5]
Input:    k = 1
Expected: [1, 2, 3, 4, 5]
```

**Case 4**

```
Input:    amounts = [6, 1, 8]
Input:    k = 3
Expected: [2, 1, 3]
```

**Case 5**

```
Input:    amounts = [8, 2, 8, 2]
Input:    k = 3
Expected: [2, 4, 1, 3]
```

**Case 6**

```
Input:    amounts = [3, 3, 3, 3]
Input:    k = 3
Expected: [1, 2, 3, 4]
```

**Case 7**

```
Input:    amounts = [2, 1, 4]
Input:    k = 10
Expected: [1, 2, 3]
```
