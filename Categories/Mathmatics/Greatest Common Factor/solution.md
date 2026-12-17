# Greatest Common Factor

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 1 - Basic |
| Source | <https://www.cxyxiaowu.com/995.html> |

## Problem

Find the greatest common factor of two positive integers.

**Examples**

```text
a = 12, b = 18, the greatest common factor is 6, since 12 = 6 * 2, 18 = 6 * 3.
a = 5, b = 16, the greatest common factor is 1.
```

- https://www.cxyxiaowu.com/995.html

- 欧几里得 辗转相除法

## 推荐算法

**用辗转相除法把两个数换成除数和余数**

若 a = q × b + r，能同时整除 a 和 b 的数也能整除 r，反过来也成立。因此用 b 和 r 替换原来的两个数不会改变公因数。余数越来越小，最后一次整除时的除数就是最大公因数。

时间 O(log(min(a, b) + 1))，迭代计算的额外空间 O(1)。

## 伪代码

```text
以两个正整数 a、b 作为起始值
只要 b 还不为 0：
	求出 a 除以 b 的余数 r
	用原来的 b 替换 a，用 r 替换 b
返回此时的 a
```

## Solution

```java
class Solution {
	public int gcf(int a, int b) {
		while (b != 0) {
			int remainder = a % b;
			a = b;
			b = remainder;
		}
		return a;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int gcf(int a, int b) {
      // Write your solution here
      if(b == 0) return a;
  
      return gcf(b, a % b);
    }
  }
  

int gcd(int a, int b) {
  int tmp;
  while (b > 0) {
      tmp = b;
      b = a % b;
      a = tmp;
  }
  return a;
}

/**
      a     b
      12    18
      18    12
      12    6
      6     0
 */
```
