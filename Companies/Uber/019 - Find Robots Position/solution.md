# Find Robots Position

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | HARD |
| Topics | ARRAY, MATRIX |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/6789faf011318cc872dd83f2/practice?questionId=6789faf811318cc872dd83f3 |

## Problem

You are given a *m * n* board representing a position map and an array representing distances to the nearest blocker from a robot's position. The board is a 2D array where each cell can be:

- 'O': Represents a robot.
- 'E': Represents an empty space.
- 'X': Represents a blocker.

The boundary of the board is also considered a blocker. Additionally, you are provided with a distance array of four integers, which correspond to the distances to the closest blocker in the following order: left, top, bottom, and right.

Write a function that takes the position map and the distance array as inputs and returns the indices of **all robots** that match the given distance criteria.

**Constraints:**
- The board dimensions are at least 1x1.
- The distance array contains exactly four integers.
- The matrix only contains 'O', 'E' and 'X'

**Example 1:**
> **Input:**
> board = [["O","E","E","E","X"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["E",**"O"**,"X","X","X"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["E","E","E","E","E"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["X","E","O","E","E"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["X","E","X","E","X"]]
> distance = [2,2,4,1]
>
> **Output:** [[1,1]]
>
> **Explanation:** Only the robot at position (1,1) has a distance of 2 to the left blocker, 2 to the top blocker, 4 to the bottom blocker, and 1 to the right blocker, matching the distance array.

**Example 2:**
> **Input:**
> board = [["O","E","X","O","O"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["E","O","X","O","X"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["X","X","O","E","E"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["E",**"O"**,"E","O","E"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["O","O","X","O","O"]]
> distance = [2,1,2,4]
>
> **Output:** [[3,1]]

**Example 3:**
> **Input:**
> board = [["O","X",**"O"**],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["E","O","X"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["O","X",**"O"**]
> distance = [1,1,1,1]
>
> **Output:** [[2,2],[0,2]]

## 推荐算法

**正反两次扫描求每台机器人到四侧障碍的距离**

从左上扫描时，最近的左障碍和上障碍都已经遇到。反向扫描同理能补全下、右两侧。把边界外一格当作障碍，靠边机器人的相应距离就是 1。其他机器人不挡路。

棋盘 m 行 n 列，有 r 台机器人。坐标键按固定字长计，平均时间 O(mn)，列状态、机器人记录与结果共占空间 O(n + r)。

## 伪代码

```text
把每列最近的上障碍行设为 -1
从上到下逐行向右扫，每行的左障碍列从 -1 开始
    遇到 X 就更新本行和本列的障碍位置，遇到 O 就按坐标存下左距和上距
把每列最近的下障碍行设为 m
从下到上逐行向左扫，每行的右障碍列从 n 开始
    遇到 X 就更新右障碍和下障碍的位置
    遇到 O 就补出下距和右距，按「左、上、下、右」与给定数组逐项比较
    四项全等就追加该机器人的零起点行列号
按反向扫描的发现顺序返回所有坐标
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    private static final int LEFT = 0, TOP = 1, BOTTOM = 2, RIGHT = 3;

    public int[][] findRobotsPosition(char[][] board, int[] distance) {
        if (board.length == 0 || board[0].length == 0 || distance.length != 4) {
            return new int[0][0];
        }

        int rows = board.length, cols = board[0].length;
        List<int[]> result = new ArrayList<>();

        // Map to store distances for each robot at position (r, c)
        Map<String, int[]> map = new HashMap<>();

        // Array to keep track of the last 'X' seen from the top for each column
        int[] top = new int[cols];
        for (int j = 0; j < cols; j++) {
            top[j] = -1;
        }

        // First pass to calculate left and top distances
        for (int r = 0; r < rows; r++) {
            int left = -1;
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == 'O') {
                    int distanceLeft = Math.abs(c - left);
                    int distanceTop = Math.abs(r - top[c]);
                    map.put(r + "," + c, new int[]{distanceLeft, distanceTop, -1, -1});
                }

                if (board[r][c] == 'X') {
                    left = c;    // Update the last seen 'X' on the left
                    top[c] = r;  // Update the last seen 'X' on the top for this column
                }
            }
        }

        // Array to keep track of the last 'X' seen from the bottom for each column
        int[] bottom = new int[cols];
        for (int j = 0; j < cols; j++) {
            bottom[j] = rows;
        }

        // Second pass to calculate bottom and right distances
        for (int r = rows - 1; r >= 0; r--) {
            int right = cols;
            for (int c = cols - 1; c >= 0; c--) {
                if (board[r][c] == 'O') {
                    int distanceBottom = Math.abs(r - bottom[c]);
                    int distanceRight = Math.abs(c - right);

                    String key = r + "," + c;
                    if (map.containsKey(key)) {
                        int[] distances = map.get(key);
                        distances[BOTTOM] = distanceBottom;
                        distances[RIGHT] = distanceRight;

                        // Compare with the distance
                        if (distances[LEFT] == distance[LEFT] &&
                                distances[TOP] == distance[TOP] &&
                                distances[BOTTOM] == distance[BOTTOM] &&
                                distances[RIGHT] == distance[RIGHT]) {
                            result.add(new int[]{r, c});
                        }
                    }
                }

                if (board[r][c] == 'X') {
                    right = c;      // Update the last seen 'X' on the right
                    bottom[c] = r;  // Update the last seen 'X' on the bottom for this column
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
```

## Signature

```java
public int[][] findRobotsPosition(char[][] board, int[] distance)
```

## Test cases

**Case 1**

```
Input:    board = [["O", "E", "E", "E", "X"], ["E", "O", "X", "X", "X"], ["E", "E", "E", "E", "E"], ["X", "E", "O", "E", "E"], ["X", "E", "X", "E", "X"]]
Input:    distance = [2, 2, 4, 1]
Expected: [[1, 1]]
```

**Case 2**

```
Input:    board = [["O", "E", "X", "O", "O"], ["E", "O", "X", "O", "X"], ["X", "X", "O", "E", "E"], ["E", "O", "E", "O", "E"], ["O", "O", "X", "O", "O"]]
Input:    distance = [2, 1, 2, 4]
Expected: [[3, 1]]
```

**Case 3**

```
Input:    board = [["O", "X", "O"], ["E", "O", "X"], ["O", "X", "O"]]
Input:    distance = [1, 1, 1, 1]
Expected: [[2, 2], [0, 2]]
```

**Case 4**

```
Input:    board = [["O", "X", "O"], ["X", "O", "X"], ["O", "X", "O"]]
Input:    distance = [1, 1, 1, 1]
Expected: [[2, 2], [2, 0], [1, 1], [0, 2], [0, 0]]
```

**Case 5**

```
Input:    board = [["O", "E", "E"], ["E", "O", "X"], ["E", "X", "O"]]
Input:    distance = [3, 1, 1, 3]
Expected: []
```
