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
