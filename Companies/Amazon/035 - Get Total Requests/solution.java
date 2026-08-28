import java.util.*;
import java.math.*;

class Solution {
    public int[] getTotalRequests(int[] servers, int[] replaceIds, int[] newIds) {
        int n = servers.length;
        int[] ans = new int[n];

        Map<Integer, Integer> map = new HashMap<>();
        for (int server : servers) {
            map.put(server, map.getOrDefault(server, 0) + 1);
        }

        for (int i = 0; i < n; i++) {
            int oldId = replaceIds[i];
            int newId = newIds[i];

            int oldIdServerCount = map.get(oldId);
            map.remove(oldId);
            map.put(newId, map.getOrDefault(newId, 0) + oldIdServerCount);

            int sum = 0;
            for (int key : map.keySet()) {
                sum += key * map.get(key);
            }
            ans[i] = sum;
        }

        return ans;
     }
}
