# Keypad Letter Combination

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67e38ccf87527b3f41af78b5/practice?questionId=67e3915487527b3f41af78b6 |

## Problem

*(This question is a variation of the LeetCode question [17. Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a string of digits (0–9) representing key presses on a mobile phone keypad. Each digit maps to a set of letters as follows:

- **'1' →** ['A', 'B', 'C']
- **'2' →** ['D', 'E', 'F']
- **'3' →** ['G', 'H', 'I']
- **'4' →** ['J', 'K', 'L']
- **'5' →** ['M', 'N', 'O']
- **'6' →** ['P', 'Q', 'R']
- **'7' →** ['S', 'T']
- **'8' →** ['U', 'V', 'W']
- **'9' →** ['X', 'Y']
- **'0' →** ['Z']

Consecutive identical digits may be treated as separate individual presses or grouped presses. The number of times a digit appears consecutively determines which letter is selected from its corresponding mapping.

However, the group size cannot exceed the number of letters mapped to that digit. For example, the press of "111" can be interpreted as "AAA" (three separate presses), "AB" or "BA" (groupings of one and two), or "C" (a group of three).

Implement a function that returns **all** possible letter combinations by partitioning the string into valid groups and mapping each group to its letter, and you may return the results in any order.

**Constraints**
- The input string contains at least one digit.
- Each character in the input string is a digit between 0 and 9.
- Only consecutive identical digits can be grouped together.
- The size of any group must not exceed the number of letters available in the digit's mapping.
- The order of the letters in the resulting combinations follows the order of the digits in the input string.

**Example 1:**
> **Input:** "7772"
> **Output:** ["SSSD","STD","TSD"]
> **Explanation:** The first group can be formed by taking one or more consecutive '7's:
>   - Grouping as ["7", "7", "7", "2"]: Each single '7' maps to 'S' and '2' maps to 'D' → "SSSD".
>   - Grouping as ["7", "77", "2"]: The first '7' gives 'S', the group "77" gives 'T', followed by 'D' → "STD".
>   - Grouping as ["77", "7", "2"] → "TSD".
>   - ["777", "2"] is not a valid group since there is no letter mapping to three consecutive '7'.

**Example 2:**
> **Input:** "2222"
> **Output:** ["DDDD", "DDE", "DED", "DF", "EDD", "EE", "FD"]

**Example 3:**
> **Input:** "123456"
> **Output:** ["ADGJMP"]

## 推荐算法

**用显式栈回溯，枚举每一组相同按键的长度**

同一串连按可以分成不同大小的组。每组的长度就是在该键字母表中从 1 开始的序号。例如 111 分成 1 和 11 得到 AB，分成 11 和 1 得到 BA。用栈记住尚未试过的长分组，就能先试短分组再恢复前缀。

按键串长 n，有 R 种结果，每组最多 3 次按键。生成时间 O(nR)，栈和当前词占 O(n) 空间，输出占 O(nR) 空间。

## 伪代码

```text
按 0 到 9 准备字母表 Z、ABC、DEF、GHI、JKL、MNO、PQR、ST、UVW、XY
空输入返回空列表，否则从首位开始，先试一位成组，已写前缀为空
每次从栈中取出分组起点、组长和进入本组前的前缀长度
    把当前词恢复到记录的前缀长度
    若下一按键相同且组长还能增加，先把加长一位的选择压栈
    按当前组长从这个键的字母表中取出一个字母并追加
    若已用完按键就保存当前词，否则把下一组从长度 1 开始的选择压栈
返回所有完整组合
```

## Solution

```java
import java.util.*;

class Solution {
    private static final String[] KEYS = {"Z", "ABC", "DEF", "GHI", "JKL", "MNO", "PQR", "ST", "UVW", "XY"};
    private record Choice(int start, int size, int prefixLength) {}

    public List<String> generateCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.isEmpty()) return result;
        Deque<Choice> choices = new ArrayDeque<>();
        StringBuilder word = new StringBuilder();
        choices.push(new Choice(0, 1, 0));
        while (!choices.isEmpty()) {
            Choice choice = choices.pop();
            word.setLength(choice.prefixLength);
            char digit = digits.charAt(choice.start);
            String letters = KEYS[digit - '0'];
            int next = choice.start + choice.size;
            if (choice.size < letters.length() && next < digits.length() && digits.charAt(next) == digit) {
                choices.push(new Choice(choice.start, choice.size + 1, word.length()));
            }
            word.append(letters.charAt(choice.size - 1));
            if (next == digits.length()) result.add(word.toString());
            else choices.push(new Choice(next, 1, word.length()));
        }
        return result;
    }
}
```

## Signature

```java
public List<String> generateCombinations(String digits)
```

## Test cases

**Case 1**

```
Input:    digits = "7772"
Expected: ["SSSD", "STD", "TSD"]
```

**Case 2**

```
Input:    digits = "2222"
Expected: ["DDDD", "DDE", "DED", "DF", "EDD", "EE", "FD"]
```

**Case 3**

```
Input:    digits = "123456"
Expected: ["ADGJMP"]
```

**Case 4**

```
Input:    digits = "4471113"
Expected: ["JJSAAAG", "JJSABG", "JJSBAG", "JJSCG", "KSAAAG", "KSABG", "KSBAG", "KSCG"]
```

**Case 5**

```
Input:    digits = "0000"
Expected: ["ZZZZ"]
```

**Case 6**

```
Input:    digits = "998877"
Expected: ["XXUUSS", "XXUUT", "XXVSS", "XXVT", "YUUSS", "YUUT", "YVSS", "YVT"]
```
