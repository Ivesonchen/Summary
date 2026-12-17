# Number of Digit One

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 3 - Hard |
| Source | <https://github.com/grandyang/leetcode/issues/233> |

## Problem

Given an integer n, count the total number of digit 1 appearing in all non-negative integers less than or equal to n.

For example: Given n = 13, Return 6, because digit 1 occurred in the following numbers: 1, 10, 11, 12, 13.

https://github.com/grandyang/leetcode/issues/233

## 推荐算法

**逐个数位统计完整周期和最后一段中的 1**

考察位权 p，例如十位的 p 是 10。每 10p 个连续整数中，这一位有 p 次为 1。最后不足一个周期的部分，当前位为 0 时没有贡献，为 1 时贡献低位数值加一，大于 1 时贡献完整的 p 次。总次数可能超过 int，用 long 累加并提供精确结果。

设 d 为 n 的十进制位数，时间 O(d)，额外空间 O(1)。

## 伪代码

```text
总次数 ← 0，从个位 p = 1 开始
当 p ≤ n 时，把 n 分成高位、当前位和低位：
	先加上 高位数值 × p，计入完整周期
	若当前位为 1，再加上 低位数值 + 1
	若当前位大于 1，再加上 p
	位权乘 10，继续检查更高一位
返回长整数总次数，n ≤ 0 时为 0；原 int 接口在超出范围时报告溢出
```

## Solution

```java
class Solution {
	public int countDigitOne(int n) {
		return Math.toIntExact(countDigitOneExact(n));
	}

	public long countDigitOneExact(int n) {
		long count = 0;
		for (long place = 1; place <= n; place *= 10) {
			long high = n / (place * 10);
			long digit = n / place % 10;
			long low = n % place;
			count += high * place;
			if (digit == 1) count += low + 1;
			else if (digit > 1) count += place;
		}
		return count;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int countDigitOne(int n) {
      // Write your solution here
      int res = 0, a = 1, b = 1;
  
      while(n > 0){
        res += (n + 8) / 10 * a + (n % 10 == 1 ? 1 : 0) * b;
        b += n % 10 * a;
        a *= 10; 
        n /= 10;
      }
  
      return res;
    }
  }
```
