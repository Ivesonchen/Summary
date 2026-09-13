# Longest Consecutive Sequence

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence. You must write an algorithm that runs in O(n).

```text
Example: nums = [100,4,200,1,3,2] -> 4  (the sequence 1,2,3,4)
```

思路：把所有数丢进 HashSet。只从"序列起点"开始向上数： 若 num - 1 不在集合中，num 才是某段连续序列的起点，从它开始一直找 num+1、num+2... 这个判断保证每段序列只被完整遍历一次，所以总体仍是 O(n) 而不是 O(n^2)。

Time  O(n) - each number is visited at most twice (once as a candidate start,

```text
             once while walking up its own sequence).
```

Space O(n) - the hash set.

## Solution

```java
public class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numberSet = new HashSet<>();
        for (int num : nums) {
            numberSet.add(num);
        }

        int longestLength = 0;
        for (int num : numberSet) {
            // Only start counting from the beginning of a run.
            if (numberSet.contains(num - 1)) {
                continue;
            }

            int currentNumber = num;
            int currentLength = 1;
            while (numberSet.contains(currentNumber + 1)) {
                currentNumber++;
                currentLength++;
            }
            longestLength = Math.max(longestLength, currentLength);
        }

        return longestLength;
    }
}
```
