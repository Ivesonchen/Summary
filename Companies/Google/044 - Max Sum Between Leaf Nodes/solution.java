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

public class Solution {
    int sum = Integer.MIN_VALUE;

    public int maxLeafToLeafSum(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int maxLeft = maxLeafToLeafSum(node.left);
        int maxRight = maxLeafToLeafSum(node.right);

        if (node.left != null && node.right != null) {
            int maxSumPathViaNode = maxLeft + maxRight + node.val;
            // Update the maximum sum path between
            // two leaves
            this.sum = Math.max(sum, maxSumPathViaNode);
            // Return the maximum sum from the current
            // node to a leaf
            return node.val + Math.max(maxLeft, maxRight);
        }

        // If only one child exists, return the sum
        // from the node to leaf
        return node.val + (node.left != null ? maxLeft : maxRight);
    }

    public int findMaxLeafToLeafSum(TreeNode root) {
        maxLeafToLeafSum(root);
        return sum;
    }
}
