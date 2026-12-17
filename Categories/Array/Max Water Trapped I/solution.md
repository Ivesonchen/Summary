# Max Water Trapped I

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given a non-negative integer array representing the heights of a list of adjacent bars. Suppose each bar has a width of 1. Find the largest amount of water that can be trapped in the histogram.

**Assumptions**

- The given array is not null

**Examples**

```text
{ 2, 1, 3, 2, 4 }, the amount of water can be trapped is 1 + 1 = 2 (at index 1, 1 unit of water can be trapped and index 3, 1 unit of water can be trapped)
```

## 推荐算法

**用单调栈找到凹槽的两壁，逐层累加水量**

栈按柱高从底到顶非递增。遇到更高的右壁时，弹出的柱子是这一层的底，新栈顶是左壁。两壁间的空隙宽度乘上从底到较矮壁的高度差，就是新围住的一层水。底下已算过的水不会重复计算。

时间 O(n)，每根柱子只入栈一次，最多出栈一次。栈占 O(n) 额外空间，水量用 long 累计并检查 int 返回范围。

## 伪代码

```text
下标栈 ← 空，水量 ← 0
从左到右枚举右壁：
    当栈非空且右壁高于栈顶时：
        弹出栈顶作为这一层的底
        如果栈空，缺少左壁，停止本轮弹栈
        左壁 ← 新栈顶
        层高 ← 两壁较矮者的高度 − 底的高度
        水量增加 层高 × (右壁下标 − 左壁下标 − 1)
    把右壁下标压栈
返回水量
```

## Solution

```java
import java.util.*;

class Solution {
    public int maxTrapped(int[] array) {
        Deque<Integer> stack = new ArrayDeque<>();
        long water = 0;
        for (int right = 0; right < array.length; right++) {
            while (!stack.isEmpty() && array[right] > array[stack.peek()]) {
                int bottom = stack.pop();
                if (stack.isEmpty()) break;
                int left = stack.peek();
                int depth = Math.min(array[left], array[right]) - array[bottom];
                water += (long) depth * (right - left - 1);
            }
            stack.push(right);
        }
        return Math.toIntExact(water);
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
 每次只移动 低的那个墙     并且要维持新的max进入下一次比较
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int maxTrapped(int[] array) {
      // Write your solution here
      int left = 0;
      int right = array.length - 1;
      int leftMax = Integer.MIN_VALUE;
      int rightMax = Integer.MIN_VALUE;
      int res = 0;
  
      while(left < right){
        leftMax = Math.max(leftMax, array[left]);
        rightMax = Math.max(rightMax, array[right]);
        
        if(leftMax < rightMax){
          res += leftMax - array[left];
          left++;
        } else {
          res += rightMax - array[right];
          right--;
        }
      }
      return res;
    }
}
```
