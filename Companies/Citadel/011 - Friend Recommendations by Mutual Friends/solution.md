# Friend Recommendations by Mutual Friends

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | MEDIUM |
| Topics | GRAPH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/68f56256577eec16d6b9c928/practice?questionId=68fd2f6247bea664c0bba309 |

## Problem

In a social network, you are tasked with building a friend recommendation system. Given the number of users `n`, and a list of existing friendship pairs `friendships`, your goal is to recommend **one new friend** for each user.

For each user `i` (indexed from `0` to `n - 1`), you need to  find the best-recommended friend based on the following rules, in order of priority:

1.  A user **cannot** be recommended to someone they are already friends with.
2.  The best recommendation is the user who shares the **maximum** number of mutual friends.
3.  If there is a tie (multiple users share the same maximum number of mutual friends), recommend the user with the **smallest** index.
4.  If a user has no valid recommendations (for example, they are friends with everyone, or no non-friends share any mutual friends), their recommendation should be `-1`.

Return an array of length `n`, where the element at index `i` is the recommended friend for user `i`.

**Constraints:**
- 1 ≤ `n` ≤ 10<sup>5</sup>
- 0 ≤ `m` ≤ 10<sup>5</sup>, where `m` is the number of friendships.
- Each user has a maximum of 15 friends.

**Example 1:**
> **Input:** n = 5, friendships = [[0, 1], [0, 2], [1, 3], [2, 3], [3, 4]]
> **Output:** [3, 2, 1, 0, 1]
> **Explanation:** The friendship system can be viewed as:
> <img src="https://res.cloudinary.com/algro/image/upload/v1766334120/production/post/68f56256577eec16d6b9c928/zcdt01lrubi4ldkfygez.png" alt="" height="200" width="340" />
>
>  The recommendations for each user are shown below:
> | User | Max Common Friends With | Recommendation |
> |------|--------------------------|----------------|
> | 0    | 3 (1, 2)                 | 3              |
> | 1    | 2 (0, 3)                 | 2              |
> | 2    | 1 (0, 3)                 | 1              |
> | 3    | 0 (1, 2)                 | 0              |
> | 4    | 2 (3), 1 (3)             | 1 (minimum index) |
>
> Therefore, the final recommendation list is [3, 2, 1, 0, 1].

**Example 2:**
> **Input:** n = 3, friendships = [[0, 1], [1, 2], [2, 0]]
> **Output:** [-1, -1, -1]

**Example 3:**
> **Input:** n = 4, friendships = []
> **Output:** [-1, -1, -1, -1]

## 推荐算法

**用好友集合求交，按共同好友数选候选人**

好友关系是双向的，把两端分别放进对方的集合，也能去掉重复关系。两个集合的交集大小就是共同好友数。排除自己和现有好友后，只允许正分候选参与排名，否则没有共同好友的人也会被误推荐。

用户数 n，关系数 m，最大好友数 d 不超过 15。建表平均时间 O(n + m)，全量比较平均时间上界 O(n²(d + 1))，在人数上限时开销很大。好友表、结果和临时交集共占空间 O(n + m + d)。

## 伪代码

```text
为每个用户建立空集合，把每条好友关系双向加入
按编号依次为用户 u 选人，初始推荐为 −1，最高分为 0
    按编号遍历候选 v，跳过 u 自己及 u 已有的好友
        复制 u 的好友集合，只保留也在 v 好友集合里的成员
        交集更大时，更新最高分与推荐编号
        若分数相同且大于 0，保留编号较小者
    把本人的推荐写入列表，没有合格者就写入 −1
返回按用户编号排列的列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> recommendFriends(int n, List<List<Integer>> friendships) {
        // Build adjacency list for friendships
        Set<Integer>[] map = new Set[n];
        for (int i = 0; i < n; i++) {
            map[i] = new HashSet<>();
        }
        for (List<Integer> friendship : friendships) {
            int u = friendship.get(0);
            int v = friendship.get(1);
            map[u].add(v);
            map[v].add(u);
        }

        List<Integer> result = new ArrayList<>();

        for (int user = 0; user < n; user++) {
            int best = -1;
            int maxCommon = 0;

            // Check all other users as potential recommendations
            for (int candidate = 0; candidate < n; candidate++) {
                if (candidate == user || map[user].contains(candidate)) {
                    continue;
                }

                // Count common friends between user and candidate
                Set<Integer> intersection = new HashSet<>(map[user]);
                intersection.retainAll(map[candidate]);
                int commonCount = intersection.size();

                // Update best recommendation based on common friends count and index
                if (commonCount > maxCommon || (commonCount == maxCommon && commonCount > 0 && (best == -1 || candidate < best))) {
                    maxCommon = commonCount;
                    best = candidate;
                }
            }

            result.add(best);
        }

        return result;
    }
}
```

## Signature

```java
public List<Integer> recommendFriends(int n, List<List<Integer>> friendships)
```

## Test cases

**Case 1**

```
Input:    n = 5
Input:    friendships = [[0, 1], [0, 2], [1, 3], [2, 3], [3, 4]]
Expected: [3, 2, 1, 0, 1]
```

**Case 2**

```
Input:    n = 3
Input:    friendships = [[0, 1], [1, 2], [2, 0]]
Expected: [-1, -1, -1]
```

**Case 3**

```
Input:    n = 4
Input:    friendships = []
Expected: [-1, -1, -1, -1]
```

**Case 4**

```
Input:    n = 4
Input:    friendships = [[0, 1], [1, 2], [2, 3]]
Expected: [2, 3, 0, 1]
```

**Case 5**

```
Input:    n = 6
Input:    friendships = [[0, 1], [0, 2], [0, 3], [1, 4], [2, 4], [3, 4], [4, 5]]
Expected: [4, 2, 1, 1, 0, 1]
```

**Case 6**

```
Input:    n = 1
Input:    friendships = []
Expected: [-1]
```

**Case 7**

```
Input:    n = 6
Input:    friendships = [[0, 1], [1, 2], [3, 4], [4, 5]]
Expected: [2, -1, 0, 5, -1, 3]
```

**Case 8**

```
Input:    n = 5
Input:    friendships = [[0, 1], [0, 2], [0, 3], [0, 4]]
Expected: [-1, 2, 1, 1, 1]
```
