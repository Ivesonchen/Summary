# Top Love Message Receivers

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/67f9968855e478de52401ddc/practice?questionId=67f9969355e478de52401ddd |

## Problem

*(This question is a variation of the LeetCode question [
692. Top K Frequent Words](https://leetcode.com/problems/top-k-frequent-words/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an array of messages where each element is a triplet: `[<sender>, <receiver>, <message>]`. For each *sender-receiver* pair, if the sender sends multiple messages to the same receiver, they are considered **duplicates (spam)**. 

Your task is to find the top `k` receivers who have received the most **unique (non-spam)** messages. In case of a tie (i.e., multiple receivers have the same count), the receivers should be ordered alphabetically.

**Constraints:**
- `k` is not greater than the number of unique receivers.
- Duplicate messages from the same sender to the same receiver should be counted only once.
- If two or more receivers have the same count, the one with a lexicographically smaller name is considered higher ranked.

**Example 1:**
> **Input:** messages = [
>   ["Jack", "Mary", "I love you"],
>   ["Jack", "Mary", "I miss you"],
>   ["Jack", "Rose", "Hello"],
>   ["Alice", "Mary", "Are you available"],
>   ["Bob", "Rose", "Hi there"],
>   ["John", "Lisa", "Hi there"],
>   ["John", "Lisa", "Hi there!"],
>   ["John", "Lisa", "Hi there!!"],
>   ["John", "Lisa", "Hi there!!!"]
> ], k = 2
> **Output:** ["Mary", "Rose"]
> **Explanation:** 
> - "Mary" receives unique messages from "Jack" and "Alice" (count = 2). 
> - "Rose" receives unique messages from "Jack" and "Bob" (count = 2). 
> - "Lisa" only receives messages from "John" (count = 1). 
>
> For receivers with equal counts, the one with the lexicographically smaller name ("Mary") comes first.

**Example 2:**
> **Input:** messages = [
>   ["Jack", "Mary", "I love you"],
>   ["Jack", "Rose", "I miss you"],
>   ["Jack", "Alice", "Let's have dinner tonight"],
>   ["Alice", "Mary", "Are you available"]
> ], k = 2
> **Output:** ["Mary", "Alice"]

**Example 3:**
> **Input:** messages = [
>   ["Jack", "Mary", "Hello"],
>   ["Alice", "Rose", "Good morning"],
>   ["Jack", "Mary", "Hi"],
>   ["Alice", "Rose", "Good afternoon"],
>   ["Bob", "Tom", "Hi Tom"],
>   ["Jack", "Mary", "Hey"],
>   ["Charlie", "Tom", "Hello Tom"],
>   ["Charlie", "Jack", "Hello Jack"]
> ], k = 3
> **Output:** ["Tom", "Jack", "Mary"]

## Signature

```java
public List<String> getTopKReceivers(String[][] messages, int k)
```

## Test cases

**Case 1**

```
Input:    messages = [["Jack", "Mary", "I love you"], ["Jack", "Mary", "I miss you"], ["Jack", "Rose", "Hello"], ["Alice", "Mary", "Are you available"], ["Bob", "Rose", "Hi there"], ["John", "Lisa", "Hi there"], ["John", "Lisa", "Hi there!"], ["John", "Lisa", "Hi there!!"], ["John", "Lisa", "Hi there!!!"]]
Input:    k = 2
Expected: ["Mary", "Rose"]
```

**Case 2**

```
Input:    messages = [["Jack", "Mary", "I love you"], ["Jack", "Rose", "I miss you"], ["Jack", "Alice", "Let's have dinner tonight"], ["Alice", "Mary", "Are you available"]]
Input:    k = 2
Expected: ["Mary", "Alice"]
```

**Case 3**

```
Input:    messages = [["Jack", "Mary", "Hello"], ["Alice", "Rose", "Good morning"], ["Jack", "Mary", "Hi"], ["Alice", "Rose", "Good afternoon"], ["Bob", "Tom", "Hi Tom"], ["Jack", "Mary", "Hey"], ["Charlie", "Tom", "Hello Tom"], ["Charlie", "Jack", "Hello Jack"]]
Input:    k = 3
Expected: ["Tom", "Jack", "Mary"]
```

**Case 4**

```
Input:    messages = [["Alice", "Adam", "Hey Adam!"], ["Bob", "Adam", "What's up Adam?"], ["Bob", "Adam", "How are you doing Adam?"], ["Charlie", "Adam", "Let's catch up Adam!"], ["David", "Charlie", "Hello Charlie!"], ["David", "Charlie", "Are you free today?"], ["David", "Charlie", "Let's meet up!"], ["Eve", "Charlie", "Nice to meet you!"], ["Adam", "Bob", "Hey Bob!"], ["Charlie", "Bob", "Bob, can we talk?"], ["Charlie", "Bob", "Bob, I need your help"], ["David", "Eve", "Hi Eve!"], ["David", "Eve", "Eve, how's it going?"], ["Frank", "David", "David, check this out!"], ["Eve", "Frank", "Frank, happy birthday!"]]
Input:    k = 4
Expected: ["Adam", "Bob", "Charlie", "David"]
```
