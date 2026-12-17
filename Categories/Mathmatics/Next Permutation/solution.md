# Next Permutation

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 2 - Medium |

## Problem

Implement next permutation, which rearranges numbers into the lexicographically next greater permutation of numbers. If such arrangement is not possible, it must rearrange it as the lowest possible order (ie, sorted in ascending order). The replacement must be in-place, do not allocate extra memory.

**Example**

- 1,2,3 → 1,3,2

- 3,2,1 → 1,2,3

- 1,1,5 → 1,5,1

## 推荐算法

**找出最靠右的上升位置，换入刚好更大的数并反转后缀**

从右往左遇到的最长非递增后缀已经是这些数的最大排列。要让整个排列只增大一点，就在后缀前一位换入严格大于它的最小值。交换后后缀仍非递增，反转就能得到最小后缀。全数组非递增时直接反转回起点。

时间 O(n)，在原数组上交换，额外空间 O(1)。

## 伪代码

```text
若数组不足两个数，原样返回
从倒数第二位向左找第一个满足 A[i] < A[i + 1] 的位置 i
若找到了 i：
	从末尾向前找第一个严格大于 A[i] 的数
	交换它与 A[i]
从 i + 1 到末尾，左右两端向中间移动并逐对交换
	若没有找到 i，此时 i = −1，反转范围就是整个数组
返回改好的原数组
```

## Solution

```java
class Solution {
	public int[] nextPermutation(int[] num) {
		if (num.length < 2) return num;
		int i = num.length - 2;
		while (i >= 0 && num[i] >= num[i + 1]) i--;
		if (i >= 0) {
			int j = num.length - 1;
			while (num[j] <= num[i]) j--;
			swap(num, i, j);
		}
		int left = i + 1, right = num.length - 1;
		while (left < right) swap(num, left++, right--);
		return num;
	}

	private void swap(int[] a, int i, int j) {
		int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
    1　　2　　7　　4　　3　　1
    下一个排列为：
    1　　3　　1　　2　　4　　7

    那么是如何得到的呢，我们通过观察原数组可以发现，如果从末尾往前看，数字逐渐变大，到了2时才减小的，然后再从后往前找第一个比2大的数字，是3，
    那么我们交换2和3，再把此时3后面的所有数字转置一下即可，步骤如下：

    1　　2　　7　　4　　3　　1

    1　　2　　7　　4　　3　　1

    1　　3　　7　　4　　2　　1

    1　　3　　1　　2　　4　　7
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] nextPermutation(int[] num) {
      // Write your solution here
      //从最右边找 将一个大值 跟 它前面的最近 一个小值交换
      int len = num.length;
  
      for(int i = len - 2; i >= 0; i--){
        if(num[i] <= num[i + 1]){
          for(int j = len - 1; j > i; j--){
            if(num[i] < num[j]){
              swap(num, i, j);
              reverse(num, i + 1, len - 1);
              return num;
            }
          }
        }
      }
      reverse(num, 0, len - 1);
      return num;
    }
  
    public void reverse(int[] A, int i, int j) {
      while(i < j) swap(A, i++, j--);
    }
  
    public void swap(int[] A, int i, int j) {
      int tmp = A[i];
      A[i] = A[j];
      A[j] = tmp;
    }
  }
```
