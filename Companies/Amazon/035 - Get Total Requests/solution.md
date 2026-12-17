# Get Total Requests

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67a25be7c5f86173882e3d90/practice?questionId=67a26ae89056d103b4aafc72 |

## Problem

Developers have their applications deployed on `n` servers. Initially, the`$$i^{\text{th}}$$` server has an id `server[i]` and can handle `server[i]` requests at a time.

For maintenance purposes, some servers are replaced periodically. On a`$$j^{\text{th}}$$`day, all the servers with id equal to `replaced[j]` are replaced with servers with id `newId[j]` that can serve `newId[j]` requests. The total number of requests served on a`$$j^{\text{th}}$$`day is the sum of the IDs of the servers that the application is running on.

Given `server`, `replaced`, and `newId`, find the total number of requests served by the servers each day.

**Note:** The indices `i` and `j` are assumed to follow 1-based indexing.

**Constraints**
- `$$1 <= n <= 10^5 $$`
- 1 <= `servers[i]`, `replacedIds[i]`, `newIds[i]` <= `$$10^4 $$`

**Example 1:**
> **Input:** servers = [20, 10], replaceds = [10, 20], newIds = [20, 1]
> **Output:** [40, 2]
> **Explanation:**
> | Day | Servers  | Replacement | New Servers | Total Requests |
> |----|----------|------------|-------------|---------------|
> | 1  | [20, 10] | 10 → 20    | [20, 20]    | 20 + 20 = 40  |
> | 2  | [20, 20] | 20 → 1     | [1, 1]      | 1 + 1 = 2     |
>
> - Day 1: The servers are [20, 10]. Server with id 10 is replaced by a server with id 20. New servers are [20, 20]. Total requests = 20 + 20 = 40.
>
> - Day 2: The servers are [20, 20]. Server with id 20 is replaced by a server with id 1. New servers are [1, 1]. Total requests = 1 + 1 = 2.
> Hence, the answer is [40, 2].

**Example 2:**
> **Input:** servers = [3, 3], replaceds = [3, 1], newIds = [1, 5]
> **Output:** [2, 10]
> **Explanation:**
>- After the first day, the servers are [1, 1].
> - After the second day, the servers are [5, 5].

**Example 3:**

> **Input:** servers = [2, 5, 2], replaceds = [2, 5, 3], newIds = [3, 1, 5]
> **Output:** [11, 7, 11]

## 推荐算法

**合并编号频次，用一次差额更新总量**

一次替换会改变所有同编号的值。只需知道旧编号有多少份，乘上新旧编号的差就是总量的变化。新编号可能早已存在，因此替换后必须把两边的份数相加，供下一天使用。

设初始有 n 项、替换 m 天、过程中最多 d 种编号。平均时间 O(n + m)，额外空间 O(d)，输出占 O(m)。

## 伪代码

```text
扫描初始编号，一边累计总和，一边统计每个编号的份数
按天读取旧编号和新编号，取出旧编号当前的份数
    若编号不同且份数不为 0，给总和加上「新编号 − 旧编号」乘份数
    删去旧编号，把这批份数加到新编号原有的份数上
    若编号相同或旧编号不存在，总量保持不变
每天都记录当天总量，返回记录数组
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] getTotalRequests(int[] servers, int[] replaceIds, int[] newIds) {
        Map<Integer, Integer> counts = new HashMap<>();
        int sum = 0;
        for (int id : servers) {
            sum += id;
            counts.merge(id, 1, Integer::sum);
        }
        int[] answer = new int[replaceIds.length];
        for (int i = 0; i < answer.length; i++) {
            int oldId = replaceIds[i], newId = newIds[i];
            int n = counts.getOrDefault(oldId, 0);
            if (oldId != newId && n != 0) {
                sum += (newId - oldId) * n;
                counts.remove(oldId);
                counts.merge(newId, n, Integer::sum);
            }
            answer[i] = sum;
        }
        return answer;
    }
}
```

## Signature

```java
public int[] getTotalRequests(int[] servers, int[] replaceIds, int[] newIds)
```

## Test cases

**Case 1**

```
Input:    servers = [20, 10]
Input:    replaceIds = [10, 20]
Input:    newIds = [20, 1]
Expected: [40, 2]
```

**Case 2**

```
Input:    servers = [3, 3]
Input:    replaceIds = [3, 1]
Input:    newIds = [1, 5]
Expected: [2, 10]
```

**Case 3**

```
Input:    servers = [2, 5, 2]
Input:    replaceIds = [2, 5, 3]
Input:    newIds = [3, 1, 5]
Expected: [11, 7, 11]
```
