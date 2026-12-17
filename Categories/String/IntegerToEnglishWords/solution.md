# IntegerToEnglishWords

| Field | Value |
| --- | --- |
| Category | String |

## Problem

Convert a non-negative integer into its English words representation.

**Assumptions**

- `0 <= num <= 2^31 - 1`.
- Words are separated by single spaces, with no trailing space.

**Examples**

```text
123        -> "One Hundred Twenty Three"
12345      -> "Twelve Thousand Three Hundred Forty Five"
1234567    -> "One Million Two Hundred Thirty Four Thousand Five Hundred Sixty Seven"
```

## 推荐算法

**每三位一组，从高位到低位读出英文**

英文的 Billion、Million、Thousand 每隔三位换一个单位。同一套百位和十位规则可以处理每组数字。整组为零就连单位一起跳过。10 到 19 直接查表，避免拼成十位词加个位词。只在两个词之间加一个空格。

非负 int 最多分四组。若输出有 r 个字符，时间 O(r)，含拼接和输出的空间 O(r)。在题定的 32 位范围内，两者都有常数上界。

## 伪代码

```text
若数字为零，返回 "Zero"
从十亿、百万、千到个位组，依次取出至多三位的组值：
    若组值为零，跳过这一组和它的单位
    若有百位，写出百位数字的英文和 Hundred，保留后两位
    若剩余数不小于 20，写出整十的英文，再保留个位
    若剩余数不为零，查 1 到 19 的词表写出对应单词
    若这一组有单位，写出单位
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
    private static final String[] UNITS = {"Billion", "Million", "Thousand", ""};

    public String numberToWords(int num) {
        if (num == 0) return "Zero";
        StringJoiner words = new StringJoiner(" ");
        int divisor = 1_000_000_000;
        for (String unit : UNITS) {
            int group = num / divisor;
            num %= divisor;
            divisor /= 1000;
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
            if (!unit.isEmpty()) words.add(unit);
        }
        return words.toString();
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
  public String one(int num) {
    switch(num) {
      case 1: return "One";
      case 2: return "Two";
      case 3: return "Three";
      case 4: return "Four";
      case 5: return "Five";
      case 6: return "Six";
      case 7: return "Seven";
      case 8: return "Eight";
      case 9: return "Nine";
    }
    return "";
  }

  public String twoLessThan20(int num) {
    switch(num) {
      case 10: return "Ten";
      case 11: return "Eleven";
      case 12: return "Twelve";
      case 13: return "Thirteen";
      case 14: return "Fourteen";
      case 15: return "Fifteen";
      case 16: return "Sixteen";
      case 17: return "Seventeen";
      case 18: return "Eighteen";
      case 19: return "Nineteen";
    }
    return "";
  }

  public String ten(int num) {
    switch(num) {
      case 2: return "Twenty";
      case 3: return "Thirty";
      case 4: return "Forty";
      case 5: return "Fifty";
      case 6: return "Sixty";
      case 7: return "Seventy";
      case 8: return "Eighty";
      case 9: return "Ninety";
    }
    return "";
  }

  public String two(int num) {
        if(num == 0) return "";
        else if(num < 10) return one(num);
        else if(num < 20) return twoLessThan20(num);
        else {
            int tenner = num / 10;
            int rest = num - tenner * 10;
            if(rest != 0)
                return ten(tenner) + " " + one(rest);
            else
                return ten(tenner);
    }
  }

  public String three(int num) {
    int hundred = num / 100;
    int rest = num - hundred * 100;
      String res = "";
      if(hundred != 0 && rest != 0) 
          res = one(hundred) + " Hundred " + two(rest);
      else if (hundred != 0 && rest == 0) 
          res = one(hundred) + " Hundred";
      else if (hundred == 0 && rest != 0)
          res = two(rest);
      return res;
  }

  public String numberToWords(int num) {
      if(num == 0) return "Zero";
      int billion = num / 1000000000;
      int million = (num - billion * 1000000000) / 1000000;
      int thousand = (num - billion * 1000000000 - million * 1000000) / 1000;
      int rest = num - billion * 1000000000 - million * 1000000 - thousand * 1000;
      
      String result = "";
      
      if(billion != 0) {
          result = three(billion) + " Billion";
      }
      
      if (million != 0) {
          if(!result.isEmpty()) result += " ";
          result += three(million) + " Million";
      }
      
      if(thousand != 0) {
          if(!result.isEmpty()) result += " ";
          result += three(thousand) + " Thousand";
      }
      
      if (rest != 0) {
          if (!result.isEmpty()) result += " ";
          result += three(rest);
      }
      return result;
  }
}
```
