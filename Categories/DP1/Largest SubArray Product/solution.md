# Largest SubArray Product

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 1 - Basic |

## Problem

Given an unsorted array of doubles, find the subarray that has the greatest product. Return the product.

**Assumptions**

- The given array is not null and has length of at least 1.

**Examples**

```text
{2.0, -0.1, 4, -2, -1.5}, the largest subarray product is 4 * (-2) * (-1.5) = 12
```

## 推荐算法

**同时跟踪每个位置结尾的最大积和最小积**

乘上负数会颠倒大小关系，所以上一位置的最小积也可能产生本轮最大积。非空连续段要么从当前数重新开始，要么由上一位置的段延长。先用两个旧值算出延长后的乘积，再更新两个极值，避免把当前数乘两次。遇到 0 时两端都会归零。

时间 O(n)，额外空间 O(1)。按 `double` 精度计算，假设中间乘积在可表示范围内。

## 伪代码

```text
以首元素作为结尾最大积、结尾最小积和全局最大积
从第二个元素起依次取 x：
    a ← 旧的结尾最大积 × x
    b ← 旧的结尾最小积 × x
    结尾最大积 ← x、a、b 的最大值
    结尾最小积 ← x、a、b 的最小值
    用结尾最大积更新全局最大积
返回全局最大积
```

## Solution

```java
class Solution {
	public double largestProduct(double[] array) {
		double high = array[0], low = array[0], best = array[0];
		for (int i = 1; i < array.length; i++) {
			double x = array[i];
			double a = high * x, b = low * x;
			high = Math.max(x, Math.max(a, b));
			low = Math.min(x, Math.min(a, b));
			best = Math.max(best, high);
		}
		return best;
	}
}
```

## 原有笔记与解法

### 原始笔记

Option 1 brute force

Option 2  DP

细节注意  要用一个temp变量 存原始的max 给计算min用

### 原始代码（仅供对照）

```java
public class Solution {
    public double largestProduct(double[] array) {
      // Write your solution here
      double min = array[0], max = array[0], res = array[0];
  
      for(int i = 1; i < array.length; i++){
  
        double temp = max;
        max = Math.max(Math.max(max * array[i], min * array[i]), array[i]);
        min = Math.min(Math.min(min * array[i], temp * array[i]), array[i]);
  
        res = Math.max(res, max);
      }
  
      return res;
    }
}
```
