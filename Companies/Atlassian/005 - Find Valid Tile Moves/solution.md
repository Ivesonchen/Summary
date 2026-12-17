# Find Valid Tile Moves

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | HARD |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/6a21c264d5c5b3e5f9c34545/practice?questionId=6a21c269d5c5b3e5f9c34546 |

## Problem

You are given a one-dimensional board represented as an array of tiles `start`. Each tile is one of three values: `"R"` (red), `"B"` (black), or `"_"` (empty). Red tiles can only move to the **right**; black tiles can only move to the **left**. In a single move, a tile can either:

1. **Slide** into an adjacent empty space in its allowed direction, or
2. **Jump** over exactly one tile of the opposite color into an empty space in its allowed direction.

Given a `start` configuration and an `end` configuration of the same length, return **the shortest** sequence of board states that transforms `start` into `end`. The sequence must include both `start` and `end`, and each consecutive pair of states must differ by exactly one valid move.

If no valid sequence exists, return an empty list. If multiple valid shortest sequences exist, any one of them may be returned.

**Constraints:**
- 1 ≤ `start.size()` ≤ 20
- Each element of `start` and `end` is one of `"R"`, `"B"`, `"_"`.

**Example 1:**

> **Input:** start = ["R", "\_", "B", "B"], end = ["B", "\_", "B", "R"]
> **Output:** [["R","\_","B","B"], ["\_","R","B","B"], ["B","R","\_","B"], ["B","R","B","\_"], ["B","\_","B","R"]]
> **Explanation:** Starting from ["R", "_", "B", "B"], the shortest path uses 4 moves:
> - "R" at index 0 slides right to index 1: ["_", "R", "B", "B"]
> - "B" at index 2 jumps left over "R" at index 1 to index 0: ["B", "R", "_", "B"]
> - "B" at index 3 slides left to index 2: ["B", "R", "B", "_"]
> - "R" at index 1 jumps right over "B" at index 2 to index 3: ["B", "_", "B", "R"]

**Example 2:**

> **Input:** start = ["R", "R", "\_", "\_"], end = ["\_", "\_", "R", "R"]
> **Output:** [["R","R","\_","\_"], ["R","\_","R","\_"], ["\_","R","R","\_"], ["\_","R","\_","R"], ["\_","\_","R","R"]] or [["R","R","\_","\_"], ["R","\_","R","\_"], ["R","\_","\_","R"], ["\_","R","\_","R"], ["\_","\_","R","R"]]

**Example 3:**

> **Input:** start = ["\_", "B", "B"], end = ["B", "B", "\_"]
> **Output:** [["\_", "B", "B"], ["B", "\_", "B"], ["B", "B", "\_"]]

## 推荐算法

**把棋盘当成节点，广度优先搜索最少步数**

一次合法移动恰好对应一条等长的边。按距离逐层扩展，首次到达目标就找到了最短走法。给每个新棋盘只记一个前驱，最后从目标往回找，不必给队列里的每个状态复制整条路径。

棋盘长 n，实际发现 S 个不同状态。每个状态至多尝试 O(n) 个邻居，复制和编码各需 O(n)，总时间上界 O(Sn²)，空间 O(Sn + n²)，后者包含一批邻居副本。

## 伪代码

```text
若起终棋盘相同，只返回起点；若各类格子数量不符，返回空列表
把起点入队，用棋盘编码登记前驱为空
逐个取出队首棋盘，枚举每个棋子，红子向右、黑子向左
    邻格为空可滑动一步，邻格为异色且下一格为空可跳两步，均不能越界
    对每种走法复制棋盘，交换出发格与落点
        若新棋盘已有前驱记录就跳过，否则记下当前棋盘为前驱
        到达目标就沿前驱回溯并反转，返回含起点和终点的序列
        未到目标就把新棋盘加入队尾
队列耗尽仍未找到目标，返回空列表
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<String>> findValidTileMoves(List<String> start, List<String> end) {
        String startKey = encode(start);
        String endKey = encode(end);

        if (startKey.equals(endKey)) {
            return Collections.singletonList(new ArrayList<>(start));
        }

        if (!sameCounts(start, end)) {
            return new ArrayList<>();
        }

        Map<String, String> parent = new HashMap<>();
        Queue<List<String>> queue = new ArrayDeque<>();

        queue.offer(new ArrayList<>(start));
        parent.put(startKey, null);

        while (!queue.isEmpty()) {
            List<String> cur = queue.poll();
            String curKey = encode(cur);

            for (List<String> next : getNeighbors(cur)) {
                String nextKey = encode(next);

                if (parent.containsKey(nextKey)) {
                    continue;
                }

                parent.put(nextKey, curKey);

                if (nextKey.equals(endKey)) {
                    return buildPath(parent, endKey);
                }

                queue.offer(next);
            }
        }

        return new ArrayList<>();
    }

    private boolean sameCounts(List<String> start, List<String> end) {
        Map<String, Integer> count = new HashMap<>();

        for (String tile : start) {
            count.put(tile, count.getOrDefault(tile, 0) + 1);
        }

        for (String tile : end) {
            count.put(tile, count.getOrDefault(tile, 0) - 1);
        }

        for (int value : count.values()) {
            if (value != 0) {
                return false;
            }
        }

        return true;
    }

    private List<List<String>> getNeighbors(List<String> board) {
        List<List<String>> neighbors = new ArrayList<>();
        int n = board.size();

        for (int i = 0; i < n; i++) {
            String tile = board.get(i);

            if (tile.equals("R")) {
                if (i + 1 < n && board.get(i + 1).equals("_")) {
                    neighbors.add(swapped(board, i, i + 1));
                }

                if (i + 2 < n
                        && board.get(i + 1).equals("B")
                        && board.get(i + 2).equals("_")) {
                    neighbors.add(swapped(board, i, i + 2));
                }
            }

            if (tile.equals("B")) {
                if (i - 1 >= 0 && board.get(i - 1).equals("_")) {
                    neighbors.add(swapped(board, i, i - 1));
                }

                if (i - 2 >= 0
                        && board.get(i - 1).equals("R")
                        && board.get(i - 2).equals("_")) {
                    neighbors.add(swapped(board, i, i - 2));
                }
            }
        }

        return neighbors;
    }

    private List<String> swapped(List<String> board, int i, int j) {
        List<String> next = new ArrayList<>(board);
        next.set(i, board.get(j));
        next.set(j, board.get(i));
        return next;
    }

    private String encode(List<String> board) {
        return String.join(",", board);
    }

    private List<List<String>> buildPath(Map<String, String> parent, String endKey) {
        LinkedList<List<String>> path = new LinkedList<>();

        String cur = endKey;
        while (cur != null) {
            path.addFirst(new ArrayList<>(Arrays.asList(cur.split(","))));
            cur = parent.get(cur);
        }

        return path;
    }
}
```

## Signature

```java
public List<List<String>> findValidTileMoves(List<String> start, List<String> end)
```

## Test cases

**Case 1**

```
Input:    start = ["R", "_", "B", "B"]
Input:    end = ["B", "_", "B", "R"]
Expected: [[["R", "_", "B", "B"], ["_", "R", "B", "B"], ["B", "R", "_", "B"], ["B", "R", "B", "_"], ["B", "_", "B", "R"]]]
```

**Case 2**

```
Input:    start = ["R", "R", "_", "_"]
Input:    end = ["_", "_", "R", "R"]
Expected: [[["R", "R", "_", "_"], ["R", "_", "R", "_"], ["_", "R", "R", "_"], ["_", "R", "_", "R"], ["_", "_", "R", "R"]], [["R", "R", "_", "_"], ["R", "_", "R", "_"], ["R", "_", "_", "R"], ["_", "R", "_", "R"], ["_", "_", "R", "R"]]]
```

**Case 3**

```
Input:    start = ["_", "B", "B"]
Input:    end = ["B", "B", "_"]
Expected: [[["_", "B", "B"], ["B", "_", "B"], ["B", "B", "_"]]]
```

**Case 4**

```
Input:    start = ["R", "_", "B", "_", "B"]
Input:    end = ["_", "B", "B", "_", "R"]
Expected: [[["R", "_", "B", "_", "B"], ["_", "R", "B", "_", "B"], ["_", "_", "B", "R", "B"], ["_", "B", "_", "R", "B"], ["_", "B", "B", "R", "_"], ["_", "B", "B", "_", "R"]], [["R", "_", "B", "_", "B"], ["R", "B", "_", "_", "B"], ["_", "B", "R", "_", "B"], ["_", "B", "_", "R", "B"], ["_", "B", "B", "R", "_"], ["_", "B", "B", "_", "R"]], [["R", "_", "B", "_", "B"], ["R", "B", "_", "_", "B"], ["_", "B", "R", "_", "B"], ["_", "B", "R", "B", "_"], ["_", "B", "_", "B", "R"], ["_", "B", "B", "_", "R"]], [["R", "_", "B", "_", "B"], ["R", "B", "_", "_", "B"], ["R", "B", "_", "B", "_"], ["_", "B", "R", "B", "_"], ["_", "B", "_", "B", "R"], ["_", "B", "B", "_", "R"]], [["R", "_", "B", "_", "B"], ["R", "_", "B", "B", "_"], ["R", "B", "_", "B", "_"], ["_", "B", "R", "B", "_"], ["_", "B", "_", "B", "R"], ["_", "B", "B", "_", "R"]]]
```

**Case 5**

```
Input:    start = ["R", "_", "_", "B"]
Input:    end = ["R", "B", "_", "_"]
Expected: [[["R", "_", "_", "B"], ["R", "_", "B", "_"], ["R", "B", "_", "_"]]]
```

**Case 6**

```
Input:    start = ["R", "_", "B"]
Input:    end = ["R", "_", "B"]
Expected: [[["R", "_", "B"]]]
```

**Case 7**

```
Input:    start = ["_", "R", "R", "B"]
Input:    end = ["B", "R", "R", "_"]
Expected: [[]]
```
