# Fuel Station Queue Simulation

| Field | Value |
| --- | --- |
| Company | Tesla |
| Difficulty | MEDIUM |
| Topics | SIMULATION |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/tesla/coding-questions/69c7f82821f6ab4226966a7f/practice?questionId=69c7f82d21f6ab4226966a80 |

## Problem

A filling station has three fuel dispensers, labeled `X`, `Y`, and `Z`, each loaded with a known amount of fuel. A queue of `N` cars is waiting to refuel, and each car has its own fuel demand of `D` liters. A dispenser is **free** if it is not serving any car at the current time.

When a car reaches the front of the queue, the following rules apply:

- The driver can choose any **free** dispenser.
- The chosen dispenser must have **at least** `D` liters of fuel remaining. 
    
- If all free dispensers have less than `D` liters, the driver must **wait** until a currently-occupied dispenser finishes. 
- If all dispensers are simultaneously free but **none** has at least `D` liters, the queue is **blocked indefinitely**.
- When multiple free dispensers have at least `D` liters of fuel remaining, the driver always picks the one with the **smallest label** (`X` before `Y` before `Z`).
- Dispensing fuel takes exactly **1 second per liter**. Moving between positions is instantaneous.

Given the array `A` of fuel demands in queue order and the initial fuel amounts `X`, `Y`, `Z` in each dispenser, return the **maximum waiting time** (in seconds) among all drivers. Each driver may need to wait before starting refueling, and a driver's waiting time is the elapsed time from `t = 0` until they start refueling. Return `-1` if any car cannot be served.

**Constraints:**
- 1 ≤ `N` ≤ 10<sup>5</sup>
- 1 ≤ `A[i]` ≤ 10<sup>9</sup>
- 0 ≤ `X`, `Y`, `Z` ≤ 10<sup>9</sup>

**Example 1:**
> **Input:** A = [2, 8, 4, 3, 2], X = 7, Y = 11, Z = 3
> **Output:** 8
> **Explanation:** Simulate the queue step by step to track when each car starts refueling:
> - **Car 0** (demand 2): moves to X at t=0, finishes at t=2. X has 5 liters left.
> - **Car 1** (demand 8): moves to Y at t=0, finishes at t=8. Y has 3 liters left.
> - **Car 2** (demand 4): only Z is free at t=0 but has only 3 liters, not enough. Waits until t=2 when X frees, then starts at t=2.
> - **Car 3** (demand 3): Z is free at t=2 with 3 liters. Starts at t=2.
> - **Car 4** (demand 2): all dispensers occupied at t=2. Z frees at t=5 (0 liters left), X frees at t=6 (1 liter left), both insufficient. Waits until Y frees at t=8 (3 liters left) and starts at t=8.
> - Waiting times: [0, 0, 2, 2, 8]. Maximum = 8.

**Example 2:**
> **Input:** A = [5], X = 4, Y = 0, Z = 3
> **Output:** -1

**Example 3:**
> **Input:** A = [1, 1, 1], X = 1, Y = 1, Z = 1
> **Output:** 0

## Signature

```java
public int solution(int[] A, int X, int Y, int Z)
```

## Test cases

**Case 1**

```
Input:    A = [2, 8, 4, 3, 2]
Input:    X = 7
Input:    Y = 11
Input:    Z = 3
Expected: 8
```

**Case 2**

```
Input:    A = [5]
Input:    X = 4
Input:    Y = 0
Input:    Z = 3
Expected: -1
```

**Case 3**

```
Input:    A = [1, 1, 1]
Input:    X = 1
Input:    Y = 1
Input:    Z = 1
Expected: 0
```

**Case 4**

```
Input:    A = [3, 3, 3, 3]
Input:    X = 6
Input:    Y = 6
Input:    Z = 0
Expected: 3
```

**Case 5**

```
Input:    A = [5, 5, 5, 5]
Input:    X = 20
Input:    Y = 0
Input:    Z = 0
Expected: 15
```

**Case 6**

```
Input:    A = [3, 2, 1, 4, 5]
Input:    X = 10
Input:    Y = 10
Input:    Z = 10
Expected: 2
```

**Case 7**

```
Input:    A = [3, 4, 5]
Input:    X = 3
Input:    Y = 4
Input:    Z = 5
Expected: 0
```

**Case 8**

```
Input:    A = [2, 3, 2, 3, 2]
Input:    X = 5
Input:    Y = 6
Input:    Z = 0
Expected: -1
```
