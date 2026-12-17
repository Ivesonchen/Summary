# Robot Bounded In Circle

| Field | Value |
| --- | --- |
| Category | Homeless |

## Problem

On an infinite plane, a robot initially stands at (0, 0) and faces north. The robot can receive one of three instructions:

"G": go straight 1 unit; "L": turn 90 degrees to the left; "R": turn 90 degrees to the right. The robot performs the instructions given in order, and repeats them forever.

Return true if and only if there exists a circle in the plane such that the robot never leaves the circle.

Input: instructions = "GGLLGG" Output: true Explanation: The robot moves from (0,0) to (0,2), turns 180 degrees, and then returns to (0,0). When repeating these instructions, the robot remains in the circle of radius 2 centered at the origin.

## 推荐算法

**只模拟一个周期，检查净位移和净转角**

若走完一轮回到原点，重复执行不会越走越远。若朝向改变，之后各轮的位移也会跟着旋转，两轮或四轮后相互抵消。只有朝向不变且位移非零时，才会沿同一方向不断远离原点。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
位置从原点开始，方向按北、东、南、西编号，初始朝北
执行一遍指令：
    前进时按当前方向移动一格
    左转时方向编号退一格，右转时进一格，超出时绕回
若回到原点或方向不再朝北，返回真
否则每轮都会累加相同的非零位移，返回假
```

## Solution

```java
class Solution {
    public boolean isRobotBounded(String instructions) {
        int[][] step = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        int x = 0, y = 0, direction = 0;
        for (int i = 0; i < instructions.length(); i++) {
            switch (instructions.charAt(i)) {
                case 'L' -> direction = (direction + 3) % 4;
                case 'R' -> direction = (direction + 1) % 4;
                case 'G' -> {
                    x += step[direction][0];
                    y += step[direction][1];
                }
            }
        }
        return (x == 0 && y == 0) || direction != 0;
    }
}
```

## 原有笔记与解法

### 原始笔记

Calculate the final vector of how the robot travels after executing all instructions once
- it consists of a change in position plus a change in direction.
The robot stays in the circle iff (looking at the final vector)
it changes direction (ie. doesn't stay pointing north), or it moves 0.

### 原始代码（仅供对照）

```java
class Solution {
    public boolean isRobotBounded(String instructions) {
        int[][] direction = {{0,1}, {1,0}, {0, -1}, {-1, 0}};  // 有技巧   向左或者向右的不能使dir 变成负值
        
        int x = 0, y = 0;
        int dir = 0;
        
        for(char i : instructions.toCharArray()){
            if(i == 'L') {
                dir = (dir + 3) % 4;
            } else if (i == 'R'){
                dir = (dir + 1) % 4;
            } else {
                x += direction[dir][0];
                y += direction[dir][1];
            }
        }
        return (x == 0 && y == 0) || (dir != 0);
    }
}
```
