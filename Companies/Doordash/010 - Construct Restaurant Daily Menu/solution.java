import java.util.*;

class Solution {
    static class Node {
        String key;
        int value;
        boolean isActive;
        List<Node> children;

        public Node(String key, int value, boolean isActive) {
            this.key = key;
            this.value = value;
            this.isActive = isActive;
            this.children = new ArrayList<>();
        }

        public boolean equals(Node node) {
            if (node == null) {
                return false;
            }
            return this.key.equals(node.key)
                    && this.value == node.value
                    && this.isActive == node.isActive;
        }

        @Override
        public String toString() {
            return this.key;
        }
    }

    public int getModifiedItems(Node oldMenu, Node newMenu) {
        // Count differences in the current node
        int count = 0;
        if (!isSameNode(oldMenu, newMenu)) {
            count++;
        }

        // Build maps for children by their keys for easier comparison
        Map<String, Node> oldChildrenMap = getChildNodesMap(oldMenu);
        Map<String, Node> newChildrenMap = getChildNodesMap(newMenu);

        // Check for changed or missing nodes from oldMenu in newMenu
        for (String key : oldChildrenMap.keySet()) {
            Node oldChild = oldChildrenMap.get(key);
            Node newChild = newChildrenMap.getOrDefault(key, null);
            count += getModifiedItems(oldChild, newChild);
        }

        // Check for newly added nodes in newMenu that didn't exist in oldMenu
        for (String key : newChildrenMap.keySet()) {
            if (!oldChildrenMap.containsKey(key)) {
                count += getModifiedItems(null, newChildrenMap.get(key));
            }
        }

        return count;
    }

    private boolean isSameNode(Node oldNode, Node newNode) {
        if (oldNode == null && newNode == null) {
            return true;
        }
        if (oldNode == null || newNode == null) {
            return false;
        }
        return oldNode.equals(newNode);
    }

    private Map<String, Node> getChildNodesMap(Node menu) {
        Map<String, Node> map = new HashMap<>();
        if (menu == null) {
            return map;
        }
        for (Node node : menu.children) {
            map.put(node.key, node);
        }
        return map;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    private static void test1(){
        // Existing tree
        //                           a(1, T)
        //                           /     \
        //                    b(2, T)     c(3, T)
        //                   /   |              \
        //            d(4, T) e(5, T)        f(6, T)
        //
        Node oldRoot = new Node("a", 1, true);
        Node b = new Node("b", 2, true);
        b.children.add(new Node("d", 4, true));
        b.children.add(new Node("e", 5, true));
        Node c = new Node("c", 3, true);
        c.children.add(new Node("f", 6, true));
        oldRoot.children.add(b);
        oldRoot.children.add(c);

        // New tree:
        //                  a(1, T)
        //                     |
        //                  c(3, F)
        //                     |
        //                 f(66, T)
        Node newRoot = new Node("a", 1, true);
        Node cNew = new Node("c", 3, false);
        cNew.children.add(new Node("f", 66, true));
        newRoot.children.add(cNew);

        Solution solution = new Solution();
        int result = solution.getModifiedItems(oldRoot, newRoot);
        System.out.println(String.format("Testcase 1: Result: %s, expected: 5", result));
    }

    private static void test2(){
        // Existing tree
        //                           a(1, T)
        //                            /    \
        //                    b(2, T)      c(3, T)
        //                   /    \           \
        //             d(4, T) e(5, T)     g(7, T)
        Node oldRoot = new Node("a", 1, true);
        Node b = new Node("b", 2, true);
        b.children.add(new Node("d", 4, true));
        b.children.add(new Node("e", 5, true));
        Node c = new Node("c", 3, true);
        c.children.add(new Node("g", 7, true));
        oldRoot.children.add(b);
        oldRoot.children.add(c);

        // New tree:
        //                        a(1, T)
        //                     /          \
        //                 b(2, T)         c(3, T)
        //              /     |    \              \
        //       d(4, T) e(5, T)  f(6, T)      g(7, F)
        //
        Node newRoot = new Node("a", 1, true);
        Node bNew = new Node("b", 2, true);
        bNew.children.add(new Node("d", 4, true));
        bNew.children.add(new Node("e", 5, true));
        bNew.children.add(new Node("f", 6, true));
        Node cNew = new Node("c", 3, true);
        cNew.children.add(new Node("g", 7, false));
        newRoot.children.add(bNew);
        newRoot.children.add(cNew);

        Solution solution = new Solution();
        int result = solution.getModifiedItems(oldRoot, newRoot);
        System.out.println(String.format("Testcase 2: Result: %s, expected: 2", result));
    }

    private static void test3(){
        // Existing tree:
        //         a(1, T)
        //       /       \
        //     b(2, T)   c(3, T)
        //   /      \
        // d(4, T)  e(5, T)
        Node oldRoot = new Node("a", 1, true);
        Node b = new Node("b", 2, true);
        Node c = new Node("c", 3, true);
        b.children.add(new Node("d", 4, true));
        b.children.add(new Node("e", 5, true));
        oldRoot.children.add(b);
        oldRoot.children.add(c);

        // New tree:
        //         a(1, T)
        //       /       \
        //     b(2, T)   c(3, T)
        //   /               \
        // d(4, T)           e(5, T)
        Node newRoot = new Node("a", 1, true);
        Node bNew = new Node("b", 2, true);
        Node cNew = new Node("c", 3, true);
        bNew.children.add(new Node("d", 4, true));
        cNew.children.add(new Node("e", 5, true));
        newRoot.children.add(bNew);
        newRoot.children.add(cNew);

        Solution solution = new Solution();
        int result = solution.getModifiedItems(oldRoot, newRoot);
        System.out.println(String.format("Testcase 3: Result: %s, expected: 2", result));
    }
}
