# Merge Two Sorted Array

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 5 |

## Problem

Merge given amount of numbers from two sorted arrays.

Note that given amount of numbers are not larger than the length of the respective arrays.

```text
Input: [1, 2, 3], 3, [2, 4, 6], 1

Output: [1,2, 2, 3]
```

## 推荐算法

**只归并指定的两个有序前缀**

可用的元素只有 A 的前 m 项和 B 的前 n 项。两段各自有序，下一项一定是两个段首中较小的那个。某段用完后，另一段剩下的有效元素可以直接接到结果末尾。

时间 O(m + n)，除长度为 m + n 的结果数组外只用 O(1) 额外空间。

## 伪代码

```text
分配长度 m + n 的结果数组，两个读指针和写指针从 0 开始
只要两段前缀都有剩余：
    比较两个段首，取较小者，相等时先取 A
    把选中的值写入结果，推进对应读指针和写指针
依次写入 A 前 m 项中尚未读取的数
依次写入 B 前 n 项中尚未读取的数
返回结果数组
```

## Solution

```java
class Solution {
    public int[] merge(int[] A, int m, int[] B, int n) {
        int[] result = new int[Math.addExact(m, n)];
        int i = 0, j = 0, write = 0;
        while (i < m && j < n) {
            if (A[i] <= B[j]) result[write++] = A[i++];
            else result[write++] = B[j++];
        }
        while (i < m) result[write++] = A[i++];
        while (j < n) result[write++] = B[j++];
        return result;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
merge sort   O(m + n)
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] merge(int[] A, int m, int[] B, int n) {
      // Write your solution here
      int[] res = new int[m + n];
  
      int i = 0, j = 0;
      int k = 0;
  
      while(i < m && j < n){
        if(A[i] <= B[j]){
          res[k] = A[i];
          k++;
          i++;
        } else {
          res[k] = B[j];
          k++;
          j++;
        }
      }
  
      while(i < m){
        res[k] = A[i];
        k++;
        i++;
      }
      while(j < n){
        res[k] = B[j];
        k++;
        j++;
      }
      return res;
    }
  }
```
