# Missing Number I

| Field | Value |
| --- | --- |
| Category | Bit Operation |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/missing-number/solution/> |

## Problem

Given an integer array of size N - 1, containing all the numbers from 1 to N except one, find the missing number.

**Assumptions**

- The given array is not null, and N >= 1

**Examples**

```text
A = {2, 1, 4}, the missing number is 3
A = {1, 2, 3}, the missing number is 4
A = {}, the missing number is 1
```

- https://leetcode.com/problems/missing-number/solution/

## 推荐算法

**让完整编号与实际编号逐个异或抵消**

应有的编号从 1 到 N，实际只有 N − 1 个。把两组编号都异或一次，存在的数各出现两次，缺失的数只出现一次。用 N 初始化，相当于预先处理了没有对应数组位置的最后一个编号。

时间 O(N)，空间 O(1)，不需要求和或修改输入。

## 伪代码

```text
N ← 数组长度 + 1，结果先设为 N
对每个从 0 开始的下标 i：
    把应有编号 i + 1 和实际值 array[i] 都异或进结果
所有成对的编号抵消，返回剩下的编号
```

## Solution

```java
class Solution {
    public int missing(int[] array) {
        int result = array.length + 1;
        for (int i = 0; i < array.length; i++) {
            result ^= (i + 1) ^ array[i];
        }
        return result;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int missing(int[] array) {
      // Write your solution here
      int res = array.length + 1;
      for(int i = 0; i < array.length; i++){
        res ^= array[i] ^ (i + 1);
      }
  
      return res;
    }
  }
```
