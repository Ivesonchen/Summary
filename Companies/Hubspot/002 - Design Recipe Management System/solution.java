import java.util.*;

class Recipe {
    final String id;
    String name;
    List<String> ingredients;
    List<String> steps;

    Recipe(String id, String name, List<String> ingredients, List<String> steps) {
        this.id = id;
        this.name = name;
        this.ingredients = new ArrayList<>(ingredients);
        this.steps = new ArrayList<>(steps);
    }
}

class RecipeManager {
    private final Map<String, Recipe> recipesById;
    private final Map<String, String> idByLowerName;
    private int nextId;

    public RecipeManager() {
        this.recipesById = new LinkedHashMap<>();
        this.idByLowerName = new HashMap<>();
        this.nextId = 1;
    }

    public String addRecipe(String name, List<String> ingredients, List<String> steps) {
        String key = name.toLowerCase();
        if (idByLowerName.containsKey(key)) {
            return "";
        }

        String id = "recipe" + nextId;
        nextId++;

        Recipe recipe = new Recipe(id, name, ingredients, steps);
        recipesById.put(id, recipe);
        idByLowerName.put(key, id);

        return id;
    }

    public List<String> getRecipe(String recipeId) {
        Recipe recipe = recipesById.get(recipeId);
        if (recipe == null) {
            return new ArrayList<>();
        }

        List<String> result = new ArrayList<>();
        result.add(recipe.name);
        result.add(String.join(",", recipe.ingredients));
        result.add(String.join(",", recipe.steps));

        return result;
    }

    public boolean updateRecipe(String recipeId, String name, List<String> ingredients, List<String> steps) {
        Recipe recipe = recipesById.get(recipeId);
        if (recipe == null) {
            return false;
        }

        String newKey = name.toLowerCase();
        String existingId = idByLowerName.get(newKey);
        if (existingId != null && !existingId.equals(recipeId)) {
            return false;
        }

        String oldKey = recipe.name.toLowerCase();
        idByLowerName.remove(oldKey);

        recipe.name = name;
        recipe.ingredients = new ArrayList<>(ingredients);
        recipe.steps = new ArrayList<>(steps);
        idByLowerName.put(newKey, recipeId);

        return true;
    }

    public boolean deleteRecipe(String recipeId) {
        Recipe recipe = recipesById.remove(recipeId);
        if (recipe == null) {
            return false;
        }

        idByLowerName.remove(recipe.name.toLowerCase());
        return true;
    }
}
