# Next Greater Element I

| Field | Value |
| --- | --- |
| Category | Homeless |

## Problem

nums1 is a subset of nums2. For each element of nums1, find the next greater element to its right in nums2. If it does not exist, the answer is -1.

```text
Example: nums1 = [4,1,2], nums2 = [1,3,4,2] -> [-1,3,-1]
```

## 推荐算法

**单调递减栈，一次扫描回答所有右侧查询**

先在 nums2 上求出每个数的答案，再按 nums1 的顺序查询。栈里只放还没遇到更大值的数。新值一旦比栈顶大，就是该栈顶右侧第一个更大值。题设中 nums2 的元素互异，因此可以直接用数值作键。

两数组长 m、n。平均时间 O(m + n)，除输出外空间 O(n)，其中 n 是 nums2 的长度。

## 伪代码

```text
准备空栈等待更大值，另备一张答案表
从左到右读取 nums2 的每个 x：
    只要栈顶比 x 小，取出栈顶，把它的答案记为 x
    把 x 压入栈中，等待后续更大的值
依次查找 nums1 中各数的答案，查不到就填 −1
按原查询顺序返回结果
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Deque<Integer> waiting = new ArrayDeque<>();
        Map<Integer, Integer> next = new HashMap<>();
        for (int x : nums2) {
            while (!waiting.isEmpty() && waiting.peek() < x) {
                next.put(waiting.pop(), x);
            }
            waiting.push(x);
        }
        int[] answer = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            answer[i] = next.getOrDefault(nums1[i], -1);
        }
        return answer;
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：单调递减栈 + HashMap。 从左到右扫 nums2，维护一个从栈底到栈顶递减的栈。 当前元素比栈顶大时，说明它就是栈顶元素的"下一个更大值"， 于是不断弹栈并记录答案，然后把当前元素压入。 每个元素最多进栈一次、出栈一次，所以整体是均摊 O(n)，不是 O(n^2)。

Time  O(m + n) Space O(n)

### 原始代码（仅供对照）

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
