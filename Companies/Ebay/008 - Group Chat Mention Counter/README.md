# Group Chat Mention Counter

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | EASY |
| Topics | STRING, HASH_TABLE |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/6a1cc5d98b879849ebc0fc15/practice?questionId=6a1cc5df8b879849ebc0fc16 |

## Problem

In a group chat, users can mention one another in message text. A mention starts with the `'@'` character, followed by one or more comma-separated user IDs with no spaces inside. For example, `"@id1"` mentions one user, while `"@id1,id42,id999"` mentions three users. A user ID consists of the prefix `id` followed by a positive integer from `1` to `999`.

A valid mention must appear as its own token: the `'@'` must be either at the start of the message or immediately after a space, and the mention ends at the next space or at the end of the message. An `'@'` that appears inside another word, such as `"appro@ch"`, is not a mention and must be ignored. Every `'@'` token that appears at a valid token boundary is guaranteed to be well-formed.

Given `members` (an array of known user IDs) and `messages` (an array of chat message strings), count the number of messages each member is mentioned in. 
- If a member is covered by more than one mention token within the same message, that message is counted **only once** for that member.  
- Members not mentioned in any message receive a count of `0`. 
- User IDs found in mentions that are not in `members` are ignored.

Return an array of strings of length `members.length`, with each entry formatted as `"userId=count"`. Sort the array by count in descending order. Break ties by sorting `userId` lexicographically in **ascending** order.

**Constraints:**
- 1 ≤ `members.length` ≤ 100
- 1 ≤ `messages.length` ≤ 100
- Each message has at most 1000 characters.
- All user ids in `members` are distinct and well-formed (`id` followed by an integer in [1, 999]).

**Example 1:**
> **Input:** members = ["id123", "id234", "id7", "id321"], messages = ["Hey @id123,id321 review this PR please! @id123 what do you think?", "Hey @id7 nice appro@ch! Great job! @id800 what do you think?", "@id123,id321 thx!"]
> **Output:** ["id123=2", "id321=2", "id7=1", "id234=0"]
> **Explanation:** 
> * "Message 1" contains two valid mention tokens: "@id123,id321" covers "id123" and "id321", and "@id123" covers "id123" again. Because "id123" appears in both tokens of the same message, it is counted only once.
> * "Message 2" contains "@id7" ("id7" is counted), "appro@ch" (mid-word "@", ignored), and "@id800".
> * "Message 3" contains "@id123,id321", counting "id123" and "id321" once more.
>
> Final counts: "id123=2", "id321=2", "id7=1", "id234=0". 

**Example 2:**
> **Input:** members = ["id1", "id2", "id3"], messages = ["@id1,id2 @id1 @id3", "@id2,id3 hello @id2"]
> **Output:** ["id2=2", "id3=2", "id1=1"]

**Example 3:**
> **Input:** members = ["id5", "id99", "id3"], messages = ["great ex@mple @id5 test@end @id99,id5"]
> **Output:** ["id5=1", "id99=1", "id3=0"]

## Signature

```java
public String[] countMentions(String[] members, String[] messages)
```

## Test cases

**Case 1**

```
Input:    members = ["id123", "id234", "id7", "id321"]
Input:    messages = ["Hey @id123,id321 review this PR please! @id123 what do you think?", "Hey @id7 nice appro@ch! Great job! @id800 what do you think?", "@id123,id321 thx!"]
Expected: ["id123=2", "id321=2", "id7=1", "id234=0"]
```

**Case 2**

```
Input:    members = ["id1", "id2", "id3"]
Input:    messages = ["@id1,id2 @id1 @id3", "@id2,id3 hello @id2"]
Expected: ["id2=2", "id3=2", "id1=1"]
```

**Case 3**

```
Input:    members = ["id5", "id99", "id3"]
Input:    messages = ["great ex@mple @id5 test@end @id99,id5"]
Expected: ["id5=1", "id99=1", "id3=0"]
```

**Case 4**

```
Input:    members = ["id1", "id2"]
Input:    messages = ["hello world, no mentions here", "another message with mid@word and trail@"]
Expected: ["id1=0", "id2=0"]
```

**Case 5**

```
Input:    members = ["id1", "id2", "id3", "id4"]
Input:    messages = ["@id999 @id1", "@id800,id2", "hello world"]
Expected: ["id1=1", "id2=1", "id3=0", "id4=0"]
```

**Case 6**

```
Input:    members = ["id10", "id2", "id1"]
Input:    messages = ["@id10,id2,id1"]
Expected: ["id1=1", "id10=1", "id2=1"]
```

**Case 7**

```
Input:    members = ["id42"]
Input:    messages = ["@id42 are you there?"]
Expected: ["id42=1"]
```
