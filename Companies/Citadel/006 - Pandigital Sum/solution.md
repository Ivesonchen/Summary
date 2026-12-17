# Pandigital Sum

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING, MATH |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/68fe4a717e1bd8f9501bf147/practice?questionId=6907b46fe1919109b6df119a |

## Problem

A *pandigital sum* is an addition equation where the digits `1` to `9` are used exactly once across all numbers in the equation. Your task is to assign each digit **exactly once** to the nine letters `'A'` through `'I'` to form three 3-digit numbers: `"ABC"`, `"DEF"`, and `"GHI"` (where `'A'`, `'D'`, and `'G'` are the hundreds digits).

Count how many assignments satisfy the equation:

```
ABC + DEF = GHI
```

Return the **number of valid equations**.

For example, one valid assignment could be `A = 1`, `B = 2`, `C = 4`, `D = 6`, `E = 5`, `F = 9,` `G = 7`, `H = 8,` `I = 3`, which forms the equation `"124 + 659 = 783"`. Each digit from `1` to `9` is used exactly once, and the equation holds true.

**Constraints:**
- Exactly nine positions `A..I`, each assigned a **distinct** digit from 1 to 9.
- All digits are **non-zero**.
- The result fits in a 32-bit signed integer range.

## 推荐算法

**按字母顺序回溯，用个位和十位进位提前剪枝**

每个数字只能用一次。两个加数确定后，和的个位已经确定，如果为 0 或已经被用掉，这条分支就不可能合法。再按列检查十位和百位的进位。题目统计字母赋值，两个加数互换仍算不同答案。

固定九个位置，最多检查 9! 种完整排列，时间上界 O(9!)，记录赋值、已用数字与递归栈的空间 O(9)。

## 伪代码

```text
按 A 到 I 的顺序给当前位置尝试每个尚未使用的 1 到 9
    选定数字并标成已用
    填完 F 时，算出 C+F 的个位，若为 0 或已用就放弃本次选择
    填完 H 时，检查 B+E 加个位进位后的个位是否等于 H
    填完 I 时，核对 I 是否为 C+F 的个位
        再检查 A+D 加十位进位是否恰好为 G，不能再进一位
    检查通过就继续填下一位，九位都填完就把计数加 1
    取消当前数字的已用标记，继续尝试
返回所有合法赋值的计数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    private Set<Integer> usedDigits;
    private int count;
    private int[] letters;

    private void backtrack(int position) {
        // All positions filled, count a valid solution
        if (position == 9) {
            count++;
            return;
        }

        for (int digit = 1; digit <= 9; digit++) {
            if (!usedDigits.contains(digit)) {
                letters[position] = digit;
                usedDigits.add(digit);

                boolean validSoFar = true;

                // Prune early using partial column arithmetic
                if (position == 5) {
                    int iCalc = (letters[2] + letters[5]) % 10;
                    if (iCalc == 0 || usedDigits.contains(iCalc)) {
                        validSoFar = false;
                    }
                }

                if (position == 7 && validSoFar) {
                    int carry1 = (letters[2] + letters[5]) / 10;
                    int hCalc = (letters[1] + letters[4] + carry1) % 10;
                    if (hCalc == 0 || hCalc != letters[7]) {
                        validSoFar = false;
                    }
                }

                // Final full sum validation
                if (position == 8 && validSoFar) {
                    if ((letters[2] + letters[5]) % 10 != letters[8]) {
                        validSoFar = false;
                    } else {
                        int carry1 = (letters[2] + letters[5]) / 10;
                        int carry2 = (letters[1] + letters[4] + carry1) / 10;
                        int gCalc = letters[0] + letters[3] + carry2;
                        if (gCalc != letters[6] || gCalc >= 10) {
                            validSoFar = false;
                        }
                    }
                }

                if (validSoFar) {
                    backtrack(position + 1);
                }

                usedDigits.remove(digit);
            }
        }
    }

    public int pandigitalSum() {
        usedDigits = new HashSet<>();
        count = 0;
        letters = new int[9];
        backtrack(0);
        return count;
    }
}
```

## Signature

```java
public int pandigitalSum()
```

## Test cases

**Case 1**

```
Expected: 336
```
