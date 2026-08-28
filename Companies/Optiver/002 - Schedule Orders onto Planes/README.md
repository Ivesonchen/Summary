# Schedule Orders onto Planes

| Field | Value |
| --- | --- |
| Company | Optiver |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH, GREEDY |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/optiver/coding-questions/6975228817272b5c868d5e45/practice?questionId=69752cb217272b5c868d5e84 |

## Problem

A shipping company receives orders over time and must load cargo onto a fixed set of planes. Each plane has a fixed, unique departure time and total capacity, and its remaining capacity decreases as items are assigned. 

Each order has a ship time and a list of indivisible cargo item sizes. An order may only use planes whose departure time is **strictly after** the order's ship time, and items from the same order may be split across multiple eligible planes. 

The system must follow a deterministic allocation rule and apply it to each order: if any item cannot be assigned, the entire order is rejected, and capacities stay unchanged.

Implement the `CargoScheduler` class:
  - `CargoScheduler(List<List<Integer>> planes)`
    Initializes the scheduler with the given planes `planes`.
    Each plane is represented as `[departTime, capacity]`.
  
  - `boolean processOrder(List<Integer> order)`
    Processes one order `order` following the deterministic policy.
    The order format is `[shipTime, size1, size2, ...]`.
    - Only planes with `departTime` **strictly after** `shipTime` are eligible.
    - For each item, always choose the **earliest** eligible plane (sorted by `departTime`) that has enough remaining capacity.
    - If any item cannot be assigned, return `false` and **revert** all changes for that order.

**Constraints:**
  - 0 ≤ `shipTime`, `departTime`, ≤ `$$10^{3}$$`
  - 0 ≤  `size`,  `capacity` ≤ `$$10^{5}$$`
  - `departTime` is unique per plane
  - You can assume `planes` and `order` are always valid. 

 **Example:**
  > **Input:**
  > ["CargoScheduler", "processOrder", "processOrder", "processOrder"]
> [[[10, 7], [12, 4], [13, 6]], [9, 4, 3, 2], [11, 5], [11, 2, 2]]
  > **Output:**
  > [null, true, true, false]
  > **Explanation:**
  > - `CargoScheduler scheduler = new CargoScheduler([[10, 7], [12, 4], [13, 6]]);`
  > - `scheduler.processOrder([9, 4, 3, 2]);` // Returns true. All items fit in eligible planes using the required allocation order (items 4 and 3 to the first plane-1, item 2 to the second plane).
> - `scheduler.processOrder([11, 5]);` // Returns true. The item fits in the next eligible plane (the third plane) with enough capacity.
> - `scheduler.processOrder([11, 2, 2]);` // Returns false. The second item cannot be assigned to any eligible plane due to insufficient remaining capacity.

## Signature

```java
public boolean processOrder(List<Integer> order)
```

## Test cases

**Case 1**

```
# CargoScheduler
Input:    arg0 = [[10, 7], [12, 4], [13, 6]]
Expected: null
# processOrder
Input:    order = [9, 4, 3, 2]
Expected: true
# processOrder
Input:    order = [11, 5]
Expected: true
# processOrder
Input:    order = [11, 2, 2]
Expected: false
```

**Case 2**

```
# CargoScheduler
Input:    arg0 = [[5, 3], [7, 2]]
Expected: null
# processOrder
Input:    order = [1, 3]
Expected: true
# processOrder
Input:    order = [6, 2]
Expected: true
# processOrder
Input:    order = [6, 1]
Expected: false
```

**Case 3**

```
# CargoScheduler
Input:    arg0 = [[3, 5], [8, 6], [9, 6], [10, 10]]
Expected: null
# processOrder
Input:    order = [2, 4, 4, 4]
Expected: true
# processOrder
Input:    order = [7, 5, 5]
Expected: true
# processOrder
Input:    order = [7, 1, 1, 1, 1]
Expected: true
```

**Case 4**

```
# CargoScheduler
Input:    arg0 = [[10, 5], [12, 6], [15, 4]]
Expected: null
# processOrder
Input:    order = [9, 5]
Expected: true
# processOrder
Input:    order = [9, 5]
Expected: true
# processOrder
Input:    order = [11, 1, 5]
Expected: false
# processOrder
Input:    order = [11, 1]
Expected: true
# processOrder
Input:    order = [12, 1]
Expected: true
# processOrder
Input:    order = [14, 4]
Expected: false
```

**Case 5**

```
# CargoScheduler
Input:    arg0 = [[2, 3], [4, 5], [6, 4], [8, 6], [10, 3], [12, 7]]
Expected: null
# processOrder
Input:    order = [1, 2, 2, 2, 2, 3]
Expected: true
# processOrder
Input:    order = [5, 3, 3, 2]
Expected: true
# processOrder
Input:    order = [7, 1, 4, 3]
Expected: false
# processOrder
Input:    order = [7, 7]
Expected: true
# processOrder
Input:    order = [11, 1, 1]
Expected: false
```
