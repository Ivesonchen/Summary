# Highway Checkpoint

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, STRING |
| Interview stage | ONSITE |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/677f36a9edc5bbd98ac0ea59/practice?questionId=677f3733edc5bbd98ac0ea5a |

## Problem

A highway has multiple toll checkpoints. As vehicles pass each checkpoint, their license plates and the names of the checkpoints are recorded. The toll fee for traveling between two checkpoints is calculated by taking the absolute difference between their positions and multiplying it by 10 (excluding any characters). For example, the toll fee for a vehicle passing through checkpoints "A1" and "A5" is calculated as `|1 - 5| * 10 = 40`.

At the end of the day, determine the total bill for each vehicle. For each vehicle, the total fee is the sum of the fee for every consecutive checkpoint transition in that chronological order. Note that vehicles may move in either direction and may revisit the same checkpoints multiple times.

 Assume all test cases are valid and that every vehicle passes through at least two checkpoints. You should return a list of entries formatted as `["License: <license>, Fee: <total_fee>"]` in any order.

**Constraints:**
- Each log entry is formatted as `["license", "letter + position", "timestamp"]`.
- The checkpoint name contains alphanumeric characters, and its numeric part represents the checkpoint's position.

**Example 1:**
> **Input:** logs = ["CAR123,A1,1000", "CAR123,A5,2000"] 
**Output:** ["License: CAR123, Fee: 40"] 
**Explanation:** The car traveled from checkpoint A1 (position 1) to A5 (position 5). Fee = |5 - 1| * 10 = 40.

**Example 2:**
> **Input:** logs = ["CAR111,C2,1100", "CAR111,C4,1300", "CAR222,C1,1000", "CAR222,C3,1500", "CAR222,C7,2000"] 
**Output:** ["License: CAR111, Fee: 20", "License: CAR222, Fee: 60"] 
**Explanation:** 
For CAR111: Fee = |4 - 2| * 10 = 20. 
For CAR222: Fee = |3 - 1| * 10 + |7 - 3| * 10 = 20 + 40 = 60.

**Example 3:**
> **Input:** logs = ["CAR999,D10,3000", "CAR999,D1,1000", "CAR999,D5,2000"] 
**Output:** ["License: CAR999, Fee: 90"] 
**Explanation:** After sorting logs by timestamp: CAR999 travels from D1 (1) → D5 (5) → D10 (10). 
Fee = |5 - 1| * 10 + |10 - 5| * 10 = 40 + 50 = 90.

## Signature

```java
public List<String> calculateFees(List<String> logEntries)
```

## Test cases

**Case 1**

```
Input:    logEntries = ["CAR123,A1,1000", "CAR123,A5,2000"]
Expected: ["License: CAR123, Fee: 40"]
```

**Case 2**

```
Input:    logEntries = ["CAR111,C2,1100", "CAR111,C4,1300", "CAR222,C1,1000", "CAR222,C3,1500", "CAR222,C7,2000"]
Expected: ["License: CAR111, Fee: 20", "License: CAR222, Fee: 60"]
```

**Case 3**

```
Input:    logEntries = ["CAR999,D10,3000", "CAR999,D1,1000", "CAR999,D5,2000"]
Expected: ["License: CAR999, Fee: 90"]
```

**Case 4**

```
Input:    logEntries = ["CAR001, Ckpt10, 1000", "CAR002, Ckpt20, 1005", "CAR001, Ckpt15, 1010", "CAR002, Ckpt25, 1020", "CAR001, Ckpt30, 1030", "CAR003, Ckpt5, 1040", "CAR003, Ckpt15, 1050"]
Expected: ["License: CAR001, Fee: 200", "License: CAR002, Fee: 50", "License: CAR003, Fee: 100"]
```

**Case 5**

```
Input:    logEntries = ["BUS789, Ckpt50, 3000", "BUS789, Ckpt60, 3010", "BUS789, Ckpt50, 3020", "BUS789, Ckpt60, 3030", "TRUCK321, Ckpt100, 3040", "TRUCK321, Ckpt150, 3050"]
Expected: ["License: BUS789, Fee: 300", "License: TRUCK321, Fee: 500"]
```
