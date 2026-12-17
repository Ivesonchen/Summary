# Date Validator

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/6764929acc8f5deed53ccd75/practice?questionId=6764932ccc8f5deed53ccd76 |

## Problem

Given three integers, determine whether they can form a valid date in any standard date format. A date is considered valid if the integers can represent a date in formats such as `yyyy-MM-dd`, `MM-dd-yyyy`, or `dd-MM-yyyy`. All possible valid date formats should be considered, and the year should be within the range `1` to `9999`. The month must be between `1` and `12`, and the day must be valid for the given month and year, taking leap years into account.

**Constraints:**
- `1 <= a, b, c <= 9999`

**Example 1:**
> **Input:** a = 2020, b = 2, c = 29
**Output:** true
**Explanation:** The integers can form the date February 29, 2020 (`2020-02-29`), which is a valid leap day.

**Example 2:**
> **Input:** a = 2019, b = 2, c = 29
**Output:** false
**Explanation:** 2019 is not a leap year, so February 29, 2019 is invalid.

**Example 3:**
> **Input:** a = 12, b = 31, c = 2021
**Output:** true
**Explanation:** The integers can form December 31, 2021 (`2021-12-31`), which is a valid date.

## 推荐算法

**枚举年月日的分配，按公历月长检查**

三个整数没有固定角色，不能凭大小认定某个数一定是年份。只要有一种分配能同时满足年份、月份和日期上限就合法。二月的天数取决于选出的年份，整百年还要判断是否能被 400 整除。

固定三个数至多有六种排列，每种只做常数次校验，时间 O(1)，额外空间 O(1)。

## 伪代码

```text
枚举三个数作为年、月、日的所有排列
    若年不在 1 到 9999 之间，或月不在 1 到 12 之间，跳过本次分配
    年能被 400 整除，或能被 4 整除但不能被 100 整除，就是闰年
    按月长表取本月的天数，二月在闰年取 29，平年取 28
    若日从 1 到本月最后一天之间且包含两端，立即返回真
所有分配都不合法则返回假
```

## Solution

```java
public class Solution {
    public boolean isValidDate(int a, int b, int c) {
        // Generate all 6 permutations of the three integers
        int[][] permutations = {
                {a, b, c},
                {a, c, b},
                {b, a, c},
                {b, c, a},
                {c, a, b},
                {c, b, a}
        };

        // Iterate through each permutation and check if it forms a valid date
        for (int[] perm : permutations) {
            // Check Format 1: yyyy-MM-dd
            if (isValidDateFormat(perm[0], perm[1], perm[2])) {
                return true;
            }
            // Check Format 2: MM-dd-yyyy
            if (isValidDateFormat(perm[2], perm[0], perm[1])) {
                return true;
            }
            // Check Format 3: dd-MM-yyyy
            if (isValidDateFormat(perm[2], perm[1], perm[0])) {
                return true;
            }
        }

        // If none of the permutations form a valid date, return false
        return false;
    }

    private boolean isValidDateFormat(int year, int month, int day) {
        // Validate year range
        if (year < 1 || year > 9999) {
            return false;
        }

        // Validate month range
        if (month < 1 || month > 12) {
            return false;
        }

        // Determine the number of days in the given month
        int[] daysInMonth = {
                31, // January
                isLeapYear(year) ? 29 : 28, // February
                31, // March
                30, // April
                31, // May
                30, // June
                31, // July
                31, // August
                30, // September
                31, // October
                30, // November
                31  // December
        };

        // Validate day range
        if (day < 1 || day > daysInMonth[month - 1]) {
            return false;
        }

        // All validations passed
        return true;
    }

    private boolean isLeapYear(int year) {
        if (year % 4 != 0) {
            return false;
        } else if (year % 100 != 0) {
            return true;
        } else {
            return (year % 400 == 0);
        }
    }
}
```

## Signature

```java
public boolean isValidDate(int a, int b, int c)
```

## Test cases

**Case 1**

```
Input:    a = 2020
Input:    b = 2
Input:    c = 29
Expected: true
```

**Case 2**

```
Input:    a = 2019
Input:    b = 2
Input:    c = 29
Expected: false
```

**Case 3**

```
Input:    a = 12
Input:    b = 31
Input:    c = 2021
Expected: true
```

**Case 4**

```
Input:    a = 31
Input:    b = 4
Input:    c = 2021
Expected: false
```

**Case 5**

```
Input:    a = 15
Input:    b = 8
Input:    c = 1947
Expected: true
```
