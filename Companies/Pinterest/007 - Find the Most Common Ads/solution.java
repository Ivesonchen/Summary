import java.util.*;

class Solution {
    public List<String> getCommonAds(List<List<String>> impressions, int k) {
        Map<String, Integer> countByAd = new HashMap<>();
        for (List<String> impression : impressions) {
            String adId = impression.get(1);
            countByAd.put(adId, countByAd.getOrDefault(adId, 0) + 1);
        }

        PriorityQueue<String> heap = new PriorityQueue<>((a, b) -> {
            int countComparison = Integer.compare(countByAd.get(a), countByAd.get(b));
            if (countComparison != 0) {
                return countComparison;
            }
            return a.compareTo(b);
        });

        for (String adId : countByAd.keySet()) {
            heap.offer(adId);
            if (heap.size() > k) {
                heap.poll();
            }
        }

        List<String> result = new ArrayList<>();
        while (!heap.isEmpty()) {
            result.add(heap.poll());
        }
        Collections.reverse(result);
        return result;
    }
}
