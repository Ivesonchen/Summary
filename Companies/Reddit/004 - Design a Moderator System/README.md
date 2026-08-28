# Design a Moderator System

| Field | Value |
| --- | --- |
| Company | Reddit |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, DESIGN |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/reddit/coding-questions/694af9626e481a4b09cbc77c/practice?questionId=694af9676e481a4b09cbc77d |

## Problem

You are designing a system that tracks moderator privileges for an online community using a time-ordered log of moderation actions. Each log record captures when a user gains or loses moderator status. The system must support permission checks for removing moderators and also return the current moderator list in the correct hierarchy.

In this system, moderators have a **ranking** based on when they most recently became moderators. Among all active moderators, a user who became a moderator **earlier** has a **higher level** than a user who became a moderator later.

Implement the `ModSystem` class:

* `ModSystem(List<String> logs)`
  Initializes the moderator system using the given chronological list of log entries. Each entry is a string in the format `"<targetUser>,<action>,<actorUser>,<timestamp>"`, where

  * `targetUser` is the user whose moderator status is affected.
  * `action` is either `"added"` or `"removed"`, indicating whether the user is granted or revoked moderator status.
  * `actorUser` is the user who performed the action.
  * `timestamp` is a string represented integer.

  The log entries are sorted in increasing order by `timestamp`.

* `boolean canRemoveMod(String targetUser, String actorUser)`
  Returns `true` only if all of the following conditions are met. Otherwise, returns `false`.

  * Both `targetUser` and `actorUser` are currently moderators.
  * `actorUser` is not the same user as `targetUser`.
  * `actorUser` has a higher moderator level than `targetUser` according to the ranking rules.

* `List<String> getModRanking()`
  Returns the current list of moderators ordered from highest level to lowest level.

**Constraints:**

* You may assume all the operations in the logs are valid.
* All log entries are sorted in increasing order by `timestamp`.
* `$$1$$` ≤ `logs.size()` ≤ `$$10^5$$`
* All user names are non-empty strings without commas.
* All timestamps are positive numbers.

**Example:**

> **Input:**
> ["ModSystem", "getModRanking", "canRemoveMod", "canRemoveMod"]
> [["alice,added,admin,1", "bob,added,alice,2", "charlie,added,bob,3"], [], ["bob", "alice"], ["alice", "bob"]]
>
> **Output:**
> [null, ["alice", "bob", "charlie"], true, false]
>
> **Explanation:**
>
> * `ModSystem modSystem = new ModSystem(logs);`
> * `modSystem.getModRanking();` // Returns ["alice", "bob", "charlie"]. Three users are moderators; "alice" is the most senior and "charlie" is least senior.
> * `modSystem.canRemoveMod("bob", "alice");` // Returns true. Both are moderators, and "alice" became a moderator before "bob", so "alice" is more senior.
> * `modSystem.canRemoveMod("alice", "bob");` // Returns false. "bob" is less senior than "alice" and cannot remove her.

## Signature

```java
public boolean canRemoveMod(String targetUser, String actorUser)
public List<String> getModRanking()
```

## Test cases

**Case 1**

```
# ModSystem
Input:    arg0 = ["alice,added,admin,1", "bob,added,alice,2", "charlie,added,bob,3"]
Expected: null
# getModRanking
Expected: ["alice", "bob", "charlie"]
# canRemoveMod
Input:    targetUser = "bob"
Input:    actorUser = "alice"
Expected: true
# canRemoveMod
Input:    targetUser = "alice"
Input:    actorUser = "bob"
Expected: false
```

**Case 2**

```
# ModSystem
Input:    arg0 = ["alice,added,admin,1", "bob,added,alice,2", "charlie,added,bob,3", "bob,removed,alice,4", "bob,added,charlie,5"]
Expected: null
# getModRanking
Expected: ["alice", "charlie", "bob"]
# canRemoveMod
Input:    targetUser = "bob"
Input:    actorUser = "alice"
Expected: true
# canRemoveMod
Input:    targetUser = "bob"
Input:    actorUser = "charlie"
Expected: true
# canRemoveMod
Input:    targetUser = "alice"
Input:    actorUser = "bob"
Expected: false
```

**Case 3**

```
# ModSystem
Input:    arg0 = ["user1,added,admin,1", "user2,added,user1,2", "user3,added,user1,3", "user4,added,user3,4", "user5,added,user4,5", "user2,removed,user1,6", "user6,added,user1,7", "user3,removed,user1,8", "user7,added,user3,9", "user5,removed,user4,10"]
Expected: null
# getModRanking
Expected: ["user1", "user4", "user6", "user7"]
# canRemoveMod
Input:    targetUser = "user7"
Input:    actorUser = "user1"
Expected: true
# canRemoveMod
Input:    targetUser = "user6"
Input:    actorUser = "user1"
Expected: true
# canRemoveMod
Input:    targetUser = "user1"
Input:    actorUser = "user7"
Expected: false
# canRemoveMod
Input:    targetUser = "user7"
Input:    actorUser = "user4"
Expected: true
```

**Case 4**

```
# ModSystem
Input:    arg0 = ["alice,added,admin,1"]
Expected: null
# getModRanking
Expected: ["alice"]
# canRemoveMod
Input:    targetUser = "alice"
Input:    actorUser = "alice"
Expected: false
# canRemoveMod
Input:    targetUser = "alice"
Input:    actorUser = "bob"
Expected: false
```

**Case 5**

```
# ModSystem
Input:    arg0 = ["alice,added,admin,1", "bob,added,alice,2", "charlie,added,bob,3", "bob,removed,alice,4", "charlie,removed,alice,5"]
Expected: null
# getModRanking
Expected: ["alice"]
# canRemoveMod
Input:    targetUser = "alice"
Input:    actorUser = "bob"
Expected: false
# canRemoveMod
Input:    targetUser = "alice"
Input:    actorUser = "charlie"
Expected: false
# canRemoveMod
Input:    targetUser = "bob"
Input:    actorUser = "alice"
Expected: false
```
