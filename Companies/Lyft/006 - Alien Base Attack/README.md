# Alien Base Attack

| Field | Value |
| --- | --- |
| Company | Lyft |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/lyft/coding-questions/6798653e4b8bccaed413d52c/practice?questionId=679da470996c3c60bd38b5ba |

## Problem

Design a simulation for an alien base attack game. The alien base is represented by the interval `[0, n]`, where `n` is a positive integer. Each attack is executed at a coordinate `x` and destroys the segment `[x, x+1]` of the base. After a series of attacks,  determine whether the entire base has been destroyed.

Implement  `AlienBaseAttack` class that supports the following operations: 
- `AlienBaseAttack(int base)`: Initializes the object with an alien base of length `n`.
- `void attack(double x)`: Simulates an attack at coordinate `x`, destroying the segment `[x, x+1]`.
- `boolean isGameOver()`: Returns `true` if the entire base `[0, n]` has been destroyed; otherwise, returns `false`.

**Constraints:**
- `n` is a positive integer.
- Coordinate `x` can be a decimal.
- Attacks may target fractional coordinates.
- All attack coordinates are within the base range `[0, n]`.

**Example 1:**
> **Input:**
["AlienBaseAttack", "attack", "isGameOver", "attack", "isGameOver"]
[[1.0], [0.25], [], [0], []]
**Output:**
[null, null, false, null, true]
> **Explanation:**
>- `AlienBaseAttack game = new AlienBaseAttack(1);`  // The base covers the interval `[0, 1]`.
> - `game.attack(0.25);` // Attacks at `0.25`, destroying the segment `[0.25, 1.25]`; the base is not yet fully destroyed.
> - `game.isGameOver();` // Return `false`, since the entire base `[0, 1]` is not fully destroyed.
> - `game.attack(0);` // Attacks at `0`, destroying the segment `[0, 1]`. The intervals merge, forming `[0, 1.25]`.
> - `game.isGameOver();` // Return `true`, since the entire base `[0, 1]` is fully destroyed.

**Example 2:**
> **Input:**
["AlienBaseAttack",  "attack",  "attack",  "isGameOver",  "attack",  "isGameOver"]
[[2.0], [0], [1.5], [], [1.0], []]
**Output:**
[null, null, null, false, null, true]

**Example 3:**
> **Input:**
["AlienBaseAttack", "attack", "attack", "isGameOver"]
[[2.0], [0.3], [0.9], []]
**Output:**
[null, null, null, false]

## Signature

```java
public void attack(double x)
public boolean isGameOver()
```

## Test cases

**Case 1**

```
# AlienBaseAttack
Input:    arg0 = 1
Expected: null
# attack
Input:    x = 0.25
Expected: null
# isGameOver
Expected: false
# attack
Input:    x = 0
Expected: null
# isGameOver
Expected: true
```

**Case 2**

```
# AlienBaseAttack
Input:    arg0 = 2
Expected: null
# attack
Input:    x = 0
Expected: null
# attack
Input:    x = 1.5
Expected: null
# isGameOver
Expected: false
# attack
Input:    x = 1
Expected: null
# isGameOver
Expected: true
```

**Case 3**

```
# AlienBaseAttack
Input:    arg0 = 2
Expected: null
# attack
Input:    x = 0.3
Expected: null
# attack
Input:    x = 0.9
Expected: null
# isGameOver
Expected: false
```

**Case 4**

```
# AlienBaseAttack
Input:    arg0 = 5
Expected: null
# attack
Input:    x = 1.2
Expected: null
# isGameOver
Expected: false
# attack
Input:    x = 3.8
Expected: null
# attack
Input:    x = 0
Expected: null
# attack
Input:    x = 1
Expected: null
# isGameOver
Expected: false
# attack
Input:    x = 2.2
Expected: null
# attack
Input:    x = 3.2
Expected: null
# attack
Input:    x = 4.8
Expected: null
# isGameOver
Expected: true
```

**Case 5**

```
# AlienBaseAttack
Input:    arg0 = 10
Expected: null
# attack
Input:    x = 2.5
Expected: null
# attack
Input:    x = 5.8
Expected: null
# attack
Input:    x = 0
Expected: null
# isGameOver
Expected: false
# attack
Input:    x = 1
Expected: null
# attack
Input:    x = 2
Expected: null
# attack
Input:    x = 3.5
Expected: null
# attack
Input:    x = 4.5
Expected: null
# isGameOver
Expected: false
# attack
Input:    x = 5.5
Expected: null
# attack
Input:    x = 6.8
Expected: null
# attack
Input:    x = 7.8
Expected: null
# attack
Input:    x = 8.8
Expected: null
# attack
Input:    x = 9.8
Expected: null
# isGameOver
Expected: true
```
