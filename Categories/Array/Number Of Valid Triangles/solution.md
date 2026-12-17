# Number Of Valid Triangles

| Field | Value |
| --- | --- |
| Category | Array |
| Source | <https://leetcode.com/problems/valid-triangle-number/solution/> |

## Problem

Given an unsorted array of positive integers. Find the number of triangles that can be formed with three different array elements as three sides of triangles.

**Assumptions**

- The given array is not null and has length of at least 3.
- Exmaples:

```text
array = {4, 6, 3, 7}, the output should be 3. There are three triangles possible {3, 4, 6}, {4, 6, 7} and {3, 6, 7}. Note that {3, 4, 7} is impossible.
```

- Preferred time complexity O(n ^ 2).

- https://leetcode.com/problems/valid-triangle-number/solution/

## 推荐算法

**按最长边枚举，用双指针数出可用的两条短边**

边长都为正，排序后只需检查两条较短边之和是否严格大于最长边。若最小候选与右端已经满足条件，把它换成更大的候选也行。若不满足，左端与剩下的任一候选搭配都太短。

时间 O(n²)，额外空间 O(n) 用于保存排序副本。三角形个数用 long 累计，转为 int 时检查范围。

## 伪代码

```text
将边长副本升序排序，答案 ← 0
从最后一个位置向前枚举最长边，直到其左侧不足两条边：
    左、右指向最长边之前的首尾位置
    当左 < 右时：
        如果左右边长之和大于最长边：
            答案增加 右 − 左
            左移右端，尝试更短的第二条边
        否则右移左端，增大最短边
返回答案
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int numOfTriangles(int[] array) {
        int[] sides = array.clone();
        Arrays.sort(sides);
        long count = 0;
        for (int k = sides.length - 1; k >= 2; k--) {
            int left = 0, right = k - 1;
            while (left < right) {
                if ((long) sides[left] + sides[right] > sides[k]) {
                    count += right - left;
                    right--;
                } else {
                    left++;
                }
            }
        }
        return Math.toIntExact(count);
    }
}
```

## 原有笔记与解法

### 原始笔记

Tao-Lu 的变形 从右开始  因为要符合 比较大小的逻辑  要限制较大的数

### 原始代码（仅供对照）

```java
public class Solution {
    public int numOfTriangles(int[] array) {
      // Write your solution here
      int counter = 0;
      Arrays.sort(array);
  
      for(int k = array.length - 1; k > 1; k--){
        int j = k - 1;
        int i = 0;
        while(i < j){
          if(array[i] + array[j] <= array[k]){ // 不满足
             i++;
          } else {                 // 满足
            counter += j - i;
            j--;
          }
        }
      }
      return counter;
    }
}
```
