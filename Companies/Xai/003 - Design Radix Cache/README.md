# Design Radix Cache

| Field | Value |
| --- | --- |
| Company | Xai |
| Difficulty | HARD |
| Topics | TRIE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/xai/coding-questions/695d647b68e2c0dd046c4af1/practice?questionId=695d73139c1c1f40daea737f |

## Problem

A [radix tree](https://en.wikipedia.org/wiki/Radix_tree) is a compact data structure built on top of a compressed prefix tree, designed for efficient storage and retrieval of integer sequences with shared prefixes. By merging common prefixes into shared nodes, it reduces memory usage while supporting fast exact sequence lookups.

Design a data structure called `RadixCache` to store and query sequences of integers using a radix tree. In this structure, common prefixes among inserted sequences are merged and stored as compressed nodes, enabling efficient storage and search even when the cache contains a large number of sequences with shared prefixes.

Implement the `RadixCache` class:

* `RadixCache()`
  Initializes an empty radix cache.

* `void insert(List<Integer> sequence)`
  Inserts the sequence `sequence` into the cache.
* `boolean exists(List<Integer> sequence)`
  Returns `true` if and only if the **exact** sequence `sequence` was previously inserted; otherwise, returns `false`. 
  - Only the full sequence matches are valid; a prefix of an inserted sequence does **not** count as existing.

**Constraints:**

* All values in `sequence` are integers.
* 1 ≤ `sequence.length` ≤ 10⁴
* The total number of inserted sequences is less than 10⁵.
* The sum of lengths of all inserted sequences is less than 10⁶.
* Inserting the same sequence multiple times does not affect the result.

**Example:**
> **Input:**
> ["RadixCache", "insert", "insert", "insert", "exists", "exists", "exists", "exists", "exists"]
> [[], [1, 2, 3], [1, 2, 4], [5, 6], [1, 2, 3], [1, 2, 4], [5, 6], [1, 2], [1, 2, 5]]
>
> **Output:**
> [null, null, null, null, true, true, true, false, false]
>
> **Explanation:**
>
> * `RadixCache cache = new RadixCache();`
> * `cache.insert([1, 2, 3]);` 
> * `cache.insert([1, 2, 4]);` 
> * `cache.insert([5, 6]);` 
> * `cache.exists([1, 2, 3]);` // Returns true. 
> * `cache.exists([1, 2, 4]);` // Returns true. 
> * `cache.exists([5, 6]);` // Returns true. 
> * `cache.exists([1, 2]);` // Returns false. [1, 2] is only a prefix, not a fully inserted sequence.
> * `cache.exists([1, 2, 5]);` // Returns false. 
>
>```
>Root
>├── [1, 2] → Compressed Prefix
>│   ├── [3] → Leaf
>│   └── [4] → Leaf
>└── [5, 6] → Leaf
>```

## Signature

```java
public void insert(List<Integer> sequence)
public boolean exists(List<Integer> sequence)
```

## Test cases

**Case 1**

```
# RadixCache
Expected: null
# insert
Input:    sequence = [1, 2, 3]
Expected: null
# insert
Input:    sequence = [1, 2, 4]
Expected: null
# insert
Input:    sequence = [5, 6]
Expected: null
# exists
Input:    sequence = [1, 2, 3]
Expected: true
# exists
Input:    sequence = [1, 2, 4]
Expected: true
# exists
Input:    sequence = [5, 6]
Expected: true
# exists
Input:    sequence = [1, 2]
Expected: false
# exists
Input:    sequence = [1, 2, 5]
Expected: false
```

**Case 2**

```
# RadixCache
Expected: null
# insert
Input:    sequence = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
Expected: null
# insert
Input:    sequence = [1, 2, 3, 4, 5, 6, 7, 8, 9, 11]
Expected: null
# insert
Input:    sequence = [1, 2, 3, 4, 5, 6, 7, 8, 12]
Expected: null
# insert
Input:    sequence = [1, 2, 3, 4, 5, 6, 13]
Expected: null
# insert
Input:    sequence = [1, 2, 3, 4, 14]
Expected: null
# insert
Input:    sequence = [1, 2, 15]
Expected: null
# exists
Input:    sequence = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
Expected: true
# exists
Input:    sequence = [1, 2, 3, 4, 5, 6, 7, 8, 9]
Expected: false
# exists
Input:    sequence = [1, 2, 15]
Expected: true
# exists
Input:    sequence = [1, 2, 3, 4, 5, 6, 13]
Expected: true
# exists
Input:    sequence = [1, 2, 3, 4]
Expected: false
```

**Case 3**

```
# RadixCache
Expected: null
# insert
Input:    sequence = [1, 2, 3]
Expected: null
# insert
Input:    sequence = [1, 2, 3]
Expected: null
# insert
Input:    sequence = [1, 2, 3]
Expected: null
# exists
Input:    sequence = [1, 2, 3]
Expected: true
# insert
Input:    sequence = [5, 6]
Expected: null
# exists
Input:    sequence = [5, 6]
Expected: true
# exists
Input:    sequence = [1, 2]
Expected: false
```
