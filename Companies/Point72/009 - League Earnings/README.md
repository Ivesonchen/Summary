# League Earnings

| Field | Value |
| --- | --- |
| Company | Point72 |
| Difficulty | EASY |
| Topics | SIMULATION |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/point72/coding-questions/6a4fb07c665efda9311f5612/practice?questionId=6a4fb090665efda9311f5615 |

## Problem

You are analyzing revenue potential for football clubs. You are given three aligned arrays describing clubs across multiple leagues:

- `leagues[i]` is the league name of club `i`.
- `stadiumCapacities[i]` is the stadium capacity of club `i`.
- `silverwareCounts[i]` is the total number of trophies won by club `i`.

All three arrays have the same length. Given a `targetLeague` (which is guaranteed to match at least two entries in `leagues`), compute the total earnings and average earnings per match for that league.

**Ticket pricing** is determined by a club's `silverwareCount`:
- `silverwareCount > 40`: **1.50** USD per ticket
- `silverwareCount > 25`: **1.25** USD per ticket
- `silverwareCount > 10`: **1.00** USD per ticket
- `silverwareCount ≤ 10`: **0.50** USD per ticket

For each club in `targetLeague`, its earnings are `ticketPrice × stadiumCapacity`. The total earnings for the league are the sum of all club earnings in `targetLeague`.

In one season, every team plays against every other team twice (home and away). If the league has `n` clubs, the total number of matches is `n × (n - 1)`. The average earnings per match is `floor(totalEarnings / totalMatches)`.

Return both values as `[totalEarnings, averageEarningsPerMatch]`, each rounded down to the nearest integer.

**Constraints:**
- 1 ≤ `leagues.length` ≤ 1000
- `leagues.length == stadiumCapacities.length == silverwareCounts.length`
- 1 ≤ `stadiumCapacities[i]` ≤ 2 × 10<sup>5</sup>

**Example 1:**
> **Input:** leagues = ["League A", "League A", "League A", "League B"], stadiumCapacities = [40000, 20000, 10000, 40000], silverwareCounts = [45, 15, 8, 50], targetLeague = "League A"
> **Output:** [85000, 14166]
> **Explanation:** League A has 3 clubs. The club in League B is ignored.
> - Club 0: silverware 45 > 40 → 1.50 USD per ticket. Earnings = 40000 × 1.50 = 60000.
> - Club 1: silverware 15 > 10 → 1.00 USD per ticket. Earnings = 20000 × 1.00 = 20000.
> - Club 2: silverware 8 ≤ 10 → 0.50 USD per ticket. Earnings = 10000 × 0.50 = 5000.
> - Total earnings: 60000 + 20000 + 5000 = 85000.
> - Total matches: 3 × (3 - 1) = 6. Average: floor(85000 / 6) = 14166.

**Example 2:**
> **Input:** leagues = ["EPL", "EPL"], stadiumCapacities = [60000, 40000], silverwareCounts = [30, 5], targetLeague = "EPL"
> **Output:** [95000, 47500]

**Example 3:**
> **Input:** leagues = ["L", "L", "L", "L"], stadiumCapacities = [10000, 20000, 30000, 40000], silverwareCounts = [50, 30, 15, 5], targetLeague = "L"
> **Output:** [90000, 7500]

## Signature

```java
public int[] leagueEarnings(String[] leagues, int[] stadiumCapacities, int[] silverwareCounts, String targetLeague)
```

## Test cases

**Case 1**

```
Input:    leagues = ["League A", "League A", "League A", "League B"]
Input:    stadiumCapacities = [40000, 20000, 10000, 40000]
Input:    silverwareCounts = [45, 15, 8, 50]
Input:    targetLeague = "League A"
Expected: [85000, 14166]
```

**Case 2**

```
Input:    leagues = ["EPL", "EPL"]
Input:    stadiumCapacities = [60000, 40000]
Input:    silverwareCounts = [30, 5]
Input:    targetLeague = "EPL"
Expected: [95000, 47500]
```

**Case 3**

```
Input:    leagues = ["L", "L", "L", "L"]
Input:    stadiumCapacities = [10000, 20000, 30000, 40000]
Input:    silverwareCounts = [50, 30, 15, 5]
Input:    targetLeague = "L"
Expected: [90000, 7500]
```

**Case 4**

```
Input:    leagues = ["X", "X", "X", "Y"]
Input:    stadiumCapacities = [10000, 10000, 10001, 50000]
Input:    silverwareCounts = [11, 11, 11, 50]
Input:    targetLeague = "X"
Expected: [30001, 5000]
```

**Case 5**

```
Input:    leagues = ["A", "B", "C", "A"]
Input:    stadiumCapacities = [100000, 50000, 30000, 80000]
Input:    silverwareCounts = [42, 100, 5, 26]
Input:    targetLeague = "A"
Expected: [250000, 125000]
```

**Case 6**

```
Input:    leagues = ["M", "M"]
Input:    stadiumCapacities = [10001, 10002]
Input:    silverwareCounts = [11, 11]
Input:    targetLeague = "M"
Expected: [20003, 10001]
```

**Case 7**

```
Input:    leagues = ["Z", "Z", "Z"]
Input:    stadiumCapacities = [20000, 20000, 20000]
Input:    silverwareCounts = [10, 10, 10]
Input:    targetLeague = "Z"
Expected: [30000, 5000]
```

**Case 8**

```
Input:    leagues = ["F", "F"]
Input:    stadiumCapacities = [1, 3]
Input:    silverwareCounts = [26, 26]
Input:    targetLeague = "F"
Expected: [5, 2]
```
