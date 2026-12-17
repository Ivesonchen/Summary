# Escape Room

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | HARD |
| Topics | HEAP |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/681bc4c3a73bd75b806cb98f/practice?questionId=681bc967a73bd75b806cb994 |

## Problem

You are building a real-time leaderboard for an Escape Room Center that has `$$n$$` sequential rooms labeled `$$0$$` to `$$n - 1$$`. When the game begins, each of `$$m$$` participants starts in room 0 and can only move to the next room after solving its puzzle. Even if several players occupy the same room, they all solve independently at their own pace.

Your leaderboard needs to track players' progress and support fast queries about room populations and top performers. In particular, whenever a player advances to the next room.

Implement the `EscapeRoom` class:

* `EscapeRoom(int numRooms, int maxParticipants)`
  Initialize the game with `numRooms` rooms and capacity for `maxParticipants` players.

* `void registerParticipant(String participantId)`
  Register a new participant in room 0.

* `boolean increment(String participantId)`
  Advance `participantId` player from their current room to the next room. Return `false` if the ID doesn't exist or is already in the last room. Otherwise, return `true`.

* `int countParticipantsInRoom(int room)`
Return the number of players currently in `room`. If `room` is invalid (less than 0 or ≥ numRooms), it returns 0.

* `String[] getTopParticipants(int k)`
Return up to `k` participant IDs who have made the most progress in the game. If multiple participants are in the same room, prioritize those who entered the room earlier. If `k` exceeds the total number of registered participants, only the available IDs are returned.

**Constraints:**

* `$$1$$` ≤ `numRooms` ≤ `$$10⁴$$`
* `$$0$$` ≤ `maxParticipants` ≤ `$$10⁵$$`
* Total number of method calls ≤ `$$10⁵$$`

**Example**
> **Input:**
> ["EscapeRoom", "registerParticipant", "registerParticipant", "registerParticipant", "registerParticipant", "increment", "increment", "increment", "increment", "increment", "countParticipantsInRoom", "countParticipantsInRoom", "countParticipantsInRoom", "countParticipantsInRoom", "getTopParticipants"]
> [[4, 4], ["P0"], ["P1"], ["P2"], ["P3"], ["P2"], ["P2"], ["P2"], ["P0"], ["P3"], [0], [1], [2], [3], [2]]
>
> **Output:**
> [null, null, null, null, null, true, true, true, true, true, 1, 2, 0, 1, ["P2", "P0"]]
>
> **Explanation:**
> Initial state:
> <img src="https://res.cloudinary.com/algro/image/upload/v1748051837/production/post/681bc4c3a73bd75b806cb98f/usjazifihnmi5camtxv4.png" alt="" height="50" width="500" />
>
>  final state:
> <img src="https://res.cloudinary.com/algro/image/upload/v1748051912/production/post/681bc4c3a73bd75b806cb98f/dmtrvprbpnjonaqkfpwm.png" alt="" height="50" width="500" />
>
> * `EscapeRoom room = new EscapeRoom(4, 4);` // Create 4-room game with maximum of 4 participants.
> * `room.registerParticipant("P0");` // register participant P0
> * `room.registerParticipant("P1");`
> * `room.registerParticipant("P2");`
> * `room.registerParticipant("P3");`
> * `room.increment("P2");` // Returns true. "P2" → room 1
> * `room.increment("P2");` // Returns true. "P2" → room 2
> * `room.increment("P2");` // Returns true. "P2" → room 3
> * `room.increment("P0");` // Returns true. "P0" → room 1
> * `room.increment("P3");` // Returns true. "P3" → room 1
> * `room.countParticipantsInRoom(0);` // Returns 1. Only "P1" is in room 0.
> * `room.countParticipantsInRoom(1);` // Returns 2. "P0" and  "P3" are in room 1.
> * `room.countParticipantsInRoom(2);` // Returns 0.
> * `room.countParticipantsInRoom(3);` // Returns 1. Only "P2" is in room 3.
> * `room.getTopParticipants(2);` // Returns ["P2", "P0"], as "P2" (in room 3) made most progress in the game. "P0" and "P3" are both in room 1, and "P0" is prioritized because it entered the room earlier.

## 推荐算法

**按房间和进入次序维护排行榜，用最新状态识别过期堆项**

房间号越大进度越高，同房间则先进入者在前。前进时插入一条带新序号的记录，旧记录暂留堆中。查榜时和当前状态比对，就能跳过过期项且不重复计人。每个房间另存人数，查询无需遍历榜单。

设房间数 R，已注册人数 n，堆中有 H 项，本次取 r=min(k,n) 人并丢弃 s 个旧项。初始化时间 O(R)，注册、前进平均时间 O(log(H+2))，查人数时间 O(1)，查榜平均时间 O(1+(r+s) log(H+2))，总空间 O(R+n+H)，查榜临时空间 O(r)。

## 伪代码

```text
初始化各房间人数、玩家状态表和排名堆，进入序号从 0 开始递增
注册时若满员或编号重复就忽略；否则记入 0 号房，人数加 1，登记新序号并入堆
前进时若玩家不存在或已在末房，返回假
    原房人数减 1，新房人数加 1，更新房号与进入序号，把新记录入堆并返回真
查人数时，房号越界返回 0，否则直接读该房人数
查前 k 名时，按房号降序、进入序号升序逐条出堆，最多取已注册人数
    房号或序号已不符就丢弃；否则记下编号，暂存这条有效记录
将暂存记录全部放回堆，返回按排名排列的编号数组
```

## Solution

```java
import java.util.*;
import java.math.*;

class Entry {
    final String id;
    final int room;
    final long ts;

    Entry(String id, int room, long ts) {
        this.id = id;
        this.room = room;
        this.ts = ts;
    }
}
class PlayerState {
    int room;
    long ts;

    PlayerState(int room, long ts) {
        this.room = room;
        this.ts = ts;
    }
}
public class EscapeRoom {

    private final int numRooms;
    private final int capacity;
    private final int[] roomCount;
    private long timestamp = 0;

    private final Map<String, PlayerState> state = new HashMap<>();
    // Max heap ordered by: highest room -> earliest timestamp -> player ID
    private final PriorityQueue<Entry> heap = new PriorityQueue<>(
        (a, b) -> {
            if (a.room != b.room) {
                return Integer.compare(b.room, a.room);
            }
            if (a.ts != b.ts) {
                return Long.compare(a.ts, b.ts);
            }
            return a.id.compareTo(b.id);
        }
    );

    public EscapeRoom(int numRooms, int maxParticipants) {
        this.numRooms = numRooms;
        this.capacity = maxParticipants;
        this.roomCount = new int[numRooms];
    }

    public void registerParticipant(String participantId) {
        if (state.size() >= capacity || state.containsKey(participantId)) {
            return;
        }

        long ts = timestamp++;
        state.put(participantId, new PlayerState(0, ts));
        heap.offer(new Entry(participantId, 0, ts));
        roomCount[0]++;
    }

    // Advances player to next room, maintaining counts and timestamps
    public boolean increment(String participantId) {
        PlayerState ps = state.get(participantId);
        if (ps == null || ps.room == numRooms - 1) {
            return false;
        }

        roomCount[ps.room]--;
        int newRoom = ps.room + 1;
        long newTs = timestamp++;
        ps.room = newRoom;
        ps.ts = newTs;
        heap.offer(new Entry(participantId, newRoom, newTs));
        roomCount[newRoom]++;
        return true;
    }

    public int countParticipantsInRoom(int room) {
        if (room < 0 || room >= numRooms) {
            return 0;
        }
        return roomCount[room];
    }

    public String[] getTopParticipants(int k) {
        int total = state.size();
        int take = Math.min(k, total);
        String[] result = new String[take];
        List<Entry> buffer = new ArrayList<>();

        int idx = 0;
        // Skip stale entries (where player has moved to a different room/time)
        while (idx < take && !heap.isEmpty()) {
            Entry e = heap.poll();
            PlayerState ps = state.get(e.id);
            if (ps.room == e.room && ps.ts == e.ts) {
                result[idx++] = e.id;
                buffer.add(e);
            }
        }
        // push valid entries back
        for (Entry e : buffer) {
            heap.offer(e);
        }
        return result;
    }
}
```

## Signature

```java
public void registerParticipant(String participantId)
public boolean increment(String participantId)
public int countParticipantsInRoom(int room)
public String[] getTopParticipants(int k)
```

## Test cases

**Case 1**

```
# EscapeRoom
Input:    arg0 = 4
Input:    arg1 = 4
Expected: null
# registerParticipant
Input:    participantId = "P0"
Expected: null
# registerParticipant
Input:    participantId = "P1"
Expected: null
# registerParticipant
Input:    participantId = "P2"
Expected: null
# registerParticipant
Input:    participantId = "P3"
Expected: null
# increment
Input:    participantId = "P2"
Expected: true
# increment
Input:    participantId = "P2"
Expected: true
# increment
Input:    participantId = "P2"
Expected: true
# increment
Input:    participantId = "P0"
Expected: true
# increment
Input:    participantId = "P3"
Expected: true
# countParticipantsInRoom
Input:    room = 0
Expected: 1
# countParticipantsInRoom
Input:    room = 1
Expected: 2
# countParticipantsInRoom
Input:    room = 2
Expected: 0
# countParticipantsInRoom
Input:    room = 3
Expected: 1
# getTopParticipants
Input:    k = 2
Expected: ["P2", "P0"]
```

**Case 2**

```
# EscapeRoom
Input:    arg0 = 3
Input:    arg1 = 5
Expected: null
# countParticipantsInRoom
Input:    room = 0
Expected: 0
# getTopParticipants
Input:    k = 1
Expected: []
```

**Case 3**

```
# EscapeRoom
Input:    arg0 = 5
Input:    arg1 = 16
Expected: null
# registerParticipant
Input:    participantId = "Alice"
Expected: null
# registerParticipant
Input:    participantId = "Bob"
Expected: null
# registerParticipant
Input:    participantId = "Charlie"
Expected: null
# increment
Input:    participantId = "Alice"
Expected: true
# increment
Input:    participantId = "Bob"
Expected: true
# countParticipantsInRoom
Input:    room = 1
Expected: 2
# getTopParticipants
Input:    k = 3
Expected: ["Alice", "Bob", "Charlie"]
# registerParticipant
Input:    participantId = "David"
Expected: null
# registerParticipant
Input:    participantId = "Eve"
Expected: null
# increment
Input:    participantId = "Alice"
Expected: true
# increment
Input:    participantId = "Charlie"
Expected: true
# countParticipantsInRoom
Input:    room = 0
Expected: 2
# increment
Input:    participantId = "Bob"
Expected: true
# increment
Input:    participantId = "Alice"
Expected: true
# getTopParticipants
Input:    k = 4
Expected: ["Alice", "Bob", "Charlie", "David"]
# increment
Input:    participantId = "David"
Expected: true
# increment
Input:    participantId = "Eve"
Expected: true
# increment
Input:    participantId = "Charlie"
Expected: true
# countParticipantsInRoom
Input:    room = 0
Expected: 0
# countParticipantsInRoom
Input:    room = 1
Expected: 2
# countParticipantsInRoom
Input:    room = 2
Expected: 2
# countParticipantsInRoom
Input:    room = 3
Expected: 1
# countParticipantsInRoom
Input:    room = 4
Expected: 0
# getTopParticipants
Input:    k = 5
Expected: ["Alice", "Bob", "Charlie", "David", "Eve"]
```

**Case 4**

```
# EscapeRoom
Input:    arg0 = 4
Input:    arg1 = 4
Expected: null
# registerParticipant
Input:    participantId = "Player1"
Expected: null
# registerParticipant
Input:    participantId = "Player2"
Expected: null
# registerParticipant
Input:    participantId = "Player3"
Expected: null
# increment
Input:    participantId = "Player1"
Expected: true
# increment
Input:    participantId = "Player2"
Expected: true
# increment
Input:    participantId = "Player3"
Expected: true
# getTopParticipants
Input:    k = 3
Expected: ["Player1", "Player2", "Player3"]
# increment
Input:    participantId = "Player2"
Expected: true
# increment
Input:    participantId = "Player2"
Expected: true
# getTopParticipants
Input:    k = 3
Expected: ["Player2", "Player1", "Player3"]
# increment
Input:    participantId = "Player3"
Expected: true
# countParticipantsInRoom
Input:    room = 2
Expected: 1
# getTopParticipants
Input:    k = 3
Expected: ["Player2", "Player3", "Player1"]
```

**Case 5**

```
# EscapeRoom
Input:    arg0 = 2
Input:    arg1 = 3
Expected: null
# registerParticipant
Input:    participantId = "Edge1"
Expected: null
# registerParticipant
Input:    participantId = "Edge2"
Expected: null
# countParticipantsInRoom
Input:    room = -1
Expected: 0
# countParticipantsInRoom
Input:    room = 5
Expected: 0
# increment
Input:    participantId = "Edge1"
Expected: true
# increment
Input:    participantId = "Edge1"
Expected: false
# increment
Input:    participantId = "Edge1"
Expected: false
# getTopParticipants
Input:    k = 5
Expected: ["Edge1", "Edge2"]
# increment
Input:    participantId = "NonExistent"
Expected: false
```
