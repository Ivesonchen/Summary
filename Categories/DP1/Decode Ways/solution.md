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

## 推荐算法

**按最后一个字母占用的位数统计前缀解码数**

设 `D(i)` 是前 i 位的解码数。最后一位非 0 时，可以接在前 `i−1` 位的解码之后。末两位在 10 到 26 之间时，也可以共同表示一个字母，接在前 `i−2` 位之后。两类互不重复。内部令 `D(0)=1`，让开头两位能单独成组。接口对空输入仍返回 0。

按位从左到右计算，时间 O(n)，额外空间 O(1)。答案沿用 `int` 接口。

## 伪代码

```text
若输入为空或首位是 0，返回 0
空前缀和首位的解码数都设为 1
从第 2 位向右逐位处理：
    本轮解码数 ← 0
    若当前位非 0，加上少一位的前缀解码数
    若前一位与当前位组成 10 到 26 的数，再加上少两位的前缀解码数
    向前滚动，保留最近两个前缀的解码数
返回整串的解码数
```

## Solution

```java
class Solution {
	public int numDecodings(String s) {
		if (s == null || s.isEmpty() || s.charAt(0) == '0') return 0;
		long twoBack = 1, oneBack = 1;
		for (int i = 1; i < s.length(); i++) {
			long ways = 0;
			if (s.charAt(i) != '0') ways += oneBack;
			int pair = 10 * (s.charAt(i - 1) - '0') + (s.charAt(i) - '0');
			if (pair >= 10 && pair <= 26) ways += twoBack;
			twoBack = oneBack;
			oneBack = ways;
		}
		return Math.toIntExact(oneBack);
	}
}
```

## 原有笔记与解法

### 原始笔记

思路：一维线性 DP，和爬楼梯同构，只是每一步多了合法性检查。
状态：decodeWays[i] = 前 i 个字符的解码方案数。
转移：
  - 若第 i 个字符是 '1'..'9'，可以单独成字母      -> += decodeWays[i - 1]
  - 若第 i-1、i 两个字符组成的数在 10..26 之间     -> += decodeWays[i - 2]
边界：decodeWays[0] = 1（空串有一种"解码"方式，这样两位数的转移才成立）。
只依赖前两项，所以可以把空间压到 O(1)。

Time  O(n)
Space O(1)

### 原始代码（仅供对照）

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
