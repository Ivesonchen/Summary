# Flatten 2D Array With Remove

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | MEDIUM |
| Topics | DESIGN, ARRAY |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68dd920dfb98b196fa540557/practice?questionId=68dd9212fb98b196fa540558 |

## Problem

*(This question is a variation of the LeetCode question [251. Flatten 2D Vector](https://leetcode.com/problems/flatten-2d-vector/). If you haven't completed that question yet, it is recommended to solve it first.)*

Design an iterator to flatten a 2D vector so that all its integers can be accessed sequentially, row by row. In addition to standard iteration, the iterator must support **removing the last returned element** and provide access to the snapshot of the current vector state after any number of removals.

Implement the `Vector2D` class:

* `Vector2D(List<List<Integer>> vec2d)`
  Initializes the iterator with a 2D vector `vec2d`.

* `int next()`
  Returns the next integer in the flattened sequence. 

* `boolean hasNext()`
  Returns `true` if there is at least one more integer left to return, otherwise `false`.

* `void remove()`
  Removes the last element returned by `next()` from the underlying 2D vector. 

* `List<List<Integer>> getVectorSnapshot()`
Returns a **snapshot** of the current internal 2D vector, accurately reflecting all previous `remove()` operations up to this moment. Both the outer list and each nested list should maintain their original order, but any elements deleted by `remove()` are omitted.

**Constraints:**

* `$$1$$` ≤ total number of integers ≤ `$$1000$$`
* `$$0$$` ≤ `vec2d.size()` ≤ `$$1,000$$`
* `$$0$$` ≤ `vec2d[i].size()` ≤ `$$1,000$$`
* All integers in `vec2d` are in the range of a 32-bit signed integer.

**Example:**

> **Input:**
> ["Vector2D", "hasNext", "next", "hasNext", "next", "remove", "getVectorSnapshot", "hasNext", "next", "hasNext", "next", "hasNext"]
> [[[[1, 2], [3, 4]]], [], [], [], [], [], [], [], [], [], [], []]
>
> **Output:**
> [null, true, 1, true, 2, null, [[1], [3, 4]], true, 3, true, 4, false]
>
> **Explanation:**
>
> * `Vector2D it = new Vector2D([[1, 2], [3, 4]]);`
> * `it.hasNext();`         // Returns true. 
> * `it.next();`            // Returns 1. 
> * `it.hasNext();`         // Returns true. 
> * `it.next();`            // Returns 2. 
> * `it.remove();`          // Removes 2 from the current state.
> * `it.getVectorSnapshot();` // Returns [[1], [3, 4]]. The vector now excludes the removed element.
> * `it.hasNext();`         // Returns true. 
> * `it.next();`            // Returns 3.
> * `it.hasNext();`         // Returns true.
> * `it.next();`            // Returns 4.
> * `it.hasNext();`         // Returns false.

## Signature

```java
public int next()
public boolean hasNext()
public void remove()
public List<List<Integer>> getVectorSnapshot()
```

## Test cases

**Case 1**

```
# Vector2D
Input:    arg0 = [[1, 2], [3, 4]]
Expected: null
# hasNext
Expected: true
# next
Expected: 1
# hasNext
Expected: true
# next
Expected: 2
# remove
Expected: null
# getVectorSnapshot
Expected: [[1], [3, 4]]
# hasNext
Expected: true
# next
Expected: 3
# hasNext
Expected: true
# next
Expected: 4
# hasNext
Expected: false
```

**Case 2**

```
# Vector2D
Input:    arg0 = [[1, 2], [3]]
Expected: null
# hasNext
Expected: true
# next
Expected: 1
# hasNext
Expected: true
# next
Expected: 2
# hasNext
Expected: true
# next
Expected: 3
# hasNext
Expected: false
```

**Case 3**

```
# Vector2D
Input:    arg0 = [[], [1, 2, 3], [], [4, 5], [], [6]]
Expected: null
# hasNext
Expected: true
# next
Expected: 1
# hasNext
Expected: true
# next
Expected: 2
# remove
Expected: null
# getVectorSnapshot
Expected: [[], [1, 3], [], [4, 5], [], [6]]
# hasNext
Expected: true
# next
Expected: 3
# hasNext
Expected: true
# next
Expected: 4
# hasNext
Expected: true
# next
Expected: 5
# remove
Expected: null
# getVectorSnapshot
Expected: [[], [1, 3], [], [4], [], [6]]
# hasNext
Expected: true
# next
Expected: 6
# hasNext
Expected: false
```

**Case 4**

```
# Vector2D
Input:    arg0 = [[7]]
Expected: null
# hasNext
Expected: true
# next
Expected: 7
# remove
Expected: null
# getVectorSnapshot
Expected: [[]]
# hasNext
Expected: false
```
