# Maximum Stability

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | SORTING |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67a5725db571d6ff0a4bd239/practice?questionId=67a574f4b571d6ff0a4bd23a |

## Problem

A company provides a range of servers to meet the deployment needs of its clients. A client wants to choose a set of servers to deploy their application. Each server is associated with an availability factor and a reliability factor.

The client defines the stability of a set of servers as **the minimum availability amongst the servers multiplied by the sum of reliabilities of all the servers**.  

Given two arrays of integers: `availability`, and `reliability` where the `availability[i]` and `reliability[i]` represent the availability and reliability factors of the `$$i^{\text{th}}$$` server, find the maximum possible stability of any subset of servers.
       

**Constraints**
- `$$1 ≤ n ≤ 10^5$$`
- 1 ≤ `reliability[i]`, `availability[i]` ≤ `$$10^6$$`
- It is guaranteed that the lengths of reliability and availability are the same.

**Example 1:** 
> **Input:** reliability = [1, 2, 2], availability = [1, 1, 3]
> **Output:** 6
> **Explanation:** 
The possible subsets of servers are:
>| Indices  | Stability |
>|----------|----------|
>| [0]      | 1 * 1 = 1 |
>| [1]      | 1 * 2 = 2 |
>| [2]      | 3 * 2 = 6 |
>| [0, 1]   | min(1, 1) * (1 + 2) = 3 |
>| [0, 2]   | min(1, 3) * (1 + 2) = 3 |
>| [1, 2]   | min(1, 3) * (2 + 2) = 4 |
>| [0, 1, 2]| min(1, 1, 3) * (1 + 2 + 2) = 5 |
>
> So the answer is maximum stability for the set of index [2], answer = 6.

**Example 2:** 
> **Input:** reliability = [5], availability = [10]
> **Output:** 50

**Example 3:** 
> **Input:** reliability = [3, 6], availability = [4, 2]
> **Output:** 18

## Signature

```java
public int maximumStability(int[] reliability, int[] availability)
```

## Test cases

**Case 1**

```
Input:    reliability = [1, 2, 2]
Input:    availability = [1, 1, 3]
Expected: 6
```

**Case 2**

```
Input:    reliability = [5]
Input:    availability = [10]
Expected: 50
```

**Case 3**

```
Input:    reliability = [3, 6]
Input:    availability = [4, 2]
Expected: 18
```

**Case 4**

```
Input:    reliability = [2, 3, 1, 4]
Input:    availability = [3, 2, 5, 1]
Expected: 12
```

**Case 5**

```
Input:    reliability = [10, 5, 7, 6, 12]
Input:    availability = [4, 8, 3, 9, 5]
Expected: 132
```

**Case 6**

```
Input:    reliability = [5, 3, 9, 10, 2, 8]
Input:    availability = [6, 7, 4, 2, 11, 5]
Expected: 108
```

**Case 7**

```
Input:    reliability = [4, 7, 6, 8, 10, 3, 9]
Input:    availability = [8, 5, 7, 6, 4, 9, 3]
Expected: 152
```
