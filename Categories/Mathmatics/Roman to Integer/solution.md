# Roman to Integer

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 1 - Basic |
| Source | <https://github.com/grandyang/leetcode/issues/13> |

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
    Twelve is written as, XII, which is simply X+ II. The number twenty seven is written as XXVII, which is XX + V + II.

    Roman numerals are usually written largest to smallest from left to right.
    However, the numeral for four is not IIII. Instead, the number four is written as IV.
    Because the one is before the five we subtract it making four. The same principle applies to the number nine, which is written as IX.
    There are six instances where subtraction is used:

    I can be placed before V (5) and X(10) to make 4 and 9.
    X can be placed before L (50) and C (100) to make 40 and 90.
    C can be placed before D (500) and M (1000) to make 400 and 900.
    Given a roman numeral, convert it to an integer. Input is guaranteed to be within the range from 1 to 3999.

    https://github.com/grandyang/leetcode/issues/13
```

## 推荐算法

**从右到左读罗马数字，按右邻面值决定加减**

输入保证合法，因此只有较小符号紧挨在较大符号左边时才要减。倒着读 IV，先加 5 再减 1；倒着读 II 时两个符号等值，都要加。记住刚读过的右邻就够了。

罗马数字长 n，时间 O(n)，额外空间 O(1)。

## 伪代码

```text
总值 ← 0，右邻面值 ← 0
从末尾向前读每个符号：
	查出 I、V、X、L、C、D、M 对应的面值
	若当前面值小于右邻面值，从总值减去它
	否则把它加到总值
	让当前面值成为下一轮的右邻面值
返回总值
```

## Solution

```java
class Solution {
	public int romanToInt(String input) {
		int total = 0, right = 0;
		for (int i = input.length() - 1; i >= 0; i--) {
			int value = switch (input.charAt(i)) {
				case 'I' -> 1;
				case 'V' -> 5;
				case 'X' -> 10;
				case 'L' -> 50;
				case 'C' -> 100;
				case 'D' -> 500;
				case 'M' -> 1000;
				default -> throw new IllegalArgumentException("Unknown Roman symbol");
			};
			if (value < right) total -= value;
			else total += value;
			right = value;
		}
		return total;
	}
}
```

## 原有笔记与解法

### 原始笔记

而这道题好就好在没有让我们来验证输入字符串是不是罗马数字，这样省掉不少功夫。需要用到 HashMap 数据结构，来将罗马数字的字母转化为对应的整数值， 因为输入的一定是罗马数字，那么只要考虑两种情况即可：

```text
    第一，如果当前数字是最后一个数字，或者之后的数字比它小的话，则加上当前数字。

    第二，其他情况则减去这个数字。
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int romanToInt(String input) {
      // Write your solution here
      Map<Character, Integer> map = new HashMap<>();
  
      map.put('I', 1);
      map.put('V', 5);
      map.put('X', 10);
      map.put('L', 50);
      map.put('C', 100);
      map.put('D', 500);
      map.put('M', 1000);
      int res = 0;
      for(int i = 0; i < input.length(); i++){
  
        int pre = i < 1 ? 0 : map.get(input.charAt(i - 1));
        int cur = map.get(input.charAt(i));
        
        res += cur;
        if(pre < cur) {
          res  -= (2 * pre) ;
        }
      }
  
      return res;
    }
  }
```
