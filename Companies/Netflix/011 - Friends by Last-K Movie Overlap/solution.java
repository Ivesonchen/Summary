import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> findFriends(List<String> customerIds, List<List<String>> movies, int k) {
        // Map from a sorted set of last-k movies to list of customer IDs
        Map<String, List<String>> groupMap = new HashMap<>();
        int n = customerIds.size();
        for (int i = 0; i < n; i++) {
            List<String> movieList = movies.get(i);
            // Take the last k movies
            List<String> suffix = movieList.subList(movieList.size() - k, movieList.size());
            List<String> suffixCopy = new ArrayList<>(suffix);
            Collections.sort(suffixCopy);
            String key = String.join("#", suffixCopy);
            if (!groupMap.containsKey(key)) {
                groupMap.put(key, new ArrayList<>());
            }
            groupMap.get(key).add(customerIds.get(i));
        }

        List<List<String>> res = new ArrayList<>();
        for (List<String> group : groupMap.values()) {
            if (group.size() >= 2) {
                res.add(group);
            }
        }
        return res;
    }
}
