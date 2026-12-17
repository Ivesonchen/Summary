# Majority Number I

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given an integer array of length L, find the number that occurs more than 0.5 * L times.

**Assumptions**

- The given array is not null or empty
- It is guaranteed there exists such a majority number

**Examples**

```text
A = {1, 2, 1, 2, 1}, return 1
```

## 推荐算法

**用多数投票法抵消不同的数**

每次删除两个不同的数，严格过半的数至多被删去一份，仍会占剩余元素的多数。用候选值和票数表示抵消后留下的元素。题目保证多数一定存在，因此最后的候选无需再次验证。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
票数 ← 0
从头到尾读取每个数 x：
    如果票数为零，改选 x 为候选
    若 x 与候选相同，票数加一
    否则票数减一，抵消一份候选
返回最后的候选值
```

## Solution

```java
class Solution {
    public int majority(int[] array) {
        int candidate = 0, votes = 0;
        for (int x : array) {
            if (votes == 0) candidate = x;
            if (x == candidate) votes++;
            else votes--;
        }
        return candidate;
    }
}
```

## 原有笔记与解法

### 原始笔记

应该不能用 O(n) O(1) 的解决方案吧

### 原始代码（仅供对照）

```java
public class Solution {
    public int majority(int[] array) {
      // Write your solution here
      Arrays.sort(array);
  
      return array[array.length / 2];
    }
  }
```
