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

## 推荐算法

**深度优先遍历，在进入和离开节点时写成对标签**

父节点的两个标签必须包住它的全部子树，兄弟节点则按给定次序串接。递归进入时写开始标签，回到父节点前再写结束标签。所有层共用一个缓冲区，不必反复拼接子树字符串。

输出字符串长 L，树高 h。时间 O(L)，递归栈空间 O(h)，计入输出缓冲共占 O(L + h) 空间。

## 伪代码

```text
创建空字符缓冲区，从根开始渲染
进入一个节点时，按实际名称写入 <标签名>
    按原顺序遍历子节点，对每个孩子完整执行同样的渲染过程
所有孩子处理完后，写入与该节点同名的 </标签名>
若没有孩子，两个标签紧邻，仍不使用自闭合形式
根的结束标签写完后，返回缓冲区中的完整字符串
```

## Solution

```java
import java.util.*;

class HtmlNode {
    String tag;
    List<HtmlNode> children;

    HtmlNode(String tag) {
        this.tag = tag;
        this.children = new ArrayList<>();
    }

    HtmlNode(String tag, List<HtmlNode> children) {
        this.tag = tag;
        this.children = children;
    }
}

public class Solution {
    public String renderHTML(HtmlNode root) {
        StringBuilder sb = new StringBuilder();
        dfs(root, sb);
        return sb.toString();
    }

    private void dfs(HtmlNode node, StringBuilder sb) {
        // opening tag
        sb.append("<").append(node.tag).append(">");
        for (HtmlNode child : node.children) {
            dfs(child, sb);
        }
        // closing tag
        sb.append("</").append(node.tag).append(">");
    }

    public static void main(String[] args) {
        System.out.print("========== Test 1 ===========\n");
        test1();
        System.out.print("========== Test 2 ===========\n");
        test2();
        System.out.print("========== Test 3 ===========\n");
        test3();
        System.out.print("========== Test 4 ===========\n");
        test4();
        System.out.print("========== Test 5 ===========\n");
        test5();
    }
    private static void test1() {
        /*
        {
            "tag":"div",
            "children":[
                {
                    "tag":"h1",
                    "children":[

                    ]
                },
                {
                    "tag":"p",
                    "children":[
                        {
                            "tag":"span",
                            "children":[

                            ]
                        }
                    ]
                }
            ]
        }
        */

        //
        // The HTML structure is:
        //
        // div
        // /   \
        // h1   p
        // |
        // span
        HtmlNode h1 = new HtmlNode("h1");
        HtmlNode span1 = new HtmlNode("span");
        HtmlNode p1 = new HtmlNode("p");
        p1.children = Arrays.asList(span1);
        HtmlNode div1 = new HtmlNode("div");
        div1.children = Arrays.asList(h1, p1);

        System.out.println((new Solution()).renderHTML(div1));
        // Expected: "<div><h1></h1><p><span></span></p></div>"
    }
    private static void test2() {
        /*
        {
            "tag":"img",
            "children":[

            ]
        }
        */

        // The HTML structure is:
        //
        // img
        HtmlNode img = new HtmlNode("img");
        System.out.println((new Solution()).renderHTML(img));
        // Expected: "<img></img>"
    }
    private static void test3() {
        /*
        {
            "tag":"html",
            "children":[
                {
                    "tag":"head",
                    "children":[
                        {
                            "tag":"title",
                            "children":[

                            ]
                        }
                    ]
                },
                {
                    "tag":"body",
                    "children":[
                        {
                            "tag":"div",
                            "children":[
                                {
                                    "tag":"p",
                                    "children":[
                                        {
                                            "tag":"span",
                                            "children":[

                                            ]
                                        },
                                        {
                                            "tag":"em",
                                            "children":[

                                            ]
                                        }
                                    ]
                                },
                                {
                                    "tag":"h2",
                                    "children":[

                                    ]
                                }
                            ]
                        }
                    ]
                }
            ]
        }

        */
        // The HTML structure is:
        //
        //   html
        //  /    \
        // head body
        //  |     |
        // title div
        //       / \
        //      p   h2
        //     /     |
        //    span   em
        HtmlNode title = new HtmlNode("title");
        HtmlNode head = new HtmlNode("head");
        head.children = Arrays.asList(title);

        HtmlNode span2 = new HtmlNode("span");
        HtmlNode em = new HtmlNode("em");
        HtmlNode p2 = new HtmlNode("p");
        p2.children = Arrays.asList(span2, em);

        HtmlNode h2 = new HtmlNode("h2");
        HtmlNode div2 = new HtmlNode("div");
        div2.children = Arrays.asList(p2, h2);

        HtmlNode body = new HtmlNode("body");
        body.children = Arrays.asList(div2);

        HtmlNode html = new HtmlNode("html");
        html.children = Arrays.asList(head, body);

        System.out.println((new Solution()).renderHTML(html));
        // Expected: "<html><head><title></title></head><body><div><p><span></span><em></em></p><h2></h2></div></body></html>"

    }
    private static void test4() {
        /*
        {
            "tag":"ul",
            "children":[
                {
                    "tag":"li",
                    "children":[
                        {
                            "tag":"a",
                            "children":[

                            ]
                        }
                    ]
                },
                {
                    "tag":"li",
                    "children":[
                        {
                            "tag":"span",
                            "children":[

                            ]
                        },
                        {
                            "tag":"strong",
                            "children":[

                            ]
                        }
                    ]
                },
                {
                    "tag":"li",
                    "children":[
                        {
                            "tag":"div",
                            "children":[
                                {
                                    "tag":"p",
                                    "children":[

                                    ]
                                }
                            ]
                        }
                    ]
                }
            ]
        }

        */
        // The HTML structure is:
        //
        //     ul
        //    / |  \
        //   li li   li
        //   |  |     |   \
        //   a span  strong div
        //                   |
        //                   p
        HtmlNode a = new HtmlNode("a");
        HtmlNode li1 = new HtmlNode("li");
        li1.children = Arrays.asList(a);

        HtmlNode span3 = new HtmlNode("span");
        HtmlNode strong = new HtmlNode("strong");
        HtmlNode li2 = new HtmlNode("li");
        li2.children = Arrays.asList(span3, strong);

        HtmlNode p3 = new HtmlNode("p");
        HtmlNode div3 = new HtmlNode("div");
        div3.children = Arrays.asList(p3);
        HtmlNode li3 = new HtmlNode("li");
        li3.children = Arrays.asList(div3);

        HtmlNode ul = new HtmlNode("ul");
        ul.children = Arrays.asList(li1, li2, li3);

        System.out.println((new Solution()).renderHTML(ul));
    }
    private static void test5() {
        /*
        {
            "tag":"section",
            "children":[
                {
                    "tag":"header",
                    "children":[
                        {
                        "tag":"h1",
                        "children":[

                        ]
                        },
                        {
                            "tag":"nav",
                            "children":[
                                {
                                    "tag":"ul",
                                    "children":[

                                    ]
                                }
                            ]
                        }
                    ]
                },
                {
                    "tag":"article",
                    "children":[
                        {
                            "tag":"p",
                            "children":[
                                {
                                    "tag":"span",
                                    "children":[

                                    ]
                                }
                            ]
                        },
                        {
                            "tag":"footer",
                            "children":[
                                {
                                    "tag":"small",
                                    "children":[

                                    ]
                                }
                            ]
                        }
                    ]
                },
                {
                    "tag":"aside",
                    "children":[
                        {
                            "tag":"div",
                            "children":[
                                {
                                    "tag":"h3",
                                    "children":[

                                    ]
                                },
                                {
                                    "tag":"p",
                                    "children":[

                                    ]
                                }
                            ]
                        }
                    ]
                }
            ]
        }

        */
        // The HTML structure is:
        //
        //         section
        //        /    |     \
        //    header article aside
        //    / |       |      |
        //  h1 nav      |     div
        //      |      / \     | \
        //     ul     p footer h3 p
        //            |     |
        //           span small
        HtmlNode h1_2 = new HtmlNode("h1");
        HtmlNode ul2 = new HtmlNode("ul");
        HtmlNode nav = new HtmlNode("nav");
        nav.children = Arrays.asList(ul2);
        HtmlNode header = new HtmlNode("header");
        header.children = Arrays.asList(h1_2, nav);

        HtmlNode span4 = new HtmlNode("span");
        HtmlNode p4 = new HtmlNode("p");
        p4.children = Arrays.asList(span4);
        HtmlNode small = new HtmlNode("small");
        HtmlNode footer = new HtmlNode("footer");
        footer.children = Arrays.asList(small);
        HtmlNode article = new HtmlNode("article");
        article.children = Arrays.asList(p4, footer);

        HtmlNode h3 = new HtmlNode("h3");
        HtmlNode p5 = new HtmlNode("p");
        HtmlNode div4 = new HtmlNode("div");
        div4.children = Arrays.asList(h3, p5);
        HtmlNode aside = new HtmlNode("aside");
        aside.children = Arrays.asList(div4);

        HtmlNode section = new HtmlNode("section");
        section.children = Arrays.asList(header, article, aside);

        System.out.println((new Solution()).renderHTML(section));
        // Expected: "<section><header><h1></h1><nav><ul></ul></nav></header><article><p><span></span></p><footer><small></small></footer></article><aside><div><h3></h3><p></p></div></aside></section>"
    }
}
```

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
