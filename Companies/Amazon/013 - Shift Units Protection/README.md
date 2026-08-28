# Shift Units Protection

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6a32d41a65569fa70cc7eb93/practice?questionId=6a32d45b65569fa70cc7eb97 |

## Problem

In a city's management system, each city has a given population, and some cities are equipped with security units. You are given an integer array `population` of length `n` and a binary string `unit` of the same length, where the `$$i^{\text{th}}$$` character of `unit` is `'1'` means city `i` has a security unit and `'0'` means it does not.

In one relocation, a security unit at city `i` (where `i > 0`) can be moved one step to the left to city `i − 1`. Each unit may be relocated **at most once**. A city is protected if it has **at least one** security unit after all relocations. 

Return the **maximum** total population that can be protected by optimally relocating the security units, or `0` if no units exist (all characters in `unit` are `'0'`).

**Constraints:**
- `$$1$$` ≤ `n` ≤ `$$10^5$$`
- `$$1$$` ≤ `population[i]` ≤ `$$10^4$$`

**Example 1:**
> **Input:** population = [10, 5, 8, 9, 6], unit = "01101"
> **Output:** 27
> **Explanation:** Move the unit at city 1 to city 0, and move the unit at city 4 to city 3. Now the unit becomes "10110". The protected cities are 0, 2, and 3, with a combined population of 10 + 8 + 9 = 27, which is the maximal total population you can achieve.

**Example 2:**
> **Input:** population = [20, 10, 9, 30, 20, 19], unit = "011011"
> **Output:** 80

**Example 3:**
> **Input:** population = [5, 4, 5, 1], unit = "0111"
> **Output:** 14

## Signature

```java
public int maxProtectedPopulation(int[] population, String unit)
```

## Test cases

**Case 1**

```
Input:    population = [10, 5, 8, 9, 6]
Input:    unit = "01101"
Expected: 27
```

**Case 2**

```
Input:    population = [20, 10, 9, 30, 20, 19]
Input:    unit = "011011"
Expected: 80
```

**Case 3**

```
Input:    population = [5, 4, 5, 1]
Input:    unit = "0111"
Expected: 14
```

**Case 4**

```
Input:    population = [5, 6, 2]
Input:    unit = "011"
Expected: 11
```

**Case 5**

```
Input:    population = [10, 1, 5]
Input:    unit = "110"
Expected: 11
```

**Case 6**

```
Input:    population = [1, 10, 1, 8, 1]
Input:    unit = "01010"
Expected: 18
```

**Case 7**

```
Input:    population = [10000]
Input:    unit = "1"
Expected: 10000
```

**Case 8**

```
Input:    population = [5, 3, 7]
Input:    unit = "000"
Expected: 0
```
