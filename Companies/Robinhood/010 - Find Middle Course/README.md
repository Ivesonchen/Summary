# Find Middle Course

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | MEDIUM |
| Topics | GRAPH, MEMOIZATION, DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/67e4a41750b60b77022f3847/practice?questionId=67e4a80550b60b77022f3848 |

## Problem

*(This question is a variation of the LeetCode question [207. Course Schedule](https://leetcode.com/problems/course-schedule/description/?show=1). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an array of pairs where each pair represents a course dependency in the form of `[prerequisite, course]`. Each pair indicates that the `prerequisite` course must be completed before the next `course`. It is guaranteed that the given pairs form one continuous chain with an **odd** total number of courses, ensuring a single middle course exists. And every course appears only once as a prerequisite (except for the starting course) and only once as a course (except for the final course). 

Your task is to identify and return the **middle** course of the chain.

**Constraints:**
- The input always forms a single, continuous chain with no branches or merges.
- The total number of courses is odd.
- Each course appears uniquely in its role as a prerequisite or as a subsequent course, except for the start and end courses.

**Example 1:**  
> **Input:** pairs = [["Chemistry", "Biology"],["Biology", "ComputerScience"],["Math", "Physics"],["Physics", "Chemistry"]]
> **Output:** "Chemistry"
> **Explanation:** The chain is reconstructed as: Math -> Physics -> Chemistry -> Biology -> ComputerScience. With 5 courses in total, the middle course is the third one, "Chemistry".

**Example 2:**
> **Input:** pairs = [["Intro", "Data"], ["Data", "Algo"], ["Algo", "Systems"], ["Systems", "AI"]]
> **Output:** "Algo"

**Example 3:**  
> **Input:** pairs = [["Math", "Physics"], ["Physics", "Chemistry"]]
> **Output:** "Physics"

## Signature

```java
public String findMiddleCourse(List<List<String>> pairs)
```

## Test cases

**Case 1**

```
Input:    pairs = [["Chemistry", "Biology"], ["Biology", "ComputerScience"], ["Math", "Physics"], ["Physics", "Chemistry"]]
Expected: "Chemistry"
```

**Case 2**

```
Input:    pairs = [["Intro", "Data"], ["Data", "Algo"], ["Algo", "Systems"], ["Systems", "AI"]]
Expected: "Algo"
```

**Case 3**

```
Input:    pairs = [["Math", "Physics"], ["Physics", "Chemistry"]]
Expected: "Physics"
```
