import java.util.*;

class Node {
    Integer val;
    List<Node> children;
    
    public Node(Integer val, List<Node> children) {
        this.val = val;
        this.children = children != null ? children : new ArrayList<>();
    }
    
    public Node(Integer val) {
        this(val, null);
    }
}

public class Solution {
    public int getLevelWithMaxNodes(Node root) {
        if (root == null) {
            return 0;
        }

        LinkedList<Node> queue = new LinkedList<>();
        queue.offer(root);
        int maxNodes = 0;
        int resultLevel = 0;
        int level = 1;

        while (!queue.isEmpty()) {
            int numNodesInLevel = queue.size();

            // If the current level has more nodes, update maxNodes and resultLevel
            if (numNodesInLevel > maxNodes) {
                maxNodes = numNodesInLevel;
                resultLevel = level;
            }

            for (int i = 0; i < numNodesInLevel; i++) {
                Node node = queue.poll();
                for (Node child : node.children) {
                    queue.offer(child);
                }
            }
            
            level += 1;
        }
        
        return resultLevel;
    }

    // Helper function to build an N-ary tree from a list (level-order serialization)
    public static Node buildTree(List<Integer> data) {
        if (data == null || data.isEmpty() || data.get(0) == null) {
            return null;
        }

        Node root = new Node(data.get(0));
        LinkedList<Node> queue = new LinkedList<>();
        queue.offer(root);
        
        int i = 2;
        while (!queue.isEmpty() && i < data.size()) {
            Node parent = queue.poll();
            
            while (i < data.size() && data.get(i) != null) {
                Node child = new Node(data.get(i));
                parent.children.add(child);
                queue.offer(child);
                i += 1;
            }
            
            i += 1;
        }
                
        return root;
    }

    public static void main(String[] args) {
        System.out.println("===== Test 1 =====");
        //        1
        //     /  |  \
        //    2   3   4
        //   / \     / \
        //  5   6   7   8
        //     / \   \
        //    9  10  11
        List<Integer> data1 = Arrays.asList(1, null, 2, 3, 4, null, 5, 6, null, null, 7, 8, null, null, 9, 10, null, 11);
        Node root1 = buildTree(data1);
        Solution solver1 = new Solution();
        int result1 = solver1.getLevelWithMaxNodes(root1);
        System.out.println("Level with max nodes: " + result1);  // Expected: 3

        System.out.println("\n===== Test 2 =====");
        //   1
        //   |
        //   2
        //   |
        //   3
        //   |
        //   4
        List<Integer> data2 = Arrays.asList(1, null, 2, null, 3, null, 4);
        Node root2 = buildTree(data2);
        Solution solver2 = new Solution();
        int result2 = solver2.getLevelWithMaxNodes(root2);
        System.out.println("Level with max nodes: " + result2);  // Expected: 1

        System.out.println("\n===== Test 3 =====");
        //      1
        //    / | \
        //   3  2  4
        List<Integer> data3 = Arrays.asList(1, null, 3, 2, 4);
        Node root3 = buildTree(data3);
        Solution solver3 = new Solution();
        int result3 = solver3.getLevelWithMaxNodes(root3);
        System.out.println("Level with max nodes: " + result3);  // Expected: 2

        System.out.println("\n===== Test 4 =====");
        //      1
        // / | | | | \
        // 2  3 4 5 6  7
        List<Integer> data4 = Arrays.asList(1, null, 2, 3, 4, 5, 6, 7);
        Node root4 = buildTree(data4);
        Solution solver4 = new Solution();
        int result4 = solver4.getLevelWithMaxNodes(root4);
        System.out.println("Level with max nodes: " + result4);  // Expected: 2

        System.out.println("\n===== Test 5 =====");
        Node root5 = buildTree(Arrays.asList(1));
        Solution solver5 = new Solution();
        int result5 = solver5.getLevelWithMaxNodes(root5);
        System.out.println("Level with max nodes: " + result5);  // Expected: 1

        System.out.println("\n===== Test 6 =====");
        Node root6 = buildTree(new ArrayList<>());
        Solution solver6 = new Solution();
        int result6 = solver6.getLevelWithMaxNodes(root6);
        System.out.println("Level with max nodes: " + result6);  // Expected: 0

        System.out.println("\n===== Test 7 =====");
        //      1
        //    / | \
        //   2  3  4
        //  /\  |
        // 5  6 7
        List<Integer> data7 = Arrays.asList(1, null, 2, 3, 4, null, 5, 6, null, 7);
        Node root7 = buildTree(data7);
        Solution solver7 = new Solution();
        int result7 = solver7.getLevelWithMaxNodes(root7);
        System.out.println("Level with max nodes: " + result7);  // Expected: 2
    }
}
