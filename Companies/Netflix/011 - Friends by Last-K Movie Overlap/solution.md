# Friends by Last-K Movie Overlap

| Field | Value |
| --- | --- |
| Company | Netflix |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/netflix/coding-questions/68e2c587dab409e303d92946/practice?questionId=68e2c59adab409e303d92947 |

## Problem

A video-streaming platform keeps every customer's complete viewing history in chronological order.
You receive:
- `customerIds` – a list of **distinct** customer IDs,
- `movies` – a list where `movies[i]` is the watch list of `customerIds[i]`,
- `k` – an integer representing the length of the suffix to consider for matching.

A **group of customers** is formed if all of them share the same set of last `k` movies (order does not matter). Customers belonging to the same group are considered friends.

Return all groups of customer IDs where the size of each group is at least 2 in any order. Each group should appear once.

**Constraints:**
- 2 ≤ `customerIds.length = movies.length` ≤ 1000
- For every `i`, 1 ≤ `movies[i].length` ≤ 1000
- 1 ≤ `k` ≤`movies[i].length`

**Example 1:**
> **Input:** customerIds = ["A", "B", "C"], movies = [["M1", "M2", "M3"], ["M0", "M2", "M3"], ["M2", "M3"]], k = 2
**Output:** [["A", "B", "C"]]
**Explanation:** All three customers share the same last two movies ["M2", "M3"].

**Example 2:**
>**Input:** customerIds = ["A", "B"], movies = [["M1", "M2", "M3"], ["M2", "M3", "M4"]], k = 3
**Output:** []

**Example 3:**
> **Input:** customerIds = ["Alice", "Bob", "Charlie", "David"], movies = [["M1", "M2", "M3", "M4", "M5"], ["M2", "M3", "M4", "M5"], ["M0", "M3", "M4", "M5"], ["M3", "M4", "M5"]], k = 3
**Output:** [["Alice", "Bob", "Charlie", "David"]]

## 推荐算法

**取最近 k 条记录的电影集合，按集合相等分组**

先截取时间上的最后 k 条，再把它们看作集合。按题面的集合含义，顺序和同一片的重复次数都不影响相等性。直接用集合做键，也不会因片名含分隔符而误把不同组合并。

设顾客数 n，假设列表可按下标访问且电影名长度有界。每人处理 k 条记录，平均时间 O(nk)，最坏存储空间 O(nk)。

## 伪代码

```text
建立从电影集合到顾客列表的空表
依次查看每位顾客的历史记录
    取末尾 k 条构成一个新集合，后续不再改变这个集合
    找到集合对应的组，没有就新建，把顾客编号加入该组
逐组取出至少有两名顾客的列表，每组只取一次
返回所有符合条件的组
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<String>> findFriends(List<String> customerIds, List<List<String>> movies, int k) {
        Map<Set<String>, List<String>> groups = new LinkedHashMap<>();
        for (int i = 0; i < customerIds.size(); i++) {
            List<String> history = movies.get(i);
            int end = history.size();
            Set<String> recent = new HashSet<>(history.subList(end - k, end));
            groups.computeIfAbsent(recent, key -> new ArrayList<>()).add(customerIds.get(i));
        }
        List<List<String>> result = new ArrayList<>();
        for (List<String> group : groups.values()) {
            if (group.size() >= 2) result.add(group);
        }
        return result;
    }
}
```

## Signature

```java
public List<List<String>> findFriends(List<String> customerIds, List<List<String>> movies, int k)
```

## Test cases

**Case 1**

```
Input:    customerIds = ["A", "B", "C"]
Input:    movies = [["M1", "M2", "M3"], ["M0", "M2", "M3"], ["M2", "M3"]]
Input:    k = 2
Expected: [["A", "B", "C"]]
```

**Case 2**

```
Input:    customerIds = ["A", "B"]
Input:    movies = [["M1", "M2", "M3"], ["M2", "M3", "M4"]]
Input:    k = 3
Expected: []
```

**Case 3**

```
Input:    customerIds = ["Alice", "Bob", "Charlie", "David"]
Input:    movies = [["M1", "M2", "M3", "M4", "M5"], ["M2", "M3", "M4", "M5"], ["M0", "M3", "M4", "M5"], ["M3", "M4", "M5"]]
Input:    k = 3
Expected: [["Alice", "Bob", "Charlie", "David"]]
```

**Case 4**

```
Input:    customerIds = ["A", "B", "C", "D"]
Input:    movies = [["X", "Y", "Z"], ["Y", "Z"], ["P", "Q", "R"], ["Q", "R"]]
Input:    k = 2
Expected: [["A", "B"], ["C", "D"]]
```

**Case 5**

```
Input:    customerIds = ["Tom", "Jerry", "Spike", "Tyke", "Butch"]
Input:    movies = [["A", "B", "C"], ["X", "B", "C"], ["Y", "C", "B"], ["Q", "W", "E"], ["W", "E"]]
Input:    k = 2
Expected: [["Tom", "Jerry", "Spike"], ["Tyke", "Butch"]]
```

**Case 6**

```
Input:    customerIds = ["X", "Y", "Z"]
Input:    movies = [["M1", "M2"], ["M3", "M4"], ["M5", "M6"]]
Input:    k = 2
Expected: []
```
