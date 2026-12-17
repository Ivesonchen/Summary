# Integer to English Words

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 2 - Medium |

## Problem

Convert a non-negative integer to its english words representation. Given input is guaranteed to be less than 231 - 1.

For example,

```text
123 -> "One Hundred Twenty Three"
12345 -> "Twelve Thousand Three Hundred Forty Five"
1234567 -> "One Million Two Hundred Thirty Four Thousand Five Hundred Sixty Seven"
```

## 推荐算法

**从十亿到个位，每三位一组拼接英文数词**

每个非零组都按 1 到 999 的规则读，组末再补 Billion、Million 或 Thousand。组内先处理百位，剩下的数小于 20 时直接查表，否则拆成整十和个位。整组为零时连单位一起跳过，用单个空格连接单词。

设输出长度为 L，时间 O(L + 1)，含结果的额外空间 O(L + 1)。32 位非负整数最多分为四组。

## 伪代码

```text
若输入为负，返回空串；若为 0，返回 "Zero"
按十亿、百万、千、个的顺序，依次取出对应的三位数：
	若这一组为 0，跳过整组
	若有百位，写入百位数词和 Hundred，留下后两位
	若剩余数不小于 20，写入整十的数词，留下个位
	若还剩 1 到 19，写入对应数词
	除个位组外，追加本组的单位
用单个空格连接所有单词并返回
```

## Solution

```java
import java.util.StringJoiner;

class Solution {
	private static final String[] SMALL = {
		"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
		"Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen",
		"Seventeen", "Eighteen", "Nineteen"
	};
	private static final String[] TENS = {
		"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
	};

	public String numberToWords(int num) {
		if (num < 0) return "";
		if (num == 0) return "Zero";
		StringJoiner words = new StringJoiner(" ");
		int[] units = {1_000_000_000, 1_000_000, 1_000, 1};
		String[] names = {"Billion", "Million", "Thousand", ""};
		for (int i = 0; i < units.length; i++) {
			int group = num / units[i] % 1000;
			if (group == 0) continue;
			if (group >= 100) {
				words.add(SMALL[group / 100]).add("Hundred");
				group %= 100;
			}
			if (group >= 20) {
				words.add(TENS[group / 10]);
				group %= 10;
			}
			if (group > 0) words.add(SMALL[group]);
			if (units[i] != 1) words.add(names[i]);
		}
		return words.toString();
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public String[] v1 = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    public String[] v2 = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    public String[] v3 = {"", "Thousand", "Million", "Billion"};
    public String numberToWords(int num) {
        if (num < 0)  return "";
        if (num == 0) return "Zero";

        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < 4; i++) {
            int partial = num % 1000; // Obtain smaller 3-digit section
            if (partial > 0) { // Append suffix depending on i, where v3[0] = "";
                sb.insert(0, calcPartialNumber(partial) + " " + v3[i] + " ");
            }
            num /= 1000;
        }
        
        return sb.toString().trim();
    }
    
    private String calcPartialNumber(int num) {
        StringBuffer sb = new StringBuffer();
        if (num >= 100) {
            int hund = num / 100;
            sb.append(v1[hund] + " Hundred ");
            num = num % 100;
        }

        if (num < 20) sb.append(v1[num] + " ");
        else {
            int numTens = num / 10;
            int numDigit = num % 10;
            sb.append(v2[numTens] + " " + v1[numDigit] + " ");
        }

        return sb.toString().trim();
    }
}
```
