import java.util.*;

public class Solution {
    public List<Integer> findLinkedUsers(String[][] records, String[] weights, double threshold, int targetUserId) {
        // Parse header
        Map<String, Integer> fieldIndex = new HashMap<>();
        for (int i = 0; i < records[0].length; i++) {
            fieldIndex.put(records[0][i], i);
        }

        // Parse weights
        Map<String, Double> fieldWeight = new HashMap<>();
        for (String w : weights) {
            String[] parts = w.split(":");
            fieldWeight.put(parts[0], Double.parseDouble(parts[1]));
        }

        int idIndex = fieldIndex.get("id");
        Map<Integer, Integer> idRow = new HashMap<>(); // Build id -> row lookup
        for (int i = 1; i < records.length; i++) {
            int id = Integer.parseInt(records[i][idIndex]);
            idRow.put(id, i);
        }

        if (!idRow.containsKey(targetUserId)) {
            return new ArrayList<>();
        }
        
        int targetRow = idRow.get(targetUserId);

        String[] targetRecord = records[targetRow];

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i < records.length; i++) {
            int id = Integer.parseInt(records[i][idIndex]);
            if (id == targetUserId)
                continue;

            double similarity = 0.0;
            for (Map.Entry<String, Double> entry : fieldWeight.entrySet()) {
                String field = entry.getKey();
                double weight = entry.getValue();
                int colIndex = fieldIndex.get(field);
                if (records[i][colIndex].equals(targetRecord[colIndex])) {
                    similarity = similarity + weight;
                }
            }

            if (similarity >= threshold) {
                result.add(id);
            }
        }

        return result;
    }
}
