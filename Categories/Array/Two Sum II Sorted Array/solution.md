# Two Sum II Sorted Array

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Two Sum II - Input Array Is Sorted

Given a 1-indexed array of integers `numbers` that is already sorted in non-decreasing order, find two numbers such that they add up to a specific target number. Return the indices of the two numbers (1-indexed) as an array of length 2. Exactly one solution exists and you may not use the same element twice. Use only O(1) extra space.

```text
Example: numbers = [2,7,11,15], target = 9 -> [1,2]
```

## 推荐算法

**从有序数组的两端向中间找下标**

左端加上最大的候选数还偏小，就排除左端。右端加上最小的候选数还偏大，就排除右端。只在两个下标不同的时候配对，命中后把 Java 下标各加一，得到题目要求的从 1 开始的下标。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
左、右分别指向首尾，内部下标从 0 开始
当左 < 右时：
    和 ← 两端的数相加
    如果和等于目标，返回 [左 + 1, 右 + 1]
    如果和偏小，左向右移一位
    否则右向左移一位
若没有解，返回 [-1, -1]
```

## Solution

```java
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            long sum = (long) numbers[left] + numbers[right];
            if (sum == target) return new int[] {left + 1, right + 1};
            if (sum < target) left++;
            else right--;
        }
        return new int[] {-1, -1};
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：数组已排序，用左右双指针夹逼。 sum 太小就右移左指针（唯一能变大的方向），sum 太大就左移右指针。 每一步都安全地排除掉一个不可能成为答案的元素，所以不会漏解。

Time  O(n) - each pointer moves at most n steps in total. Space O(1) - only two indices.

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[] { left + 1, right + 1 };
            }
            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[] { -1, -1 };
    }
}
```
