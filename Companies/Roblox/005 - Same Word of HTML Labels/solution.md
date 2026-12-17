# Same Word of HTML Labels

| Field | Value |
| --- | --- |
| Company | Roblox |
| Difficulty | MEDIUM |
| Topics | STACK |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/roblox/coding-questions/68ae8e14c8631a6568126dd7/practice?questionId=68aebce1c8631a6568126eb4 |

## Problem

You are given the roots of two N-ary trees, each representing a hierarchical HTML-like label structure. In this structure, every label can contain either:

* A **non-empty string value**, which appears only in labels without any children, or
* **No string value** (empty or null `text`) but can group together one or more child labels, arranged from top to bottom.

A **leaf label** is any label that holds a non-empty string and does not contain any child labels. All other labels are simply used for grouping and their `text` should be considered empty or ignored.

Your task is to extract the text values of all leaf labels from top to bottom, and concatenate them in their appearance order within the structure.

Return `true` if the resulting strings for both label structures are **identical** (matching in both case and character order). Otherwise, return `false`.

The HTML label data structure is as follows:

```java
class HtmlLabel {
    String text;
    List<HtmlLabel> children;
    ...
}
```

**Constraints**
* Every leaf label contains a non-empty string of up to 100 characters.
* The top-to-bottom order of children must be preserved.
* 0 ≤ number of labels in each structure ≤ `$$10^5$$`

 **Example**
> **Input:**
> ```js
>      Label 1:
>          <root>
>              <container>
>                  <div> "He" </div>
>                  <div> "llo" </div>
>              </container>
>              <p> "World" </p>
>          </root>
>
>      Label 2:
>          <root>
>              <div> "Hello" </div>
>              <container>
>                  <span> "Wor" </span>
>                  <span> "ld" </span>
>              </container>
>          </root>
> ```
>
> **Output:**
> true
>
> **Explanation:**
> - In the first structure, the leaf labels are "He" + "llo" + "World" → "HelloWorld".
> - In the second, the leaves are "Hello" + "Wor" + "ld" → "HelloWorld".
>
> The final concatenated strings are equal.

## 推荐算法

**按孩子顺序遍历两棵树的叶子，比较拼接后的文本**

文本可以在不同位置拆成叶子，所以逐个比较叶子会把 He 与 Hello 误判为不同。先分别得到两棵树完整的阅读顺序，再区分大小写逐字符比较。用显式栈遍历，树很深时也不必递归。

设两棵树共有 n 个节点、叶子文本共 L 个字符。按孩子列表可随机访问计，时间 O(n + L)，栈和拼接文本共占 O(n + L) 空间。

## 伪代码

```text
分别从两个根提取文本，空根的文本为空串
    先把根压入栈，准备空的文本缓冲区
    每次取出栈顶标签
        若没有孩子且文字非空，就把文字追加到缓冲区
        若有孩子，忽略本层文字，按从下到上的顺序将非空孩子压栈
    栈清空时得到从上到下拼出的完整文本
返回两份文本是否完全相同，包括字母大小写
```

## Solution

```java
import java.util.*;

class HtmlLabel {
    String text;
    List<HtmlLabel> children;

    public HtmlLabel(String text) {
        this.text = text;
        this.children = null;
    }
}

public class Solution {
    public boolean sameWordOfHtmlLabels(HtmlLabel root1, HtmlLabel root2) {
        String str1 = getLeafConcatenation(root1);
        String str2 = getLeafConcatenation(root2);
        return str1.equals(str2);
    }

    private String getLeafConcatenation(HtmlLabel root) {
        if (root == null)
            return "";

        StringBuilder result = new StringBuilder();
        Stack<HtmlLabel> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            HtmlLabel current = stack.pop();

            // If it's a leaf node (has text and no children or empty children)
            if (current.text != null && !current.text.isEmpty()
                    && (current.children == null || current.children.isEmpty())) {
                result.append(current.text);
            }

            // Add children to stack in reverse order for left-to-right traversal
            if (current.children != null) {
                for (int i = current.children.size() - 1; i >= 0; i--) {
                    if (current.children.get(i) != null) {
                        stack.push(current.children.get(i));
                    }
                }
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }

    private static void test1() {
        System.out.println("===== Test 1: =====");

        // Label 1:
        // <root>
        //     <container>
        //         <div> "He" </div>
        //         <div> "llo" </div>
        //     </container>
        //     <p> "World" </p>
        // </root>

        HtmlLabel he = new HtmlLabel("He");
        HtmlLabel llo = new HtmlLabel("llo");
        HtmlLabel container1 = new HtmlLabel(null);
        container1.children = Arrays.asList(he, llo);

        HtmlLabel world = new HtmlLabel("World");
        HtmlLabel label1 = new HtmlLabel(null);
        label1.children = Arrays.asList(container1, world);

        // Label 2:
        // <root>
        //     <div> "Hello" </div>
        //     <container>
        //         <span> "Wor" </span>
        //         <span> "ld" </span>
        //     </container>
        // </root>

        HtmlLabel wor = new HtmlLabel("Wor");
        HtmlLabel ld = new HtmlLabel("ld");
        HtmlLabel container2 = new HtmlLabel(null);
        container2.children = Arrays.asList(wor, ld);

        HtmlLabel hello = new HtmlLabel("Hello");
        HtmlLabel label2 = new HtmlLabel(null);
        label2.children = Arrays.asList(hello, container2);

        boolean res1 = (new Solution()).sameWordOfHtmlLabels(label1, label2);
        System.out.println(res1); // Expected: true
    }

    private static void test2() {
        System.out.println("===== Test 2: =====");

        // Label 1:
        // <root>
        //     <div> "Hello" </div>
        //     <div> "World" </div>
        // </root>

        HtmlLabel hello = new HtmlLabel("Hello");
        HtmlLabel world = new HtmlLabel("World");
        HtmlLabel label1 = new HtmlLabel(null);
        label1.children = Arrays.asList(hello, world);

        // Label 2:
        // <root>
        //     <div> "Hello" </div>
        //     <div> "Earth" </div>
        // </root>

        HtmlLabel hello2 = new HtmlLabel("Hello");
        HtmlLabel earth = new HtmlLabel("Earth");
        HtmlLabel label2 = new HtmlLabel(null);
        label2.children = Arrays.asList(hello2, earth);

        boolean res2 = (new Solution()).sameWordOfHtmlLabels(label1, label2);
        System.out.println(res2); // Expected: false
    }

    private static void test3() {
        System.out.println("===== Test 3: =====");

        // Label 1:
        // <root>
        //     <section>
        //         <div>
        //             <span> "A" </span>
        //             <span> "B" </span>
        //         </div>
        //         <p> "C" </p>
        //     </section>
        //     <footer>
        //         <div> "D" </div>
        //         <div>
        //             <span> "E" </span>
        //             <span> "F" </span>
        //         </div>
        //     </footer>
        // </root>

        HtmlLabel a = new HtmlLabel("A");
        HtmlLabel b = new HtmlLabel("B");
        HtmlLabel divInSection = new HtmlLabel(null);
        divInSection.children = Arrays.asList(a, b);

        HtmlLabel c = new HtmlLabel("C");
        HtmlLabel section = new HtmlLabel(null);
        section.children = Arrays.asList(divInSection, c);

        HtmlLabel e = new HtmlLabel("E");
        HtmlLabel f = new HtmlLabel("F");
        HtmlLabel divInFooter = new HtmlLabel(null);
        divInFooter.children = Arrays.asList(e, f);

        HtmlLabel d = new HtmlLabel("D");
        HtmlLabel footer = new HtmlLabel(null);
        footer.children = Arrays.asList(d, divInFooter);

        HtmlLabel label1 = new HtmlLabel(null);
        label1.children = Arrays.asList(section, footer);

        // Label 2:
        // <root>
        //     <div> "AB" </div>
        //     <section>
        //         <p> "C" </p>
        //         <div> "DEF" </div>
        //     </section>
        // </root>

        HtmlLabel c2 = new HtmlLabel("C");
        HtmlLabel def = new HtmlLabel("DEF");
        HtmlLabel sectionTree2 = new HtmlLabel(null);
        sectionTree2.children = Arrays.asList(c2, def);

        HtmlLabel ab = new HtmlLabel("AB");
        HtmlLabel label2 = new HtmlLabel(null);
        label2.children = Arrays.asList(ab, sectionTree2);
        boolean res3 = (new Solution()).sameWordOfHtmlLabels(label1, label2);
        System.out.println(res3); // Expected: true
    }

    private static void test4() {
        System.out.println("===== Test 4: =====");

        // Label 1:
        // <root>
        //     <div> "Hello" </div>
        //     <div> "World" </div>
        //     <div> "Test" </div>
        // </root>

        HtmlLabel hello = new HtmlLabel("Hello");
        HtmlLabel world = new HtmlLabel("World");
        HtmlLabel test = new HtmlLabel("Test");
        HtmlLabel label1 = new HtmlLabel(null);
        label1.children = Arrays.asList(hello, world, test);

        // Label 2:
        // <root>
        //     <div> "HelloWorld" </div>
        // </root>

        HtmlLabel helloWorld = new HtmlLabel("HelloWorld");
        HtmlLabel label2 = new HtmlLabel(null);
        label2.children = Arrays.asList(helloWorld);

        boolean res4 = (new Solution()).sameWordOfHtmlLabels(label1, label2);
        System.out.println(res4); // Expected: false
    }

    private static void test5() {
        System.out.println("===== Test 5: =====");

        // Label 1: null (empty tree)
        HtmlLabel label1 = null;

        // Label 2:
        // <root>
        //     <div> "test" </div>
        // </root>

        HtmlLabel testNode = new HtmlLabel("test");
        HtmlLabel label2 = new HtmlLabel(null);
        label2.children = Arrays.asList(testNode);

        boolean res5 = (new Solution()).sameWordOfHtmlLabels(label1, label2);
        System.out.println(res5); // Expected: false
    }
}
```
