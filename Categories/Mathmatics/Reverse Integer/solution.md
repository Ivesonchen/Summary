# Reverse Integer

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 2 - Medium |

## Problem

Reverse digits of an integer.

**Assumptions**

```text
    If the integer's last digit is 0, what should the output be? ie, cases such as 10, 100.
    Did you notice that the reversed integer might overflow? Assume the input is a 32-bit integer, then the reverse of 1000000003 overflows. How should you handle such cases?
    For the purpose of this problem, assume that your function returns 0 when the reversed integer overflows.
```

**Examples**

```text
    Input:      23
    Output:   32

    Input:     -14
    Output:  -41
```

## 推荐算法

**带符号逐位反转，用长整数判断结果是否越界**

Java 的整数除法向零截断，余数与被除数同号。因此负数也能直接取末位，不必对最小负数取绝对值。32 位整数至多有十个十进制位，反转的中间结果用 long 足够，最后按题意检查两端界限。

设 d 为十进制位数，时间 O(d)，额外空间 O(1)。

## 伪代码

```text
用长整数保存反转值，初值为 0
当原数不为 0 时：
	取原数除以 10 的带符号余数作为末位
	反转值 ← 反转值 × 10 + 末位
	原数除以 10，向零截断
若反转值不在 32 位有符号整数范围内，返回 0
否则返回反转值
```

## Solution

```java
class Solution {
	public int reverse(int x) {
		long reversed = 0;
		while (x != 0) {
			int digit = x % 10;
			reversed = reversed * 10 + digit;
			x /= 10;
		}
		if (reversed < Integer.MIN_VALUE || reversed > Integer.MAX_VALUE) return 0;
		return (int) reversed;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int reverse(int x) {
      // Write your solution here
      long num = (long)Math.abs(x);
      long res = 0;
  
      while(num > 0){
        res = res * 10 + num % 10;
  
        num /= 10; 
      }
  
      res = x < 0 ? -res: res;
  
      if(res > Math.pow(2, 31) - 1 || res < -Math.pow(2, 31)) return 0;
  
      return (int)res;
    }
  }
```
