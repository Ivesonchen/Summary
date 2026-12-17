# Count of Smaller Numbers After Self

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 3 - Hard |
| Source | <https://leetcode.com/problems/count-of-smaller-numbers-after-self/> |

## Problem

You are given an integer array nums and you have to return a new counts array.

```text
The counts array has the property where counts[i] is the number of smaller elements to the right of nums[i].
Given nums = [5, 2, 6, 1]
```

To the right of 5 there are 2 smaller elements (2 and 1). To the right of 2 there is only 1 smaller element (1). To the right of 6 there is 1 smaller element (1). To the right of 1 there is 0 smaller element.

## 推荐算法

**从右往左扫描，用树状数组查询较小值的出现次数**

排序去重后按大小给值编号，相等的值共用同一编号。走到原下标 i 时，树状数组里只有 i 右边的数。查到当前编号的前一位就能排除相等的值。每次查询或更新按下标最低位的 1 所代表的步长跳转。

时间 O(n log n)，排序副本和树状数组占 O(n) 辅助空间，新结果占 O(n)。

## 伪代码

```text
若输入为空，返回空列表
在副本中排序去重，按升序把不同的值编号为 1 到 m
准备全零树状数组和按原下标写入的结果数组
从右往左依次处理下标 i：
    二分查到当前值的编号 r
    从 p = r − 1 开始，只要 p > 0：
        累加树状数组第 p 项，p 减去自身最低位 1 对应的值
    把这次累加的和写到结果的第 i 位
    从 p = r 开始，只要 p ≤ m：
        将树状数组第 p 项加一，p 加上自身最低位 1 对应的值
按原下标顺序返回结果列表
```

## Solution

```java
import java.util.*;

class Solution {
	public List<Integer> countSmaller(int[] nums) {
		if (nums == null || nums.length == 0) return new ArrayList<>();
		int[] sorted = nums.clone();
		Arrays.sort(sorted);
		int m = 0;
		for (int value : sorted) {
			if (m == 0 || sorted[m - 1] != value) sorted[m++] = value;
		}
		int[] tree = new int[m + 1];
		Integer[] result = new Integer[nums.length];
		for (int i = nums.length - 1; i >= 0; i--) {
			int rank = Arrays.binarySearch(sorted, 0, m, nums[i]) + 1;
			int count = 0;
			for (int p = rank - 1; p > 0; p -= p & -p) count += tree[p];
			result[i] = count;
			for (int p = rank; p <= m; p += p & -p) tree[p]++;
		}
		return Arrays.asList(result);
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
Traverse from nums[len - 1] to nums[0], and build a binary search tree, which stores:

val: value of nums[i]
```

count: if val == root.val, there will be count number of smaller numbers on the right

https://leetcode.com/problems/count-of-smaller-numbers-after-self/

To-Do

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> countSmaller(int[] nums) {
      // Write your solution here
      List<Integer> res = new ArrayList<>();
      if(nums == null || nums.length == 0) return res;
      TreeNode root = new TreeNode(nums[nums.length - 1]);
      res.add(0);
  
      for(int i = nums.length - 2; i >= 0; i--){
        int count = insertNode(root, nums[i]);
        res.add(count);
      }
  
      Collections.reverse(res);
      return res;
    }
  
    public int insertNode(TreeNode root, int val){
      int thisCount = 0;
  
      while(true){
        if(val <= root.val){
          root.count++;
          if(root.left == null){
            root.left = new TreeNode(val);
            break;
          } else {
            root = root.left;
          }
        } else {
          thisCount += root.count;
          if(root.right == null){
            root.right = new TreeNode(val);
            break;
          } else {
            root = root.right;
          }
        }
      }
      return thisCount;
    }
}
  
  class TreeNode{
    TreeNode left;
    TreeNode right;
    int val;
    int count = 1;
  
    public TreeNode(int val) {
      this.val = val;
    }
  }
```
