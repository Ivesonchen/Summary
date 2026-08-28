# Minimum Swaps for Ball Grouping  

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67fc0b06216af53465a721d9/practice?questionId=67fc0d33216af53465a721dd |

## Problem

Given a string where each character represents a colored ball — `'R'` for red and `'W'` for white — determine the minimum number of adjacent swaps required to group all the **red balls** into one contiguous segment. In one move, you can only swap two adjacent balls. Return `0` if no swap is required.

**Constraints:**
- The input is a non-empty string consisting only of characters `'R'` and `'W'`. 

**Example 1:** 
> **Input:** balls = "WRRWWR"
> **Output:** 2 
> **Explanation:** The third red ball moves from index 5 to 3, which requires 2 swaps.  

**Example 2:** 
> **Input:** balls = "RW"
> **Output:** 0

**Example 3:** 
> **Input:** balls = "WWW"
> **Output:** 0

## Signature

```java
public int minSwapsToGroupR(String balls)
```

## Test cases

**Case 1**

```
Input:    balls = "WRRWWR"
Expected: 2
```

**Case 2**

```
Input:    balls = "RW"
Expected: 0
```

**Case 3**

```
Input:    balls = "WWW"
Expected: 0
```

**Case 4**

```
Input:    balls = "WWRRW"
Expected: 0
```

**Case 5**

```
Input:    balls = "RWRWRWR"
Expected: 4
```

**Case 6**

```
Input:    balls = "RRWWWWRR"
Expected: 8
```

**Case 7**

```
Input:    balls = "WRRRRRWRW"
Expected: 1
```
