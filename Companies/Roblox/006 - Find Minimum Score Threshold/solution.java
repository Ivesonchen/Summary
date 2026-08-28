import java.util.*;
import java.math.*;

class Solution {
    public int findMinScore(List<List<String>> games, double threshold) {
        Map<Integer, int[]> map = new HashMap<>(); // Key: score, value: [totalCount, loseCount]
        int totalCount = 0, loseCount = 0;

        // Count games and "lose" games for each score
        for (List<String> game : games) {
            int gameScore = Integer.parseInt(game.get(0));
            String result = game.get(1);

            int[] countArray;
            if (map.containsKey(gameScore)) {
                countArray = map.get(gameScore);
            } else {
                countArray = new int[2];
                map.put(gameScore, countArray);
            }
            
            countArray[0] += 1;
            
            if ("lose".equals(result)) {
                countArray[1] += 1;
                loseCount += 1;
            }
            totalCount += 1;
        }

        if (totalCount > 0 && (double) loseCount / totalCount >= threshold) {
            return 0;
        }

        List<Integer> sortedScores = new ArrayList<>(map.keySet());
        Collections.sort(sortedScores);

        int remainingGameCount = totalCount;
        int remainingLoseCount = loseCount;

        // Scan thresholds in increasing score order
        for (int score : sortedScores) {
            int[] countsForScore = map.get(score);
            remainingGameCount -= countsForScore[0];
            remainingLoseCount -= countsForScore[1];

            if (remainingGameCount == 0) {
                break; // No games left at or above this threshold
            }
            
            double loseRatio = (double) remainingLoseCount / remainingGameCount;
            if (loseRatio >= threshold) {
                return score + 1;
            }
        }
        return -1;
    }
}
