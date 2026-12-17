# Diagonal Server Redirects

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | HARD |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6a330ced6849fecc81440a2e/practice?questionId=6a330d046849fecc81440a2f |

## Problem

A fleet of servers is deployed across an infinite 2D coordinate plane, each at a unique integer position. Their positions are stored in `locations`, where `locations[i] = [x, y]`. An incoming HTTP request originates at `locations[0]` and travels through the fleet according to a sequence of redirect instructions in `redirectRecords`.

Each instruction is a direction value from `1` to `4`, specifying which diagonal to follow from the current server `(a, b)`:

- **Direction 1:** move to `(a + Z, b + Z)` for some `Z ≥ 1` (northeast)
- **Direction 2:** move to `(a + Z, b - Z)` for some `Z ≥ 1` (southeast)
- **Direction 3:** move to `(a - Z, b + Z)` for some `Z ≥ 1` (northwest)
- **Direction 4:** move to `(a - Z, b - Z)` for some `Z ≥ 1` (southwest)

The request always redirects to the **nearest** reachable server in the given direction (the one with the **smallest** `Z`). Once a server is visited, it cannot be visited again. The starting server `locations[0]` is considered visited before any redirections begin. If no unvisited server lies along the chosen diagonal in the specified direction, the redirect is **skipped** and the request stays at the current server.

Return the coordinates `[x, y]` of the server where the request ultimately lands after processing all entries in `redirectRecords`.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`, where `n` = `locations.length`
- 1 ≤ `q` ≤ `$$10^5$$`, where `q` = `redirectRecords.length`
- 0 ≤ `locations[i][0]`, `locations[i][1]` ≤ `$$10^5$$`
- 1 ≤ `redirectRecords[i]` ≤ 4
- All server coordinates are distinct

**Example 1:**
> **Input:** locations = [[3, 4], [1, 2], [5, 4], [5, 6], [7, 8], [10, 5]], redirectRecords = [1, 4]
> **Output:** [1, 2]
> **Explanation:** The request begins at (3, 4), which is marked visited immediately.
> <img src="https://assets.hack2hire.com/post/6a330ced6849fecc81440a2e/e28f5aa0-eeae-42df-9e70-c67f90efac14_20260619.webp" alt="" height="280" />
> - Direction 1 (northeast) from (3, 4): servers (5, 6) at Z = 2 and (7, 8) at Z = 4 both lie on the same northeast diagonal. The nearest is (5, 6). Move there and mark it visited.
> - Direction 4 (southwest) from (5, 6): server (1, 2) is the only unvisited candidate on the same southwest diagonal. Move to (1, 2).
> - No more instructions. Return [1, 2].

**Example 2:**
> **Input:** locations = [[4, 4], [6, 6], [2, 10], [8, 4], [6, 2]], redirectRecords = [1, 3, 2, 4]
> **Output:** [6, 2]

**Example 3:**
> **Input:** locations = [[1, 1], [3, 3], [5, 5], [7, 7]], redirectRecords = [1, 4, 1]
> **Output:** [5, 5]

## 推荐算法

**用两类对角线的有序索引找到最近的未访问点**

沿斜率为 1 的方向走，x − y 不变；沿另一类对角线走，x + y 不变。同一条线上仅凭 x 的前驱或后继就能确定最近位置。到达一个点后必须同时删除两份索引，否则换个方向还可能回到它。

n 个坐标、q 条指令。建索引和查询总时间 O((n + q) log(n + 1))，空间 O(n)。

## 伪代码

```text
为每个 x − y 与每个 x + y 分别建立按 x 排序的集合
从给定的第一个点开始，把起点从两套集合中移除
逐条读取方向指令：
    方向 1、4 查 x − y 所在的线，方向 2、3 查 x + y 所在的线
    方向 1、2 找严格更大的最近 x，方向 3、4 找严格更小的最近 x
    若找不到就留在原地，否则利用该线的不变量算出 y
    从两套索引中移除新位置，并把它设为当前位置
返回最终坐标
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] determineLocation(int[][] locations, int[] redirectRecords) {
        Map<Integer, TreeSet<Integer>> mainDiag = new HashMap<>();
        Map<Integer, TreeSet<Integer>> antiDiag = new HashMap<>();

        // Group server x-values by diagonal key for nearest-neighbor lookup
        for (int[] loc : locations) {
            int x = loc[0], y = loc[1];
            mainDiag.putIfAbsent(x - y, new TreeSet<>());
            mainDiag.get(x - y).add(x);
            antiDiag.putIfAbsent(x + y, new TreeSet<>());
            antiDiag.get(x + y).add(x);
        }

        int ax = locations[0][0], ay = locations[0][1];

        // Mark starting server as visited before any redirections
        mainDiag.get(ax - ay).remove(ax);
        antiDiag.get(ax + ay).remove(ax);

        for (int dir : redirectRecords) {
            int nx = -1;
            int diagKey;

            if (dir == 1) {
                diagKey = ax - ay;
                TreeSet<Integer> set = mainDiag.get(diagKey);
                if (set != null && set.higher(ax) != null) {
                    nx = set.higher(ax);
                }
                if (nx != -1) {
                    int ny = nx - diagKey;
                    mainDiag.get(diagKey).remove(nx);
                    antiDiag.get(nx + ny).remove(nx);
                    ax = nx;
                    ay = ny;
                }
            } else if (dir == 2) {
                diagKey = ax + ay;
                TreeSet<Integer> set = antiDiag.get(diagKey);
                if (set != null && set.higher(ax) != null) {
                    nx = set.higher(ax);
                }
                if (nx != -1) {
                    int ny = diagKey - nx;
                    antiDiag.get(diagKey).remove(nx);
                    mainDiag.get(nx - ny).remove(nx);
                    ax = nx;
                    ay = ny;
                }
            } else if (dir == 3) {
                diagKey = ax + ay;
                TreeSet<Integer> set = antiDiag.get(diagKey);
                if (set != null && set.lower(ax) != null) {
                    nx = set.lower(ax);
                }
                if (nx != -1) {
                    int ny = diagKey - nx;
                    antiDiag.get(diagKey).remove(nx);
                    mainDiag.get(nx - ny).remove(nx);
                    ax = nx;
                    ay = ny;
                }
            } else {
                diagKey = ax - ay;
                TreeSet<Integer> set = mainDiag.get(diagKey);
                if (set != null && set.lower(ax) != null) {
                    nx = set.lower(ax);
                }
                if (nx != -1) {
                    int ny = nx - diagKey;
                    mainDiag.get(diagKey).remove(nx);
                    antiDiag.get(nx + ny).remove(nx);
                    ax = nx;
                    ay = ny;
                }
            }
        }

        return new int[]{ax, ay};
    }
}
```

## Signature

```java
public int[] determineLocation(int[][] locations, int[] redirectRecords)
```

## Test cases

**Case 1**

```
Input:    locations = [[3, 4], [1, 2], [5, 4], [5, 6], [7, 8], [10, 5]]
Input:    redirectRecords = [1, 4]
Expected: [1, 2]
```

**Case 2**

```
Input:    locations = [[4, 4], [6, 6], [2, 10], [8, 4], [6, 2]]
Input:    redirectRecords = [1, 3, 2, 4]
Expected: [6, 2]
```

**Case 3**

```
Input:    locations = [[1, 1], [3, 3], [5, 5], [7, 7]]
Input:    redirectRecords = [1, 4, 1]
Expected: [5, 5]
```

**Case 4**

```
Input:    locations = [[0, 0], [5, 5]]
Input:    redirectRecords = [3, 1]
Expected: [5, 5]
```

**Case 5**

```
Input:    locations = [[3, 5], [5, 7], [7, 5], [5, 3], [5, 5]]
Input:    redirectRecords = [1, 2, 4, 3]
Expected: [5, 3]
```

**Case 6**

```
Input:    locations = [[2, 4], [4, 2]]
Input:    redirectRecords = [2, 2]
Expected: [4, 2]
```

**Case 7**

```
Input:    locations = [[0, 0]]
Input:    redirectRecords = [1, 2, 3, 4]
Expected: [0, 0]
```

**Case 8**

```
Input:    locations = [[5, 3], [7, 5], [3, 1]]
Input:    redirectRecords = [1, 2, 3, 4, 1]
Expected: [3, 1]
```
