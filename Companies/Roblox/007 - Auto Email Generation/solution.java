import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> generateEmailBody(String[] detectedWords, String[][] categories,
            String[][] instructions) {
        Map<String, String> keywordToCategory = new HashMap<>();
        Map<String, String> categoryToInstruction = new HashMap<>();

        for (String[] category : categories) {
            keywordToCategory.put(category[0], category[1]);
        }

        for (String[] instruction : instructions) {
            categoryToInstruction.put(instruction[0], instruction[1].trim());
        }

        List<String> categoryOrder = new ArrayList<>();
        Map<String, Set<String>> categoryKeywords = new HashMap<>();

        for (String word : detectedWords) {
            String category = keywordToCategory.get(word);
            if (category != null) {
                // Track first occurrence of category
                if (!categoryKeywords.containsKey(category)) {
                    categoryOrder.add(category);
                    categoryKeywords.put(category, new HashSet<>());
                }
                categoryKeywords.get(category).add(word);
            }
        }

        // Build result
        List<List<String>> result = new ArrayList<>();
        for (String category : categoryOrder) {
            List<String> categoryResult = new ArrayList<>();

            List<String> sortedKeywords = new ArrayList<>(categoryKeywords.get(category));

            Collections.sort(sortedKeywords);
            String keywordsStr = "Detected Keywords: " + String.join(", ", sortedKeywords);
            categoryResult.add(keywordsStr);

            // Add instruction
            String instructionStr = "Instruction: " + categoryToInstruction.get(category);
            categoryResult.add(instructionStr);

            result.add(categoryResult);
        }

        return result;
    }
}
