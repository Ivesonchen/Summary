# Product of Array Except Self

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 1 - Basic |

## Problem

Given an array of n integers where n > 1, nums,

```text
return an array output such that output[i] is equal to the product of all the elements of nums except nums[i].
```

Solve it without division and in O(n).

```text
For example, given [1,2,3,4], return [24,12,8,6].
```

**Follow up**

- Could you solve it with constant space complexity?
- (Note: The output array does not count as extra space for the purpose of space complexity analysis.)

## 推荐算法

**两遍扫描，把左侧乘积存在结果数组里**

去掉位置 `i` 后，剩下的数正好分成左右两段。空段的乘积是 1。正向扫描只乘到 `i−1`，反向扫描只乘到 `i+1`，两段都不含当前数。整个过程不用除法，遇到一个或多个 0 也不用分情况。

时间 O(n)，除长度为 n 的返回数组外，额外空间 O(1)。

## 伪代码

```text
把结果数组的第 0 项设为 1
从 i = 1 到 n−1：
    结果[i] ← 结果[i−1] × nums[i−1]
右侧乘积 ← 1，最后一项已经是答案
从 i = n−2 倒推到 0：
    把 nums[i+1] 乘入右侧乘积
    结果[i] ← 结果[i] × 右侧乘积
返回结果数组
```

## Solution

```java
class Solution {
	public int[] productExceptSelf(int[] nums) {
		int n = nums.length;
		int[] answer = new int[n];
		answer[0] = 1;
		for (int i = 1; i < n; i++) {
			answer[i] = answer[i - 1] * nums[i - 1];
		}
		int right = 1;
		for (int i = n - 2; i >= 0; i--) {
			right *= nums[i + 1];
			answer[i] *= right;
		}
		return answer;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] productExceptSelf(int[] nums) {
      // Write your solution here
      int[] L = new int[nums.length];
      int[] R = new int[nums.length];
      int[] res = new int[nums.length];
  
      L[0] = 1;
      R[nums.length - 1] = 1;
  
      for(int i = 1; i < nums.length; i++){
        L[i] = L[i - 1] * nums[i - 1];
      }
  
      for(int i = nums.length - 2; i >= 0; i--){
        R[i] = R[i + 1] * nums[i + 1];
      }
  
      for(int i = 0; i < nums.length; i++){
        res[i] = L[i] * R[i];
      }
  
      return res;
    }
  }

  class Solution {
    public int[] productExceptSelf(int[] nums) {

        // The length of the input array 
        int length = nums.length;

        // Final answer array to be returned
        int[] answer = new int[length];

        // answer[i] contains the product of all the elements to the left
        // Note: for the element at index '0', there are no elements to the left,
        // so the answer[0] would be 1
        answer[0] = 1;
        for (int i = 1; i < length; i++) {

            // answer[i - 1] already contains the product of elements to the left of 'i - 1'
            // Simply multiplying it with nums[i - 1] would give the product of all 
            // elements to the left of index 'i'
            answer[i] = nums[i - 1] * answer[i - 1];
        }

        // R contains the product of all the elements to the right
        // Note: for the element at index 'length - 1', there are no elements to the right,
        // so the R would be 1
        int R = 1;
        for (int i = length - 1; i >= 0; i--) {

            // For the index 'i', R would contain the 
            // product of all elements to the right. We update R accordingly
            answer[i] = answer[i] * R;
            R *= nums[i];
        }

        return answer;
    }
}
```
