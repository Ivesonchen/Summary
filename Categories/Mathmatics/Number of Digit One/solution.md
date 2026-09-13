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

## Solution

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
