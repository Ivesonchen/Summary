# Racing Points and Winner

| Field | Value |
| --- | --- |
| Company | Square |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, SORTING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/square/coding-questions/68e41d06319ce0401971957a/practice?questionId=68e8779c80f69c7a01706899 |

## Problem

In a MotoGP racing season, you are given a list `races`, where each element represents the finishing order of riders in a single race. Each race is a list of rider names, arranged from **first** to **last** place.

Riders earn points per race based on their finishing position:

* **1st place:** 15 points
* **2nd place:** 10 points
* **3rd place:** 5 points
* **4th place or lower:** 0 points

After each race, calculate the **overall standings** to show every rider's total points accumulated so far. Standings should be sorted in **descending order of total points**. If two riders have the same number of points, order them **lexicographically** by name.

Return a list representing the standings after each race, where each element is a list of strings in the format `"<riderName>:<points>"`, indicating the cumulative score of every rider up to that point.

**Constraints:**

- 1 ≤ `races.length` ≤ 100
- 1 ≤ `races[i].length` ≤ 100
- Each `races[i][j]` is a non-empty string of lowercase letters

**Example 1:**
> **Input:** races = [["lorenzo", "hayden", "dovizioso", "rossi", "marquez"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["marquez", "hayden", "rossi", "dovizioso", "lorenzo"], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["hayden", "marquez", "lorenzo", "dovizioso", "rossi"]]
> **Output:** [["lorenzo:15","hayden:10","dovizioso:5","marquez:0","rossi:0"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["hayden:20","lorenzo:15","marquez:15","dovizioso:5","rossi:5"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["hayden:35","marquez:25","lorenzo:20","dovizioso:5","rossi:5"]]
> **Explanation:** After each race, print every rider and their current season total, sorted by points descending, then name alphabetically. 

**Example 2:**
> **Input:** races = [["zara", "alice", "charlie", "bob", "david"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["bob", "david", "alice", "zara", "charlie"]]
> **Output:** [["zara:15","alice:10","charlie:5","bob:0","david:0"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["alice:15","bob:15","zara:15","david:10","charlie:5"]]

**Example 3:**
> **Input:** races = []
> **Output:** []

## Signature

```java
public List<List<String>> printCumulativeStandings(List<List<String>> races)
```

## Test cases

**Case 1**

```
Input:    races = [["lorenzo", "hayden", "dovizioso", "rossi", "marquez"], ["marquez", "hayden", "rossi", "dovizioso", "lorenzo"], ["hayden", "marquez", "lorenzo", "dovizioso", "rossi"]]
Expected: [["lorenzo:15", "hayden:10", "dovizioso:5", "marquez:0", "rossi:0"], ["hayden:20", "lorenzo:15", "marquez:15", "dovizioso:5", "rossi:5"], ["hayden:35", "marquez:25", "lorenzo:20", "dovizioso:5", "rossi:5"]]
```

**Case 2**

```
Input:    races = [["zara", "alice", "charlie", "bob", "david"], ["bob", "david", "alice", "zara", "charlie"]]
Expected: [["zara:15", "alice:10", "charlie:5", "bob:0", "david:0"], ["alice:15", "bob:15", "zara:15", "david:10", "charlie:5"]]
```

**Case 3**

```
Input:    races = [["rider1", "rider2", "rider3", "rider4", "rider5"]]
Expected: [["rider1:15", "rider2:10", "rider3:5", "rider4:0", "rider5:0"]]
```

**Case 4**

```
Input:    races = [["a", "b", "c", "d", "e"], ["b", "c", "d", "e", "a"], ["c", "d", "e", "a", "b"], ["d", "e", "a", "b", "c"], ["e", "a", "b", "c", "d"]]
Expected: [["a:15", "b:10", "c:5", "d:0", "e:0"], ["b:25", "a:15", "c:15", "d:5", "e:0"], ["c:30", "b:25", "a:15", "d:15", "e:5"], ["c:30", "d:30", "b:25", "a:20", "e:15"], ["a:30", "b:30", "c:30", "d:30", "e:30"]]
```

**Case 5**

```
Input:    races = []
Expected: []
```

**Case 6**

```
Input:    races = [["rider1", "rider2", "rider3", "rider4", "rider5", "rider6", "rider7", "rider8"], ["rider8", "rider7", "rider6", "rider5", "rider4", "rider3", "rider2", "rider1"]]
Expected: [["rider1:15", "rider2:10", "rider3:5", "rider4:0", "rider5:0", "rider6:0", "rider7:0", "rider8:0"], ["rider1:15", "rider8:15", "rider2:10", "rider7:10", "rider3:5", "rider6:5", "rider4:0", "rider5:0"]]
```
