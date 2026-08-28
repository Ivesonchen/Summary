# Highlight Phrases in Review

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | HARD |
| Topics | STRING, TRIE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68bacaaeb5314dcd938cb9fa/practice?questionId=68bacaefb5314dcd938cb9fb |

## Problem

As a developer for a leading travel review platform, you're building a feature to highlight key phrases within user reviews.

You are given a string (`review`) and a list of mappings (`mapping`) that associate specific phrases with their corresponding categories. Your task is to replace each occurrence of a mapped phrase in the `review` with the format `"[category]{matched_text}"`.

The replacements must adhere to the following rules:

* **Whole Words Only**:
  Matches must correspond to complete words or phrases, separated by non-alphanumeric characters or the boundaries of the string. For example, `"san"` matches the start of `"san?"` but not `"sandbox"` (partial word matches are not allowed).

* **Case-Insensitive Matching**:
   Phrase matching should be performed case-insensitively. However, in the output, the `matched_text` should preserve its original casing as it appeared in the `review`.

* **Longest Match Priority**:
  If multiple phrases could match at the same starting position, always choose the longest phrase. For example, both `"san"` and `"san francisco"` can match the start of `"san francisco city"`, but `"san francisco"` takes priority.

* **No Overlaps**:
  Once a phrase is replaced, continue searching for the next match immediately after the replaced segment. Overlapping matches are not allowed.

**Constraints:**
-   1 ≤ `review.length` ≤ `$$10^4$$`
-   1 ≤ `mapping.length` ≤ `$$10^3$$`
-   Each key in `mapping` is a non-empty string of alphanumeric characters and spaces.
-   Each value in `mapping` is a non-empty string of alphanumeric characters.

**Example 1:**
> **Input:** review = "I booked a house on Airbnb for my trip to San Francisco. It was a lovely experience.", mapping = [["Airbnb", "business"], ["san francisco", "city"]]
> **Output:** "I booked a house on [business]{Airbnb} for my trip to [city]{San Francisco}. It was a lovely experience."
> **Explanation:** The word "Airbnb" is found and replaced. Later, "San Francisco" is matched case-insensitively with the key "san francisco" and replaced, preserving its original case in the output.

**Example 2:**
> **Input:** review = "I stayed in san francisco.", mapping = [["san", "name"], ["francisco", "name"], ["san francisco", "city"]]
> **Output:** "I stayed in [city]{san francisco}."

**Example 3:**
> **Input:** review = "My business trip with Airbnb was great.", mapping = [["Airbnb", "business"], ["business", "industry"]]
> **Output:** "My [industry]{business} trip with [business]{Airbnb} was great."

## Signature

```java
public String highlightPhrases(String review, String[][] mapping)
```

## Test cases

**Case 1**

```
Input:    review = "I booked a house on Airbnb for my trip to San Francisco. It was a lovely experience."
Input:    mapping = [["Airbnb", "business"], ["san francisco", "city"]]
Expected: "I booked a house on [business]{Airbnb} for my trip to [city]{San Francisco}. It was a lovely experience."
```

**Case 2**

```
Input:    review = "I stayed in san francisco."
Input:    mapping = [["san", "name"], ["francisco", "name"], ["san francisco", "city"]]
Expected: "I stayed in [city]{san francisco}."
```

**Case 3**

```
Input:    review = "My business trip with Airbnb was great."
Input:    mapping = [["Airbnb", "business"], ["business", "industry"]]
Expected: "My [industry]{business} trip with [business]{Airbnb} was great."
```

**Case 4**

```
Input:    review = "I love apple and fruit and food items."
Input:    mapping = [["apple", "fruit"], ["fruit", "food"], ["food", "apple"]]
Expected: "I love [fruit]{apple} and [food]{fruit} and [apple]{food} items."
```

**Case 5**

```
Input:    review = "I love Apple pie and Google products."
Input:    mapping = [["apple", "fruit"], ["google", "company"]]
Expected: "I love [fruit]{Apple} pie and [company]{Google} products."
```

**Case 6**

```
Input:    review = "I visited [new york city] and saw many new buildings in {york}."
Input:    mapping = [["new", "adjective"], ["york", "city"], ["new york", "location"], ["new york city", "metropolis"]]
Expected: "I visited [[metropolis]{new york city}] and saw many [adjective]{new} buildings in {[city]{york}}."
```

**Case 7**

```
Input:    review = ""
Input:    mapping = [["test", "category"]]
Expected: ""
```

**Case 8**

```
Input:    review = "Hello world!"
Input:    mapping = [["xyz", "category"]]
Expected: "Hello world!"
```
