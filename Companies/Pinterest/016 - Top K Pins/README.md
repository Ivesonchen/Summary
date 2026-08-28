# Top K Pins

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | MEDIUM |
| Topics | HEAP, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/681d0fb5cc14e2629f006010/practice?questionId=681d10c6cc14e2629f006012 |

## Problem

Design a system to manage a collection of pins, where each pin has an ID, score, and a type. The system should allow adding new pins and retrieving the top `k` highest‑scoring pin IDs of a specified type. 

Implement the `PinSystem` class:

- `PinSystem()` Initializes an empty pin system

- `boolean addPin(int id, double score, String type)` Inserts a new pin with the given `id`, `score`, and `type`, returns `true` if the added pin does not contain a duplicate ID.

* `List<Integer> getTopK(String type, int k)` Retrieves the IDs of the top `k` highest‑scoring pins of the specified `type`, ranking from highest to lowest score.

**Example**

> **Input:**
> \["PinSystem", "addPin", "addPin", "addPin", "addPin", "addPin", "addPin", "getTopK", "getTopK", "addPin", "addPin", "getTopK", "getTopK"]
> \[\[], \[0, 0.7, "Static"], \[1, 0.5, "Idea"], \[2, 0.2, "Static"], \[3, 0.8, "Idea"], \[4, 0.1, "Idea"], \[5, 0.9, "Static"], \["Static", 3], \["Idea", 3], \[3, 0.8, "Idea"], \[3, 0.8, "Idea"], ["Idea", 2], ["Drawing", 2]]
>
> **Output:**
>[null, true, true, true, true, true, true, [5, 0, 2], [3, 1, 4], false, false, [3, 1], []]
>
> **Explanation:**
>
> * `PinSystem system = new PinSystem();` 
> * `system.addPin(0, 0.7, "Static");` // Returns true,  Adds a new pin {id = 0, score = 0.7, type = "Static"}.
> * `system.addPin(1, 0.5, "Idea");` // Returns true
> * `system.addPin(2, 0.2, "Static");` // Returns true
> * `system.addPin(3, 0.8, "Idea");` // Returns true
> * `system.addPin(4, 0.1, "Idea");` // Returns true
> * `system.addPin(5, 0.9, "Static");`// Returns true
> * `system.getTopK("Static", 3);` // Returns [5, 0, 2] by polling top 3 in descending score.
> * `system.getTopK("Idea", 3);`  // Returns [3, 1, 4].
> * `system.addPin(3, 0.8, "Idea");` // Returns false, fail to add duplicate pin
> * `system.addPin(3, 0.8, "Idea");`   // Returns false
> * `system.getTopK("Idea", 2);` // Returns [3, 1].
> * `system.getTopK("Drawing",2);` // Returns [], as type "Drawing" doesn't exist.

## Signature

```java
public boolean addPin(int id, double score, String type)
public List<Integer> getTopK(String type, int k)
```

## Test cases

**Case 1**

```
# PinSystem
Expected: null
# addPin
Input:    id = 0
Input:    score = 0.7
Input:    type = "Static"
Expected: true
# addPin
Input:    id = 1
Input:    score = 0.5
Input:    type = "Idea"
Expected: true
# addPin
Input:    id = 2
Input:    score = 0.2
Input:    type = "Static"
Expected: true
# addPin
Input:    id = 3
Input:    score = 0.8
Input:    type = "Idea"
Expected: true
# addPin
Input:    id = 4
Input:    score = 0.1
Input:    type = "Idea"
Expected: true
# addPin
Input:    id = 5
Input:    score = 0.9
Input:    type = "Static"
Expected: true
# getTopK
Input:    type = "Static"
Input:    k = 3
Expected: [5, 0, 2]
# getTopK
Input:    type = "Idea"
Input:    k = 3
Expected: [3, 1, 4]
# addPin
Input:    id = 3
Input:    score = 0.8
Input:    type = "Idea"
Expected: false
# addPin
Input:    id = 3
Input:    score = 0.8
Input:    type = "Idea"
Expected: false
# getTopK
Input:    type = "Idea"
Input:    k = 2
Expected: [3, 1]
# getTopK
Input:    type = "Drawing"
Input:    k = 2
Expected: []
```

**Case 2**

```
# PinSystem
Expected: null
# addPin
Input:    id = 1
Input:    score = 0.5
Input:    type = "Video"
Expected: true
# getTopK
Input:    type = "Photo"
Input:    k = 1
Expected: []
```

**Case 3**

```
# PinSystem
Expected: null
# addPin
Input:    id = 10
Input:    score = 1
Input:    type = "GIF"
Expected: true
# addPin
Input:    id = 11
Input:    score = 0.9
Input:    type = "GIF"
Expected: true
# getTopK
Input:    type = "GIF"
Input:    k = 5
Expected: [10, 11]
```

**Case 4**

```
# PinSystem
Expected: null
# addPin
Input:    id = 20
Input:    score = 0.5
Input:    type = "Photo"
Expected: true
# addPin
Input:    id = 21
Input:    score = 0.5
Input:    type = "Photo"
Expected: true
# addPin
Input:    id = 22
Input:    score = 0.5
Input:    type = "Video"
Expected: true
# addPin
Input:    id = 23
Input:    score = 0.5
Input:    type = "Video"
Expected: true
# addPin
Input:    id = 24
Input:    score = 0.51
Input:    type = "Photo"
Expected: true
# addPin
Input:    id = 25
Input:    score = 0.49
Input:    type = "Photo"
Expected: true
# addPin
Input:    id = 26
Input:    score = 0.51
Input:    type = "Video"
Expected: true
# addPin
Input:    id = 27
Input:    score = 0.49
Input:    type = "Video"
Expected: true
# addPin
Input:    id = 28
Input:    score = 0.5
Input:    type = "Photo"
Expected: true
# addPin
Input:    id = 29
Input:    score = 0.5
Input:    type = "Video"
Expected: true
# getTopK
Input:    type = "Photo"
Input:    k = 4
Expected: [24, 20, 21, 28]
# getTopK
Input:    type = "Photo"
Input:    k = 5
Expected: [24, 20, 21, 28, 25]
# getTopK
Input:    type = "Video"
Input:    k = 4
Expected: [26, 22, 23, 29]
```

**Case 5**

```
# PinSystem
Expected: null
# addPin
Input:    id = 30
Input:    score = 0.8
Input:    type = "Tutorial"
Expected: true
# addPin
Input:    id = 31
Input:    score = 0.7
Input:    type = "Tutorial"
Expected: true
# addPin
Input:    id = 32
Input:    score = 0.9
Input:    type = "Tutorial"
Expected: true
# getTopK
Input:    type = "Tutorial"
Input:    k = 2
Expected: [32, 30]
# addPin
Input:    id = 33
Input:    score = 0.85
Input:    type = "DIY"
Expected: true
# addPin
Input:    id = 34
Input:    score = 0.95
Input:    type = "DIY"
Expected: true
# getTopK
Input:    type = "DIY"
Input:    k = 2
Expected: [34, 33]
# addPin
Input:    id = 35
Input:    score = 0.75
Input:    type = "Tutorial"
Expected: true
# addPin
Input:    id = 36
Input:    score = 0.95
Input:    type = "Tutorial"
Expected: true
# getTopK
Input:    type = "Tutorial"
Input:    k = 4
Expected: [36, 32, 30, 35]
# addPin
Input:    id = 32
Input:    score = 1
Input:    type = "DIY"
Expected: false
# addPin
Input:    id = 37
Input:    score = 1
Input:    type = "Tutorial"
Expected: true
# addPin
Input:    id = 38
Input:    score = 0
Input:    type = "Tutorial"
Expected: true
# addPin
Input:    id = 39
Input:    score = 0.85
Input:    type = "Tutorial"
Expected: true
# getTopK
Input:    type = "Tutorial"
Input:    k = 5
Expected: [37, 36, 32, 39, 30]
# getTopK
Input:    type = "Tutorial"
Input:    k = 2
Expected: [37, 36]
# getTopK
Input:    type = "Tutorial"
Input:    k = 7
Expected: [37, 36, 32, 39, 30, 35, 31]
```
