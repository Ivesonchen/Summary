# Rank Songs by Popularity

| Field | Value |
| --- | --- |
| Company | Expedia |
| Difficulty | MEDIUM |
| Topics | ARRAY, SORTING |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/expedia/coding-questions/6a00c4b5f1b0b7030ba32382/practice?questionId=6a00c4cbf1b0b7030ba32383 |

## Problem

*(This question is a variation of the LeetCode question [1366. Rank Teams by Votes](https://leetcode.com/problems/rank-teams-by-votes/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A music streaming platform wants to rank its songs by popularity based on user preference data. Given `n` users and `m` songs, each user `i` provides a preference list `pref[i]`, which is a permutation of song ids `0` to `m - 1`. If `a < b`, user `i` prefers song `pref[i][a]` over song `pref[i][b]`.

- Song `x` is said to beat song `y` if **more than half** of the users prefer `x` over `y`, or **exactly half** prefer `x` over `y` and `x` has a smaller ID than `y`.
- Song `x` is considered more popular than song `y` if `x` has a **higher beat count** than `y`. If two songs beat the same number of songs, the one with the **smaller ID** is ranked higher.

Return the song ids sorted from most popular to least popular.

**Constraints:**
- `n` == `pref.length`
- `m` == `pref[i].length` for every valid `i`
- 1 ≤ `n`, `m` ≤ 400

**Example 1:**
> **Input:** pref = [[0, 1, 2], [0, 2, 1], [1, 2, 0]]
> **Output:** [0, 1, 2]
> **Explanation:** With 3 users and 3 songs, the pairwise comparisons are:
> - Song 0 vs Song 1: preferred by users 0 and 1 (2 out of 3) → Song 0 beats Song 1
> - Song 0 vs Song 2: preferred by users 0 and 1 (2 out of 3) → Song 0 beats Song 2
> - Song 1 vs Song 2: preferred by users 0 and 2 (2 out of 3) → Song 1 beats Song 2
>
> Beat counts: Song 0 = 2, Song 1 = 1, Song 2 = 0, giving the ranking [0, 1, 2].

**Example 2:**
> **Input:** pref = [[0], [0]]
> **Output:** [0]

**Example 3:**
> **Input:** pref = [[4, 1, 3, 0, 2]]
> **Output:** [4, 1, 3, 0, 2]

## 推荐算法

**把偏好表转成名次表，逐对比较歌曲并累计胜场**

用户更喜欢哪首歌，只要比较它们在该用户名次表里的位置。每对歌只比一次，固定小编号在前，得票恰好一半时就能直接判前者赢。最终排名看胜过多少首歌，胜场相同也由小编号优先。

设用户 n 人、歌曲 m 首。建表时间 O(nm)，逐对计票时间 O(nm²)，最终排序时间 O(m log(m + 1))，空间 O(nm)。

## 伪代码

```text
逐个读取用户的偏好顺序，记录每首歌在该用户列表中的下标
所有歌曲的胜场置零，枚举每一对编号 x 小于 y 的歌曲
    统计有多少用户把 x 排在 y 前，记为票数 v
    若 2v 至少为 n，就给 x 加一场胜利，否则给 y 加一场
把全部歌曲编号按胜场降序、编号升序排列
返回排好序的编号数组
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] rankSongs(int[][] pref) {
        int n = pref.length;
        int m = pref[0].length;

        int[][] pos = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int rank = 0; rank < m; rank++) {
                pos[i][pref[i][rank]] = rank;
            }
        }

        int[] beats = new int[m];
        for (int x = 0; x < m; x++) {
            for (int y = x + 1; y < m; y++) {
                int prefXOverY = 0;
                for (int i = 0; i < n; i++) {
                    if (pos[i][x] < pos[i][y]) {
                        prefXOverY = prefXOverY + 1;
                    }
                }

                // tie (exactly half) goes to smaller id; since x < y, x wins on tie
                boolean xBeatsY = prefXOverY * 2 >= n;

                if (xBeatsY) {
                    beats[x] = beats[x] + 1;
                } else {
                    beats[y] = beats[y] + 1;
                }
            }
        }

        Integer[] order = new Integer[m];
        for (int i = 0; i < m; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> {
            if (beats[a] != beats[b]) {
                return beats[b] - beats[a];
            }
            return a - b;
        });

        int[] result = new int[m];
        for (int i = 0; i < m; i++) {
            result[i] = order[i];
        }
        return result;
    }
}
```

## Signature

```java
public int[] rankSongs(int[][] pref)
```

## Test cases

**Case 1**

```
Input:    pref = [[0, 1, 2], [0, 2, 1], [1, 2, 0]]
Expected: [0, 1, 2]
```

**Case 2**

```
Input:    pref = [[0], [0]]
Expected: [0]
```

**Case 3**

```
Input:    pref = [[4, 1, 3, 0, 2]]
Expected: [4, 1, 3, 0, 2]
```

**Case 4**

```
Input:    pref = [[0, 1], [1, 0]]
Expected: [0, 1]
```

**Case 5**

```
Input:    pref = [[2, 1, 0], [0, 1, 2]]
Expected: [0, 1, 2]
```

**Case 6**

```
Input:    pref = [[0, 1, 2], [1, 2, 0], [2, 0, 1]]
Expected: [0, 1, 2]
```

**Case 7**

```
Input:    pref = [[3, 2, 1, 0], [3, 2, 1, 0], [3, 2, 1, 0]]
Expected: [3, 2, 1, 0]
```

**Case 8**

```
Input:    pref = [[0, 1, 2, 3], [0, 1, 2, 3], [0, 3, 1, 2]]
Expected: [0, 1, 2, 3]
```
