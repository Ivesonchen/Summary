# Design Pagination API

| Field | Value |
| --- | --- |
| Company | Lyft |
| Difficulty | MEDIUM |
| Topics | DESIGN |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/lyft/coding-questions/68771a5934c7f781dae2a98a/practice?questionId=68771a6734c7f781dae2a98b |

## Problem

Design a `PaginationAPI` to sequentially retrieve items from an external data source, `ExternalPaginatedAPI`.

The provided external class `ExternalPaginatedAPI` only allows you to fetch data by page number using the `getPage(int pageNum)` method. The number of items in each page is not fixed, and you do not have access to the entire dataset. You only have access to the provided API methods.

The external API is structured as follows:

```java
class ExternalPaginatedAPI {
    List<List<String>> pageContents;
    public ExternalPaginatedAPI(List<List<String>> pageContents) { ... }
    public List<String> getPage(int pageNum) { ... }
}
```

Implement the `PaginationAPI` class:

- `PaginationAPI(ExternalPaginatedAPI api)` Initializes the pagination state using the provided external API.
- `List<String> getNext(int n)` Returns the next n sequential items, continuing from where the last call ended. Internally, fetch new pages as needed to collect a sufficient number of items.

**Constraints:**
- The external API only allows access by page number.
- Pages contain variable numbers of items.
- Total items/pages unknown in advance.
- API must return the next `n` sequential items per request.

**Example**
> **Input:**
> [PaginationAPI, getNext, getNext, getNext]
>
> [[["apple", "banana", "cherry", "date"], ["elderberry", "fig", "grape", "honeydew", "kiwi", "lemon"], ["mango", "nectarine", "orange", "pear", "quince"]], [5], [8], [3]]
>
> **Output:**
> [[], ["apple", "banana", "cherry", "date", "elderberry"], ["fig", "grape", "honeydew", "kiwi", "lemon", "mango", "nectarine", "orange"], ["pear", "quince"]]
>
> **Explanation:**
>
> * `PaginationAPI api = new PaginationAPI(pageContents);`
> * `api.getNext(5);` // Returns ["apple", "banana", "cherry", "date", "elderberry"]. This takes 4 items from page 1 and 1 item from page 2.
> * `api.getNext(8);` // Returns ["fig", "grape", "honeydew", "kiwi", "lemon", "mango", "nectarine", "orange"]. This takes the remaining 5 items from page 2 and the first 3 items from page 3.
> * `api.getNext(3);`// Returns ["pear", "quince"]. Only 2 items remain on page 3, so both are returned.

## 推荐算法

**保存当前页和页内游标，按需跨页取数**

页长不固定，不能从累计条数推算下一页。保留当前页中第一个未返回的位置，读完才请求下一页。按给定的内存分页接口，页码从 1 开始，读到空页视为本次已无更多数据，即使没凑够 n 项也返回已有部分。

本次取出 r 项，请求 p 页，最大页长为 B。初始化时间 O(1)，不含页数据获取开销的读取时间 O(r + p + 1)，缓存一页占 O(B) 空间，返回列表占 O(r) 空间。

## 伪代码

```text
记录下一页页码为 1，缓存为空，页内位置为 0
每次 getNext 都从空结果开始，只要还没取够 n 项
    若缓存已读完，按下一页页码取一页，页码加一并重置页内位置
        若新页为空，停止本次读取
    比较还缺的条数和本页剩余条数，取其中较小值
    把这一段连续元素加入结果，推进页内位置并扣减需求
返回本次收集的元素，保留当前页未读部分供下次使用
```

## Solution

```java
import java.util.*;

class ExternalPaginatedApi {
    private List<List<String>> pageContents;

    public ExternalPaginatedApi(List<List<String>> pageContents) {
        this.pageContents = pageContents != null ? pageContents : new ArrayList<>();
    }

    public List<String> getExternalPaginatedData(int pageNum) {
        if (pageNum < 1 || pageNum > pageContents.size()) {
            return new ArrayList<>();
        }
        return pageContents.get(pageNum - 1);
    }
}

public class PaginationAPI {
    private ExternalPaginatedApi externalApi;
    private int currentPage;
    private List<String> pageBuffer;
    private int pagePos;  // Position within the current page buffer
    private int itemsReturned;  // Total items returned so far

    public PaginationAPI(ExternalPaginatedApi externalApi) {
        this.externalApi = externalApi;
        this.currentPage = 1;
        this.pageBuffer = new ArrayList<>();
        this.pagePos = 0;
        this.itemsReturned = 0;
    }

    public List<String> getNext(int n) {
        List<String> result = new ArrayList<>();
        while (n > 0) {
            // If buffer is empty, fetch the next page
            if (pageBuffer.isEmpty() || pagePos >= pageBuffer.size()) {
                pageBuffer = externalApi.getExternalPaginatedData(currentPage);
                currentPage++;
                pagePos = 0;
                if (pageBuffer.isEmpty()) {
                    break;  // No more data
                }
            }
            int take = Math.min(n, pageBuffer.size() - pagePos);
            result.addAll(pageBuffer.subList(pagePos, pagePos + take));
            pagePos += take;
            itemsReturned += take;
            n -= take;
        }
        return result;
    }

    public static void main(String[] args) {
        // Example 1
        List<List<String>> pageContents = Arrays.asList(
            Arrays.asList("apple", "banana", "cherry", "date"),
            Arrays.asList("elderberry", "fig", "grape", "honeydew", "kiwi", "lemon"),
            Arrays.asList("mango", "nectarine", "orange", "pear", "quince")
        );
        ExternalPaginatedApi externalApi = new ExternalPaginatedApi(pageContents);
        PaginationAPI api = new PaginationAPI(externalApi);
        System.out.println("========== Example 1 ==========");
        System.out.println("Next 5: " + api.getNext(5)); // Expected: ["apple", "banana", "cherry", "date", "elderberry"]
        System.out.println("Next 8: " + api.getNext(8)); // Expected: ["fig", "grape", "honeydew", "kiwi", "lemon", "mango", "nectarine", "orange"]
        System.out.println("Next 3: " + api.getNext(3)); // Expected: ["pear", "quince"]
        System.out.println();

        // Example 2
        pageContents = Arrays.asList(
            Arrays.asList("paris", "london", "tokyo"),
            Arrays.asList("berlin", "rome", "madrid", "amsterdam", "moscow", "dubai", "singapore"),
            Arrays.asList("cairo", "sydney", "toronto", "bangkok"),
            Arrays.asList("lima", "oslo")
        );
        externalApi = new ExternalPaginatedApi(pageContents);
        api = new PaginationAPI(externalApi);
        System.out.println("========== Example 2 ==========");
        System.out.println("Next 5: " + api.getNext(5)); // Expected: ["paris", "london", "tokyo", "berlin", "rome"]
        System.out.println("Next 8: " + api.getNext(8)); // Expected: ["madrid", "amsterdam", "moscow", "dubai", "singapore", "cairo", "sydney", "toronto"]
        System.out.println("Next 3: " + api.getNext(3)); // Expected: ["bangkok", "lima", "oslo"]
        System.out.println();

        // Example 3
        pageContents = Arrays.asList(
            Arrays.asList("red", "blue", "green", "yellow", "purple"),
            Arrays.asList("black", "white", "gray", "pink", "brown"),
            Arrays.asList("violet", "indigo", "teal", "magenta", "cyan")
        );
        externalApi = new ExternalPaginatedApi(pageContents);
        api = new PaginationAPI(externalApi);
        System.out.println("========== Example 3 ==========");
        System.out.println("Next 5: " + api.getNext(5)); // Expected: ["red", "blue", "green", "yellow", "purple"]
        System.out.println("Next 8: " + api.getNext(8)); // Expected: ["black", "white", "gray", "pink", "brown", "violet", "indigo", "teal"]
        System.out.println("Next 3: " + api.getNext(3)); // Expected: ["magenta", "cyan"]
        System.out.println();

        // Example 4
        pageContents = Arrays.asList(
            Arrays.asList("dog", "cat"),
            Arrays.asList("elephant", "tiger", "lion"),
            Arrays.asList("giraffe", "zebra", "monkey", "panda", "koala", "penguin")
        );
        externalApi = new ExternalPaginatedApi(pageContents);
        api = new PaginationAPI(externalApi);
        System.out.println("========== Example 4 ==========");
        System.out.println("Next 5: " + api.getNext(5)); // Expected: ["dog", "cat", "elephant", "tiger", "lion"]
        System.out.println("Next 8: " + api.getNext(8)); // Expected: ["giraffe", "zebra", "monkey", "panda", "koala", "penguin"]
        System.out.println("Next 3: " + api.getNext(3)); // Expected: []
        System.out.println();

        // Example 5
        pageContents = Arrays.asList(
            Arrays.asList("monday", "tuesday", "wednesday", "thursday"),
            Arrays.asList("friday", "saturday"),
            Arrays.asList("january", "february", "march", "april", "may"),
            Arrays.asList("june", "july", "august")
        );
        externalApi = new ExternalPaginatedApi(pageContents);
        api = new PaginationAPI(externalApi);
        System.out.println("========== Example 5 ==========");
        System.out.println("Next 5: " + api.getNext(5)); // Expected: ["monday", "tuesday", "wednesday", "thursday", "friday"]
        System.out.println("Next 8: " + api.getNext(8)); // Expected: ["saturday", "january", "february", "march", "april", "may", "june", "july"]
        System.out.println("Next 3: " + api.getNext(3)); // Expected: ["august"]
        System.out.println();

        // Example 6
        pageContents = Arrays.asList(
            Arrays.asList("soccer", "basketball", "tennis", "baseball", "volleyball", "golf"),
            Arrays.asList("piano", "guitar", "violin"),
            Arrays.asList("pizza", "pasta", "burger", "sushi"),
            Arrays.asList("coffee", "tea", "juice", "water", "soda")
        );
        externalApi = new ExternalPaginatedApi(pageContents);
        api = new PaginationAPI(externalApi);
        System.out.println("========== Example 6 ==========");
        System.out.println("Next 5: " + api.getNext(5)); // Expected: ["soccer", "basketball", "tennis", "baseball", "volleyball"]
        System.out.println("Next 8: " + api.getNext(8)); // Expected: ["golf", "piano", "guitar", "violin", "pizza", "pasta", "burger", "sushi"]
        System.out.println("Next 3: " + api.getNext(3)); // Expected: ["coffee", "tea", "juice"]
        System.out.println();
    }
}
```
