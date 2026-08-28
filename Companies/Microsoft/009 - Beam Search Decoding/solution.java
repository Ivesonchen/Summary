import java.util.*;

class Solution {
    public List<Integer> greedyDecode(List<List<Double>> scores) {
        List<Integer> result = new ArrayList<>();

        for (List<Double> stepScores : scores) {
            int bestToken = 0;
            double bestScore = stepScores.get(0);

            for (int token = 1; token < stepScores.size(); token++) {
                double score = stepScores.get(token);
                if (score > bestScore) {
                    bestScore = score;
                    bestToken = token;
                }
            }

            result.add(bestToken);
        }

        return result;
    }
}
