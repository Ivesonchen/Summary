# Gas Station

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

There are n gas stations along a circular route. gas[i] is the amount of fuel
at station i and cost[i] is the fuel needed to travel from station i to i + 1.
Return the starting station index if you can travel around the circuit once
in the clockwise direction, otherwise return -1. The answer is guaranteed to
be unique when it exists.

Example: gas = [1,2,3,4,5], cost = [3,4,5,1,2] -> 3

思路：一次扫描的贪心，两个关键结论：
  1. 若 sum(gas) < sum(cost)，总油量不够，无论从哪出发都不可能绕一圈 -> -1。
  2. 若从 start 出发在 i 处油量变负，那么 start..i 之间的任何一站作为起点
     也都会在 i 之前或 i 处失败（因为它们的起始余量只会更少）。
     所以可以直接把起点跳到 i + 1，不需要回头重试。
于是一遍扫描即可，不必 O(n^2) 枚举起点。

Time  O(n)
Space O(1)

## Solution

```java
public class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalSurplus = 0;
        int runningSurplus = 0;
        int startStation = 0;

        for (int station = 0; station < gas.length; station++) {
            int surplus = gas[station] - cost[station];
            totalSurplus += surplus;
            runningSurplus += surplus;

            if (runningSurplus < 0) {
                startStation = station + 1;
                runningSurplus = 0;
            }
        }

        return totalSurplus < 0 ? -1 : startStation;
    }
}
```
