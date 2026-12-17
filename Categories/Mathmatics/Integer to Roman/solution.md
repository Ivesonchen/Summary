# Integer to Roman

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 1 - Basic |
| Source | <https://github.com/grandyang/leetcode/issues/12> |

## Problem

Roman numerals are represented by seven different symbols: I, V, X, L, C, D and M.

```text
    Symbol       Value
    I             1
    V             5
    X             10
    L             50
    C             100
    D             500
    M             1000

    For example, two is written as II in Roman numeral, just two one's added together.
    Twelve is written as, XII, which is simply X + II. The number twenty seven is written as XXVII, which is XX + V + II.

    Roman numerals are usually written largest to smallest from left to right.
    However, the numeral for four is not IIII. Instead, the number four is written as IV.
    Because the one is before the five we subtract it making four.
    The same principle applies to the number nine, which is written as IX.
    There are six instances where subtraction is used:

    I can be placed before V (5) and X (10) to make 4 and 9.
    X can be placed before L (50) and C (100) to make 40 and 90.
    C can be placed before D (500) and M(1000) to make 400 and 900.
    Given an integer, convert it to a roman numeral. Input is guaranteed to be within the range from 1 to 3999.

    https://github.com/grandyang/leetcode/issues/12
```

## 推荐算法

**把六种减法写法也列入表，按面值从大到小取用**

4、9、40、90、400、900 各有固定的双字符写法。把它们作为独立面值后，每次选不超过余数的最大面值，就能按千、百、十、个位依次写出规范形式。例如 90 直接写 XC，而不是连续写九个 X。

面值表只有 13 项，题目限定 1 到 3999，输出最多 15 个字符。时间 O(1)，含结果的额外空间 O(1)。

## 伪代码

```text
准备按面值降序的对照表，包括 CM、CD、XC、XL、IX、IV
从空串开始，逐项查看面值与符号：
	只要剩余数值不小于当前面值：
		把对应符号追加到结果
		从剩余数值扣去该面值
返回按顺序拼成的罗马数字
```

## Solution

```java
class Solution {
	public String intToRoman(int num) {
		int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
		String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
		StringBuilder roman = new StringBuilder();
		for (int i = 0; i < values.length; i++) {
			while (num >= values[i]) {
				roman.append(symbols[i]);
				num -= values[i];
			}
		}
		return roman.toString();
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public String intToRoman(int num) {
      // Write your solution here
      String res = "";
  
      String[] a1 = new String[]{"", "M", "MM", "MMM"};
      String[] a2 = new String[]{"", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"};
      String[] a3 = new String[]{"", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"};
      String[] a4 = new String[]{"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
  
      return a1[num / 1000] + a2[(num % 1000) / 100] + a3[(num % 100) / 10] + a4[num % 10];
    }
  }
```
