# Distinct Products Of Prime Subsets

| Field | Value |
| --- | --- |
| Company | Snapchat |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/snapchat/coding-questions/6927c1979c0536c47b291ab4/practice?questionId=6927c1a99c0536c47b291ab5 |

## Problem

*(This question is a variation of the LeetCode question [90. Subsets II](https://leetcode.com/problems/subsets-ii/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an array `primes` containing `n` integers, where each value is a **prime number** (with possible duplicates), find all **distinct** products that can be formed by multiplying the elements of any non-empty subset of the array.

**Constraints:**
* 1 ≤ `n` ≤ 15
* 2 ≤ `primes[i]` ≤ 50 (every `primes[i]` is a prime number)
* The output must not contain duplicate products.

**Example 1:**
> **Input:** primes = [2, 3]
> **Output:** [2, 3, 6]
> **Explanation:** All non-empty subsets are [2], [3], [2, 3]. Their products are 2, 3, 6.

**Example 2:**
> **Input:** primes = [2, 2, 3]
> **Output:** [2, 3, 4, 6, 12]

**Example 3:**
> **Input:** primes = [5]
> **Output:** [5]

## 推荐算法

**按质数的可用次数枚举指数，直接生成不同乘积**

选了哪几个相同的质数并不重要，重要的是各选了几份。由质因数分解的唯一性，不同的指数向量必有不同乘积，只需排除全零向量。47 的 15 次方连 long 也装不下，完整结果由 distinctProductsExact 返回，原接口只接收能精确转为 int 的结果。

设输入长 n，第 i 种质数有 cᵢ 份，P = ∏(cᵢ+1)。按题给位数上界计，平均时间 O(n + P)，辅助空间 O(n)，结果空间 O(P)。

## 伪代码

```text
统计每种质数的可用份数，初始乘积为 1
从第一种质数开始逐层选择份数
    若所有种类都已处理，乘积不为 1 才加入结果，然后回退
    对当前质数 p，先尝试不选，再依次尝试选 1 到 c 份
        每多选一份，用大整数把当前乘积再乘 p，带着新乘积处理下一种质数
返回全部非空子集的不同乘积，顺序不限
若使用原整数列表入口，逐项检查再转换，超出 int 范围则报算术溢出
```

## Solution

```java
import java.math.BigInteger;
import java.util.*;

class Solution {
    public List<Integer> distinctProducts(int[] primes) {
        List<Integer> result = new ArrayList<>();
        for (BigInteger product : distinctProductsExact(primes)) {
            result.add(product.intValueExact());
        }
        return result;
    }

    public List<BigInteger> distinctProductsExact(int[] primes) {
        Map<Integer, Integer> counts = new LinkedHashMap<>();
        for (int p : primes) {
            counts.merge(p, 1, Integer::sum);
        }
        List<BigInteger> result = new ArrayList<>();
        generate(new ArrayList<>(counts.entrySet()), 0, BigInteger.ONE, result);
        return result;
    }

    private void generate(List<Map.Entry<Integer, Integer>> groups, int index,
                          BigInteger product, List<BigInteger> result) {
        if (index == groups.size()) {
            if (!product.equals(BigInteger.ONE)) {
                result.add(product);
            }
            return;
        }
        var group = groups.get(index);
        BigInteger factor = BigInteger.valueOf(group.getKey());
        generate(groups, index + 1, product, result);
        for (int copies = 1; copies <= group.getValue(); copies++) {
            product = product.multiply(factor);
            generate(groups, index + 1, product, result);
        }
    }
}
```

## Signature

```java
public List<Integer> distinctProducts(int[] primes)
```

## Test cases

**Case 1**

```
Input:    primes = [2, 3]
Expected: [6, 2, 3]
```

**Case 2**

```
Input:    primes = [2, 2, 3]
Expected: [12, 4, 6, 2, 3]
```

**Case 3**

```
Input:    primes = [5]
Expected: [5]
```

**Case 4**

```
Input:    primes = [7, 7]
Expected: [49, 7]
```

**Case 5**

```
Input:    primes = [2, 3, 5]
Expected: [30, 10, 15, 5, 6, 2, 3]
```

**Case 6**

```
Input:    primes = [2, 2, 2, 3]
Expected: [24, 8, 12, 4, 6, 2, 3]
```

**Case 7**

```
Input:    primes = [3, 3, 3]
Expected: [27, 9, 3]
```

**Case 8**

```
Input:    primes = [2, 3, 3, 5]
Expected: [90, 30, 45, 15, 18, 6, 9, 3, 10, 2, 5]
```
