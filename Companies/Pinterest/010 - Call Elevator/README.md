# Call Elevator

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | EASY |
| Topics | GREEDY |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/690cf50e0a0bc710235894b7/practice?questionId=690cf5190a0bc710235894b8 |

## Problem

You are implementing a simplified elevator assignment system for a building. Each elevator is represented as an array `[<floor>, <state>]`, where `floor` is a string representing the elevator's current floor (e.g., `"1"`, `"10"`), and `state` is one of `"up"`, `"down"`, or `"idle"`. The passenger's request is given as an array `[<floor>, <direction>]`, where `floor` is a string for the passenger's current floor and `direction` is either `"up"` or `"down"`.

When a passenger calls for an elevator, assign **one eligible elevator** to respond, following these rules:

* An **idle** elevator can answer any call, regardless of floor or direction. 
* A **moving** elevator can answer a call only if the passenger's floor is ahead in its current direction (that is, at or above for `"up"`, at or below for `"down"`) and the requested direction matches the elevator's state.

  * For example, an elevator at floor 8 moving `"down"` can pick up a passenger at floor 6 wanting to go `"down"`, but not a passenger at floor 10 or one wanting to go `"up"`.
* From all eligible elevators, select the one with the **minimum absolute distance** to the passenger's floor. If there is a tie, choose the elevator with the **smallest** index.
* If no elevator is eligible, return `-1`.

**Constraints:**

* `$$1$$` ≤ `elevators.length` ≤ `$$10^4$$`
* Each `floor` is a string representing an integer from 1 to 1000.
* Each `state` is one of `"up"`, `"down"`, or `"idle"`.
* The passenger's `direction` is either `"up"` or `"down"`.

**Example 1:**

> **Input:** elevators = [["3", "up"], ["7", "down"]], passenger = ["5", "up"]
> **Output:** 0
> **Explanation:** Elevator 0 is at floor 3 and moving "up". Since the passenger is on floor 5 (which is at or above 3) and wants to go "up", elevator 0 is eligible. Elevator 1 is at floor 7 and moving "down", but cannot pick up a passenger on floor 5 who wants to go "up". 

**Example 2:**
> **Input:** elevators = [["2", "idle"], ["10", "idle"], ["6", "idle"]], passenger = ["7", "down"]
> **Output:** 2

**Example 3:**

> **Input:** elevators = [["10","up"],["15","up"]], passenger = ["5","down"]
> **Output:** -1

## Signature

```java
public int callElevator(String[][] elevators, String[] passenger)
```

## Test cases

**Case 1**

```
Input:    elevators = [["3", "up"], ["7", "down"]]
Input:    passenger = ["5", "up"]
Expected: 0
```

**Case 2**

```
Input:    elevators = [["2", "idle"], ["10", "idle"], ["6", "idle"]]
Input:    passenger = ["7", "down"]
Expected: 2
```

**Case 3**

```
Input:    elevators = [["10", "up"], ["15", "up"]]
Input:    passenger = ["5", "down"]
Expected: -1
```

**Case 4**

```
Input:    elevators = [["5", "idle"]]
Input:    passenger = ["3", "up"]
Expected: 0
```

**Case 5**

```
Input:    elevators = [["8", "down"], ["5", "idle"]]
Input:    passenger = ["8", "up"]
Expected: 1
```

**Case 6**

```
Input:    elevators = [["3", "idle"], ["7", "idle"]]
Input:    passenger = ["5", "up"]
Expected: 0
```

**Case 7**

```
Input:    elevators = [["1", "up"], ["5", "down"], ["10", "idle"], ["15", "up"], ["20", "down"], ["25", "idle"]]
Input:    passenger = ["18", "down"]
Expected: 4
```

**Case 8**

```
Input:    elevators = [["12", "up"], ["8", "idle"], ["12", "down"]]
Input:    passenger = ["12", "down"]
Expected: 2
```
