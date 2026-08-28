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
    private int minSumFound;
    private List<Integer> minSumPath;

    public List<Integer> findMinPath(TreeNode root) {
        this.minSumFound = Integer.MAX_VALUE;
        this.minSumPath = new ArrayList<>();

        if (root == null) {
            return new ArrayList<>();
        }

        // Start the recursive Depth First Search
        this.dfsHelper(root, 0, new ArrayList<Integer>());

        return this.minSumPath;
    }

    public void dfsHelper(TreeNode node, int currentSum, List<Integer> currentPath) {
        currentSum += node.val;
        currentPath.add(node.val);

        if (node.left == null && node.right == null) {
            if (currentSum < this.minSumFound) {
                this.minSumFound = currentSum;
                this.minSumPath = new ArrayList<>(currentPath);
            }
        }

        // Recurse
        if (node.left != null) {
            this.dfsHelper(node.left, currentSum, currentPath);
        }
        if (node.right != null) {
            this.dfsHelper(node.right, currentSum, currentPath);
        }

        // Backtrack
        currentPath.remove(currentPath.size() - 1);
    }
}
