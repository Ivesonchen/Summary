# Jaccard Business Similarity

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/67fd437ed2adf72ba62b0ec0/practice?questionId=67fd5bf3d2adf72ba62b0ecc |

## Problem

Given two business names represented as strings `s1` and `s2`, compute the [Jaccard similarity index](https://en.wikipedia.org/wiki/Jaccard_index). The index is defined as the ratio between the number of common distinct words and the total number of distinct words from both strings. The result should be rounded to **two decimal places**. If both input strings are empty, return `1.0`.

**Constraints:**
- Each input string consists of words separated by one space.
- Business names are case-sensitive.

**Example 1:**
> **Input:** s1 = "Roof Repair", s2 = "Larry's Roof Repair"
> **Output:** 0.67
> **Explanation:** The distinct words in "s1" are ["Roof", "Repair"]. The distinct words in "s2" are ["Larry's", "Roof", "Repair"]. The intersection (common words) is ["Roof", "Repair"] and the union is ["Larry's", "Roof", "Repair"]. Therefore, the Jaccard similarity is calculated as 2/3, which results in 0.67 after rounding.

**Example 2:**
> **Input:** s1 = "Plumbing Service", s2 = "Plumbing Service"
> **Output:** 1.0

**Example 3:**
> **Input:** s1 = "Coffee Shop", s2 = "Auto Repair"
> **Output:** 0.0

## Signature

```java
public double jaccardSimilarity(String s1, String s3)
```

## Test cases

**Case 1**

```
Input:    s1 = "Roof Repair"
Input:    s3 = "Larry's Roof Repair"
Expected: 0.67
```

**Case 2**

```
Input:    s1 = "Plumbing Service"
Input:    s3 = "Plumbing Service"
Expected: 1
```

**Case 3**

```
Input:    s1 = "Coffee Shop"
Input:    s3 = "Auto Repair"
Expected: 0
```

**Case 4**

```
Input:    s1 = "Nail Salon"
Input:    s3 = "Nail Spa Salon and Massage"
Expected: 0.4
```

**Case 5**

```
Input:    s1 = ""
Input:    s3 = ""
Expected: 1
```

**Case 6**

```
Input:    s1 = "Downtown Seattle Premium Italian Restaurant and Wine Bar with Outdoor Patio Seating"
Input:    s3 = "Authentic Italian Restaurant and Pizzeria with Family Recipes and Wine Selection"
Expected: 0.29
```

**Case 7**

```
Input:    s1 = "Bob's Professional Home Cleaning Service Home Office Cleaning Carpet Cleaning Window Cleaning Deep Cleaning Services"
Input:    s3 = "Professional Cleaning and Maintenance Service for Residential and Commercial Properties Carpet Cleaning Deep Cleaning"
Expected: 0.31
```

**Case 8**

```
Input:    s1 = "Nail Salon"
Input:    s3 = ""
Expected: 0
```
