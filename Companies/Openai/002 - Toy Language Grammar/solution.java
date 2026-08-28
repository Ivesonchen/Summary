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
