# Pin Board Connectivity

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | HARD |
| Topics | BREADTH_FIRST_SEARCH, UNION_FIND |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/6827b114285cf34924f48283/practice?questionId=6827b84d285cf34924f48286 |

## Problem

You are managing a collection of boards, where each board is represented as a list of distinct positive integers called pins. Two pins are considered **related** if you can move from one pin to another by traversing through **shared boards**, either directly or through a series of hops across pins and boards. A pin may appear on multiple boards.

Given `boards`, a list of boards, and two pins `pin1` and `pin2`, implement a function to determine whether the two pins are **related**. Return `true` if they are related, and `false` otherwise.

**Constraints:**

* `$$1$$` ≤ `boards.size()` ≤ `$$1000$$`
* `$$1$$` ≤ `boards[i].size()` ≤ `$$100$$`
* Each pin is a positive integer in the range `$$[1, 1000]$$`
* Pins may appear on multiple boards, but every board contains only **distinct** pins.

**Example 1:**

<img src="https://res.cloudinary.com/algro/image/upload/v1762914677/production/post/6827b114285cf34924f48283/buomzentofuhlsisfcml.png" alt="" height="260" width="600" />

> **Input:** boards = [[15, 42, 73], [42, 89, 156], [201, 347, 512]], pin1 = 15, pin2 = 156
> **Output:** true
> **Explanation:** Pin 15 and pin 156 are related because you can reach pin 156 from pin 15 by moving through pins 42 and the boards that contain them.

**Example 2:**

> **Input:** boards = [[108, 251, 399], [67, 134, 289], [502, 673, 814]], pin1 = 67, pin2 = 289
> **Output:** true

**Example 3:**

> **Input:** boards = [[11, 23, 47], [88, 105, 192], [301, 418, 567]], pin1 = 11, pin2 = 192
> **Output:** false

## Signature

```java
public boolean areRelated(List<List<Integer>> boards, int pin1, int pin2)
```

## Test cases

**Case 1**

```
Input:    boards = [[15, 42, 73], [42, 89, 156], [201, 347, 512]]
Input:    pin1 = 15
Input:    pin2 = 156
Expected: true
```

**Case 2**

```
Input:    boards = [[108, 251, 399], [67, 134, 289], [502, 673, 814]]
Input:    pin1 = 67
Input:    pin2 = 289
Expected: true
```

**Case 3**

```
Input:    boards = [[11, 23, 47], [88, 105, 192], [301, 418, 567]]
Input:    pin1 = 11
Input:    pin2 = 192
Expected: false
```

**Case 4**

```
Input:    boards = [[7, 28], [28, 91], [91, 143], [256, 378], [143, 209, 481]]
Input:    pin1 = 7
Input:    pin2 = 481
Expected: true
```

**Case 5**

```
Input:    boards = [[7, 28], [28, 91], [91, 143], [256, 378], [143, 209, 481]]
Input:    pin1 = 7
Input:    pin2 = 378
Expected: false
```

**Case 6**

```
Input:    boards = [[32, 65, 119], [204, 387, 521], [658, 793, 906]]
Input:    pin1 = 65
Input:    pin2 = 65
Expected: true
```

**Case 7**

```
Input:    boards = []
Input:    pin1 = 123
Input:    pin2 = 456
Expected: false
```

**Case 8**

```
Input:    boards = [[1000000000, 999999999, 123456], [123456, 78945, 10203], [10203, 5047, 1819]]
Input:    pin1 = 1000000000
Input:    pin2 = 1819
Expected: true
```
