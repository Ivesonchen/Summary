# Applicant Coding Skills Matching

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/697c2d689731315964cfb047/practice?questionId=697c2d6c9731315964cfb048 |

## Problem

In the modern recruitment process, Applicant Tracking Systems (ATS) automatically filter candidates based on their listed skills. An applicant provides a list of their technical skills in a **comma-separated string**, ordered by their **proficiency and preference**. The job description lists the **required skills** for the position.

Given an applicant's skill string, such as:

```
Applicant-Skills: "Java-8, Python-3, Go-Lang"
```

The applicant is stating their skills in order of strength:

1.  Java (version 8) - **strongest skill**
2.  Python (version 3)
3.  Go (Lang) - **weakest skill**

The recruitment system has a specific list of skills required for a job. When evaluating a candidate, the system must identify which of the applicant's skills are **actually relevant** to the job requirements, preserving the order of the applicant's strength/preference.

You are tasked to implement a function that, given a string `applicantSkills` (the applicant's list) and a list of strings `requiredSkills` (the job's requirements), returns a list of **relevant skills** found in the applicant's list, in order of their appearance.

*   The returned list should include each matching skill at most **once**, according to its **first occurrence** in the applicant's list.
*   Matching must be **exact** (case-sensitive, no normalization or variant matching).
*   Whitespace surrounding each skill in the string should be ignored.
*   If no required skills appear in the applicant's list, return an empty list.

**Constraints:**

*   1 ≤ `requiredSkills.length` ≤ 1000
*   0 ≤ `applicantSkills.length` ≤ 10<sup>4</sup>
*   Each skill consists of alphanumeric characters and hyphens, e.g., `"Java-8"`, `"C++-17"`, `"AWS"`.
*   All elements in `requiredSkills` are unique.
*   You may assume the inputs are well-formed as described.

**Example 1:**

> **Input:** applicantSkills = "Java-8, Python-3, Go-Lang", requiredSkills = ["Go-Lang", "Java-8"]
> **Output:** ["Java-8", "Go-Lang"]
> **Explanation:** Only "Java-8" and "Go-Lang" are required. They are returned in the order they appear in the applicant's list.

**Example 2:**

> **Input:** applicantSkills = "Python-3, Go-Lang", requiredSkills = ["Java-8", "Go-Lang"]
> **Output:** ["Go-Lang"]

**Example 3:**

> **Input:** applicantSkills = "Java-8", requiredSkills = ["Java-8", "Python-3"]
> **Output:** ["Java-8"]

## 推荐算法

**用待匹配集合筛选技能，首次命中即移除**

结果顺序由申请人的技能表决定。把岗位要求放入集合，只有成功移除的技能才输出。相同技能再出现时已经不在集合里，自然只保留第一次匹配。

申请文本与要求列表共 L 个字符。平均时间 O(L)，集合、分词和结果共用空间 O(L)。

## 伪代码

```text
把所有岗位要求原样放入待匹配集合
将申请人的技能串按逗号拆开，保持从强到弱的原顺序
逐项去除两端空白，保留大小写、连字符和版本
    尝试从待匹配集合移除这个完整技能名
    只有移除成功才把它追加到结果末尾
返回结果列表，没有匹配则返回空列表
```

## Solution

```java
import java.util.*;

public class Solution {
    public List<String> matchSkills(String applicantSkills, List<String> requiredSkills) {
        Set<String> remaining = new HashSet<>(requiredSkills);
        List<String> result = new ArrayList<>();
        for (String item : applicantSkills.split(",")) {
            String skill = item.trim();
            if (remaining.remove(skill)) result.add(skill);
        }
        return result;
    }
}
```

## Signature

```java
public List<String> matchSkills(String applicantSkills, List<String> requiredSkills)
```

## Test cases

**Case 1**

```
Input:    applicantSkills = "Java-8, Python-3, Go-Lang"
Input:    requiredSkills = ["Go-Lang", "Java-8"]
Expected: ["Java-8", "Go-Lang"]
```

**Case 2**

```
Input:    applicantSkills = "Python-3, Go-Lang"
Input:    requiredSkills = ["Java-8", "Go-Lang"]
Expected: ["Go-Lang"]
```

**Case 3**

```
Input:    applicantSkills = "Java-8"
Input:    requiredSkills = ["Java-8", "Python-3"]
Expected: ["Java-8"]
```

**Case 4**

```
Input:    applicantSkills = "Java-8, Go-Lang, C++-17, Rust, TypeScript"
Input:    requiredSkills = ["Java-8", "Go-Lang", "C++-17", "Swift", "Kotlin"]
Expected: ["Java-8", "Go-Lang", "C++-17"]
```

**Case 5**

```
Input:    applicantSkills = "C++-17, Rust, TypeScript"
Input:    requiredSkills = ["Java-8", "Go-Lang"]
Expected: []
```

**Case 6**

```
Input:    applicantSkills = "Java-8, Go-Lang, C++-17, Swift, Kotlin, Scala"
Input:    requiredSkills = ["Java-8", "Go-Lang", "C++-17", "Swift", "Kotlin", "Scala"]
Expected: ["Java-8", "Go-Lang", "C++-17", "Swift", "Kotlin", "Scala"]
```

**Case 7**

```
Input:    applicantSkills = ""
Input:    requiredSkills = ["Java-8", "Go-Lang"]
Expected: []
```

**Case 8**

```
Input:    applicantSkills = "  Java-8  ,  Go-Lang  , C++-17 "
Input:    requiredSkills = ["Java-8", "Go-Lang", "C++-17"]
Expected: ["Java-8", "Go-Lang", "C++-17"]
```
