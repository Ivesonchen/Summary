# Distinct Wall Crossing on Number Line

| Field | Value |
| --- | --- |
| Company | Scaleai |
| Difficulty | HARD |
| Topics | PREFIX_SUM |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/scaleai/coding-questions/697460ada0697bac5fdca97d/practice?questionId=697460b3a0697bac5fdca97e |

## Problem

You are running along an infinite number line containing several invisible walls. Your goal is to cross the **maximum number of distinct walls** using at most a given amount of energy.

You start at position `0` with initial energy `E`. You can move one unit left or right per move (from position `n` to `n + 1` or `n - 1`). As you explore the number line, you will encounter various walls, each with a unique location and a specific energy cost to cross.

The mechanics of movement and wall crossing are as follows:

- Each wall is positioned at a coordinate of the form `x + 0.5`, where `x` is an integer. Unlike extended barriers, a wall is simply a single point situated between two adjacent integers. All wall locations are unique.
- When moving between two adjacent integers, the energy cost depends on whether you cross a wall:
    - If there is no wall between your current and next position, the move costs `1` unit of energy.
    - If your move crosses a wall, you must pay that wall's crossing cost instead.
- You may cross the same wall multiple times, and each crossing always costs the full crossing cost. However, each wall is only counted **once** towards your total of distinct walls crossed, regardless of how many times you cross it.
- You may change direction and revisit walls, as long as the total energy spent does not exceed `E`.

Given lists `wallCoordinates` (positions of walls) and `wallCosts` (energy costs to cross each wall), and an integer `E` (starting energy), return the **maximum** number of distinct walls you can cross using at most `E` energy.

**Constraints:**

- 1 ≤ `wallCoordinates.length` ≤ 10<sup>5</sup>
- `wallCoordinates.length` == `wallCosts.length`
- Each value in `wallCoordinates` is unique
- 1 ≤ `wallCosts[i]` ≤ 10<sup>9</sup>
- 1 ≤ `E` ≤ 10<sup>9</sup>

**Example 1:**
> **Input:** wallCoordinates = [0.5, 1.5, 3.5], wallCosts = [2, 3, 1], E = 6
> **Output:** 2
> **Explanation:** With 6 units of energy, the maximum number of distinct walls you can cross is 2.
><img src="https://res.cloudinary.com/algro/image/upload/v1770274562/production/post/697460ada0697bac5fdca97d/spch7aotgcaruc39uwkj.png" alt="" />
> One possible way:
> - Move from 0 to 1 (crossing wall at 0.5, cost 2 energy)
> - Move from 1 to 2 (crossing wall at 1.5, cost 3 energy)
> - Total energy used: 2 (for 0.5) + 3 (for 1.5) + 1 (for the step from 2 to 3 without a wall) = 6
>
>  It is not possible to cross all three walls, or to cross just the walls at 0.5 and 3.5 within the energy budget, because reaching 3.5 requires crossing 1.5 first.

**Example 2:**
> **Input:** wallCoordinates = [0.5], wallCosts = [3], E = 3
> **Output:** 1

**Example 3:**
> **Input:** wallCoordinates = [-1.5, 0.5, 2.5], wallCosts = [1, 2, 1], E = 5
> **Output:** 2

## Signature

```java
public int maxDistinctWalls(double[] wallCoordinates, int[] wallCosts, int E)
```

## Test cases

**Case 1**

```
Input:    wallCoordinates = [0.5, 1.5, 3.5]
Input:    wallCosts = [2, 3, 1]
Input:    E = 6
Expected: 2
```

**Case 2**

```
Input:    wallCoordinates = [0.5]
Input:    wallCosts = [3]
Input:    E = 3
Expected: 1
```

**Case 3**

```
Input:    wallCoordinates = [-1.5, 0.5, 2.5]
Input:    wallCosts = [1, 2, 1]
Input:    E = 5
Expected: 2
```

**Case 4**

```
Input:    wallCoordinates = [0.5]
Input:    wallCosts = [3]
Input:    E = 2
Expected: 0
```

**Case 5**

```
Input:    wallCoordinates = [0.5, 1.5, 2.5]
Input:    wallCosts = [5, 1, 1]
Input:    E = 4
Expected: 0
```

**Case 6**

```
Input:    wallCoordinates = [1000.5, -1000.5]
Input:    wallCosts = [1, 1]
Input:    E = 1001
Expected: 1
```

**Case 7**

```
Input:    wallCoordinates = [0.5, 1.5]
Input:    wallCosts = [1, 1]
Input:    E = 0
Expected: 0
```

**Case 8**

```
Input:    wallCoordinates = [-0.5, 0.5]
Input:    wallCosts = [1, 1]
Input:    E = 3
Expected: 2
```

**Case 9**

```
Input:    wallCoordinates = [0.5, 1.5, 2.5]
Input:    wallCosts = [1, 1, 1]
Input:    E = 3
Expected: 3
```
