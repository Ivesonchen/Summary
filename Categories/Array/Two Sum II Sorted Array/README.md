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

思路：数组已排序，用左右双指针夹逼。 sum 太小就右移左指针（唯一能变大的方向），sum 太大就左移右指针。 每一步都安全地排除掉一个不可能成为答案的元素，所以不会漏解。

Time  O(n) - each pointer moves at most n steps in total. Space O(1) - only two indices.

## Solution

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
