# Determine If Array Is Min Heap

| Field | Value |
| --- | --- |
| Category | Heap |
| Group | 2 - Medium |

## Problem

Determine if the given integer array is min heap.

## 推荐算法

**从每个非根位置反查父结点，逐条检查堆序**

连续数组按层存放，本身就满足完全二叉树的形状。只需检查每个孩子的值是否都不小于父值，父子相等也符合小根堆要求。从孩子反查父结点，不必判断右孩子是否存在。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
若数组为 null 或为空，返回真
从下标 1 开始逐个检查孩子：
	用 (孩子下标 − 1) 整除 2 求出父下标
	若父值比孩子值大，立即返回假
检查完所有父子关系，返回真
```

## Solution

```java
class Solution {
	public boolean isMinHeap(int[] array) {
		if (array == null || array.length == 0) return true;
		for (int child = 1; child < array.length; child++) {
			int parent = (child - 1) / 2;
			if (array[parent] > array[child]) return false;
		}
		return true;
	}
}
```

## 原有笔记与解法

### 原始笔记

value at i < value at childrens index

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isMinHeap(int[] array) {
      // Write your solution here
      if(array == null || array.length == 0) return true;
  
      int len = array.length;
  
      for(int i = 0; i < len; i++){
        int po1 = 2 * i + 1;
        int po2 = 2 * i + 2;
  
        if(po1 < len && array[i] > array[po1]) return false;
        if(po2 < len && array[i] > array[po2]) return false;
      }
  
      return true;
    }
  }
```
