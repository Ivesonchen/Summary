# Pin Board Connectivity

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | HARD |
| Topics | BREADTH_FIRST_SEARCH, UNION_FIND |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/6827b114285cf34924f48283/practice?questionId=6827b84d285cf34924f48286 |

## Problem

You are managing a collection of boards, where each board is represented as a list of distinct positive integers called pins. Two pins are considered **related** if you can move from one pin to another by traversing through **shared boards**, either directly or through a series of hops across pins and boards. A pin may appear on multiple boards.

Given `boards`, a list of boards, and two pins `pin1` and `pin2`, implement a function to determine whether the two pins are **related**. Return `true` if they are related, and `false` otherwise.

**Constraints:**

* `$$1$$` ≤ `boards.size()` ≤ `$$1000$$`
* `$$1$$` ≤ `boards[i].size()` ≤ `$$100$$`
* Each pin is a positive integer in the range `$$[1, 1000]$$`
* Pins may appear on multiple boards, but every board contains only **distinct** pins.

**Example 1:**

<img src="https://res.cloudinary.com/algro/image/upload/v1762914677/production/post/6827b114285cf34924f48283/buomzentofuhlsisfcml.png" alt="" height="260" width="600" />

> **Input:** boards = [[15, 42, 73], [42, 89, 156], [201, 347, 512]], pin1 = 15, pin2 = 156
> **Output:** true
> **Explanation:** Pin 15 and pin 156 are related because you can reach pin 156 from pin 15 by moving through pins 42 and the boards that contain them.

**Example 2:**

> **Input:** boards = [[108, 251, 399], [67, 134, 289], [502, 673, 814]], pin1 = 67, pin2 = 289
> **Output:** true

**Example 3:**

> **Input:** boards = [[11, 23, 47], [88, 105, 192], [301, 418, 567]], pin1 = 11, pin2 = 192
> **Output:** false

## 推荐算法

**建立图钉到看板的反向索引，再交替遍历图钉和看板**

同一看板能把其中所有图钉连起来，不必为每一对图钉单独建边。第一次访问看板时就能找全它可达的图钉，分别标记已见图钉和已展开看板，便可避免经不同入口反复扫描同一看板。

设有 B 块看板，共有 S 条图钉归属记录。按列表可随机访问计，建索引与广度优先搜索平均时间 O(B+S)，空间 O(B+S)。

## 伪代码

```text
遍历每块看板，将其编号登记到每个图钉的所属列表，同板重复项只记一次
若任一目标没有出现，返回假；否则两个编号相同就返回真
把起点图钉标为已见并入队
每次取出一个图钉，查看它所属的各块看板
    跳过已经展开的看板，首次展开时先做标记
    将板上所有未见图钉标记并入队，遇到目标就返回真
队列耗尽仍未到达目标则返回假
```

## Solution

```java
import java.util.*;

public class Solution {
    public boolean areRelated(List<List<Integer>> boards, int pin1, int pin2) {
        // Build bipartite mapping: pin -> list of board indices
        Map<Integer, List<Integer>> pinBoards = new HashMap<>();
        for (int i = 0; i < boards.size(); i++) {
            Set<Integer> seen = new HashSet<>();
            for (int pin : boards.get(i)) {
                // Deduplicate pins per board
                if (seen.contains(pin)) {
                    continue;
                }
                seen.add(pin);

                if (!pinBoards.containsKey(pin)) {
                    pinBoards.put(pin, new ArrayList<>());
                }
                pinBoards.get(pin).add(i);
            }
        }

        if (!pinBoards.containsKey(pin1) || !pinBoards.containsKey(pin2)) {
            return false;
        }

        if (pin1 == pin2) {
            return true;
        }

        // Bipartite BFS
        Queue<Integer> queue = new ArrayDeque<>();
        Set<Integer> seenPins = new HashSet<>();
        boolean[] seenBrds = new boolean[boards.size()];

        queue.offer(pin1);
        seenPins.add(pin1);

        while (!queue.isEmpty()) {
            int currPin = queue.poll();

            if (currPin == pin2) {
                return true;
            }

            // Explore all boards containing current pin
            for (int boardIdx : pinBoards.get(currPin)) {
                if (seenBrds[boardIdx]) {
                    continue;
                }
                seenBrds[boardIdx] = true;

                // Add all pins from this board
                for (int nextPin : boards.get(boardIdx)) {
                    if (!seenPins.contains(nextPin)) {
                        seenPins.add(nextPin);
                        queue.offer(nextPin);

                        // Early exit if we found pin2
                        if (nextPin == pin2) {
                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }
}
```

## Signature

```java
public boolean areRelated(List<List<Integer>> boards, int pin1, int pin2)
```

## Test cases

**Case 1**

```
Input:    boards = [[15, 42, 73], [42, 89, 156], [201, 347, 512]]
Input:    pin1 = 15
Input:    pin2 = 156
Expected: true
```

**Case 2**

```
Input:    boards = [[108, 251, 399], [67, 134, 289], [502, 673, 814]]
Input:    pin1 = 67
Input:    pin2 = 289
Expected: true
```

**Case 3**

```
Input:    boards = [[11, 23, 47], [88, 105, 192], [301, 418, 567]]
Input:    pin1 = 11
Input:    pin2 = 192
Expected: false
```

**Case 4**

```
Input:    boards = [[7, 28], [28, 91], [91, 143], [256, 378], [143, 209, 481]]
Input:    pin1 = 7
Input:    pin2 = 481
Expected: true
```

**Case 5**

```
Input:    boards = [[7, 28], [28, 91], [91, 143], [256, 378], [143, 209, 481]]
Input:    pin1 = 7
Input:    pin2 = 378
Expected: false
```

**Case 6**

```
Input:    boards = [[32, 65, 119], [204, 387, 521], [658, 793, 906]]
Input:    pin1 = 65
Input:    pin2 = 65
Expected: true
```

**Case 7**

```
Input:    boards = []
Input:    pin1 = 123
Input:    pin2 = 456
Expected: false
```

**Case 8**

```
Input:    boards = [[1000000000, 999999999, 123456], [123456, 78945, 10203], [10203, 5047, 1819]]
Input:    pin1 = 1000000000
Input:    pin2 = 1819
Expected: true
```
