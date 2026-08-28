# Asteroid Collision - Different Speed

| Field | Value |
| --- | --- |
| Company | Lyft |
| Difficulty | MEDIUM |
| Topics | STACK, ARRAY |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/lyft/coding-questions/679dad80996c3c60bd38b5bb/practice?questionId=679dc578996c3c60bd38b5bc |

## Problem

*(This question is a variation of the LeetCode question [735. Asteroid Collision](https://leetcode.com/problems/asteroid-collision/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given two arrays, one for asteroid masses and one for their speeds, simulate the collisions among the asteroids.  Each asteroid’s speed can be positive (moving right) or negative (moving left). 

Two asteroids will collide if either of the following conditions is met:  
- The first asteroid is moving to the right while the second is moving to the left.  
- Both asteroids are traveling in the same direction, but the faster one catches up to the slower one.  

When a collision occurs, the outcome is determined by these rules:  
- The asteroid with the smaller mass is destroyed.  
- If both asteroids have equal mass, they are both destroyed.

Repeat the simulation until no further collisions are possible, then return the masses and speeds of the remaining asteroids.

**Constraints:**

- Mass array matches speed array in order.
- `mass[i] != 0` and `speed[i] != 0`.

**Example 1**

> **Input**: mass = [5, 10, 5, 10], speed = [1, -2, 2, 1]
> **Output:** [[10, 10], [-2, 1]]
> **Explanation:**
> 
> - The first asteroid *(mass=5, speed=1)* moves right and it will collide with the second asteroid *(mass=10, speed=-2)* which moves left.
>     - Since 10 is greater than 5, the first asteroid is destroyed.
> - The second asteroid *(mass=10, speed=-2)* and the third asteroid *(mass=5, speed=1)* will never collide,  because the former moves left and the latter moves right.
> - The third *(mass=5, speed=2)* and fourth *(mass=10, speed=1)* asteroids will collide, because the third one moves faster than the fourth one.
>     - Since 10 is greater than 5, the third asteroid is destroyed.

**Example 2**
> **Input**: mass = [8, 8, 8], speed = [1, -1, 1]
> **Output:** [[8], [1]]

**Example 3**
> **Input**: mass = [10, 2, 5, 10], speed = [1, -2, 2, 1]
> **Output:** [[10, 10], [1, 1]]

## Signature

```java
public List<List<Integer>> asteroidColliVar(List<Integer> mass, List<Integer> speed)
```

## Test cases

**Case 1**

```
Input:    mass = [5, 10, 5, 10]
Input:    speed = [1, -2, 2, 1]
Expected: [[10, 10], [-2, 1]]
```

**Case 2**

```
Input:    mass = [8, 8, 8]
Input:    speed = [1, -1, 1]
Expected: [[8], [1]]
```

**Case 3**

```
Input:    mass = [10, 2, 5, 10]
Input:    speed = [1, -2, 2, 1]
Expected: [[10, 10], [1, 1]]
```

**Case 4**

```
Input:    mass = [2, 1, 1, 2]
Input:    speed = [1, -1, 1, 2]
Expected: [[2, 1, 2], [1, 1, 2]]
```

**Case 5**

```
Input:    mass = [1, 2, 2, 2]
Input:    speed = [1, -2, -2, -2]
Expected: [[2, 2, 2], [-2, -2, -2]]
```
