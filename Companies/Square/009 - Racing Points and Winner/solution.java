import java.util.*;

public class Solution {
    public List<List<String>> printCumulativeStandings(List<List<String>> races) {
        Map<String, Integer> scores = new HashMap<>();
        List<List<String>> result = new ArrayList<>();

        int[] points = {15, 10, 5, 0};

        for (int raceNum = 0; raceNum < races.size(); raceNum++) {
            List<String> race = races.get(raceNum);

            // Award points for this race
            for (int i = 0; i < race.size(); i++) {
                String rider = race.get(i);

                if (rider == null || rider.isEmpty()) {
                    continue;
                }

                int pointsEarned = i < points.length ? points[i] : 0;
                scores.put(rider, scores.getOrDefault(rider, 0) + pointsEarned);
            }

            // Get standings after this race
            List<List<String>> standings = getStandings(scores);
            List<String> raceStandings = new ArrayList<>();
            for (List<String> standing : standings) {
                String entry = standing.get(0) + ":" + standing.get(1);
                raceStandings.add(entry);
            }
            result.add(raceStandings);
        }

        return result;
    }

    private List<List<String>> getStandings(Map<String, Integer> scores) {
        List<Map.Entry<String, Integer>> sortedEntries = new ArrayList<>(scores.entrySet());

        sortedEntries.sort((a, b) -> {
            int pointCompare = b.getValue().compareTo(a.getValue()); // Descending points
            if (pointCompare != 0) {
                return pointCompare;
            }
            return a.getKey().compareTo(b.getKey()); // Ascending name
        });

        List<List<String>> standings = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : sortedEntries) {
            List<String> pair = new ArrayList<>();
            pair.add(entry.getKey());
            pair.add(String.valueOf(entry.getValue()));
            standings.add(pair);
        }

        return standings;
    }
}
