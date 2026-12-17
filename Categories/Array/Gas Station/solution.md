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

## 推荐算法

**一次扫描，在油量首次不足时跳过整段失败起点**

若从候选起点走到第 i 站后不够开往下一站，改从这段中间出发也不会更好，因为到达中间站前的累计余量本来就非负。跳到 i + 1 等价于在累计净油量出现新低点后重新出发。全程净油量非负时，从最低点之后出发就能绕回起点。

时间 O(n)，额外空间 O(1)。全程和当前段的净油量分别用 long 记录。

## 伪代码

```text
若没有加油站，返回 −1
候选起点 ← 0，全程净油量 ← 0，当前余量 ← 0
按下标 i 依次处理每站：
    净增量 ← 本站加油量 − 去下一站的耗油量
    将净增量分别加到全程净油量和当前余量
    如果当前余量为负：
        候选起点改为 i + 1，当前余量清零
若全程净油量为负，返回 −1；否则返回候选起点下标
```

## Solution

```java
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        if (gas.length == 0) return -1;
        int start = 0;
        long total = 0, tank = 0;
        for (int i = 0; i < gas.length; i++) {
            long net = (long) gas[i] - cost[i];
            total += net;
            tank += net;
            if (tank < 0) {
                start = i + 1;
                tank = 0;
            }
        }
        return total < 0 ? -1 : start;
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：一次扫描的贪心，两个关键结论：
  1. 若 sum(gas) < sum(cost)，总油量不够，无论从哪出发都不可能绕一圈 -> -1。
  2. 若从 start 出发在 i 处油量变负，那么 start..i 之间的任何一站作为起点
     也都会在 i 之前或 i 处失败（因为它们的起始余量只会更少）。
     所以可以直接把起点跳到 i + 1，不需要回头重试。
于是一遍扫描即可，不必 O(n^2) 枚举起点。

Time  O(n)
Space O(1)

### 原始代码（仅供对照）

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
