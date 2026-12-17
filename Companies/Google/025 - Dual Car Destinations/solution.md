# Dual Car Destinations

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/67eaea5f4c9bb801bfd0ef4c/practice?questionId=67eaec184c9bb801bfd0ef4d |

## Problem

Given an `N x M` grid representing a map with two cars, `"a"` and `"b"`. Each car can move up, down, left, right, or stay in place at each step. The grid contains the following symbols:

- `"."`: Road (movable).
- `"#"`: Wall (impassable).
- `"a"`: Starting position of car `a`.
- `"b"`: Starting position of car `b`.
- `"A"`: Destination for car `a`.
- `"B"`: Destination for car `b`.

Your task is to determine whether both cars can reach their respective destinations (`A` for `a`, and `B` for `b`) at the same time, **without colliding or blocking** each other’s path during their movements.

**Constraints:**
- Cars cannot occupy the same cell at the same time.
- Cars cannot swap positions in one move (e.g., car `a` moves into car `b`’s position while `b` moves into `a`’s).
- `$$1 ≤ N, M ≤ 20$$`.

**Example 1:**
> **Input:** N = 1, M = 4, grid = [["a","B","A","b"]]
><img src="https://res.cloudinary.com/algro/image/upload/v1744050411/production/post/67eaea5f4c9bb801bfd0ef4c/mu7cy8nu1llv7b8e8oyx.png" alt="" height="100" width="300" />
> **Output:** false
> **Explanation:** Cars "a" and "b" block each other’s paths.

**Example 2:**
> **Input:** N = 3, M = 3, grid = [["b",".","A"],[".","a","."],[".",".","B"]]
><img src="https://res.cloudinary.com/algro/image/upload/v1744050596/production/post/67eaea5f4c9bb801bfd0ef4c/ieucezqkdzjw1jbo0c3x.png" alt="" height="300" width="300" />
> **Output:** true

**Example 3:**
> **Input:** N = 3, M = 3, grid = [["a","#","B"],["#","b","#"],["A","#","."]]
><img src="https://res.cloudinary.com/algro/image/upload/v1744050770/production/post/67eaea5f4c9bb801bfd0ef4c/pmj4u83pg3kool1cm4my.png" alt="" height="300" width="300" />
> **Output:** false

## 推荐算法

**把两辆车的位置配成一个状态做广度优先搜索**

分别找到两条路并不能保证能同时行驶，狭窄通道里两车可能需要互换位置。把同一时刻的两个位置一起记录，下一步是否合法就只取决于当前状态和两车的动作，重复到达的状态无需再搜。

网格有 N 行 M 列，可通行格子有 V 个。每对位置至多试 25 种动作，平均时间 O(NM + V²)，队列和去重表占 O(V²) 空间。

## 伪代码

```text
扫描地图，找出 a、b 的起点和 A、B 的终点
将两车起点组成有序位置对，标记后入队
每次取出一对位置
    若两车分别在 A 和 B，返回真
    为每辆车枚举四个方向和等待，越界或撞墙按原地等待处理
    组合两车的动作，排除落在同一格或一步内互换位置的组合
    未访问过的新位置对标记后入队
队列为空仍未同时到达，返回假
```

## Solution

```java
import java.util.*;

class State {
    int ax, ay, bx, by;

    State(int ax, int ay, int bx, int by) {
        this.ax = ax;
        this.ay = ay;
        this.bx = bx;
        this.by = by;
    }

    public String getKey() {
        return ax + "," + ay + "," + bx + "," + by;
    }
}

public class Solution {

    public boolean canBothReachDestinations(int N, int M, char[][] grid) {
        Queue<State> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        int ax = -1, ay = -1, bx = -1, by = -1, aDestX = -1, aDestY = -1, bDestX = -1, bDestY = -1;
        int[][] directions = { {-1, 0}, {1, 0}, {0, -1}, {0, 1}, {0, 0} };

        // Locate initial and destination positions
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                switch (grid[i][j]) {
                    case 'a': ax = i; ay = j; break;
                    case 'b': bx = i; by = j; break;
                    case 'A': aDestX = i; aDestY = j; break;
                    case 'B': bDestX = i; bDestY = j; break;
                }
            }
        }

        State startState = new State(ax, ay, bx, by);
        queue.offer(startState);
        visited.add(startState.getKey());

        while (!queue.isEmpty()) {
            State current = queue.poll();

            if (current.ax == aDestX && current.ay == aDestY &&
                current.bx == bDestX && current.by == bDestY) {
                return true;
            }

            for (int[] moveA : directions) {
                int nax = current.ax + moveA[0];
                int nay = current.ay + moveA[1];
                if (!isValid(nax, nay, N, M) || grid[nax][nay] == '#') {
                    nax = current.ax;
                    nay = current.ay;
                }

                for (int[] moveB : directions) {
                    int nbx = current.bx + moveB[0];
                    int nby = current.by + moveB[1];
                    if (!isValid(nbx, nby, N, M) || grid[nbx][nby] == '#') {
                        nbx = current.bx;
                        nby = current.by;
                    }

                    if (nax == nbx && nay == nby) continue; // same cell
                    if (nax == current.bx && nay == current.by &&
                        nbx == current.ax && nby == current.ay) continue; // swapped

                    State next = new State(nax, nay, nbx, nby);
                    String key = next.getKey();
                    if (visited.contains(key)) continue;

                    visited.add(key);
                    queue.offer(next);
                }
            }
        }
        return false;
    }

    public boolean isValid(int x, int y, int N, int M) {
        return x >= 0 && x < N && y >= 0 && y < M;
    }
}
```

## Signature

```java
public boolean canBothReachDestinations(int N, int M, char[][] grid)
```

## Test cases

**Case 1**

```
Input:    N = 1
Input:    M = 4
Input:    grid = [["a", "B", "A", "b"]]
Expected: false
```

**Case 2**

```
Input:    N = 3
Input:    M = 3
Input:    grid = [["b", ".", "A"], [".", "a", "."], [".", ".", "B"]]
Expected: true
```

**Case 3**

```
Input:    N = 3
Input:    M = 3
Input:    grid = [["a", "#", "B"], ["#", "b", "#"], ["A", "#", "."]]
Expected: false
```
