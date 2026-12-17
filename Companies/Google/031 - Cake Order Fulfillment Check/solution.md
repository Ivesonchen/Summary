# Cake Order Fulfillment Check

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | EASY |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/67c75ead6c89e288437c301f/practice?questionId=67c7604e6c89e288437c3024 |

## Problem

You have three types of cakes in stock, represented by an array `stock` of length 3. You receive multiple orders (each order is also described by three integers for the required quantities of each cake type). An order is **fully completed** only if the stock has enough cakes for all requested types.

However, regardless of whether the order is fully completed or not, you deduct from your stock as much as possible for each cake type in the order. Your task is to determine how many orders are fully completed under these conditions.

Note: You must process orders in the given order, and may not skip or reorder them.

**Constraints:**
- The `stock` array has exactly 3 non-negative integers.
- Each element of `orders` is also an array of length 3, representing the required cakes of each type.
- An order contributes to the final count only if it is completely fulfilled.

**Example 1:**
>  **Input:** stock = [3, 3, 3], orders = [[1, 0, 1], [0, 2, 0], [1, 1, 1], [2, 2, 2]]
> **Output:** 3
> **Explanation:**
> - **Order 1:** [1, 0, 1]
>   - Stock [3, 3, 3] is sufficient (3 ≥ 1, 3 ≥ 0, 3 ≥ 1).
>   - New stock: [2, 3, 2].
>   - Order is fully completed.
> - **Order 2:** [0, 2, 0]
>   - Stock [2, 3, 2] is sufficient (2 ≥ 0, 3 ≥ 2, 2 ≥ 0).
>   - New stock: [2, 1, 2].
>   - Order is fully completed.
> - **Order 3:** [1, 1, 1]
>   - Stock [2, 1, 2] is sufficient (2 ≥ 1, 1 ≥ 1, 2 ≥ 1).
>   - New stock: [1, 0, 1].
>   - Order is fully completed.
> - **Order 4:** [2, 2, 2]
>   -  Stock [1, 0, 1] is insufficient (1 < 2, 0 < 2, 1 < 2).
>   - New stock: [0, 0, 0].
>   - Order is not completed.
>
> Thus, 3 orders are fully completed.

**Example 2:**
> **Input:** stock = [3, 2, 4], orders = [[2, 1, 2], [1, 2, 3], [1, 1, 1]]
**Output:** 1

**Example 3:**
> **Input:** stock = [3, 3, 3], orders = [[1, 2, 1], [2, 2, 2]]
**Output:** 1

## 推荐算法

**先判断整单是否满足，再逐种扣除能交付的库存**

“是否完整交付”和“实际扣除多少库存”是两件事。即使某一类蛋糕不足，其他几类仍然要按能供应的量扣掉，不能跳过订单或回滚。下一笔订单必须看到扣减后的库存。

每单固定检查三类蛋糕，共 n 单时总时间 O(n)，额外空间 O(1)。实现会更新输入库存。

## 伪代码

```text
把完整交付的订单数设为 0，严格按接单顺序处理
对一笔订单，先比较每类需求和当前库存
    任一类不足就把该单标为不能完整交付
    无论标记如何，每类都扣掉需求量与库存量中的较小值
    仅当本单三类都足够时，完整交付计数才加一
返回完整交付的订单数
```

## Solution

```java
public class Solution {

    public int getCompletedOrders(int[] stock, int[][] orders) {
        int completedOrders = 0;
        for (int[] order : orders) {
            // Check if we can fully fulfill the order
            boolean canFulfill = true;
            for (int i = 0; i < 3; i++) {
                if (stock[i] < order[i]) {
                    canFulfill = false;
                    break;
                }
            }
            // Deduct stock for all requested cake types, up to available stock
            for (int i = 0; i < 3; i++) {
                int deduction = Math.min(order[i], stock[i]);
                stock[i] -= deduction;
            }
            if (canFulfill) {
                completedOrders++;
            }
        }
        return completedOrders;
    }
}
```

## Signature

```java
public int getCompletedOrders(int[] stock, int[][] orders)
```

## Test cases

**Case 1**

```
Input:    stock = [3, 3, 3]
Input:    orders = [[1, 0, 1], [0, 2, 0], [1, 1, 1], [2, 2, 2]]
Expected: 3
```

**Case 2**

```
Input:    stock = [3, 2, 4]
Input:    orders = [[2, 1, 2], [1, 2, 3], [1, 1, 1]]
Expected: 1
```

**Case 3**

```
Input:    stock = [3, 3, 3]
Input:    orders = [[1, 2, 1], [2, 2, 2]]
Expected: 1
```

**Case 4**

```
Input:    stock = [0, 0, 0]
Input:    orders = [[1, 1, 1]]
Expected: 0
```

**Case 5**

```
Input:    stock = [5, 5, 5]
Input:    orders = [[5, 5, 5], [1, 1, 1]]
Expected: 1
```
