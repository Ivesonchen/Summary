# Count of Smaller Numbers After Self

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

```text
Given an array A of length N containing all positive integers from [1...N].
How to get an array B such that B[i] represents how many elements A[j] (j > i) in array A that are smaller than A[i].
```

**Assumptions**

- The given array A is not null.

**Examples**

```text
A = { 4, 1, 3, 2 }, we should get B = { 3, 0, 1, 0 }.
```

- Requirement:

- time complexity = O(nlogn).

## 推荐算法

**从右向左扫描，用树状数组查询更小值的个数**

题目把值限定在 1 到 n，可以直接用值作下标。处理 x 之前，树状数组只记录它右侧元素的频次。查询前 x − 1 个值的总频次就排除了相等元素。树中下标 j 管理以 j 结尾的一段，段长是 j 的最低位 1 所代表的数。

时间 O(n log n)，每次查询或更新跳过一整段。树状数组占 O(n) 额外空间，答案数组另占 O(n)。

## 伪代码

```text
创建全零的树状数组和答案数组
从最后一个下标向前处理每个值 x：
    令 j ← x − 1，从严格小于 x 的值开始查询
    当 j > 0 时：
        将树中 j 处的计数加入当前位置的答案
        j 减去其最低位 1 所代表的数
    令 j ← x，把 x 记入所有包含它的统计段
    当 j 在 1 到 n 内时：
        树中 j 处的计数加一，j 加上其最低位 1 所代表的数
返回按原下标保存的答案
```

## Solution

```java
class Solution {
    public int[] countArray(int[] array) {
        int n = array.length;
        int[] tree = new int[n + 1];
        int[] counts = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            int x = array[i];
            for (int j = x - 1; j > 0; j -= j & -j) {
                counts[i] += tree[j];
            }
            for (int j = x; j > 0 && j <= n; j += j & -j) {
                tree[j]++;
            }
        }
        return counts;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
    BST tree insert O(logn)
```

### 原始代码（仅供对照）

```java
public class Solution {
    class Node {
      int val;
      int count;
      int left_count;
      Node left;
      Node right;
      public Node(int val) { this.val = val; this.count = 1; }
      public int less_or_equal() { return count + left_count; }
    }
  
    public int[] countArray(int[] array) {
      // Write your solution here
      List<Integer> ans = new ArrayList<>();
      if (array.length == 0) return new int[0];
      int n = array.length;
      Node root = new Node(array[n - 1]);
      ans.add(0);
      for (int i = n - 2; i >= 0; --i)
        ans.add(insert(root, array[i]));
      Collections.reverse(ans);
  
      int[] resArray = new int[ans.size()];
      for(int i = 0; i < ans.size(); i ++){
        resArray[i] = ans.get(i);
      }
      return resArray;
    }
    
    private int insert(Node root, int val) {
      if (root.val == val) {
        ++root.count;
        return root.left_count;
      } else if (val < root.val) {
        ++root.left_count;
        if (root.left == null) {
          root.left = new Node(val);            
          return 0;
        } 
        return insert(root.left, val);
      } else  {
        if (root.right == null) {
          root.right = new Node(val);
          return root.less_or_equal();
        }
        return root.less_or_equal() + insert(root.right, val);
      }
    }
  }
```
