# Restore String with Target Digit Sum

| Field | Value |
| --- | --- |
| Company | Expedia |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/expedia/coding-questions/69ff805d574d87bc49006e91/practice?questionId=69ff8062574d87bc49006e92 |

## Problem

You are given a string `pattern` consisting of digit characters (`'0'` through `'9'`) and wildcard characters (`'?'`). You are also given two integers `targetSum` and `maxVal`. Each `'?'` must be replaced by a **single** digit in the range `[0, maxVal]` (inclusive). Existing digit characters in `pattern` are fixed and are not constrained by `maxVal`.

Return all possible strings obtained by replacing every `'?'` such that the sum of all digits in the resulting string equals `targetSum`. The order of returned strings does not matter. Return an empty list if no valid replacement exists.

**Constraints:**
- 1 ≤ `pattern.length` ≤ 20
- `pattern` contains only digit characters (`'0'` through `'9'`) and `'?'`
- 0 ≤ `targetSum` ≤ 180
- 0 ≤ `maxVal` ≤ 9

**Example 1:**
> **Input:** pattern = "08??840", targetSum = 24, maxVal = 8
> **Output:** ["0804840", "0813840", "0822840", "0831840", "0840840"]
> **Explanation:** Each output replaces the two wildcards with digits in [0, 8] such that all digits sum to 24.

**Example 2:**
> **Input:** pattern = "???", targetSum = 6, maxVal = 3
> **Output:** ["033", "123", "132", "213", "222", "231", "303", "312", "321", "330"]

**Example 3:**
> **Input:** pattern = "123456", targetSum = 21, maxVal = 9
> **Output:** ["123456"]

## 推荐算法

**先扣固定数字之和，再按剩余可凑范围回溯填问号**

上限只限制问号，原串里已有的大数字不能改。若还有 r 个空位，它们的和只能落在 0 到 r × maxVal 之间。每试填一位就检查剩余目标，超出范围的分支无论怎么填都不能成功。

设串长 n、问号数 q、每位有 d = maxVal + 1 个选择，输出 R 个字符串。时间上界 O(n + qd^q + nR)，工作空间 O(n)，结果空间 O(nR)。

## 伪代码

```text
把原串复制成字符数组，收集问号下标，累计所有固定数字
用目标和减去固定和，若结果小于零或超过 q × maxVal，返回空列表
从第一个问号开始递归，记录当前还差的和
    若问号已填完，仅在差额为零时复制整个字符串加入结果
    否则从 0 到 maxVal 依次试填当前位，计算新差额
        新差额为负就停止试更大的数，超过后续空位的最大和就跳过
        把可行数字写入当前下标，带着新差额递归到下一位
返回全部填法，保留前导零
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> restoreString(String pattern, int targetSum, int maxVal) {
        List<String> result = new ArrayList<>();
        char[] chars = pattern.toCharArray();
        List<Integer> wildPositions = new ArrayList<>();
        int fixedSum = 0;

        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '?') {
                wildPositions.add(i);
            } else {
                fixedSum = fixedSum + (chars[i] - '0');
            }
        }

        int remaining = targetSum - fixedSum;
        if (remaining < 0) {
            return result;
        }
        if (remaining > wildPositions.size() * maxVal) {
            return result;
        }

        backtrack(chars, wildPositions, 0, remaining, maxVal, result);
        return result;
    }

    private void backtrack(char[] chars, List<Integer> positions, int idx, int remaining, int maxVal, List<String> result) {
        if (idx == positions.size()) {
            if (remaining == 0) {
                result.add(new String(chars));
            }
            return;
        }

        int slotsLeft = positions.size() - idx - 1;
        for (int d = 0; d <= maxVal; d++) {
            int newRemaining = remaining - d;
            if (newRemaining < 0) {
                break;
            }
            // Prune: even filling all remaining slots with maxVal cannot reach newRemaining
            if (newRemaining > slotsLeft * maxVal) {
                continue;
            }
            chars[positions.get(idx)] = (char) ('0' + d);
            backtrack(chars, positions, idx + 1, newRemaining, maxVal, result);
        }
    }
}
```

## Signature

```java
public List<String> restoreString(String pattern, int targetSum, int maxVal)
```

## Test cases

**Case 1**

```
Input:    pattern = "08??840"
Input:    targetSum = 24
Input:    maxVal = 8
Expected: ["0804840", "0813840", "0822840", "0831840", "0840840"]
```

**Case 2**

```
Input:    pattern = "???"
Input:    targetSum = 6
Input:    maxVal = 3
Expected: ["033", "123", "132", "213", "222", "231", "303", "312", "321", "330"]
```

**Case 3**

```
Input:    pattern = "123456"
Input:    targetSum = 21
Input:    maxVal = 9
Expected: ["123456"]
```

**Case 4**

```
Input:    pattern = "123456"
Input:    targetSum = 20
Input:    maxVal = 9
Expected: []
```

**Case 5**

```
Input:    pattern = "?????"
Input:    targetSum = 0
Input:    maxVal = 9
Expected: ["00000"]
```

**Case 6**

```
Input:    pattern = "?5?3?7?"
Input:    targetSum = 15
Input:    maxVal = 0
Expected: ["0503070"]
```

**Case 7**

```
Input:    pattern = "?????"
Input:    targetSum = 50
Input:    maxVal = 9
Expected: []
```

**Case 8**

```
Input:    pattern = "9?8?7?"
Input:    targetSum = 27
Input:    maxVal = 1
Expected: ["918171"]
```
