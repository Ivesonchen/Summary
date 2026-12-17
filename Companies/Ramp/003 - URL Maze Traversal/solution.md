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

## 推荐算法

**按发现顺序广度优先遍历，对每个节点就地重试**

用先进先出的队列保持发现顺序。暂时失败时不能把当前路径排回队尾，否则后到的路径会抢先处理。同一路径可能在排队时被多次发现，出队时再检查完成集合，就不会重新消耗一次重试额度。

设访问 v 条不同路径，查看 e 个后继项，每条路径最多重试 r 次。按一次模拟请求为常数计，平均时间 O(v(r+1) + e)，队列可能有重复项，空间 O(v + e)。

## 伪代码

```text
把起点 / 放入队列，完成集合初始为空
每次取出队首，若这条路径已完成就跳过
    用空请求头向题给的模拟接口查询这条路径
    只要状态是 503 或 504 且本路径还能重试，就立即重查，初次查询不计入重试数
    将路径标为完成，若是 404 或重试后仍失败，就继续处理队首
    成功且消息为 Congrats，返回当前路径
    否则按从左到右的顺序，将尚未完成的后继依次放入队尾
若队列耗尽仍无出口，返回空串
```

## Solution

```java
import java.util.*;

class Response {
    int statusCode;
    List<String> next;
    String message;

    Response(int statusCode, List<String> next, String message) {
        this.statusCode = statusCode;
        this.next = next == null ? new ArrayList<>() : next;
        this.message = message;
    }
}

class MockUrlApi {
    private Map<String, List<Response>> graph;
    private Map<String, Integer> attemptCount;

    MockUrlApi(Map<String, List<Response>> graph) {
        this.graph = graph;
        this.attemptCount = new HashMap<>();
    }

    public Response request(String url, Map<String, String> headers) {
        if (!graph.containsKey(url)) {
            return new Response(404, null, null);
        }

        List<Response> responses = graph.get(url);
        int idx = attemptCount.getOrDefault(url, 0);
        int safeIdx = Math.min(idx, responses.size() - 1);
        attemptCount.put(url, idx + 1);

        return responses.get(safeIdx);
    }
}

class Solution {
    private MockUrlApi api;

    Solution(MockUrlApi api) {
        this.api = api;
    }

    public String findExit(int maxRetries) {
        Map<String, String> headers = new HashMap<>();
        Set<String> completed = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();
        queue.offer("/");

        while (!queue.isEmpty()) {
            String url = queue.poll();
            if (completed.contains(url)) {
                continue;
            }

            Response response = requestWithRetry(url, headers, maxRetries);
            completed.add(url);

            if (response.statusCode != 200) {
                continue;
            }

            if ("Congrats".equals(response.message)) {
                return url;
            }

            for (String nextUrl : response.next) {
                if (!completed.contains(nextUrl)) {
                    queue.offer(nextUrl);
                }
            }
        }

        return "";
    }

    private Response requestWithRetry(String url, Map<String, String> headers, int maxRetries) {
        Response response = api.request(url, headers);
        int retries = 0;

        while ((response.statusCode == 503 || response.statusCode == 504) && retries < maxRetries) {
            response = api.request(url, headers);
            retries = retries + 1;
        }

        return response;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
        test8();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(success(Arrays.asList("/a", "/b", "/c"))));
        graph.put("/a", Arrays.asList(
            transient503(),
            transient503(),
            success(Arrays.asList("/d"))
        ));
        graph.put("/c", listOf(success(Arrays.asList("/a"))));
        graph.put("/d", listOf(exit()));

        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(2)); // Expected: "/d"
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(success(Arrays.asList("/end"))));
        graph.put("/end", listOf(exit()));

        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(0)); // Expected: "/end"
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(success(Arrays.asList("/a", "/b"))));
        graph.put("/a", listOf(success(Arrays.asList("/a1", "/a2"))));
        graph.put("/b", listOf(success(Arrays.asList("/b1"))));
        graph.put("/a1", listOf(success(new ArrayList<>())));
        graph.put("/a2", listOf(success(new ArrayList<>())));
        graph.put("/b1", listOf(exit()));

        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(1)); // Expected: "/b1"
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(success(Arrays.asList("/x", "/y"))));
        graph.put("/x", listOf(success(Arrays.asList("/y", "/z"))));
        graph.put("/y", listOf(success(Arrays.asList("/x", "/"))));
        graph.put("/z", listOf(exit()));

        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(0)); // Expected: "/z"
    }

    private static void test5() {
        System.out.println("===== Test 5 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(success(Arrays.asList("/dead", "/alive"))));
        graph.put("/dead", Arrays.asList(transient504(), transient504(), transient504()));
        graph.put("/alive", listOf(exit()));

        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(2)); // Expected: "/alive"
    }

    private static void test6() {
        // 404 URLs interleaved with valid ones
        System.out.println("===== Test 6 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(success(Arrays.asList("/missing1", "/real", "/missing2"))));
        graph.put("/real", listOf(exit()));

        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(0)); // Expected: "/real"
    }

    private static void test7() {
        System.out.println("===== Test 7 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(success(Arrays.asList("/flaky", "/stable"))));
        graph.put("/flaky", Arrays.asList(transient503(), success(Arrays.asList("/never"))));
        graph.put("/stable", listOf(exit()));
        graph.put("/never", listOf(exit()));

        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(0)); // Expected: "/stable"
    }

    private static void test8() {
        System.out.println("===== Test 8 =====");
        Map<String, List<Response>> graph = new HashMap<>();
        graph.put("/", listOf(exit()));

        MockUrlApi api = new MockUrlApi(graph);
        Solution sol = new Solution(api);
        System.out.println(sol.findExit(3)); // Expected: "/"
    }

    private static Response success(List<String> next) {
        return new Response(200, next, null);
    }

    private static Response exit() {
        return new Response(200, null, "Congrats");
    }

    private static Response transient503() {
        return new Response(503, null, null);
    }

    private static Response transient504() {
        return new Response(504, null, null);
    }

    private static List<Response> listOf(Response r) {
        return new ArrayList<>(Collections.singletonList(r));
    }
}
```
