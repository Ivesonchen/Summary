# Find Eligible Order Sequence

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | HARD |
| Topics | HEAP |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/678439bb0e1dbb6a0938577c/practice?questionId=67843d1e0e1dbb6a0938577d |

## Problem

A restaurant chef processes food orders in a specific sequence. The orders are represented as an array of unique integers named `orderIds`. The chef processes one eligible `orderId` at a time and removes it from the array once it is processed.

An `orderId` is considered **eligible** if it meets the following conditions:

- If it is the first element, it must be greater than its right neighbor.
- If it is the last element, it must be greater than its left neighbor.
- If it is any other element, it must be greater than both its immediate left and right neighbors.

If multiple `orderIds` are eligible, the chef processes the **smallest** `orderId` first. This process continues until all orders are processed. Return the sequence in which the orders are processed.

**Constraints:**
- 1 <= `orderIds.length` <= `$$10^5$$`
- 1 <= `orderIds[i]` <= `$$10^5$$`
- All `orderIds` are unique.

**Example 1:**
> **Input:** orderIds = [3,1,5,4,2]
>**Output:** [3,5,4,2,1]
>**Explanation:**
> - Initially, orders 3 and 5 are eligible (greater than their neighbors). Since 3 < 5, process 3, remaining: [1,5,4,2].
> - Only order 5 is eligible. Process 5, remaining: [1,4,2].
> - Only order 4 is eligible. Process 4, remaining: [1,2].
> - Only order 2 is eligible. Process 2, remaining: [1].
> - Finally, process order 1.

**Example 2:**
> **Input:** orderIds = [1,5,3,4,2]
**Output:** [4,5,3,2,1]

**Example 3:**
> **Input:** orderIds = [20,30,50,70,12,40,5,10]
**Output:** [10,40,70,50,30,20,12,5]

## 推荐算法

**用双向邻接表维护剩余队列，用小根堆选最小局部峰值**

每次只能处理比两侧都大的订单。用一个比所有编号都小的哨兵代替缺失的邻居，首尾和只剩一单时也适用同一判断。删除一单后只有左右邻居的相邻关系变了，所以只需重查这两单。

设订单数为 n。每次删除最多重查两项，堆操作总时间 O(n log(n + 1))，邻接表、堆和结果共占 O(n) 空间。

## 伪代码

```text
在首尾各补一个极小哨兵，为每个真实编号记录左右邻居
把所有比左右邻居都大的订单放入按编号升序取出的小根堆
堆非空时取出最小编号，已删除的就跳过
    把该编号追加到处理序列，取出它的左右邻居
    让左邻的右侧指向右邻，让右邻的左侧指向左邻，哨兵本身不用改
    重新检查两个真实邻居，满足条件的加入堆，移除已处理编号的记录
返回处理序列
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> process(List<Integer> orders) {
        List<Integer> extendedOrders = new ArrayList<>();
        extendedOrders.add(Integer.MIN_VALUE);
        extendedOrders.addAll(orders);
        extendedOrders.add(Integer.MIN_VALUE);

        // Map to store each order's left and right neighbors
        Map<Integer, int[]> neighbors = new HashMap<>();

        // Initialize neighbors and identify initially eligible orders
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int i = 1; i < extendedOrders.size() - 1; i++) {
            int current = extendedOrders.get(i);
            int left = extendedOrders.get(i - 1);
            int right = extendedOrders.get(i + 1);

            neighbors.put(current, new int[]{left, right});
            if (current > left && current > right) {
                heap.offer(current);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!heap.isEmpty()) {
            int order = heap.poll();
            // If the order has already been processed, skip
            if (!neighbors.containsKey(order)) continue;

            result.add(order);
            int left = neighbors.get(order)[0];
            int right = neighbors.get(order)[1];

            // Update the right neighbor of the left order
            if (left != Integer.MIN_VALUE) {
                neighbors.get(left)[1] = right;
                if (neighbors.containsKey(left)) {
                    if (left > neighbors.get(left)[0] && left > neighbors.get(left)[1]) {
                        heap.offer(left);
                    }
                }
            }

            // Update the left neighbor of the right order
            if (right != Integer.MIN_VALUE) {
                neighbors.get(right)[0] = left;

                if (neighbors.containsKey(right)) {
                    if (right > neighbors.get(right)[0] && right > neighbors.get(right)[1]) {
                        heap.offer(right);
                    }
                }
            }

            // Remove the processed order from neighbors
            neighbors.remove(order);
        }

        return result;
    }
}
```

## Signature

```java
public List<Integer> process(List<Integer> orders)
```

## Test cases

**Case 1**

```
Input:    orders = [3, 1, 5, 4, 2]
Expected: [3, 5, 4, 2, 1]
```

**Case 2**

```
Input:    orders = [1, 5, 3, 4, 2]
Expected: [4, 5, 3, 2, 1]
```

**Case 3**

```
Input:    orders = [20, 30, 50, 70, 12, 40, 5, 10]
Expected: [10, 40, 70, 50, 30, 20, 12, 5]
```

**Case 4**

```
Input:    orders = [1, 2, 3, 4, 5]
Expected: [5, 4, 3, 2, 1]
```

**Case 5**

```
Input:    orders = [30, 10, 70, 40, 20, 50, 15, 16]
Expected: [16, 30, 50, 70, 40, 20, 15, 10]
```
