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

## 推荐算法

**用两列课程的差集找链头，沿后继表还原课程顺序**

每条关系从先修课指向下一门课。整条链中，只有第一门课出现在左列却从未出现在右列。找到它就能沿唯一的后继逐门前进，输入中各条关系的先后顺序并不重要。

设有 n 门课程。按定长课名计，建表、求差集和遍历的平均总时间 O(n)，空间 O(n)。

## 伪代码

```text
逐对读取先修关系
    把右边的课记为左边课程的后继
    同时分别收集左列和右列出现过的课程
从左列集合中去掉右列集合，取唯一剩下的课程作为第一门课
从第一门开始依次把当前课程放进列表，若有后继就前进一门
走到末课后，用链长整除 2 得到从 0 开始的中间下标
返回该位置的课名
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String findMiddleCourse(List<List<String>> pairs) {
        Map<String, String> prereqToCourse = new HashMap<>();
        Set<String> prerequisites = new HashSet<>();
        Set<String> courses = new HashSet<>();

        for (List<String> pair : pairs) {
            String prereq = pair.get(0);
            String course = pair.get(1);
            prereqToCourse.put(prereq, course);
            prerequisites.add(prereq);
            courses.add(course);
        }

        // Find the starting course
        prerequisites.removeAll(courses);
        String startCourse = prerequisites.iterator().next();

        // Reconstruct the chain
        List<String> chain = new ArrayList<>();
        chain.add(startCourse);
        while (prereqToCourse.containsKey(startCourse)) {
            String nextCourse = prereqToCourse.get(startCourse);
            chain.add(nextCourse);
            startCourse = nextCourse;
        }

        // The middle course is at index chain.size() // 2.
        int midIndex = chain.size() / 2;
        return chain.get(midIndex);
    }
}
```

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
