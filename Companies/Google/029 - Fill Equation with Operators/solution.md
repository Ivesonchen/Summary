# Fill Equation with Operators

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | HARD |
| Topics | RECURSION, MEMOIZATION |
| Interview stage | ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/67c76c906c89e288437c3030/practice?questionId=67c76f386c89e288437c3031 |

## Problem

*(This question is a variation of the LeetCode question [282. Expression Add Operators](https://leetcode.com/problems/expression-add-operators/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an equation with no operators, you need to insert operators `'+'`, `'*'`, and parentheses `'('`, `')'` only where necessary to form a valid expression that evaluates to the target value, and following standard arithmetic rules (parentheses, then multiplication, then addition).

 The numbers must remain in their original order, and you can insert the operators anywhere between them. If at least one valid expression exists, return any one of them in the format of `"<expression>=<target>"`.  The output expression should be formatted with minimal parentheses (do not include unnecessary brackets). If no valid arrangement of operators yields the target, return `""`.

**Constraints:**
- The left-hand side consists of one or more numbers.
- You may use only the symbols `'('`, `')'`, `'+'`, and `'*'` in addition to the given numbers.
- The original order of numbers must not be altered.
- Parentheses `'('` and `')'` may be added to override standard operator precedence, but they should only be included when required.

**Example 1:**
> **Input:** numbers = [1,2,3,4,5], target = 105
> **Output:** "(1+2)\*(3+4)\*5=105"
> **Explanation:** (1 + 2) \* (3 + 4) \* 5 = 3 \* 7 \* 5 = 105. Other answers like "(1+((2+3)\*4))\*5=105" and "(1+2)*((3+4)*5)=105" are also correct.

**Example 2:**
> **Input:** numbers = [2,3,4], target = 20
**Output:** "(2+3)*4=20"

**Example 3:**
> **Input:** numbers = [2,3,5], target = 100
**Output:** ""

## 推荐算法

**按最后一次运算切分区间，缓存每个可达值的一种表达式**

数字顺序不能变，所以最后一次运算必定组合两个相邻区间。对同一个区间，后续运算只关心它能算出的值，保留一种表达式即可。只有加法子式成为乘法的操作数时才额外加括号。

设 n 是数字个数，每段最多 S 个不同结果，拼接的表达式长 O(n)。按整数运算为常数计，最坏时间 O(n⁴S²)，空间 O(n³S)，S 本身可能随 n 指数增长。

## 伪代码

```text
定义区间答案为「计算结果 → 一种表达式及最外层运算符」
单个数只能得到它自己，已求过的区间直接取缓存
对每个可能的最后切分位置：
    分别求出左右连续区间的所有可达值
    每对左右结果都尝试相加和相乘，按原来的左右顺序拼接
    乘法遇到加法子式就给子式加括号，每个新值只保存一次
若完整区间能得到目标，返回表达式加等号和目标，否则返回空串
```

## Solution

```java
import java.util.*;

class Expr {
    int value;
    String expr;
    char op; // '+', '*', or '\0' for numbers

    Expr(int value, String expr, char op) {
        this.value = value;
        this.expr = expr;
        this.op = op;
    }
}

public class Solution {

    public String solveEquation(int[] numbers, int target) {
        // Use memoization to cache results for each subarray defined by its start and
        // end indices.
        Map<String, Map<Integer, Expr>> memo = new HashMap<>();
        Map<Integer, Expr> resultMap = compute(numbers, 0, numbers.length - 1, memo);

        if (resultMap.containsKey(target)) {
            return resultMap.get(target).expr + "=" + target;
        }
        return "";
    }

    // Recursively compute a mapping for the subarray numbers[start...end]
    // The mapping's keys are the computed integer results and the values are one
    // valid expression string for that result.
    private Map<Integer, Expr> compute(int[] nums, int start, int end, Map<String, Map<Integer, Expr>> memo) {
        String key = start + "," + end;
        if (memo.containsKey(key))
            return memo.get(key);

        Map<Integer, Expr> result = new HashMap<>();

        if (start == end) {
            int val = nums[start];
            result.put(val, new Expr(val, String.valueOf(val), '\0'));
            memo.put(key, result);
            return result;
        }

        for (int k = start; k < end; k++) {
            Map<Integer, Expr> leftMap = compute(nums, start, k, memo);
            Map<Integer, Expr> rightMap = compute(nums, k + 1, end, memo);

            for (Expr left : leftMap.values()) {
                for (Expr right : rightMap.values()) {
                    // Addition
                    int sum = left.value + right.value;
                    String sumExpr = format(left, right, '+');
                    if (!result.containsKey(sum)) {
                        result.put(sum, new Expr(sum, sumExpr, '+'));
                    }

                    // Multiplication
                    int prod = left.value * right.value;
                    String prodExpr = format(left, right, '*');
                    if (!result.containsKey(prod)) {
                        result.put(prod, new Expr(prod, prodExpr, '*'));
                    }
                }
            }
        }

        memo.put(key, result);
        return result;
    }

    // Format expression based on operator precedence
    private String format(Expr left, Expr right, char op) {
        String l = needsParens(left.op, op) ? "(" + left.expr + ")" : left.expr;
        String r = needsParens(right.op, op) ? "(" + right.expr + ")" : right.expr;
        return l + op + r; // No spaces added
    }

    // Decide if parentheses are needed around a subexpression
    private boolean needsParens(char subOp, char parentOp) {
        if (subOp == '\0') return false;
        if (subOp == parentOp) return false;
        return parentOp == '*' && subOp == '+';
    }
}
```

## Signature

```java
public String solveEquation(int[] numbers, int target)
```

## Test cases

**Case 1**

```
Input:    numbers = [1, 2, 3, 4, 5]
Input:    target = 105
Expected: ["(1+2)*(3+4)*5=105", "(1+((2+3)*4))*5=105", "(1+2)*((3+4)*5)=105"]
```

**Case 2**

```
Input:    numbers = [2, 3, 4]
Input:    target = 20
Expected: ["(2+3)*4=20"]
```

**Case 3**

```
Input:    numbers = [2, 3, 5]
Input:    target = 100
Expected: [""]
```

**Case 4**

```
Input:    numbers = [2, 2, 2]
Input:    target = 8
Expected: ["2*2*2=8", "(2+2)*2=8", "2*(2+2)=8"]
```
