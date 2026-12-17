# Non-connected People Pairs

| Field | Value |
| --- | --- |
| Company | Snapchat |
| Difficulty | MEDIUM |
| Topics | UNION_FIND |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/snapchat/coding-questions/692d2a411abcca80b11223be/practice?questionId=692d2a491abcca80b11223bf |

## Problem

In a social network with `n` people labeled from `0` to `n − 1`, friendships are **mutual** and can be direct or connected through others. Friendships are given as a list `connections`, where each element `[a, b]` means person `a` is friends with person `b`.

Two people are considered to be in the same **friend group** if there is a sequence of direct friendships connecting them (that is, they belong to the same connected component).

Your task is to determine the number of unordered pairs of people who are **not** friends with each other, either directly or indirectly through other friends. You should count all distinct pairs `(i, j)` where `0 ≤ i < j < n` and persons `i` and `j` are **not** in the same friend group.

**Constraints:**
- 1 ≤ `n` ≤ 10⁵
- 0 ≤ `connections.length` ≤ 10⁵
- Each element in `connections` is a pair of different integers in the range `[0, n − 1]`
- All friendship pairs in `connections` are unique.
- No person is friends with themselves.

**Example 1:**
> **Input:** n = 5, connections = [[0, 1], [1, 2]]
> **Output:** 7
> **Explanation:** The network forms three friend groups: [0, 1, 2], [3], and [4]. There are 10 total unordered pairs, and 3 pairs within the group [0, 1, 2]. The remaining 7 pairs are not friends.

**Example 2:**
> **Input:** n = 3, connections = [[0, 1], [1, 2]]
> **Output:** 0

**Example 3:**
> **Input:** n = 4, connections = []
> **Output:** 6

## 推荐算法

**用并查集合并朋友圈，按分量大小逐批统计跨组人对**

把有直接或间接关系的人并到同一组。若某组有 s 人，之前已数过其他组共 p 人，当前组恰好新增 s × p 对，每对只会在后一个组被处理时计入。十万人全独立时答案是 4,999,950,000，题给 int 接口装不下，完整范围用 countPairsLong，原入口只做带越界检查的转换。

设有 n 人、m 条关系。按大小合并并压缩路径，时间 O(n + m α(n))，其中 α 是反阿克曼函数，空间 O(n)。

## 伪代码

```text
每人起初独立成组，组大小为 1
对每对直接好友，沿父指针查到两人各自的根，查找时缩短路径
    若根不同，把小组挂到大组上，并更新大组人数
将已统计人数和跨组对数都设为 0
仅遍历各组的根
    用长整数把「本组人数 × 已统计人数」加到对数中
    再把本组人数加到已统计人数中
返回长整数对数，调用原 int 入口时若超范围就报算术溢出
```

## Solution

```java
import java.util.Arrays;

public class Solution {
    public int countPairs(int n, int[][] connections) {
        return Math.toIntExact(countPairsLong(n, connections));
    }

    public long countPairsLong(int n, int[][] connections) {
        int[] parent = new int[n];
        int[] size = new int[n];
        Arrays.fill(size, 1);
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int[] edge : connections) {
            int a = root(parent, edge[0]);
            int b = root(parent, edge[1]);
            if (a == b) {
                continue;
            }
            if (size[a] < size[b]) {
                int temp = a;
                a = b;
                b = temp;
            }
            parent[b] = a;
            size[a] += size[b];
        }
        long previous = 0, pairs = 0;
        for (int i = 0; i < n; i++) {
            if (parent[i] == i) {
                pairs += previous * size[i];
                previous += size[i];
            }
        }
        return pairs;
    }

    private int root(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
```

## Signature

```java
public int countPairs(int n, int[][] connections)
```

## Test cases

**Case 1**

```
Input:    n = 5
Input:    connections = [[0, 1], [1, 2]]
Expected: 7
```

**Case 2**

```
Input:    n = 3
Input:    connections = [[0, 1], [1, 2]]
Expected: 0
```

**Case 3**

```
Input:    n = 4
Input:    connections = []
Expected: 6
```

**Case 4**

```
Input:    n = 7
Input:    connections = [[0, 1], [2, 3], [4, 5]]
Expected: 18
```

**Case 5**

```
Input:    n = 10
Input:    connections = [[0, 1], [1, 2], [3, 4], [5, 6], [6, 7], [7, 8]]
Expected: 35
```

**Case 6**

```
Input:    n = 1
Input:    connections = []
Expected: 0
```

**Case 7**

```
Input:    n = 2
Input:    connections = []
Expected: 1
```

**Case 8**

```
Input:    n = 100
Input:    connections = [[0, 1], [1, 2], [2, 3], [3, 4]]
Expected: 4940
```
