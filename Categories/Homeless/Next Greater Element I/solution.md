# Next Greater Element I

| Field | Value |
| --- | --- |
| Category | Homeless |

## Problem

nums1 is a subset of nums2. For each element of nums1, find the next greater element to its right in nums2. If it does not exist, the answer is -1.

```text
Example: nums1 = [4,1,2], nums2 = [1,3,4,2] -> [-1,3,-1]
```

思路：单调递减栈 + HashMap。 从左到右扫 nums2，维护一个从栈底到栈顶递减的栈。 当前元素比栈顶大时，说明它就是栈顶元素的"下一个更大值"， 于是不断弹栈并记录答案，然后把当前元素压入。 每个元素最多进栈一次、出栈一次，所以整体是均摊 O(n)，不是 O(n^2)。

Time  O(m + n) Space O(n)

## Solution

```java
public class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> valueToNextGreater = new HashMap<>();
        Deque<Integer> decreasingStack = new ArrayDeque<>();

        for (int current : nums2) {
            while (!decreasingStack.isEmpty() && decreasingStack.peek() < current) {
                valueToNextGreater.put(decreasingStack.pop(), current);
            }
            decreasingStack.push(current);
        }

        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = valueToNextGreater.getOrDefault(nums1[i], -1);
        }
        return result;
    }
}
```
