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
