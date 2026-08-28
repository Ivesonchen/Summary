# Chat Message Range Merge

| Field | Value |
| --- | --- |
| Company | Reddit |
| Difficulty | MEDIUM |
| Topics | HEAP, DESIGN |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/reddit/coding-questions/6945c23f2c048134ada834f1/practice?questionId=6945c50a2c048134ada834f9 |

## Problem

A chat application maintains a history of messages, where each message is identified by a unique, strictly increasing integer `id` and contains a string `content`. The messages are stored in ascending order by `id`.

Each message is represented by a provided data model. You may assume the following structure for a message, and you should treat it as read-only in this problem.

```java
class Message {
    int id;
    String content;
}
```

You are given access to a chat system that allows querying messages around a specific message ID. Given the `getChatMessages` API:

```java
/* This is a provided API class. */
class Chat {
    /**
     * Returns a list of messages centered at the given message ID.
     *
     * @param id The target message ID.
     * @param windowSize The number of messages to include before and after the target ID.
     * @return A list containing the message with the given ID and up to windowSize messages
     *         before and after it. The returned list is sorted by message id in ascending order.
     *         If the given id does not exist, an empty list is returned.
     */
    public List<Message> getChatMessages(int id, int windowSize);
}
```

Implement the `ChatMessageMerger` class:

* `ChatMessageMerger(Chat chat, int windowSize)`
  Initializes the merger with a provided `chat` object and a `windowSize`. All queries will use this `windowSize` to determine how many messages before and after each ID are included.

* `List<Message> mergeMessages(List<Integer> ids)` Retrieves and merges all non-duplicate context messages for the given list of message IDs.
  * For each message ID, its context window includes the message itself and up to `windowSize` messages before and after it.
  * The returned list contains **unique** messages only and must be sorted by message `id` in **ascending order**.

**Note:** Your solution must run in time complexity better than `$$O(M * log M)$$`, where `$$M$$` is the total context message of the input ID list.

**Constraints:**

* `ids` may contain up to `k` elements (`$$1$$` ≤ `k` ≤ `$$10^6$$`).
* Each call to `getChatMessages` returns at most `2 × windowSize + 1` messages.

**Example**

> **Input:**
["ChatMessageMerger", "mergeMessages"]
["Chat([[1, "Hello"], [2, "World"], [3, "How"], [4, "Are"], [5, "You"], [6, "Today"], [7, "Friend"], [8, "Nice"], [9, "Weather"], [10, "Right"]])", 1], [[3, 7]]]
>
> **Output:**
> [null, [[2, "World"], [3, "How"], [4, "Are"], [6, "Today"], [7, "Friend"], [8, "Nice"]]]
>
> **Explanation:**
>
> * `Chat chat = new Chat([[1, "Hello"], [2, "World"], [3, "How"], [4, "Are"], [5, "You"], [6, "Today"], [7, "Friend"], [8, "Nice"], [9, "Weather"], [10, "Right"]]);`
>   // Initializes the chat history with messages sorted by id.
> * `ChatMessageMerger merger = new ChatMessageMerger(chat, 1);`
>   // Creates a merger with windowSize = 1.
> * `merger.mergeMessages([3, 7]);`
>   // Returns [[2, "World"], [3, "How"], [4, "Are"], [6, "Today"], [7, "Friend"], [8, "Nice"]].
