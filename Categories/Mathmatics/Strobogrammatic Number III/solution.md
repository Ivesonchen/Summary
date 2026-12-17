# Strobogrammatic Number III

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 3 - Hard |

## Problem

A strobogrammatic number is a number that looks the same when rotated 180 degrees (looked at upside down).

Write a function to count the total strobogrammatic numbers that exist in the range of low <= num <= high.

For example, Given low = "50", high = "100", return 3. Because 69, 88, and 96 are three strobogrammatic numbers.

**Note**

- Because the range might be a large number, the low and high numbers are represented as string.

## 推荐算法

**按左半边的前缀计数，用两个上界之差求闭区间结果**

左半边和中间位一旦确定，右半边就由旋转规则唯一决定。前缀已经小于边界时，后面每个合法选择都可计入。前缀相等时，只有选更小的数字才会新增一批答案。最后单独检查完全相等的左半边补出的数，就不必逐个生成区间内的大数。

设较长边界有 d 位。共做 O(d) 次大整数加法和小常数乘法，按位计算时间 O(d²)，额外空间 O(d)。精确计数使用 BigInteger。

## 伪代码

```text
去掉两端多余的前导零；若下界大于上界，返回 0
返回不超过 high 的个数减去严格小于 low 的个数，原 int 接口超出范围时报告溢出
计算某个边界的计数时：
	先统计比边界短的数，一位有 3 种，两位有 4 种
	从两位起，若偶数长度 m 有 c 种，则 m + 1 位有 3c 种，m + 2 位有 5c 种
		只累加长度小于边界长度的项
	较小前缀数 ← 0，仍可与边界相等 ← 真
	从外向内处理每对位置，左位通常可选 01689，多位数首位不能选 0，中位只选 018：
		较小前缀数乘以本位选择数
		若仍能相等，再加上本位比边界数字小的选择数
			若边界数字合法，按旋转规则补出右位；否则后面不再考虑相等前缀
	若始终能相等，比较补出的完整数字与边界，严格较小或允许取等且相等时再计 1
	返回更短的个数与同长度计数之和
```

## Solution

```java
import java.math.BigInteger;

class Solution {
	public int strobogrammaticInRange(String low, String high) {
		return countExact(low, high).intValueExact();
	}

	public BigInteger countExact(String low, String high) {
		low = normalize(low);
		high = normalize(high);
		if (low.length() > high.length()
				|| (low.length() == high.length() && low.compareTo(high) > 0)) {
			return BigInteger.ZERO;
		}
		return count(high, true).subtract(count(low, false));
	}

	private String normalize(String s) {
		int i = 0;
		while (i + 1 < s.length() && s.charAt(i) == '0') i++;
		return s.substring(i);
	}

	private BigInteger count(String bound, boolean inclusive) {
		int n = bound.length();
		BigInteger shorter = n > 1 ? BigInteger.valueOf(3) : BigInteger.ZERO;
		BigInteger even = BigInteger.valueOf(4);
		for (int len = 2; len < n; len += 2) {
			shorter = shorter.add(even);
			if (len + 1 < n) shorter = shorter.add(even.multiply(BigInteger.valueOf(3)));
			even = even.multiply(BigInteger.valueOf(5));
		}

		BigInteger less = BigInteger.ZERO;
		boolean canMatch = true;
		char[] candidate = bound.toCharArray();
		for (int left = 0, right = n - 1; left <= right; left++, right--) {
			String choices = left == right ? "018" : (left == 0 ? "1689" : "01689");
			less = less.multiply(BigInteger.valueOf(choices.length()));
			if (!canMatch) continue;
			char digit = bound.charAt(left);
			int smaller = 0;
			while (smaller < choices.length() && choices.charAt(smaller) < digit) smaller++;
			less = less.add(BigInteger.valueOf(smaller));
			canMatch = choices.indexOf(digit) >= 0;
			if (canMatch) {
				candidate[right] = switch (digit) {
					case '6' -> '9';
					case '9' -> '6';
					default -> digit;
				};
			}
		}
		if (canMatch) {
			int cmp = new String(candidate).compareTo(bound);
			if (cmp < 0 || (inclusive && cmp == 0)) less = less.add(BigInteger.ONE);
		}
		return shorter.add(less);
	}
}
```

## 原有笔记与解法

### 原始笔记

这道题是之前那两道 Strobogrammatic Number II 和 Strobogrammatic Number 的拓展，又增加了难度，让找给定范围内的对称数的个数，

```text
  我们当然不能一个一个的判断是不是对称数，也不能直接每个长度调用第二道中的方法，保存所有的对称数，然后再统计个数，这样 OJ 会提示内存超过允许的范围，
  所以这里的解法是基于第二道的基础上，不保存所有的结果，而是在递归中直接计数，根据之前的分析，需要初始化 n=0 和 n=1 的情况，
  然后在其基础上进行递归，递归的长度 len 从 low 到 high 之间遍历，然后看当前单词长度有没有达到 len，如果达到了，首先要去掉开头是0的多位数，
  然后去掉长度和 low 相同但小于 low 的数，和长度和 high 相同但大于 high 的数，然后结果自增1，然后分别给当前单词左右加上那五对对称数，继续递归调用，
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int strobogrammaticInRange(String low, String high) {
      // Write your solution here
      int[] res = new int[1];
      for(int i = low.length(); i <= high.length(); i++){
        help(res, "", i, low, high);
        help(res, "0", i, low, high);
        help(res, "1", i, low, high);
        help(res, "8", i, low, high);
      }
      return res[0];
    }
  
    public void help(int[] res, String path, int len, String low, String high){
      if(path.length() >= len){
        if(path.length() != len || (len != 1 && path.charAt(0) == '0')) return ;
        if((len == low.length() && path.compareTo(low) < 0) || (len == high.length() && path.compareTo(high) > 0)){
          return ;
        }
        res[0] ++;
      }
  
      help(res, "0" + path + "0", len, low, high);
      help(res, "1" + path + "1", len, low, high);
      help(res, "6" + path + "9", len, low, high);
      help(res, "8" + path + "8", len, low, high);
      help(res, "9" + path + "6", len, low, high);
    }
}
```
