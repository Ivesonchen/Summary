/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
import java.util.*;
import java.math.*;

class Solution {
    public int findLargestNumber(TreeNode root1, TreeNode root2) {
        Stack<TreeNode> stack1 = new Stack<>();
        Stack<TreeNode> stack2 = new Stack<>();

        // Initialize stacks with the rightmost nodes of both trees
        pushNodeAndRightSubtreeToStack(stack1, root1);
        pushNodeAndRightSubtreeToStack(stack2, root2);

        // Traverse the stacks to find the greatest common number
        while (!stack1.isEmpty() && !stack2.isEmpty()) {
            TreeNode node1 = stack1.peek();
            TreeNode node2 = stack2.peek();

            if (node1.val == node2.val) {
                return node1.val;  // Found the greatest common number
            }

            if (node1.val < node2.val) {
                stack2.pop();
                pushNodeAndRightSubtreeToStack(stack2, node2.left);
            } else {
                stack1.pop();
                pushNodeAndRightSubtreeToStack(stack1, node1.left);
            }
        }

        return -1;  // No common number found
    }

    // Helper function to push a node and its right subtree onto the stack
    private void pushNodeAndRightSubtreeToStack(Stack<TreeNode> stack, TreeNode root) {
        while (root != null) {
            stack.push(root);
            root = root.right;
        }
    }
}
