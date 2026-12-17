# 3 Sum

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 4 - Advanced |

## Problem

Determine if there exists three elements in a given array that sum to the given target number. Return all the triple of values that sums to target.

**Assumptions**

- The given array is not null and has length of at least 3
- No duplicate triples should be returned, order of the values in the tuple does not matter

**Examples**

```text
	A = {1, 2, 2, 3, 2, 4}, target = 8, return [[1, 3, 4], [2, 2, 4]]
```

## 推荐算法

**排序后固定首值，用双指针找不重复的三元组**

固定最小值后，只在它右边找另外两个数。相同首值只选第一次，因为它右边的选择最多。命中后跳过两端的相同值，能去掉重复答案，又允许用两个不同位置的 2 组成 [2, 2, 4]。

时间 O(n²)，排序副本占 O(n) 空间。若有 p 个不同三元组，输出另占 O(p)。

## 伪代码

```text
把数组副本升序排序，答案 ← 空列表
依次选取还剩至少两个后继的位置 i：
    若首值与前一位相同，跳过本轮
    左 ← i + 1，右 ← 最后一个下标
    当左 < 右时：
        和 ← 首值 + 左端值 + 右端值
        和偏小就右移左端，和偏大就左移右端
        若刚好相等：
            记录这三个值
            左右分别向内跳过与各自当前值相同的整段
返回答案
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> allTriples(int[] array, int target) {
        int[] a = array.clone();
        Arrays.sort(a);
        List<List<Integer>> triples = new ArrayList<>();
        for (int i = 0; i < a.length - 2; i++) {
            if (i > 0 && a[i] == a[i - 1]) continue;
            int left = i + 1, right = a.length - 1;
            while (left < right) {
                long sum = (long) a[i] + a[left] + a[right];
                if (sum < target) {
                    left++;
                } else if (sum > target) {
                    right--;
                } else {
                    int x = a[left], y = a[right];
                    triples.add(List.of(a[i], x, y));
                    while (left < right && a[left] == x) left++;
                    while (left < right && a[right] == y) right--;
                }
            }
        }
        return triples;
    }
}
```

## 原有笔记与解法

### 原始笔记

先排序，然后左右夹逼，复杂度 O(n^2)

```text
    这个方法可以推广到k-sum，先排序，然后做k-2次循环，在最内层循环左右夹逼，时间复杂度是 max(O(nLogn), O(n^k-1))
```

Tao-Lu

### 原始代码（仅供对照）

```java
public class Solution {
    public List<List<Integer>> allTriples(int[] array, int target) {
		// Write your solution here
		List<List<Integer>> res = new ArrayList<>();
	
		Arrays.sort(array);
	
		for(int i = 0; i < array.length - 2; i ++){
			if(i > 0 && array[i - 1] == array[i]) continue; // 注意这是用来跳过重复的元素
			int j = i + 1;
			int k = array.length - 1;
	
			while(j < k){
				int sum = array[i] + array[j] + array[k];
				if(array[i] + array[j] + array[k] < target){
					j++;
					while(j < k && array[j] == array[j - 1]) j++;   // 注意这是用来跳过重复的元素
				} else if (array[i] + array[j] + array[k] > target){
					k--;
					while(j < k && array[k] == array[k + 1]) k--;   // 注意这是用来跳过重复的元素
				} else {
					res.add(Arrays.asList(array[i], array[j], array[k]));
					j++;
					k--;
					while(j < k && array[j] == array[j - 1]) j++;   // 注意这是用来跳过重复的元素
					while(j < k && array[k] == array[k + 1]) k--;   // 注意这是用来跳过重复的元素
				}
			}
		}
		return res;
    }
}
```
