# Different Ways to Add Parentheses

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 4 - Advanced |

## Problem

Given a string of numbers and operators, return all possible results from computing all the different possible ways to group numbers and operators in Ascending order. The valid operators are +, - and *.

Example 1

Input: "2-1-1".

((2-1)-1) = 0 (2-(1-1)) = 2

```text
Output: [0, 2]
```

Example 2

Input: "2\*3-4\*5"

(2*(3-(4*5))) = -34 ((2*3)-(4*5)) = -14 ((2*(3-4))*5) = -10 (2*((3-4)*5)) = -10 (((2*3)-4)*5) = 10

```text
Output: [-34, -14, -10, -10, 10]
```

## 推荐算法

**枚举最后执行的运算符，缓存每个区间的全部结果**

一套完整的括号方案总有一个最后执行的运算符。选定它后，左右两段可独立加括号，每个左结果都要和每个右结果配对。不同方案即使都得到 −10 也要保留两次。用列表缓存，最后只对整式的结果排序。整数运算按原接口检查 int 范围。

设表达式长 n，各区间缓存的结果总数为 M，整式有 U 个结果。平均时间 O(n³+M+U log(U+1))，含扫描区间和最终排序。缓存、递归栈和输出合计 O(n²+M) 空间。

## 伪代码

```text
若表达式为空，返回空列表
求值(左端, 右端)，区间不含右端：
    若区间已计算，直接返回缓存列表
    枚举区间内的每个运算符作为最后一步：
        递归求出运算符左段和右段的结果列表
        对每一对左右结果，按这个运算符计算并追加，不去重
    若区间内没有运算符，把整段解析成一个整数
    缓存并返回当前区间的结果列表
将整个表达式的求值结果升序排列并返回
```

## Solution

```java
import java.util.*;

class Solution {
    private record Range(int left, int right) {}

    public List<Integer> diffWaysToCompute(String input) {
        if (input.isEmpty()) return new ArrayList<>();
        List<Integer> values = evaluate(input, 0, input.length(), new HashMap<>());
        Collections.sort(values);
        return values;
    }

    private List<Integer> evaluate(String s, int left, int right, Map<Range, List<Integer>> memo) {
        Range range = new Range(left, right);
        if (memo.containsKey(range)) return memo.get(range);
        List<Integer> result = new ArrayList<>();
        for (int i = left; i < right; i++) {
            char op = s.charAt(i);
            if (op != '+' && op != '-' && op != '*') continue;
            List<Integer> before = evaluate(s, left, i, memo);
            List<Integer> after = evaluate(s, i + 1, right, memo);
            for (int a : before) {
                for (int b : after) {
                    int value = switch (op) {
                        case '+' -> Math.addExact(a, b);
                        case '-' -> Math.subtractExact(a, b);
                        default -> Math.multiplyExact(a, b);
                    };
                    result.add(value);
                }
            }
        }
        if (result.isEmpty()) result.add(Integer.parseInt(s, left, right, 10));
        memo.put(range, result);
        return result;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
    public List<Integer> diffWaysToCompute(String input) {
        List<Integer> ret = new LinkedList<Integer>();
        for (int i=0; i<input.length(); i++) {
            if (input.charAt(i) == '-' ||
                input.charAt(i) == '*' ||
                input.charAt(i) == '+' ) {
                String part1 = input.substring(0, i);
                String part2 = input.substring(i+1);
                List<Integer> part1Ret = diffWaysToCompute(part1);
                List<Integer> part2Ret = diffWaysToCompute(part2);
                for (Integer p1 :   part1Ret) {
                    for (Integer p2 :   part2Ret) {
                        int c = 0;
                        switch (input.charAt(i)) {
                            case '+': c = p1+p2;
                                break;
                            case '-': c = p1-p2;
                                break;
                            case '*': c = p1*p2;
                                break;
                        }
                        ret.add(c);
                    }
                }
            }
        }
        if (ret.size() == 0) {
            ret.add(Integer.valueOf(input));
        }
        return ret;
    }
}

// 1 + 2 * 3
```
