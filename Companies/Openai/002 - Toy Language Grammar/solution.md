# Toy Language Grammar

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | HARD |
| Topics | RECURSION, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/69166e4e10632c00111ca0ea/practice?questionId=69166e5710632c00111ca0eb |

## Problem

You are working with a toy language grammar that supports three kinds of types: primitives, generics, and tuples. This system is used for defining function types, including parameter and return types.

* **Primitive types**: `"int"`, `"char"`, `"float"`
* **Generic types**: Strings following the pattern `"T"` plus a digit, such as `"T1"`, `"T2"`. A generic can stand for any type, including a tuple.
* **Tuple types**: Represented as a list of types, for example `["int", "T1", "char"]`. Tuples may be nested, such as `["int", "char", ["int", "T1"]]`.

A **Node** represents either a primitive, a generic, or a tuple.

A **Function** is described by its parameter list, `params`, and its return type, `returnType`. Both parameters and return type are represented as `Node` objects.

Your task is to implement the string representation of these types, following the exact format below:

* `Node.toString()` returns a string for the type:

  * For a primitive or generic, return its value directly, such as `"int"` or `"T2"`.
  * For a tuple, return its children in square brackets, separated by commas, such as `"[int,T1,char]"`. There should be **no extra spaces** between each child. Nested tuples must be handled recursively.

* `Function.toString()` returns the function type as `"[<param1>,<param2>,...] -> <returnType>"`, where parameters and return type are rendered using `Node.toString()`.

**Constraints:**

* All type names are valid.
* The `params` list and tuple children may be empty.
* Nesting is allowed to any depth within tuples.

**Example 1:**

> **Input:** Node representing primitive type "int".
> **Output:** "int"

**Example 2:**

> **Input:** Node representing tuple ["int", "T1", "char"].
> **Output:** "[int,T1,char]"

**Example 3:**

> **Input:** Function with params ["int", "T1", ["int", "T2"]] and return type "T1"
> **Output:** "[int,T1,[int,T2]] -> T1"

## 推荐算法

**递归格式化类型树，复用同一套元组拼接规则**

基本类型和泛型已是可以输出的名称。一个元组只负责本层方括号和逗号，子节点自行处理内部结构，这样嵌套和空元组无需另设语法。函数的参数列表也采用相同格式。

设输出长 L，嵌套层数 h。构造节点只保存引用，时间和空间各 O(1)。每层会复制子串，格式化最坏时间 O(L(h+1))，同时存活的缓冲和调用栈空间 O(L+h)。

## 伪代码

```text
建立节点时区分单个名称和有序子节点列表
格式化名称节点时直接返回原名称
格式化元组时先写左方括号
    依次递归格式化子节点，只在相邻项之间写逗号，不加空格
    补右方括号并返回，空元组得到 []
格式化函数时同样用方括号和逗号写出参数，空参数也保留 []
接上两侧各有一个空格的 -> 和格式化后的返回类型，返回完整字符串
```

## Solution

```java
import java.util.*;

class Node {
    private String value; // for primitive or generic types
    private List<Node> tuple; // for tuple types
    private boolean isTuple;

    public Node(String value) {
        this.value = value;
        this.isTuple = false;
    }

    public Node(List<Node> tuple) {
        this.tuple = tuple;
        this.isTuple = true;
    }

    @Override
    public String toString() {
        if (!isTuple) {
            return value;
        } else {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < tuple.size(); i++) {
                sb.append(tuple.get(i).toString());
                if (i < tuple.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }
}

class Function {
    private List<Node> params;
    private Node returnType;

    public Function(List<Node> params, Node returnType) {
        this.params = params;
        this.returnType = returnType;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < params.size(); i++) {
            sb.append(params.get(i).toString());
            if (i < params.size() - 1) {
                sb.append(",");
            }
        }
        sb.append("] -> ");
        sb.append(returnType.toString());
        return sb.toString();
    }
}

public class Solution {
    public static void main(String[] args) {
        nodeTest();
        functionTest();
    }

    private static void nodeTest() {
        System.out.println("===== Node Test =====");

        Node node1 = new Node("int");
        System.out.println(node1); // Expected: "int"

        Node node2 = new Node("char");
        System.out.println(node2); // Expected: "char"

        Node node3 = new Node("float");
        System.out.println(node3); // Expected: "float"

        Node node4 = new Node("T1");
        System.out.println(node4); // Expected: "T1"

        Node node7 = new Node(Arrays.asList(new Node("int"), new Node("T1"), new Node("char")));
        System.out.println(node7); // Expected: "[int,T1,char]"

        Node node8 = new Node(Arrays.asList(new Node("float"), new Node("T3")));
        System.out.println(node8); // Expected: "[float,T3]"

        Node node9 = new Node(Arrays.asList(new Node("int"), new Node("char"),
                new Node(Arrays.asList(new Node("int"), new Node("T1")))));
        System.out.println(node9); // Expected: "[int,char,[int,T1]]"

        Node node10 = new Node(Arrays.asList(new Node("int"),
                new Node(Arrays.asList(new Node("char"), new Node(Arrays.asList(new Node("float"), new Node("T1")))))));
        System.out.println(node10); // Expected: "[int,[char,[float,T1]]]"

        Node node11 = new Node(Arrays.asList(new Node(Arrays.asList(new Node("int"), new Node("char"))),
                new Node(Arrays.asList(new Node("T1"), new Node("T2"))),
                new Node(Arrays.asList(new Node("float"), new Node("T3")))));
        System.out.println(node11); // Expected: "[[int,char],[T1,T2],[float,T3]]"

        Node node12 = new Node(Arrays.asList(new Node("int")));
        System.out.println(node12); // Expected: "[int]"

        Node node13 = new Node(new ArrayList<>());
        System.out.println(node13); // Expected: "[]"

        Node node14 = new Node(Arrays.asList(new Node(Arrays.asList(new Node("int")))));
        System.out.println(node14); // Expected: "[[int]]"
    }

    private static void functionTest() {
        System.out.println("\n===== Function Test =====");

        Function func1 = new Function(Arrays.asList(new Node("int"), new Node("T1"),
                new Node(Arrays.asList(new Node("int"), new Node("T2")))), new Node("T1"));
        System.out.println(func1); // Expected: "[int,T1,[int,T2]] -> T1"

        Function func2 = new Function(Arrays.asList(new Node("char"), new Node("float")), new Node("int"));
        System.out.println(func2); // Expected: "[char,float] -> int"

        Function func3 = new Function(
                Arrays.asList(new Node(Arrays.asList(new Node("int"), new Node("char"))), new Node("T1"),
                        new Node(Arrays.asList(new Node("float"),
                                new Node(Arrays.asList(new Node("T2"), new Node("T3")))))),
                new Node(Arrays.asList(new Node("int"), new Node("T1"))));
        System.out.println(func3); // Expected: "[[int,char],T1,[float,[T2,T3]]] -> [int,T1]"

        Function func4 = new Function(Arrays.asList(new Node("int")), new Node("char"));
        System.out.println(func4); // Expected: "[int] -> char"

        Function func5 = new Function(new ArrayList<>(), new Node("int"));
        System.out.println(func5); // Expected: "[] -> int"

        Function func6 = new Function(Arrays.asList(new Node("int"), new Node(new ArrayList<>())), new Node("T1"));
        System.out.println(func6); // Expected: "[int,[]] -> T1"

        Function func7 = new Function(Arrays.asList(new Node("int")), new Node(new ArrayList<>()));
        System.out.println(func7); // Expected: "[int] -> []"
    }
}
```
