# Snapshot Social Graph

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | HARD |
| Topics | GRAPH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/69b070d6a4e93c007df3fc35/practice?questionId=69b191c3a4e93c007df4004d |

## Problem

Design a social network system that tracks follow relationships between users while maintaining the historical state through snapshots. The system should allow users to follow and unfollow each other over time, and provide the ability to query whether a specific follow relationship existed at any previous snapshot.

Implement the `SocialNetwork` class:
- `SocialNetwork()` Initializes an empty social network.
- `void follow(int followerId, int followeeId)` Records that user `followerId` begins following user `followeeId` in the current working state.
- `void unfollow(int followerId, int followeeId)` Records that user `followerId` stops following user `followeeId` in the current working state.

- `int createSnapshot()` Captures the current state of all follow relationships and returns a unique snapshot identifier. The first snapshot has ID `0`, and subsequent snapshots increment by `1`.

- `boolean isFollowing(int followerId, int followeeId, int snapId)` Returns `true` if user `followerId` was following user `followeeId` at the time snapshot `snapId` was created; otherwise returns `false`.

**Note:** Your solution is expected to handle historical queries and data efficiently, even when thousands of snapshots have been created.

**Constraints:**
- 1 ≤ `followerId`, `followeeId`, `userId` ≤ 10<sup>5</sup>
- 0 ≤ `snapId` < 10<sup>5</sup>
- At most 10<sup>5</sup> calls will be made in total to all operations.

**Example**

> **Input:**
> ["SocialNetwork", "follow", "follow", "createSnapshot", "unfollow", "isFollowing", "isFollowing", "isFollowing"]
> [[], [1, 2], [2, 1], [], [1, 2], [1, 2, 0], [2, 1, 0], [1, 2, 1]]
>
> **Output:**
> [null, null, null, 0, null, true, true, false]
>
> **Explanation:** 
> - `SocialNetwork sn = new SocialNetwork();`
> - `sn.follow(1, 2);` // User 1 follows User 2.
> - `sn.follow(2, 1);` // User 2 follows User 1.
> - `sn.createSnapshot();` // Returns 0. This snapshot captures the mutual follow state.
> - `sn.unfollow(1, 2);` // User 1 unfollows User 2.
> - `sn.isFollowing(1, 2, 0);` // Returns true. Since the unfollow happened after snapshot 0, User 1 was still following User 2 at that time.
> - `sn.isFollowing(2, 1, 0);` // Returns true. 
> - `sn.isFollowing(1, 2, 1);` // Returns false.

## Signature

```java
public void follow(int followerId, int followeeId)
public void unfollow(int followerId, int followeeId)
public int createSnapshot()
public boolean isFollowing(int followerId, int followeeId, int snapId)
```

## Test cases

**Case 1**

```
# SocialNetwork
Expected: null
# follow
Input:    followerId = 1
Input:    followeeId = 2
Expected: null
# follow
Input:    followerId = 2
Input:    followeeId = 1
Expected: null
# createSnapshot
Expected: 0
# unfollow
Input:    followerId = 1
Input:    followeeId = 2
Expected: null
# isFollowing
Input:    followerId = 1
Input:    followeeId = 2
Input:    snapId = 0
Expected: true
# isFollowing
Input:    followerId = 2
Input:    followeeId = 1
Input:    snapId = 0
Expected: true
# isFollowing
Input:    followerId = 1
Input:    followeeId = 2
Input:    snapId = 1
Expected: false
```

**Case 2**

```
# SocialNetwork
Expected: null
# follow
Input:    followerId = 3
Input:    followeeId = 4
Expected: null
# createSnapshot
Expected: 0
# unfollow
Input:    followerId = 3
Input:    followeeId = 4
Expected: null
# createSnapshot
Expected: 1
# isFollowing
Input:    followerId = 3
Input:    followeeId = 4
Input:    snapId = 0
Expected: true
# isFollowing
Input:    followerId = 3
Input:    followeeId = 4
Input:    snapId = 1
Expected: false
```

**Case 3**

```
# SocialNetwork
Expected: null
# unfollow
Input:    followerId = 5
Input:    followeeId = 6
Expected: null
# createSnapshot
Expected: 0
# isFollowing
Input:    followerId = 5
Input:    followeeId = 6
Input:    snapId = 0
Expected: false
# isFollowing
Input:    followerId = 7
Input:    followeeId = 8
Input:    snapId = 0
Expected: false
```

**Case 4**

```
# SocialNetwork
Expected: null
# follow
Input:    followerId = 1
Input:    followeeId = 2
Expected: null
# unfollow
Input:    followerId = 1
Input:    followeeId = 2
Expected: null
# follow
Input:    followerId = 1
Input:    followeeId = 2
Expected: null
# unfollow
Input:    followerId = 1
Input:    followeeId = 2
Expected: null
# createSnapshot
Expected: 0
# follow
Input:    followerId = 1
Input:    followeeId = 2
Expected: null
# unfollow
Input:    followerId = 1
Input:    followeeId = 2
Expected: null
# follow
Input:    followerId = 1
Input:    followeeId = 2
Expected: null
# createSnapshot
Expected: 1
# isFollowing
Input:    followerId = 1
Input:    followeeId = 2
Input:    snapId = 0
Expected: false
# isFollowing
Input:    followerId = 1
Input:    followeeId = 2
Input:    snapId = 1
Expected: true
```

**Case 5**

```
# SocialNetwork
Expected: null
# follow
Input:    followerId = 1
Input:    followeeId = 2
Expected: null
# follow
Input:    followerId = 2
Input:    followeeId = 3
Expected: null
# createSnapshot
Expected: 0
# unfollow
Input:    followerId = 2
Input:    followeeId = 3
Expected: null
# follow
Input:    followerId = 3
Input:    followeeId = 1
Expected: null
# createSnapshot
Expected: 1
# unfollow
Input:    followerId = 1
Input:    followeeId = 2
Expected: null
# follow
Input:    followerId = 2
Input:    followeeId = 3
Expected: null
# createSnapshot
Expected: 2
# isFollowing
Input:    followerId = 1
Input:    followeeId = 2
Input:    snapId = 0
Expected: true
# isFollowing
Input:    followerId = 2
Input:    followeeId = 3
Input:    snapId = 0
Expected: true
# isFollowing
Input:    followerId = 3
Input:    followeeId = 1
Input:    snapId = 0
Expected: false
# isFollowing
Input:    followerId = 1
Input:    followeeId = 2
Input:    snapId = 1
Expected: true
# isFollowing
Input:    followerId = 2
Input:    followeeId = 3
Input:    snapId = 1
Expected: false
# isFollowing
Input:    followerId = 3
Input:    followeeId = 1
Input:    snapId = 1
Expected: true
# isFollowing
Input:    followerId = 1
Input:    followeeId = 2
Input:    snapId = 2
Expected: false
# isFollowing
Input:    followerId = 2
Input:    followeeId = 3
Input:    snapId = 2
Expected: true
# isFollowing
Input:    followerId = 3
Input:    followeeId = 1
Input:    snapId = 2
Expected: true
```
