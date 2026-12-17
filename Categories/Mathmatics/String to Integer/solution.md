# String to Integer

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 2 - Medium |

## Problem

Implement atoi to convert a string to an integer. Hint: Carefully consider all possible input cases. If you want a challenge, please do not see below and ask yourself what are the possible input cases. Notes: It is intended for this problem to be specified vaguely (ie, no given input specs). You are responsible to gather all the input requirements up front.

The function first discards as many whitespace characters as necessary until the first non-whitespace character is found. Then, starting from this character, takes an optional initial plus or minus sign followed by as many numerical digits as possible, and interprets them as a numerical value.

The string can contain additional characters after those that form the integral number, which are ignored and have no effect on the behavior of this function.

If the first sequence of non-whitespace characters in str is not a valid integral number, or if no such sequence exists because either str is empty or it contains only whitespace characters, no conversion is performed.

If no valid conversion could be performed, a zero value is returned. If the correct value is out of the range of representable values, return INT_MAX (2147483647) if it is positive, or INT_MIN (-2147483648) if it is negative.

## 推荐算法

**按空白、符号、连续数字的顺序扫描，逐位检查上下限**

只有开头的空白能跳过，符号也只能读一次。遇到第一个非数字就停，所以 12abc34 只得到 12。负数能比正数多表示一个单位，用 long 累积绝对值，一达到对应的界限就返回，不必等超长数字溢出。

字符串长 n，时间 O(n)，额外空间 O(1)。

## 伪代码

```text
若输入为 null，返回 0；跳过开头的空白字符
若下一位是正号或负号，记录符号并只前进一位
绝对值 ← 0；正数的上限取 2147483647，负数的绝对值上限取 2147483648
只要下一位是 0 到 9：
	绝对值 ← 原绝对值 × 10 + 该位数字
	若达到或超过上限，按符号返回 int 最大值或最小值
	继续读下一位
按符号返回累计的数，没读到数字时返回 0
```

## Solution

```java
class Solution {
	public int atoi(String str) {
		if (str == null) return 0;
		int i = 0;
		while (i < str.length() && Character.isWhitespace(str.charAt(i))) i++;
		boolean negative = false;
		if (i < str.length() && (str.charAt(i) == '+' || str.charAt(i) == '-')) {
			negative = str.charAt(i) == '-';
			i++;
		}
		long limit = negative ? -(long) Integer.MIN_VALUE : Integer.MAX_VALUE;
		long value = 0;
		while (i < str.length()) {
			char c = str.charAt(i);
			if (c < '0' || c > '9') break;
			value = value * 10 + (c - '0');
			if (value >= limit) return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
			i++;
		}
		return (int) (negative ? -value : value);
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int atoi(String str) {
      // Write your solution here
      String st = str.trim();
  
      boolean negetive = st.charAt(0) == '-';
  
      long res = 0;
  
      for(int i = 0; i < st.length(); i++){
        if(st.charAt(i) == '-') continue;
        if(st.charAt(i) == '.' || st.charAt(i) == ' ') break;
        int val = st.charAt(i) - '0';
  
        res = res * 10 + val;
      }
  
      res = negetive ? -res : res;
  
      if(res > Math.pow(2, 31) - 1) return Integer.MAX_VALUE;
      if(res < -Math.pow(2, 31)) return Integer.MIN_VALUE;
  
      return (int)res;
    }
  }
```
