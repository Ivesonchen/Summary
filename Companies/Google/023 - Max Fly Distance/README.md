# Max Fly Distance

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/67fd53c9d2adf72ba62b0ec7/practice?questionId=67fd5511d2adf72ba62b0ec8 |

## Problem

Given an array `arr`, where each element represents the distance you can fly on the `$$i^{\text{th}}$$` day. You start with `k` units of energy, which is also your maximum energy capacity. Each day, you can either:
- **Fly**: Use 1 unit of energy to fly `arr[i]` distance.
- **Rest**: Recover 1 unit of energy, up to the maximum of `k`.

Determine the **maximum** total distance you can fly over all days.  

**Constraints:**  
- 1 <= `arr.length` <= 1000
- 1 <=  `arr[i]` <= 1000   
- 1 <= `k` <= 100

**Example 1:**  
> **Input:** arr = [5, 2, 8, 4, 3], k = 2
> **Output:** 17
> **Explanation:** The maximum fly distance is achieved by:
> - Day 0: Fly (energy 2 → 1, distance = 5)
> - Day 1: Rest (energy 1 → 2, distance = 5)
> - Day 2: Fly (energy 2 → 1, distance = 5 + 8 = 13)
> - Day 3: Fly (energy 1 → 0, distance = 13 + 4 = 17)
> - Day 4: Rest (energy 0 → 1, distance = 17)

**Example 2:**
> **Input:** arr = [1, 2, 3, 4, 5], k = 3
> **Output:** 13

**Example 3:**
> **Input:** arr = [[10,1,1,10],2], k = 2
> **Output:** 21

## Signature

```java
public int maxFlyDistance(int[] arr, int k)
```

## Test cases

**Case 1**

```
Input:    arr = [5, 2, 8, 4, 3]
Input:    k = 2
Expected: 17
```

**Case 2**

```
Input:    arr = [1, 2, 3, 4, 5]
Input:    k = 3
Expected: 13
```

**Case 3**

```
Input:    arr = [10, 1, 1, 10]
Input:    k = 2
Expected: 21
```

**Case 4**

```
Input:    arr = [10, 1, 1, 10, 1, 1, 10]
Input:    k = 2
Expected: 31
```

**Case 5**

```
Input:    arr = [5, 0, 10, 5]
Input:    k = 1
Expected: 15
```
