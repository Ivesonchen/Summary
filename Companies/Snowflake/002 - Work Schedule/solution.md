# Work Schedule

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/67fc7463216af53465a7221a/practice?questionId=67fc7863216af53465a7221c |

## Problem

Given a weekly work schedule represented as a 7-character string (called `pattern`), each character is either a digit (from `'0'` to `'8'`) or a question mark (`'?'`). The digit indicates the number of hours worked on that day, while a `'?'` denotes a day for which the work hours are not yet assigned. An employee must work **exactly** `workHours` in a week. For every day that is unassigned (`'?'`), the maximum allowable work hours is given by `dayHours`.

Your task is to generate **all possible valid schedules** by replacing every `'?'` in `pattern` with a valid digit (ranging from `0` to `dayHours`) so that the sum of the scheduled hours equals `workHours`. The valid schedules should be returned in ascending lexicographical order.

**Constraints:**
- `pattern` is exactly 7 characters long.
- Each unassigned day (`'?'`) can only take a value between `0` and `dayHours`.
- Pre-assigned digits in `pattern` must remain unchanged.
- Assume the solution always exists.

**Example 1:**
> **Input:** workHours = 24, dayHours = 4, pattern = "08??840"
> **Output:** ["0804840", "0813840", "0822840", "0831840", "0840840"]
> **Explanation:** In the pattern "08??840", the fixed digits are at positions 0, 1, 4, 5, and 6, which sum up to 0 + 8 + 8 + 4 + 0 = 20 hours. The remaining two positions (marked by `'?'`) must therefore sum up to **4** hours (i.e., 24 - 20 = 4).  For each `'?'`, valid replacements are digits from 0 to 4. The possible pairs that add up to 4 are: (0,4), (1,3), (2,2), (3,1), and (4,0). Inserting these pairs into the original string at the positions of `'?'` produces the output in ascending lexicographical order.

**Example 2:**
> **Input:** workHours = 56, dayHours = 8, pattern = "???????"
> **Output:** ["8888888"]

**Example 3:**
> **Input:** workHours = 3, dayHours = 2, pattern = "??2??00"
> **Output:** ["0020100", "0021000", "0120000", "1020000"]

## 推荐算法

**扣除固定工时，回溯分配其余日期的工时**

固定数字不受待填日期的上限约束，先从周总工时中扣掉它们。每个问号只能填非负数字，一旦分配超过剩余工时，后面就不可能补救，所以当前上限取每日限额和剩余额度的较小值。

设有 q 个问号、每日限额 d、搜索访问 T 个前缀、产生 r 份排班。T 至多为各层 (d+1)ⁱ 之和（0 ≤ i ≤ q）。按固定七天计，含最终排序的时间 O(T + r log(r+1))，含结果及排序的空间 O(q + r + 1)。

## 伪代码

```text
按从周初到周末的顺序记下所有问号的位置，求出固定数字之和
从周总工时中减去固定工时，得到问号合计应填的目标
从第一个问号开始，带着已分配的工时向后尝试
    若问号都填完且合计等于目标，就复制原模板、填入选中的数字并收下这份排班
    否则若仍有问号，枚举 0 到 min(每日限额，目标 − 已分配工时)
        记下这个数字，分配下一个问号，返回后撤销这个选择
把所有有效的七位字符串按字典序升序排列后返回
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<String> findSchedules(int workHours, int dayHours, String pattern) {
        List<String> result = new ArrayList<>();

        // Identify fixed hours and collect '?' positions
        int fixedSum = 0;
        List<Integer> unknownIndices = new ArrayList<>();
        for (int i = 0; i < pattern.length(); i++) {
            char ch = pattern.charAt(i);
            if (ch == '?') {
                unknownIndices.add(i);
            } else {
                fixedSum += Character.getNumericValue(ch);
            }
        }

        int targetRemaining = workHours - fixedSum;
        backtrackSchedule(0, 0, new ArrayList<>(), unknownIndices, targetRemaining, dayHours, pattern, result);
        Collections.sort(result);
        return result;
    }

    private void backtrackSchedule(
        int idx,
        int currentSum,
        List<Integer> path,
        List<Integer> unknownIndices,
        int targetRemaining,
        int dayHours,
        String pattern,
        List<String> result
    ) {
        if (idx == unknownIndices.size()) {
            if (currentSum == targetRemaining) {
                char[] temp = pattern.toCharArray();
                for (int j = 0; j < unknownIndices.size(); j++) {
                    temp[unknownIndices.get(j)] = Character.forDigit(path.get(j), 10);
                }
                result.add(new String(temp));
            }
            return;
        }

        int maxVal = Math.min(dayHours, targetRemaining - currentSum);
        for (int val = 0; val <= maxVal; val++) {
            path.add(val);
            backtrackSchedule(idx + 1, currentSum + val, path, unknownIndices, targetRemaining, dayHours, pattern, result);
            path.remove(path.size() - 1);
        }
    }
}
```

## Signature

```java
public List<String> findSchedules(int workHours, int dayHours, String pattern)
```

## Test cases

**Case 1**

```
Input:    workHours = 24
Input:    dayHours = 4
Input:    pattern = "08??840"
Expected: ["0804840", "0813840", "0822840", "0831840", "0840840"]
```

**Case 2**

```
Input:    workHours = 56
Input:    dayHours = 8
Input:    pattern = "???????"
Expected: ["8888888"]
```

**Case 3**

```
Input:    workHours = 3
Input:    dayHours = 2
Input:    pattern = "??2??00"
Expected: ["0020100", "0021000", "0120000", "1020000"]
```

**Case 4**

```
Input:    workHours = 17
Input:    dayHours = 2
Input:    pattern = "??12345"
Expected: ["0212345", "1112345", "2012345"]
```

**Case 5**

```
Input:    workHours = 40
Input:    dayHours = 8
Input:    pattern = "0?????0"
Expected: ["0888880"]
```
