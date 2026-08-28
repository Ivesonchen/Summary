# Student Reading Textbook

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67801a786fee41e51af73dd9/practice?questionId=67801e4c6fee41e51af73dda |

## Problem

*(This question is a variation of the LeetCode question [875. Koko Eating Banana](https://leetcode.com/problems/koko-eating-bananas/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A student is preparing for a test for a scholarship.

The student is required to completely read `n` chapters (which is the length of the pages array) for the test, where the `$$i^{\text{th}} $$` chapter has `pages[i]` number of pages. The chapters are read in increasing order of the index. Each day, the student can either read till the end of a chapter or at most `x` pages, whichever is minimum. The number of pages remaining to read decreases by `x` in the latter case.

**Constraints:**
- The student cannot split reading a chapter across multiple days.
- 1 ≤ n ≤ `$$10^4$$` where `n` is the number of chapters.
- 1 ≤ `pages[i]` ≤ `$$10^6$$` where `pages[i]` is the number of pages in chapter `i`.
- 1 ≤ days ≤ n.

**Function Description**

Complete the function `findMinimumPagesPerDay` in the editor.

`findMinimumPagesPerDay` has the following parameters:

- `int pages[n]`: an array of integers representing the number of pages in each chapter
- `int days`: the number of days to finish reading

**Returns**

`int`: the minimum number of pages to read each day, or `-1` if it's not possible

**Note:** In one day, the student cannot read pages of more than one chapter. Thus, if a chapter finishes, the next chapter starts only on the next day, even if the number of pages read is less than x.

**Example 1:**
> **Input:** pages = [5, 3, 4], days = 4
> **Output:** 4
> **Explanation:** 
> - Day 1: The student reads A pages of the first chapter. Pages remaining = [1, 3, 4]
> - Day 2: The student can only read till the end of the first chapter - pages remaining = [0, 3, 4]
> - Day 3: The student can only read till the end of the chapter x = 4 pages, since 3 < 4, the student reads till the end of chapter 2. Pages remaining = [0, 0, 4]
> - Day 4: The student reads all 4 pages of the last chapter. Pages remaining = [0, 0, 0]

**Example 2:**
> **Input:** pages = [2, 3, 4, 5], days = 5
> **Output:** 4
> **Explanation:** If x = 4, the student would read the 1st, 2nd and 3rd chapters in 1 day each, and the 4th chapter in 2 days. The total number of days taken = 1 + 1 + 1 + 2 = 5, which is within the number of allowed days. If x is less than 4, the chapters cannot be finished within 5 days.

**Example 3:**
> **Input:** pages = [2, 3, 4], days = 4
> **Output:** 3
> **Explanation:**
> - Day 1: The student reads 2 pages of the first chapter, completing it. Pages remaining = [0, 3, 4].
> - Day 2: The student reads 3 pages from the second chapter. Pages remaining = [0, 0, 4].
> - Day 3: The student reads 3 pages from the third chapter. Pages remaining = [0, 0, 1].
> - Day 4: The student reads the last page of the third chapter, completing it. Pages remaining = [0, 0, 0].

## Signature

```java
public int minimumPagesPerDay(int[] chapters, int days)
```

## Test cases

**Case 1**

```
Input:    chapters = [5, 3, 4]
Input:    days = 4
Expected: 4
```

**Case 2**

```
Input:    chapters = [2, 3, 4, 5]
Input:    days = 5
Expected: 4
```

**Case 3**

```
Input:    chapters = [2, 3, 4]
Input:    days = 4
Expected: 3
```

**Case 4**

```
Input:    chapters = [1, 2, 3, 4, 5]
Input:    days = 10
Expected: 2
```

**Case 5**

```
Input:    chapters = [1, 2, 3, 4]
Input:    days = 1
Expected: -1
```

**Case 6**

```
Input:    chapters = [1]
Input:    days = 1
Expected: 1
```

**Case 7**

```
Input:    chapters = [100, 200, 300]
Input:    days = 3
Expected: 300
```

**Case 8**

```
Input:    chapters = [1, 1, 1, 1, 1]
Input:    days = 5
Expected: 1
```

**Case 9**

```
Input:    chapters = [3, 3, 3, 3]
Input:    days = 2
Expected: -1
```
