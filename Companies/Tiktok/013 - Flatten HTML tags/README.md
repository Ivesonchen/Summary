# Flatten HTML tags

| Field | Value |
| --- | --- |
| Company | Tiktok |
| Difficulty | EASY |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/tiktok/coding-questions/685b112c6d39467927d2f283/practice?questionId=685b15536d39467927d2f285 |

## Problem

You are given a JSON-like object representing a rooted tree of HTML tags. The following class represents each node:

```java
class HtmlNode {
    String tag;
    List<HtmlNode> children;
}

```

* **tag**: a non-empty lowercase string.
* **children**: an array of zero or more child nodes.

Convert this tree into a valid HTML string by:

1. Rendering an opening tag using the node's actual tag name, such as `<div>`, `<p>`, or `<span>`.
2. Recursively rendering each child node in order.
3. Rendering a matching closing tag, like `</div>`, `</p>`, or `</span>`.

For example, if a node's tag is `"div"`, it should be rendered as `<div>...</div>`.

Return the flattened HTML nodes as a string. Every node must produce both opening and closing tags, even those without children.

**Constraints:**

* The tree has no cycles and always has a root.
* Total nodes ≤ 1000; depth ≤ 1000.
* No self-closing tags;

**Example 1**

> **Input:**
> * **HTML Structure:**
>
> ```
>       div
>      /   \
>    h1     p
>           |
>          span
> ```
>
> **Output:** 
> "\<div>\<h1>\</h1>\<p>\<span>\</span>\</p>\</div>"
>
> **Explanation:**
> Each node renders an opening and closing HTML tag. The "div" has two children:
>
> * "h1", which renders "\<h1>\</h1>".
> * "p", which wraps its child "span", resulting in "\<p>\<span>\</span>\</p>".   
>
>Final output is a concatenation of all tags in proper order.

**Example 2**

> **Input:**
>
> * **HTML Structure:**
>
> ```
> img
> ```
>
> **Output:**
> "\<img>\</img>"

**Example 3**

> **Input:**
>
> * **HTML Structure:**
>
> ```
>    html
>   /    \
> head  body
>  |     |
> title  div
>         | \
>         p h2
>         |  \ 
>       span em
> ```
>
> **Output:**
> "\<html>\<head>\<title>\</title>\</head>\<body>\<div>\<p>\<span>\</span>\<em>\</em>\</p>\<h2>\</h2>\</div>\</body>\</html>"

## Test cases

**Case 1**

```
Input:    arg0 = [["div", "1", "2"], ["h1"], ["p", "3"], ["span"]]
Expected: "<div><h1></h1><p><span></span></p></div>"
```

**Case 2**

```
Input:    arg0 = [["br"]]
Expected: "<br></br>"
```

**Case 3**

```
Input:    arg0 = [["html", "1"], ["body", "2"], ["div", "3"], ["p"]]
Expected: "<html><body><div><p></p></div></body></html>"
```

**Case 4**

```
Input:    arg0 = [["ul", "1", "2"], ["li"], ["li", "3"], ["span"]]
Expected: "<ul><li></li><li><span></span></li></ul>"
```

**Case 5**

```
Input:    arg0 = [["root", "1", "2", "3"], ["a"], ["b"], ["c"]]
Expected: "<root><a></a><b></b><c></c></root>"
```
