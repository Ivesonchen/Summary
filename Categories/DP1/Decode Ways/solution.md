# Decode Ways

| Field | Value |
| --- | --- |
| Category | DP1 |

## Problem

A message containing letters A-Z is encoded to numbers with A -> "1", ...,
Z -> "26". Given a string s containing only digits, return the number of ways
to decode it.

Example: s = "226" -> 3   ("BZ", "VF", "BBF")
         s = "06"  -> 0   (a leading zero cannot be decoded)

思路：一维线性 DP，和爬楼梯同构，只是每一步多了合法性检查。
状态：decodeWays[i] = 前 i 个字符的解码方案数。
转移：
  - 若第 i 个字符是 '1'..'9'，可以单独成字母      -> += decodeWays[i - 1]
  - 若第 i-1、i 两个字符组成的数在 10..26 之间     -> += decodeWays[i - 2]
边界：decodeWays[0] = 1（空串有一种"解码"方式，这样两位数的转移才成立）。
只依赖前两项，所以可以把空间压到 O(1)。

Time  O(n)
Space O(1)

## Solution

```java
public class Solution {
    public int numDecodings(String s) {
        if (s == null || s.isEmpty() || s.charAt(0) == '0') {
            return 0;
        }

        int waysTwoBack = 1;   // decodeWays[i - 2]
        int waysOneBack = 1;   // decodeWays[i - 1]

        for (int i = 1; i < s.length(); i++) {
            int currentWays = 0;

            if (s.charAt(i) != '0') {
                currentWays += waysOneBack;
            }

            int twoDigitValue = (s.charAt(i - 1) - '0') * 10 + (s.charAt(i) - '0');
            if (twoDigitValue >= 10 && twoDigitValue <= 26) {
                currentWays += waysTwoBack;
            }

            if (currentWays == 0) {
                return 0; // this position cannot be decoded at all
            }

            waysTwoBack = waysOneBack;
            waysOneBack = currentWays;
        }

        return waysOneBack;
    }
}
```
