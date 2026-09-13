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

思路：二分快速幂。x^n = (x^2)^(n/2)，n 为奇数时再多乘一个 x。 于是每一步都把指数减半，只需要 log n 次乘法，而不是 n 次。 负指数先取倒数再算正指数。 注意 n = Integer.MIN_VALUE 时取负会溢出，所以先把 n 提升成 long。

Time  O(log n) Space O(1)

## Solution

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
