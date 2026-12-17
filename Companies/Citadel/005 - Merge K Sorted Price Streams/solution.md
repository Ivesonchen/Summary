# Merge K Sorted Price Streams

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/68fe514e7e1bd8f9501bf149/practice?questionId=6907bf40e1919109b6df11ab |

## Problem

*(This question is a variation of the LeetCode question [23. Merge k Sorted Lists
](https://leetcode.com/problems/merge-k-sorted-lists/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given `k` **sorted** lists of price change events for a financial instrument, called `streams`. Each list is sorted chronologically by `timestamp`. Each event in these lists is a string `"<timestamp>, <price_change>"` (e.g., `"1, 7"`), where `timestamp` indicates when the change occurs and `price_change` represents the change amount (which can be positive or negative).

The `current_price` at any given `timestamp` is defined as the sum of all `price_change` values from the first timestamp up to and including that `timestamp`, assuming the initial price of the instrument is `0`. If multiple price change events occur at the exact same `timestamp`, their changes should be **aggregated** and applied together.

Your task is to merge these `k` lists in `streams` into a **single, consolidated timeline** of the instrument's price. The output should be a single list of  `[<timestamp>, <current_price>]` pairs sorted by `timestamp`.

**Constraints:**
- 1 ≤ `k` ≤ 10<sup>4</sup>
- 0 ≤ total events ≤  10<sup>5</sup>
- 1 ≤ `timestamp` ≤ 10<sup>5</sup>
- Each individual list in `streams` is sorted by `timestamp` in ascending order.

**Example 1:**
> **Input:** streams = [["1, 7", "3, -2"], ["2, 1", "3, 4"]]
> **Output:** [[1, 7], [2, 8], [3, 10]]
> **Explanation:** Start with price = 0:
> - At timestamp = 1, price changes by +7, so current_price = 0 + 7 = 7.
> - At timestamp = 2, price changes by +1, so current_price = 7 + 1 = 8.
> - At timestamp = 3, two events occur simultaneously with changes of -2 and +4. The total change is -2 + 4 = +2, so current_price = 8 + 2 = 10.

**Example 2:**
> **Input:** streams = [["1, 100"], ["1, -10"], ["1, 5"]]
> **Output:** [[1, 95]]

**Example 3:**
> **Input:** streams = [["10, 5"], ["20, -3"]]
> **Output:** [[10, 5], [20, 2]]

## 推荐算法

**小根堆多路归并，收齐同一时刻的变化再记价格**

每条流按时间有序，所以全局最早的事件一定在某条流的开头。取出一条后必须立即补入该流的下一条，因为它也可能属于当前时间。等堆顶时间改变才结算，保证每个时间戳只输出一次。

有 k 条流、N 个事件、t 个不同时间戳。按单条解析为常数计，时间 O(k + N log(k + 1))，辅助空间 O(k)，输出空间 O(t)。价格用 long 累计，输出超出 int 时抛出 ArithmeticException。

## 伪代码

```text
把每条非空流的第一条事件及其迭代器放入按时间排序的小根堆
当前价格从 0 开始
只要堆不空，就把堆顶时间记为 t，本次变化量清零
    当堆顶时间仍为 t 时
        弹出事件并累加变化量，再把同一条流的下一条事件放入堆
    所有 t 时刻的事件取完后，给当前价格加上总变化量
    追加 [t, 当前价格]，即使变化量抵消也保留这一行
返回合并后的时间线
```

## Solution

```java
import java.util.*;

class Solution {
    private record Event(int time, long change, Iterator<String> stream) {}

    private void advance(Iterator<String> stream, PriorityQueue<Event> heap) {
        if (stream.hasNext()) {
            String[] parts = stream.next().split(",");
            heap.add(new Event(Integer.parseInt(parts[0].trim()),
                    Long.parseLong(parts[1].trim()), stream));
        }
    }

    public List<List<Integer>> mergePriceStreams(List<List<String>> streams) {
        PriorityQueue<Event> heap = new PriorityQueue<>(Comparator.comparingInt(Event::time));
        for (List<String> stream : streams) advance(stream.iterator(), heap);
        List<List<Integer>> result = new ArrayList<>();
        long price = 0;
        while (!heap.isEmpty()) {
            int time = heap.peek().time();
            long change = 0;
            while (!heap.isEmpty() && heap.peek().time() == time) {
                Event event = heap.remove();
                change += event.change();
                advance(event.stream(), heap);
            }
            price += change;
            result.add(List.of(time, Math.toIntExact(price)));
        }
        return result;
    }
}
```

## Signature

```java
public List<List<Integer>> mergePriceStreams(List<List<String>> streams)
```

## Test cases

**Case 1**

```
Input:    streams = [["1, 7", "3, -2"], ["2, 1", "3, 4"]]
Expected: [[1, 7], [2, 8], [3, 10]]
```

**Case 2**

```
Input:    streams = [["1, 100"], ["1, -10"], ["1, 5"]]
Expected: [[1, 95]]
```

**Case 3**

```
Input:    streams = [["10, 5"], ["20, -3"]]
Expected: [[10, 5], [20, 2]]
```

**Case 4**

```
Input:    streams = [["1, 10", "5, -5", "10, 20"], ["2, 15", "7, -10"], ["3, 5", "8, 25"]]
Expected: [[1, 10], [2, 25], [3, 30], [5, 25], [7, 15], [8, 40], [10, 60]]
```

**Case 5**

```
Input:    streams = [["1, 1000"], ["1, -1000"], ["1, 500"]]
Expected: [[1, 500]]
```

**Case 6**

```
Input:    streams = [["1, 5"], ["2, 10"], ["3, 15"], ["4, 20"]]
Expected: [[1, 5], [2, 15], [3, 30], [4, 50]]
```

**Case 7**

```
Input:    streams = [["1, -10", "2, 20", "3, -5"], ["1, 5", "2, -15", "3, 10"]]
Expected: [[1, -5], [2, 0], [3, 5]]
```

**Case 8**

```
Input:    streams = [["1000000000, 1"]]
Expected: [[1000000000, 1]]
```
