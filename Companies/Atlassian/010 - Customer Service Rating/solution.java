import java.util.*;
import java.math.*;

public class CustomerSupportSystem {
    // month -> agentId -> list of scores
    private Map<String, Map<String, List<Integer>>> ratings;

    public CustomerSupportSystem() {
        this.ratings = new HashMap<>();
    }

    public void addRating(String agentId, int score, String month) {
        if (!ratings.containsKey(month)) {
            ratings.put(month, new HashMap<>());
        }

        Map<String, List<Integer>> monthRatings = ratings.get(month);
        if (!monthRatings.containsKey(agentId)) {
            monthRatings.put(agentId, new ArrayList<>());
        }

        monthRatings.get(agentId).add(score);
    }

    // Get agent average ratings across ALL months
    public List<List<String>> getAgentAverageRatings() {
        Map<String, List<Integer>> allRatings = new HashMap<>();

        for (Map<String, List<Integer>> monthRatings : ratings.values()) {
            for (Map.Entry<String, List<Integer>> entry : monthRatings.entrySet()) {
                String agentId = entry.getKey();
                if (!allRatings.containsKey(agentId)) {
                    allRatings.put(agentId, new ArrayList<>());
                }
                allRatings.get(agentId).addAll(entry.getValue());
            }
        }

        return calculateAndFormatRatings(allRatings);
    }

    // Get agent average ratings for a specific month
    public List<List<String>> getAgentAverageMonthRatings(String month) {
        List<List<String>> result = new ArrayList<>();

        if (!ratings.containsKey(month)) {
            return result;
        }

        Map<String, List<Integer>> monthRatings = ratings.get(month);
        return calculateAndFormatRatings(monthRatings);
    }

    // Helper method to calculate averages and format results
    private List<List<String>> calculateAndFormatRatings(Map<String, List<Integer>> agentRatings) {
        List<List<String>> result = new ArrayList<>();

        // Calculate averages for each agent
        List<String[]> tempResult = new ArrayList<>();
        for (Map.Entry<String, List<Integer>> entry : agentRatings.entrySet()) {
            String agentId = entry.getKey();
            List<Integer> scores = entry.getValue();

            double sum = 0;
            for (int score : scores) {
                sum += score;
            }
            double average = sum / scores.size();

            // Round half up to 1 decimal place
            double roundedAverage = Math.round(average * 10) / 10.0;

            tempResult.add(new String[] {agentId, String.valueOf(roundedAverage)});
        }

        // Sort by average score (high to low), then by agentId (lexicographically ascending)
        tempResult.sort((a, b) -> {
            double avgA = Double.parseDouble(a[1]);
            double avgB = Double.parseDouble(b[1]);
            int scoreComparison = Double.compare(avgB, avgA); 
            if (scoreComparison != 0) {
                return scoreComparison;
            }
            return a[0].compareTo(b[0]); 
        });

        // Convert to list of strings format
        for (String[] agentData : tempResult) {
            List<String> agentRating = new ArrayList<>();
            agentRating.add(agentData[0]); 
            agentRating.add(String.format("%.1f", Double.parseDouble(agentData[1]))); 
            result.add(agentRating);
        }

        return result;
    }
}
