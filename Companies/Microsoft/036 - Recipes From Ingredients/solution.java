import java.util.*;
import java.math.*;

class Solution {
    public int countAvailableRecipes(String[] recipes, String ingredients) {
        int count = 0;
        Map<Character, Integer> ingredientMap = getCharCountMap(ingredients);

        // Iterate over each recipe and check if it can be made
        for (String recipe : recipes) {
            Map<Character, Integer> recipeMap = getCharCountMap(recipe);

            if (canMakeRecipe(recipeMap, ingredientMap)) {
                count++;
            }
        }
        return count;
    }

    public Map<Character, Integer> getCharCountMap(String str) {
        Map<Character, Integer> charCount = new HashMap<>();
        for (char c : str.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }
        return charCount;
    }

    // Checks if a recipe can be made with the available ingredients.
    public boolean canMakeRecipe(Map<Character, Integer> recipeMap, Map<Character, Integer> ingredientMap) {
        for (Map.Entry<Character, Integer> entry : recipeMap.entrySet()) {
            char c = entry.getKey();
            int required = entry.getValue();
            int available = ingredientMap.getOrDefault(c, 0);
            
            if (available < required) {
                return false;
            }
        }
        return true;
    }
}
