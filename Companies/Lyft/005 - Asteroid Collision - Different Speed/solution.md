# Asteroid Collision - Different Speed

| Field | Value |
| --- | --- |
| Company | Lyft |
| Difficulty | MEDIUM |
| Topics | STACK, ARRAY |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/lyft/coding-questions/679dad80996c3c60bd38b5bb/practice?questionId=679dc578996c3c60bd38b5bc |

## Problem

*(This question is a variation of the LeetCode question [735. Asteroid Collision](https://leetcode.com/problems/asteroid-collision/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given two arrays, one for asteroid masses and one for their speeds, simulate the collisions among the asteroids.  Each asteroid’s speed can be positive (moving right) or negative (moving left).

Two asteroids will collide if either of the following conditions is met:
- The first asteroid is moving to the right while the second is moving to the left.
- Both asteroids are traveling in the same direction, but the faster one catches up to the slower one.

When a collision occurs, the outcome is determined by these rules:
- The asteroid with the smaller mass is destroyed.
- If both asteroids have equal mass, they are both destroyed.

Repeat the simulation until no further collisions are possible, then return the masses and speeds of the remaining asteroids.

**Constraints:**

- Mass array matches speed array in order.
- `mass[i] != 0` and `speed[i] != 0`.

**Example 1**

> **Input**: mass = [5, 10, 5, 10], speed = [1, -2, 2, 1]
> **Output:** [[10, 10], [-2, 1]]
> **Explanation:**
>
> - The first asteroid *(mass=5, speed=1)* moves right and it will collide with the second asteroid *(mass=10, speed=-2)* which moves left.
>     - Since 10 is greater than 5, the first asteroid is destroyed.
> - The second asteroid *(mass=10, speed=-2)* and the third asteroid *(mass=5, speed=1)* will never collide,  because the former moves left and the latter moves right.
> - The third *(mass=5, speed=2)* and fourth *(mass=10, speed=1)* asteroids will collide, because the third one moves faster than the fourth one.
>     - Since 10 is greater than 5, the third asteroid is destroyed.

**Example 2**
> **Input**: mass = [8, 8, 8], speed = [1, -1, 1]
> **Output:** [[8], [1]]

**Example 3**
> **Input**: mass = [10, 2, 5, 10], speed = [1, -2, 2, 1]
> **Output:** [[10, 10], [1, 1]]

## 推荐算法

**用幸存者栈按有符号速度比较，连续处理相邻碰撞**

题目没有给出初始间距，这里按输入从左到右依次解决相邻冲突，不按物理碰撞时刻排序。左边的有符号速度大于右边时，两者距离才会缩小。这个比较同时涵盖相向和同向追赶，也避开速度相乘溢出。

共有 n 颗小行星。每颗最多入栈、出栈各一次，时间 O(n)，两份幸存者列表共占 O(n) 空间。

## 伪代码

```text
准备长度始终相同的质量栈和速度栈
从左到右读入每颗小行星，先假定它能存活
    当栈非空且栈顶速度大于当前速度时，比较两者质量
        栈顶较轻就弹出两栈的末项，当前星继续与新的栈顶比较
        质量相等则弹出栈顶并舍弃当前星，停止本轮
        栈顶较重则只舍弃当前星，停止本轮
    当前星若存活，就依次把它的质量和速度追加到两栈
返回两行列表，先是质量，再是对应的速度
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> asteroidColliVar(List<Integer> mass, List<Integer> speed) {
        List<Integer> masses = new ArrayList<>();
        List<Integer> speeds = new ArrayList<>();
        Iterator<Integer> velocities = speed.iterator();
        for (int m : mass) {
            int v = velocities.next();
            boolean survives = true;
            while (!speeds.isEmpty() && speeds.get(speeds.size() - 1) > v) {
                int last = masses.size() - 1;
                int other = masses.get(last);
                if (other <= m) {
                    masses.remove(last);
                    speeds.remove(last);
                }
                if (other >= m) {
                    survives = false;
                    break;
                }
            }
            if (survives) {
                masses.add(m);
                speeds.add(v);
            }
        }
        return List.of(masses, speeds);
    }
}
```

## Signature

```java
public List<List<Integer>> asteroidColliVar(List<Integer> mass, List<Integer> speed)
```

## Test cases

**Case 1**

```
Input:    mass = [5, 10, 5, 10]
Input:    speed = [1, -2, 2, 1]
Expected: [[10, 10], [-2, 1]]
```

**Case 2**

```
Input:    mass = [8, 8, 8]
Input:    speed = [1, -1, 1]
Expected: [[8], [1]]
```

**Case 3**

```
Input:    mass = [10, 2, 5, 10]
Input:    speed = [1, -2, 2, 1]
Expected: [[10, 10], [1, 1]]
```

**Case 4**

```
Input:    mass = [2, 1, 1, 2]
Input:    speed = [1, -1, 1, 2]
Expected: [[2, 1, 2], [1, 1, 2]]
```

**Case 5**

```
Input:    mass = [1, 2, 2, 2]
Input:    speed = [1, -2, -2, -2]
Expected: [[2, 2, 2], [-2, -2, -2]]
```
