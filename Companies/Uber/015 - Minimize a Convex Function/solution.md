# Minimize a Convex Function

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH, MATH |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/68e9a28b149617c9114ece05/practice?questionId=68e9a2a2149617c9114ece06 |

## Problem

You are given access to a **black-box** function, `F(x)`, which is **convex** over a given closed interval `[a, b]`. You can only interact with this function by calling a provided `evaluate(x)` function, which returns the value of `F(x)`.

Your task is to find a point `x*` within the interval `[a, b]` that is within a specified precision, `eps`, of the true location of the minimum. In other words, if `x_min` is the point where the function's minimum occurs, find an `x*` such that `|x* - x_min| ≤ eps`.

> **Hint:** A key property of a convex function on an interval is that it is unimodal, meaning it has a single minimum. This property allows for efficient search algorithms.

**Constraints:**
- `$$-10^9$$` ≤ `a` < `b` ≤ `$$10^9$$`
- 0 < `eps`  ≤  `$$10^{-6}$$`

**Example 1:**
> **Input:** F(x) = (x - 3)² + 5 (This function is hidden), a = -10, b = 10, eps = 0.01
> **Output:** 3.0
> **Explanation:** The function's global minimum occurs at x = 3. The returned value `x*` is very close to 3, and any value in the interval `[2.99, 3.01]` is an acceptable answer.

**Example 2:**
> **Input:** F(x) = x², a = -100, b = 50, eps = 0.001
> **Output:** 0.0

**Example 3:**
> **Input:** F(x) = |x - 123.456|, a = 0, b = 1000, eps = 0.0001
> **Output:** 123.456

## 推荐算法

**在闭区间上三分搜索，按位置误差停止**

凸函数在最小值两侧先不增后不减。若左三分点的值更小，右三分点以右就不必保留，反之亦然。相等时中间仍有最小点。误差约束针对位置而非函数值，若精度小于相邻 double 的间距，只能选可表示的最佳点。

初始区间长度 D，容许误差 eps。把一次求值视为常数，时间和求值次数均为 O(1 + log(1 + D/eps))，额外空间 O(1)。

## 伪代码

```text
令搜索区间为给定的 [a, b]
当区间长度大于 eps 时，取左、右三分点 u、v
    若舍入后没有两个不同的内部点，比较区间内剩余可表示点的函数值，返回值最小的位置
    分别调用黑盒求出 F(u) 与 F(v)
    若 F(u) 小于 F(v)，把右端缩到 v
    否则把左端移到 u，仍保留中间区间
区间足够短时返回两端的中点
```

## Solution

```java
import java.util.function.Function;

class ConvexFunction {
    private final Function<Double, Double> func;

    public ConvexFunction(Function<Double, Double> func) {
        this.func = func;
    }

    public double evaluate(double x) {
        return func.apply(x);
    }
}

public class Solution {
    private final ConvexFunction func;

    public Solution(ConvexFunction func) {
        this.func = func;
    }

    public double minimize(double a, double b, double eps) {
        while (b - a > eps) {
            double u = a + (b - a) / 3;
            double v = b - (b - a) / 3;
            if (u <= a || v >= b || u >= v) {
                double best = a;
                double minimum = func.evaluate(a);
                for (double x = Math.nextUp(a); x <= b; x = Math.nextUp(x)) {
                    double value = func.evaluate(x);
                    if (value < minimum) {
                        minimum = value;
                        best = x;
                    }
                }
                return best;
            }
            if (func.evaluate(u) < func.evaluate(v)) b = v;
            else a = u;
        }
        return (a + b) / 2;
    }
}
```
