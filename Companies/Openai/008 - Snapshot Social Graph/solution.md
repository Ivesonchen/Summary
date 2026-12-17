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

## 推荐算法

**按有向关注关系存变更历史，二分查找快照时的状态**

快照只需要区分前后两次拍照间的最终状态，不需要复制整张关系图。同一对用户在一个版本内反复修改，只保留最后一次。查历史时，没有更晚的修改就沿用最近的旧状态。按示例，查询待生成的编号会读到工作中的状态。

设一条关系有 h 次版本记录，全部关系共 H 条记录。关注、取消平均摊还时间 O(1)，创建快照时间 O(1)，查询平均时间 O(log(h+2))，总空间 O(H)。

## 伪代码

```text
按「关注者，被关注者」的有序对建索引，待生成编号从 0 开始
关注记为真，取消记为假，为该有序对找到版本列表和对应的状态列表
    若最后一条已是待生成编号，只覆盖其状态
    否则追加当前编号及状态
创建快照时返回当前编号，再把待生成编号加 1
查询时二分查找不大于指定编号的最右版本
    没有该关系或找不到版本则返回假，否则返回同一位置的状态
```

## Solution

```java
import java.util.*;

public class SocialNetwork {
    // Each directed edge is encoded as "followerId,followeeId".
    private Map<String, List<Integer>> edgeSnaps;
    private Map<String, List<Boolean>> edgeVals;
    private int nextSnapId;

    public SocialNetwork() {
            edgeSnaps = new HashMap<>();
            edgeVals = new HashMap<>();
            nextSnapId = 0;
        }

    public void follow(int followerId, int followeeId) {
        recordChange(followerId, followeeId, true);
    }

    public void unfollow(int followerId, int followeeId) {
        recordChange(followerId, followeeId, false);
    }

    public int createSnapshot() {
        int snapId = nextSnapId;
        nextSnapId = nextSnapId + 1;
        return snapId;
    }

    public boolean isFollowing(int followerId, int followeeId, int snapId) {
        String key = edgeKey(followerId, followeeId);

        if (!edgeSnaps.containsKey(key)) {
            return false;
        }

        List<Integer> snaps = edgeSnaps.get(key);

        // Binary search for the rightmost version
        int lo = 0;
        int hi = snaps.size() - 1;
        int found = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (snaps.get(mid) <= snapId) {
                found = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        if (found == -1) {
            return false;
        }
        List<Boolean> vals = edgeVals.get(key);
        return vals.get(found);
    }

    private String edgeKey(int followerId, int followeeId) {
        return followerId + "," + followeeId;
    }

    private void recordChange(int followerId, int followeeId, boolean isFollowing) {
        String key = edgeKey(followerId, followeeId);

        if (!edgeSnaps.containsKey(key)) {
            edgeSnaps.put(key, new ArrayList<>());
            edgeVals.put(key, new ArrayList<>());
        }

        List<Integer> snaps = edgeSnaps.get(key);
        List<Boolean> vals = edgeVals.get(key);

        // If the last recorded change is already in the current working version,
        // overwrite it so only the final state within this version is kept.
        if (!snaps.isEmpty() && snaps.get(snaps.size() - 1) == nextSnapId) {
            vals.set(vals.size() - 1, isFollowing);
        } else {
            snaps.add(nextSnapId);
            vals.add(isFollowing);
        }

    }
}
```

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
