import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> recommendFriends(int n, List<List<Integer>> friendships) {
        // Build adjacency list for friendships
        Set<Integer>[] map = new Set[n];
        for (int i = 0; i < n; i++) {
            map[i] = new HashSet<>();
        }
        for (List<Integer> friendship : friendships) {
            int u = friendship.get(0);
            int v = friendship.get(1);
            map[u].add(v);
            map[v].add(u);
        }
        
        List<Integer> result = new ArrayList<>();
        
        for (int user = 0; user < n; user++) {
            int best = -1;
            int maxCommon = 0;
            
            // Check all other users as potential recommendations
            for (int candidate = 0; candidate < n; candidate++) {
                if (candidate == user || map[user].contains(candidate)) {
                    continue;
                }
                
                // Count common friends between user and candidate
                Set<Integer> intersection = new HashSet<>(map[user]);
                intersection.retainAll(map[candidate]);
                int commonCount = intersection.size();
                
                // Update best recommendation based on common friends count and index
                if (commonCount > maxCommon || (commonCount == maxCommon && commonCount > 0 && (best == -1 || candidate < best))) {
                    maxCommon = commonCount;
                    best = candidate;
                }
            }
            
            result.add(best);
        }
        
        return result;
    }
}
