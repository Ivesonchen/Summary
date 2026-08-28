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
