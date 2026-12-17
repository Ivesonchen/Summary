# Palindrome Number

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 1 - Basic |

## Problem

Determine whether an integer is a palindrome.

**Assumptions**

- Could negative integers be palindromes? (ie, -1) No.

- If you are thinking of converting the integer to string, note the restriction of using extra space.
- You could also try reversing an integer. However, if you have solved the problem "Reverse Integer", you know that the reversed integer might overflow.
- How would you handle such case? There is a more generic way of solving this problem.

## 推荐算法

**只反转后半段数字，再与前半段比较**

负数带负号，末位为 0 的非零数又不可能以 0 开头，可以先排除。每次把末位移到反转部分，直到反转部分不小于剩余部分。偶数位直接比两半，奇数位则去掉反转部分多出的中间位再比，不用反转整个整数。

设 d 为十进制位数，时间 O(d)，额外空间 O(1)。

## 伪代码

```text
若原数为负，或非零却以 0 结尾，返回假
反转部分 ← 0
当剩余部分大于反转部分时：
	把剩余部分的个位追加到反转部分的末尾
	从剩余部分去掉个位
若两部分相等，返回真
否则去掉反转部分的个位，返回两部分是否相等
```

## Solution

```java
class Solution {
	public boolean isPalindrome(int x) {
		if (x < 0 || (x != 0 && x % 10 == 0)) return false;
		int reversedHalf = 0;
		while (x > reversedHalf) {
			reversedHalf = reversedHalf * 10 + x % 10;
			x /= 10;
		}
		return x == reversedHalf || x == reversedHalf / 10;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isPalindrome(int x) {
      // Write your solution here
      if(x < 0) return false;
  
      int len = 1;
  
      while(x / len >= 10) {
        len *= 10;
      } // 计算 x有多长
  
      while(x > 0){
        int left = x / len; // 取最左边数字
        int right = x % 10; // 取最右边数字
  
        if(left != right) return false;
  
        x %= len;
        x /= 10;            // x 左缩一位 右缩一位
        len /= 100;         // 长度缩小两位
      }
      return true;
    }
  }
```
