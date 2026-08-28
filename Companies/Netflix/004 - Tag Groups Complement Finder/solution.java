import java.util.*;
import java.math.*;

class Solution {
    public List<String> findComplementTags(List<List<String>> groups, List<String> filter) {
        Map<String, Set<Integer>> tagMap = new HashMap<>();
        
        // Build inverted index: tag -> group indices
        int i = 0;
        while (i < groups.size()) {
            List<String> group = groups.get(i);
            for (String tag : group) {
                tagMap.computeIfAbsent(tag, k -> new HashSet<>()).add(i);
            }
            i++;
        }
        
        // Deduplicate filters
        List<String> uniqueFilter = new ArrayList<>(new LinkedHashSet<>(filter));
        
        Set<String> filterSet;
        Set<Integer> validIdx;
        
        if (uniqueFilter.isEmpty()) {
            filterSet = new HashSet<>();
            validIdx = new HashSet<>();
            for (int idx = 0; idx < groups.size(); idx++) {
                validIdx.add(idx);
            }
        } else {
            for (String tag : uniqueFilter) {
                if (!tagMap.containsKey(tag)) {
                    return new ArrayList<>();
                }
            }
            
            // Intersect starting from the smallest posting list
            uniqueFilter.sort((t1, t2) -> Integer.compare(tagMap.get(t1).size(), tagMap.get(t2).size()));
            
            validIdx = new HashSet<>(tagMap.get(uniqueFilter.get(0)));
            int j = 1;
            while (j < uniqueFilter.size()) {
                String tag = uniqueFilter.get(j);
                validIdx.retainAll(tagMap.get(tag));
                if (validIdx.isEmpty()) {
                    return new ArrayList<>();
                }
                j++;
            }
            
            filterSet = new HashSet<>(uniqueFilter);
        }
        
        Set<String> resultSet = new HashSet<>();
        for (int idx : validIdx) {
            List<String> group = groups.get(idx);
            for (String tag : group) {
                if (!filterSet.contains(tag)) {
                    resultSet.add(tag);
                }
            }
        }
        
        return new ArrayList<>(resultSet);
    }
}
