# URL Maze Traversal

| Field | Value |
| --- | --- |
| Company | Ramp |
| Difficulty | HARD |
| Topics | BREADTH_FIRST_SEARCH, GRAPH |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/ramp/coding-questions/69f3ce5642791c82ab992e55/practice?questionId=69f3d14942791c82ab992e68 |

## Problem

You are given a helper function `request(url, headers)` that simulates an HTTP GET request inside a URL maze.

```java
Response request(String url, Map<String, String> headers)
```

Starting from `"/"`, repeatedly request URLs until you find the exit URL. A URL is the exit if its response has `message == "Congrats"`.

When multiple URLs are waiting to be explored, process them in the order they were discovered. URLs inside the same `next` list are discovered from left to right.

Pass an empty map as `headers` for every request. The `Response` object contains: 

* `statusCode`: one of `200`, `404`, `503`, or `504`.
* `next`: a list of outgoing URLs; empty if none, never null.
* `message`: `"Congrats"` if this URL is the exit; otherwise null.

For a successful response, `next` and `message` are mutually exclusive. A response either provides outgoing URLs or marks the current URL as the exit, never both.

You need to handle responses according to the following rules:
* `200`: The request succeeds. If `message` is `"Congrats"`, return the current URL. Otherwise, add each URL in `next` to the pending URLs in order, unless it has already been completed.
* `404`: The URL does not exist. Skip it immediately.
* `503 / 504`: The request failed temporarily. Retry the same URL up to `maxRetries` additional times, not counting the first attempt. If all retries are exhausted, skip this URL.

A URL is considered completed after it returns `200`, returns `404`, or exhausts all allowed retries for `503` or `504`. Completed URLs are never processed again, even if they appear later in another `next` list.

**Constraints:**
- The graph is guaranteed to contain exactly one reachable exit under the rules above.
- Each URL in `next` is an absolute path (e.g., `"/a"`, `"/b/c"`).
- `maxRetries` ≥ 0. When `maxRetries = 0`, a `503/504` URL is attempted exactly once and then skipped.
- `maxRetries` applies per URL, not globally.

**Example 1:**

> **Input:** maxRetries = 2, graph:
>
> | URL | Attempt 1 | Attempt 2 | Attempt 3 | next (on success) | message |
> |-----|-----------|-----------|-----------|-------------------|---------|
> | "/" | 200 | - | - | ["/a", "/b", "/c"] | null |
> | "/a" | 503 | 503 | 200 | ["/d"] | null |
> | "/b" | 404 | - | - | - | - |
> | "/c" | 200 | - | - | ["/a"] | null |
> | "/d" | 200 | - | - | [] | "Congrats" |
>
> **Output:** "/d"
> **Explanation:** Starting from "/", we discover "/a", "/b", and "/c". We process them in the order they were discovered. "/a" fails twice with 503 before succeeding on the third attempt, then reveals "/d". "/b" returns 404 and is skipped. "/c" links back to "/a", but "/a" is already completed and is not re-queued. Finally, "/d" responds with "Congrats" and is returned as the exit.

**Example 2:**

> **Input:** maxRetries = 0, graph: "/" → ["/end"], "/end" → message "Congrats"
> **Output:** "/end"

**Example 3:**

> **Input:** maxRetries = 1, graph: "/" → ["/a", "/b"], "/a" → ["/a1", "/a2"] (dead ends, empty next), "/b" → ["/b1"], "/b1" → "Congrats"
> **Output:** "/b1"
