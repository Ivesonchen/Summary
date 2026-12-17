# Circular Storage Allocator

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | MEDIUM |
| Topics | ARRAY, SIMULATION |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/6a1f2f5a8b879849ebc10f99/practice?questionId=6a1f2f7c8b879849ebc10f9a |

## Problem

*(This question is a variation of the LeetCode question [2502. Design Memory Allocator](https://leetcode.com/problems/design-memory-allocator/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a circular storage system with `totalSlots` slots indexed `0` through `totalSlots - 1`, all initially empty. Given an array of requests, process them in order and return one integer result per request.

Each request is an array of 3 strings. Two request types are supported:

- **Store**: `["store", "<startIndex>", "<numberOfSlots>"]`: Attempts to allocate `numberOfSlots` **consecutive** free slots. Starting at `startIndex`, scan positions circularly until a position is found where `numberOfSlots` consecutive circular slots are all free. If found, mark those slots as used and return the actual starting index. If no valid position exists after checking all `totalSlots` candidate positions, return `-1` without modifying storage.

- **Free**: `["free", "<startIndex>", "<numberOfSlots>"]`: Marks `numberOfSlots` consecutive circular slots starting at `startIndex` as empty, even if some slots are already empty. Returns `startIndex`. A free request always succeeds.

**Constraints:**
- 1 ≤ `totalSlots` ≤ 1000
- 1 ≤ `requests.size()` ≤ 10<sup>4</sup>
- For all requests: 0 ≤ `startIndex` < `totalSlots`, 1 ≤ `numberOfSlots` ≤ `totalSlots`
- Request type is either `"store"` or `"free"`.

**Example 1:**
> **Input:** totalSlots = 10, requests = [["store", "0", "6"], ["store", "0", "3"], ["store", "9", "3"], ["free", "9", "3"], ["store", "0", "3"]]
> **Output:** [0, 6, -1, 9, 9]
> **Explanation:**
> - `store(0, 6)` fills slots 0–5; store(0, 3) scans forward and fills 6 - 8;
> - `store(9, 3)` finds no 3 consecutive free slots and returns -1;
> - `free(9, 3)` clears slots 9, 0, 1 (circular wrap);
> - `store(0, 3)` first checks slots 0, 1, 2, but slot 2 is used. It continues scanning and finds slots 9, 0, 1 all free, so it allocates there and returns 9.

**Example 2:**
> **Input:** totalSlots = 6, requests = [["store", "4", "3"], ["store", "2", "3"], ["store", "0", "1"], ["free", "5", "3"], ["store", "4", "3"]]
> **Output:** [4, 1, -1, 5, 5]

**Example 3:**
> **Input:** totalSlots = 4, requests = [["store", "0", "2"], ["store", "0", "3"], ["free", "0", "1"], ["store", "2", "3"]]
> **Output:** [0, -1, 0, 2]

## 推荐算法

**沿环累计连续空位，额外扫描末个候选起点所需的尾段**

若有 N 个槽、需要 k 个连续槽，最后一个候选起点在第 N 个位置，还要再看 k − 1 个槽才能判断它。沿环扫描 N + k − 1 次就覆盖所有可能起点。只在凑足 k 个空位后写入，失败时存储不变。

设有 N 个槽、q 个请求。一次申请最坏时间 O(N)，一次释放 k 个槽的时间 O(k)，总时间上界 O(Nq + N)，存储空间 O(N)，结果空间 O(q)。

## 伪代码

```text
把 N 个槽全设为空，按顺序读取请求的起点 a 和长度 k
释放时从 a 起沿环清空 k 个槽，已空也照做，记录 a
申请时把连续空位数置零，依次取偏移 i 从 0 到 N + k − 2
    检查槽 (a + i) 对 N 的余数，空则连续数加一，占用则归零
    首次达到 k 时，实际起点为 (a + i − k + 1) 对 N 的余数
        从该起点沿环标记 k 个槽为占用，记录实际起点并停止本次扫描
    扫完仍未找到则记录 -1
返回每条请求的结果
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> processRequests(int totalSlots, List<List<String>> requests) {
        int[] memory = new int[totalSlots];
        List<Integer> result = new ArrayList<>();

        for (List<String> request : requests) {
            String type = request.get(0);
            int startIndex = Integer.parseInt(request.get(1));
            int numberOfSlots = Integer.parseInt(request.get(2));

            if (type.equals("store")) {
                result.add(store(memory, startIndex, numberOfSlots, totalSlots));
            } else {
                result.add(free(memory, startIndex, numberOfSlots, totalSlots));
            }
        }

        return result;
    }

    private int store(int[] memory, int startIndex, int numberOfSlots, int totalSlots) {
        int count = 0;
        for (int i = 0; i < totalSlots + numberOfSlots - 1; i = i + 1) {
            int pos = (startIndex + i) % totalSlots;
            if (memory[pos] == 0) {
                count = count + 1;
            } else {
                count = 0;
            }
            if (count == numberOfSlots) {
                int windowStart = (startIndex + i - numberOfSlots + 1) % totalSlots;
                for (int j = 0; j < numberOfSlots; j = j + 1) {
                    memory[(windowStart + j) % totalSlots] = 1;
                }
                return windowStart;
            }
        }
        return -1;
    }

    private int free(int[] memory, int startIndex, int numberOfSlots, int totalSlots) {
        for (int j = 0; j < numberOfSlots; j = j + 1) {
            memory[(startIndex + j) % totalSlots] = 0;
        }
        return startIndex;
    }
}
```

## Signature

```java
public List<Integer> processRequests(int totalSlots, List<List<String>> requests)
```

## Test cases

**Case 1**

```
Input:    totalSlots = 10
Input:    requests = [["store", "0", "6"], ["store", "0", "3"], ["store", "9", "3"], ["free", "9", "3"], ["store", "0", "3"]]
Expected: [0, 6, -1, 9, 9]
```

**Case 2**

```
Input:    totalSlots = 6
Input:    requests = [["store", "4", "3"], ["store", "2", "3"], ["store", "0", "1"], ["free", "5", "3"], ["store", "4", "3"]]
Expected: [4, 1, -1, 5, 5]
```

**Case 3**

```
Input:    totalSlots = 4
Input:    requests = [["store", "0", "2"], ["store", "0", "3"], ["free", "0", "1"], ["store", "2", "3"]]
Expected: [0, -1, 0, 2]
```

**Case 4**

```
Input:    totalSlots = 5
Input:    requests = [["store", "2", "5"], ["store", "0", "1"], ["free", "4", "2"], ["store", "4", "2"], ["store", "0", "2"]]
Expected: [2, -1, 4, 4, -1]
```

**Case 5**

```
Input:    totalSlots = 3
Input:    requests = [["free", "0", "2"], ["free", "1", "2"], ["store", "0", "3"], ["free", "0", "3"], ["free", "0", "3"], ["store", "1", "2"]]
Expected: [0, 1, 0, 0, 0, 1]
```

**Case 6**

```
Input:    totalSlots = 1
Input:    requests = [["store", "0", "1"], ["store", "0", "1"], ["free", "0", "1"], ["store", "0", "1"]]
Expected: [0, -1, 0, 0]
```

**Case 7**

```
Input:    totalSlots = 3
Input:    requests = [["store", "0", "3"], ["store", "0", "1"], ["store", "0", "2"], ["free", "1", "2"], ["store", "2", "2"]]
Expected: [0, -1, -1, 1, 1]
```
