# Power

| Field | Value |
| --- | --- |
| Category | Mathmatics |

## Problem

Pow(x, n) - Fast Power

Implement pow(x, n), which calculates x raised to the power n.

```text
Example: x = 2.0, n = 10 -> 1024.0
         x = 2.0, n = -2 -> 0.25
```

## 推荐算法

**按指数的二进制位做快速幂**

指数每减半一次，底数就平方一次。若指数是奇数，先把多出的一个底数乘入答案。遇到负指数先取底数的倒数，再算正指数，注意先把指数转成 long 才能安全地对 int 最小值取负。

设 e 为指数的绝对值，时间 O(log(e + 2))，额外空间 O(1)。

## 伪代码

```text
把指数保存为长整数
若指数为负，把底数换成倒数，再将指数取反
累积结果 ← 1
当指数仍大于 0 时：
	若指数为奇数，把当前底数乘入结果
	把底数平方，指数整除 2
返回累积结果，原指数为 0 时得到 1
```

## Solution

```java
class Solution {
	public double myPow(double x, int n) {
		long exponent = n;
		if (exponent < 0) {
			x = 1.0 / x;
			exponent = -exponent;
		}
		double result = 1.0;
		while (exponent > 0) {
			if (exponent % 2 == 1) result *= x;
			x *= x;
			exponent /= 2;
		}
		return result;
	}
}
```

## 原有笔记与解法

### 原始笔记

思路：二分快速幂。x^n = (x^2)^(n/2)，n 为奇数时再多乘一个 x。 于是每一步都把指数减半，只需要 log n 次乘法，而不是 n 次。 负指数先取倒数再算正指数。 注意 n = Integer.MIN_VALUE 时取负会溢出，所以先把 n 提升成 long。

Time  O(log n) Space O(1)

### 原始代码（仅供对照）

```java
public class Solution {
    public double myPow(double x, int n) {
        long exponent = n;
        if (exponent < 0) {
            x = 1 / x;
            exponent = -exponent;
        }

        double result = 1.0;
        double base = x;

        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result *= base;
            }
            base *= base;
            exponent >>= 1;
        }

        return result;
    }
}
```
