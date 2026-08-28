import java.util.*;
import java.math.*;

class Solution {
    private Map<Integer, Integer> sizeCache = new HashMap<>(); // Cache to store computed Fibonacci tree sizes

    public String findPath(int order, int source, int dest) {
        if (source == dest) {
            return "";
        }
        
        // Calculate the starting index of right subtree
        int rightSubtreeStart = fibTreeSize(order - 2) + 1;
        
        // If destination is root
        if (dest == 0) {
            // Find path from dest to source and reverse it (all moves become 'U')
            String reversePath = findPath(order, dest, source);
            return "U".repeat(reversePath.length());
        }
        
        // If source is root
        else if (source == 0) {
            if (isInLeftSubtree(order, dest)) {
                // Go left, then find path in left subtree, adjust dest index for left subtree (subtract 1 for root)
                return "L" + findPath(order - 2, source, dest - 1);
            } else {
                // Go right, then find path in right subtree, adjust dest index for right subtree
                return "R" + findPath(order - 1, source, dest - rightSubtreeStart);
            }
        }
        
        // If both source and dest are not root
        else {
            boolean sourceInLeft = isInLeftSubtree(order, source);
            boolean destInLeft = isInLeftSubtree(order, dest);
            
            if (sourceInLeft && destInLeft) {
                // Both in left subtree - recurse in left subtree
                return findPath(order - 2, source - 1, dest - 1);
            } else if (!sourceInLeft && !destInLeft) {
                // Both in right subtree - recurse in right subtree
                return findPath(order - 1, source - rightSubtreeStart, dest - rightSubtreeStart);
            } else {
                // Nodes in different subtrees - go via root
                return findPath(order, source, 0) + findPath(order, 0, dest);
            }
        }
    }

    public int fibTreeSize(int order) {
        if (sizeCache.containsKey(order)) {
            return sizeCache.get(order);
        }
        
        int size;
        if (order <= 1) {
            size = 1; // Base case
        } else {
            size = fibTreeSize(order - 2) + fibTreeSize(order - 1) + 1;
        }
        
        sizeCache.put(order, size);
        return size;
    }

    public boolean isInLeftSubtree(int order, int nodeId) {
        return nodeId >= 1 && nodeId <= fibTreeSize(order - 2);
    }
}
