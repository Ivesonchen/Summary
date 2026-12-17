# Concurrent Web Crawler

| Field | Value |
| --- | --- |
| Company | Anthropic |
| Difficulty | MEDIUM |
| Topics | CONCURRENCY, GRAPH |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/anthropic/coding-questions/692f5158cd79766b0b310122/practice?questionId=692f515ecd79766b0b310123 |

## Problem

*(This question is a variation of the LeetCode question [1242. Web Crawler Multithreaded](https://leetcode.com/problems/web-crawler-multithreaded/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a URL `startUrl` and an interface `htmlParser`, implement a concurrent web crawler to discover and return all **unique** URLs that have the **exact same hostname** as `startUrl`.

The crawler must follow the rules below:

* **Starting Point:** Begin crawling from `startUrl`.
* **Same Hostname:** Only record and further crawl URLs whose hostname is **exactly identical** to the hostname of `startUrl`.

<img src="https://res.cloudinary.com/algro/image/upload/v1765305551/production/post/692f5158cd79766b0b310122/tpnnebg42m0vxlwemsx3.png" alt="" height="200" width="1000" />

  All URLs use the `http` protocol without a port number.
  The hostname is defined as the substring between `"://"` and the next `'/'` (or the end of the string if no further `'/'` exists).
* **URL Uniqueness:** Before checking uniqueness, **remove the fragment part** (everything after and including `'#'`). Two URLs are considered the same if they match after this sanitization step.
  * For example: `"http://example.com/page#section1"` and `"http://example.com/page"` should both be treated as `"http://example.com/page"` for uniqueness checking and for subsequent crawling.
* **No Duplicate Visits:** A sanitized URL must **not** be crawled or added more than once.
* **Fragment Sanitization Order:** Fragment removal occurs **before** hostname comparison and before deduplication.
* **Graph Characteristics:** The hyperlink graph may contain cycles, and pages may reference previously visited pages.

You are provided with the implementation of `HtmlParser`:

```java
/*
 * Provided Html Parser implementation. You should NOT modify it.
 */
class HtmlParser {

  // Returns all raw URLs from the webpage of the given URL.
  List<String> getUrls(String url){...}
}
```

Each call to `getUrls` is subject to a certain latency to simulate the real-world network conditions, so your solution must use **concurrency** to fetch multiple pages in parallel.

For testing purposes, you will be given three variables `urls`, `edges` and `startUrl` to describe the underlying hyperlink graph. Only `startUrl` is accessible in your code; `urls` and `edges` are **not** directly available.

Return all discovered URLs (after sanitization) in any order.

**Constraints:**

* All URLs use the `http` protocol and do not contain a port number.
* 1 ≤`urls.length`≤ 1000,
* 1 ≤ `edges.length` ≤ 1000
* Each `getUrls` call will return in ≤ 15 ms.

**Example 1:**

<img src="https://res.cloudinary.com/algro/image/upload/v1764714794/production/post/692f5158cd79766b0b310122/l0vqimxxtu4xbwzknsla.png" alt="" height="400" width="500" />

> **Input:**
> urls = ["http://example.com/page1", "http://example.com/page2", "http://example.com/page3#sectionA", "http://example.net/page4#"],
> edges = [[0, 1], [0, 2], [1, 3], [2, 0]],
> startUrl = "http://example.com/page1"
>
> **Output:**
> ["http://example.com/page1", "http://example.com/page2", "http://example.com/page3"]
>
> **Explanation:**
> * All three reachable pages share the hostname "example.com".
> * The URL "http://example.com/page3#sectionA" is sanitized to "http://example.com/page3".
> * The page "http://example.net/page4#" is ignored due to a different hostname.

**Example 2:**

> **Input:**
> urls = ["http://news.yahoo.com/home", "http://news.google.com/top", "http://news.yahoo.com/news"],
> edges = [[1, 0], [0, 2]],
> startUrl = "http://news.google.com/top"
>
> **Output:**
> ["http://news.google.com/top"]

**Example 3:**
> **Input:**
> urls = ["http://site.com/a", "http://site.com/b#frag1", "http://site.com/b#frag2", "http://site.com/c", "http://other.com/x", "http://site.com/d", "http://site.com/e#", "http://site.com/f"],
> edges = [[0, 1], [0, 2], [1, 3], [2, 3], [3, 4], [3, 5], [5, 0], [5, 6], [6, 7], [7, 0]],
> startUrl = "http://site.com/a"
>
> **Output:**
> ["http://site.com/a", "http://site.com/b", "http://site.com/c", "http://site.com/d", "http://site.com/e", "http://site.com/f"]

## 推荐算法

**在给定邻接表上分层并行遍历**

将题目提供的模拟解析器看成一张只读图。顶点名称去掉片段后才是判重依据。每层的邻居查询相互独立，可以同时进行；由同一处合并查询结果并判重，避免两条路径把同一顶点加入下一层。示例只读题给的内存数据。

设可达顶点为 V、检查的出边为 E。忽略名称长度时总工作时间平均 O(V + E)，每层要等本层查询完成。除题给图外，访问集合、队列和任务占 O(V) 空间。

## 伪代码

```text
去掉起点名称的片段，记住起点所属分组，标记起点为已访问
本层先只放起点；只要本层还有顶点：
    并行向题给的邻接表查询本层每个顶点的邻居
    合并结果时先去掉每个邻居名称中的片段
    仅当分组完全相同且该名称第一次出现时，把它加入下一层
    让下一层成为新的待处理集合
释放工作线程，返回所有已访问的名称
```

## Solution

```java
import java.util.*;
import java.util.concurrent.*;

class HtmlParser {
    private final Map<String, List<String>> graph = new HashMap<>();

    HtmlParser(String[] urls, int[][] edges) {
        for (String name : urls) graph.put(name, new ArrayList<>());
        for (int[] edge : edges) graph.get(urls[edge[0]]).add(urls[edge[1]]);
    }

    public List<String> getUrls(String name) {
        return graph.getOrDefault(name, List.of());
    }
}

class Solution {
    public List<String> crawl(String startUrl, HtmlParser htmlParser) {
        String start = vertex(startUrl);
        String group = host(start);
        Set<String> seen = new LinkedHashSet<>();
        seen.add(start);
        List<String> layer = List.of(start);
        ExecutorService workers = Executors.newFixedThreadPool(4);
        try {
            while (!layer.isEmpty()) {
                List<Future<List<String>>> pending = new ArrayList<>();
                for (String node : layer) {
                    pending.add(workers.submit(() -> htmlParser.getUrls(node)));
                }
                List<String> next = new ArrayList<>();
                for (Future<List<String>> neighbors : pending) {
                    for (String label : neighbors.get()) {
                        String node = vertex(label);
                        if (group.equals(host(node)) && seen.add(node)) next.add(node);
                    }
                }
                layer = next;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        } catch (ExecutionException e) {
            throw new IllegalStateException(e.getCause());
        } finally {
            workers.shutdown();
        }
        return new ArrayList<>(seen);
    }

    private String vertex(String label) {
        int end = label.indexOf('#');
        return end < 0 ? label : label.substring(0, end);
    }

    private String host(String label) {
        int start = label.indexOf("://") + 3;
        int end = label.indexOf('/', start);
        return end < 0 ? label.substring(start) : label.substring(start, end);
    }
}
```
