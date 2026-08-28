import java.util.*;

class Solution {
    public int bestGroupIndex(double[] similarityScores, List<List<Integer>> groups, int k) {
        int bestIdx = -1;
        double bestScore = -1.0;

        for (int idx = 0; idx < groups.size(); idx++) {
            List<Integer> group = groups.get(idx);
            // Min-heap for top k scores
            PriorityQueue<Double> minHeap = new PriorityQueue<>();
            for (int movieId : group) {
                double score = similarityScores[movieId];
                if (minHeap.size() < k) {
                    minHeap.offer(score);
                } else if (score > minHeap.peek()) {
                    minHeap.poll();
                    minHeap.offer(score);
                }
            }
            // Sum top k scores
            double sum = 0;
            for (double val : minHeap) {
                sum += val;
            }
            if (sum > bestScore || (sum == bestScore && idx < bestIdx)) {
                bestScore = sum;
                bestIdx = idx;
            }
        }
        return bestIdx;
    }
}
