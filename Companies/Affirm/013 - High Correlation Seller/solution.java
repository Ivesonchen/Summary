import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> highCorrelationSeller(List<List<String>> records) {
        Map<String, Map<String, Integer>> coOccur = new HashMap<>();
        
        Set<String> allSellers = new HashSet<>();
        for (List<String> record : records) {
            for (String seller : record) {
                allSellers.add(seller);
            }
        }
        
        // Iterate over each buying record
        for (List<String> record : records) {
            // For each seller in the record, count co-occurrence with others
            for (String seller : record) {
                if (!coOccur.containsKey(seller)) {
                    coOccur.put(seller, new HashMap<>());
                }
                for (String otherSeller : record) {
                    if (!seller.equals(otherSeller)) {
                        Map<String, Integer> innerMap = coOccur.get(seller);
                        innerMap.put(otherSeller, innerMap.getOrDefault(otherSeller, 0) + 1);
                    }
                }
            }
        }
        
        Map<String, List<String>> result = new HashMap<>();
        for (String seller : allSellers) {
            Map<String, Integer> freqMap = coOccur.get(seller);
            if (freqMap == null || freqMap.isEmpty()) {
                result.put(seller, new ArrayList<>());
            } else {
                List<String> sortedSellers = new ArrayList<>(freqMap.keySet());
                Collections.sort(sortedSellers, new Comparator<String>() {
                    public int compare(String s1, String s2) {
                        int cmp = Integer.compare(freqMap.get(s2), freqMap.get(s1));
                        if (cmp != 0) {
                            return cmp;
                        }
                        return s1.compareTo(s2);
                    }
                });
                result.put(seller, sortedSellers);
            }
        }
        
        List<String> sortedKey = new ArrayList<>(result.keySet());
        Collections.sort(sortedKey);
        List<List<String>> finalList = new ArrayList<>();
        for (String key : sortedKey) {
            finalList.add(result.get(key));
        }
        return finalList;
    }
}
