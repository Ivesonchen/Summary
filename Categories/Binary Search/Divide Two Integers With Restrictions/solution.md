# Divide Two Integers With Restrictions

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

Given two integers a and b, calculate a / b without using divide/mod operations.

Assuming any number divided by 0 is Integer.MAX_VALUE.

**Examples**

- 0 / 1 = 0

- 1 / 0 = Integer.MAX_VALUE

- -1 / 0 = Integer.MAX_VALUE

- 11 / 2 = 5

- -11 / 2 = -5

- 11 / -2 = -5

- -11 / -2 = 5

## 推荐算法

**从最高位往下试商，用移位和减法代替除法**

把除数的绝对值左移 i 位，相当于乘以 2ⁱ。若余量够减去这个数，商的第 i 位就能置为 1。先转成 long 再取绝对值，才能表示最小负数的绝对值。最后补回符号，结果向零截断。

对 w 位整数，时间 O(w)，本题固定检查 32 位，额外空间 O(1)。

## 伪代码

```text
若除数为 0，返回 int 最大值
用长整数保存被除数与除数的绝对值，分别记作余量和基数
商 ← 0
从第 31 位到第 0 位依次试算：
	试减量 ← 基数左移当前位数
	若余量足够，减去试减量，并将商的这一位置为 1
若两数异号，将商取负
若商超过 int 最大值，返回该上限，否则返回商
```

## Solution

```java
class Solution {
	public int divide(int a, int b) {
		if (b == 0) return Integer.MAX_VALUE;
		long remaining = Math.abs((long) a);
		long divisor = Math.abs((long) b);
		long quotient = 0;
		for (int bit = 31; bit >= 0; bit--) {
			long chunk = divisor << bit;
			if (remaining >= chunk) {
				remaining -= chunk;
				quotient |= 1L << bit;
			}
		}
		if ((a < 0) != (b < 0)) quotient = -quotient;
		return (int) Math.min(quotient, Integer.MAX_VALUE);
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int divide(int a, int b) {
      // Write your solution here
      if(b == 0) return Integer.MAX_VALUE;
      boolean isNegative = (a < 0 && b > 0) || (a > 0 && b < 0) ? true : false;
      long absDividend = Math.abs((long) a);
      long absDivisor = Math.abs((long) b);
      long result = 0;
  
      while(absDividend >= absDivisor){
        long tmp = absDivisor, count = 1;
        while(tmp <= absDividend){
            tmp <<= 1;
            count <<= 1;
        }
        result += count >> 1;
        absDividend -= tmp >> 1;
      }
      return  isNegative ? (int) ~result + 1 : result > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) result;
    }
  }
```
