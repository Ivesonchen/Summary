# Scooter Street Simulation

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | EASY |
| Topics | SORTING, SIMULATION |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/6a7fdd14d713d873ca7adf13/practice?questionId=6a7fdd1bd713d873ca7adf14 |

## Problem

Imagine that you are standing at the starting point of a straight street and need to reach its end. The street is represented by an integer number line that starts at `0` and ends at `finish`, where `finish > 0`.

Electric scooters are located at the distinct positions in `scooters`, where `scooters[i]` is the initial position of the `$$i^{\text{th}}$$` scooter. Each scooter can travel **at most** `10` units to the right before its battery is exhausted. For example, a scooter at position `5` can reach any position up to `15`, inclusive, but it cannot reach position `16` or further.

To reach `finish`, follow this process in order:

1. From your current position, walk to the nearest unused scooter at or to the right of your current position. If no such scooter is available, walk directly to `finish` and stop.
2. Ride the selected scooter as far as possible toward `finish`. Use its full 10-unit range unless you reach `finish` first.
3. If you have not reached `finish`, repeat the process from your new position.

A scooter at your current position can be used immediately. Any scooter passed during a ride is behind your new position and cannot be used later.

Return the total distance traveled on scooters while following this process. Do not include any distance traveled on foot.

**Constraints:**

- 1 ≤ `finish` ≤ 1000
- 0 ≤ `scooters[i]` ≤ `finish`
- All scooter positions are distinct.

**Example 1:**

> **Input:** finish = 23, scooters = [7, 4, 14]
> **Output:** 19
> **Explanation:** Walk to the scooter at position 4 and ride to position 14. Use the scooter at position 14 immediately to reach the finish. The scooter distance is 10 + 9 = 19.

**Example 2:**

> **Input:** finish = 27, scooters = [15, 7, 3, 10]
> **Output:** 20

**Example 3:**

> **Input:** finish = 19, scooters = [0, 4, 10]
> **Output:** 19

## 推荐算法

**排序后用单向指针找最近车辆，只累加实际骑行距离**

人只向右走，已经骑过或落在身后的车不会再用。将车位排序后，每次跳过严格落后的车，第一辆剩下的车就是下一辆可用车。骑行距离还要受终点限制，步行只改变出发位置。

设车数为 n。复制、排序和扫描的总时间 O(1+n log(n+1))，位置副本占空间 O(n)。

## 伪代码

```text
复制车位并升序排列，当前位置和累计骑行距离都设为 0
到达终点前，跳过所有位置严格小于当前位置的车
    若已没有车，剩余路程步行，不再增加骑行距离
    否则选取下一辆车并移过该车，车恰在当前位置也可用
    本次骑行距离取 10 与终点减车位的较小值
    累加这段距离，当前位置改为车位加上这段距离
返回累计骑行距离
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int getTotalScooterDistance(int finish, int[] scooters) {
        int[] ordered = scooters.clone();
        Arrays.sort(ordered);

        int position = 0;
        int totalDistance = 0;
        int index = 0;

        while (position < finish) {
            while (index < ordered.length && ordered[index] < position) {
                index++;
            }

            if (index == ordered.length) {
                break;
            }

            int scooterPosition = ordered[index++];
            int rideDistance = Math.min(10, finish - scooterPosition);
            totalDistance += rideDistance;
            position = scooterPosition + rideDistance;
        }

        return totalDistance;
    }
}
```

## Signature

```java
public int getTotalScooterDistance(int finish, int[] scooters)
```

## Test cases

**Case 1**

```
Input:    finish = 23
Input:    scooters = [7, 4, 14]
Expected: 19
```

**Case 2**

```
Input:    finish = 27
Input:    scooters = [15, 7, 3, 10]
Expected: 20
```

**Case 3**

```
Input:    finish = 19
Input:    scooters = [0, 4, 10]
Expected: 19
```

**Case 4**

```
Input:    finish = 12
Input:    scooters = [6]
Expected: 6
```

**Case 5**

```
Input:    finish = 10
Input:    scooters = []
Expected: 0
```

**Case 6**

```
Input:    finish = 50
Input:    scooters = [3, 8, 12, 19, 31]
Expected: 30
```

**Case 7**

```
Input:    finish = 10
Input:    scooters = [10]
Expected: 0
```
