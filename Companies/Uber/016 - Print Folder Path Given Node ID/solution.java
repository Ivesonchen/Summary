import java.util.*;
import java.math.*;

class Solution {
    public String findFolderPath(List<Integer> idList, List<List<Integer>> children, List<String> nameList, int targetId) {
        int n = idList.size();
        Map<Integer, String> idToName = new HashMap<>();
        Map<Integer, Integer> parentMap = new HashMap<>();
        
        for (int i = 0; i < n; i++) {
            int nodeId = idList.get(i);
            idToName.put(nodeId, nameList.get(i));
        }
        
        // Build parent map
        for (int i = 0; i < n; i++) {
            int nodeId = idList.get(i);
            for (int childId : children.get(i)) {
                parentMap.put(childId, nodeId);
            }
        }
        
        // Check if targetId exists
        if (!idToName.containsKey(targetId)) {
            return "";
        }
        
        // Find path from targetId to root by backtracking
        List<String> path = new ArrayList<>();
        int currentId = targetId;
        
        while (idToName.containsKey(currentId)) {
            path.add(idToName.get(currentId));
            if (!parentMap.containsKey(currentId)) {
                // Reached a root node
                break;
            }
            currentId = parentMap.get(currentId);
        }
        
        // Reverse to get root-to-target path
        Collections.reverse(path);
        
        return String.join(",", path);
    }
}
