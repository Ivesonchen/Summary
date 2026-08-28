# Design Recipe Management System

| Field | Value |
| --- | --- |
| Company | Anthropic |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, DESIGN |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/anthropic/coding-questions/69f2664c42791c82ab992693/practice?questionId=69f2665342791c82ab992694 |

## Problem

Design a digital recipe book that supports creating, reading, updating, and deleting recipes. Each recipe has a unique name, an ordered list of ingredients, and an ordered list of preparation steps.

Implement the `RecipeManager` class:

- `RecipeManager()`
  Initializes an empty recipe store.

- `String addRecipe(String name, List<String> ingredients, List<String> steps)`
  Adds a new recipe. The `name` must be **unique** across all stored recipes (case-insensitive).
  - Returns the assigned `recipeId` (formatted as `"recipe1"`, `"recipe2"`, etc., assigned sequentially starting from `1`). IDs are **never reused** after deletion.
  - Returns an empty string `""` if a recipe with the same `name` already exists (case-insensitive).

- `List<String> getRecipe(String recipeId)`
  Returns `[name, ingredients_as_string, steps_as_string]` where `ingredients_as_string` and `steps_as_string` are the respective lists joined by `","`. Preserves the order of the ingredients and steps currently stored for the recipe.
  - Returns an empty list if `recipeId` does not exist.

- `boolean updateRecipe(String recipeId, String name, List<String> ingredients, List<String> steps)`
  Replaces the name, ingredients, and steps of the specified recipe. The new `name` must be **unique** case-insensitively, but updating a recipe to its **own current name** (or any case variant of it) is allowed.
  - Returns `true` on success.
  - Returns `false` if the recipe does not exist or if the new `name` conflicts with a **different** existing recipe.

- `boolean deleteRecipe(String recipeId)`
  Removes the specified recipe.
  - Returns `true` if the recipe existed and was deleted.
  - Returns `false` if `recipeId` does not exist.

**Constraints:**
- 1 ≤ `name.length` ≤ 100
- `ingredients` and `steps` contain between 1 and 50 strings each.
- Ingredient and step strings do not contain commas.
- After a recipe is deleted, its name can be used by a future recipe.
- The total number of method calls will not exceed 10<sup>5</sup>.
- At most 10<sup>4</sup> recipes will be created.

**Example:**

> **Input:**
> ["RecipeManager", "addRecipe", "addRecipe", "getRecipe", "updateRecipe", "updateRecipe", "deleteRecipe", "deleteRecipe"]
> [[], ["Pasta", ["noodles", "sauce"], ["boil water", "add noodles", "add sauce"]], ["pasta", ["egg"], ["fry"]], ["recipe1"], ["recipe1", "Spaghetti", ["noodles", "tomato sauce"], ["boil", "mix"]], ["recipe1", "spaghetti", ["noodles"], ["cook"]], ["recipe1"], ["recipe1"]]
>
> **Output:**
> [null, "recipe1", "", ["Pasta", "noodles,sauce", "boil water,add noodles,add sauce"], true, true, true, false]
>
> **Explanation:** 
> - `RecipeManager rm = new RecipeManager();` 
> - `rm.addRecipe("Pasta", ["noodles", "sauce"], ["boil water", "add noodles", "add sauce"]);` // Returns "recipe1". The name "Pasta" is unique so the recipe is stored with ID "recipe1".
> - `rm.addRecipe("pasta", ["egg"], ["fry"]);` // Returns "". The name "pasta" conflicts with "Pasta" case-insensitively; the recipe is not added.
> - `rm.getRecipe("recipe1");` // Returns ["Pasta", "noodles,sauce", "boil water,add noodles,add sauce"]. The name is returned first, followed by ingredients joined by ",", then steps joined by ",".
> - `rm.updateRecipe("recipe1", "Spaghetti", ["noodles", "tomato sauce"], ["boil", "mix"]);` // Returns true. "Spaghetti" is unique so the update succeeds.
> - `rm.updateRecipe("recipe1", "spaghetti", ["noodles"], ["cook"]);` // Returns true. "spaghetti" is a case variant of recipe1's own name "Spaghetti", so the self-rename is allowed.
> - `rm.deleteRecipe("recipe1");` // Returns true. "recipe1" is removed.
> - `rm.deleteRecipe("recipe1");` // Returns false. "recipe1" no longer exists.

## Signature

```java
public String addRecipe(String name, List<String> ingredients, List<String> steps)
public List<String> getRecipe(String recipeId)
public boolean updateRecipe(String recipeId, String name, List<String> ingredients, List<String> steps)
public boolean deleteRecipe(String recipeId)
```

## Test cases

**Case 1**

```
# RecipeManager
Expected: null
# addRecipe
Input:    name = "Pasta"
Input:    ingredients = ["noodles", "sauce"]
Input:    steps = ["boil water", "add noodles", "add sauce"]
Expected: "recipe1"
# addRecipe
Input:    name = "pasta"
Input:    ingredients = ["egg"]
Input:    steps = ["fry"]
Expected: ""
# getRecipe
Input:    recipeId = "recipe1"
Expected: ["Pasta", "noodles,sauce", "boil water,add noodles,add sauce"]
# updateRecipe
Input:    recipeId = "recipe1"
Input:    name = "Spaghetti"
Input:    ingredients = ["noodles", "tomato sauce"]
Input:    steps = ["boil", "mix"]
Expected: true
# updateRecipe
Input:    recipeId = "recipe1"
Input:    name = "spaghetti"
Input:    ingredients = ["noodles"]
Input:    steps = ["cook"]
Expected: true
# deleteRecipe
Input:    recipeId = "recipe1"
Expected: true
# deleteRecipe
Input:    recipeId = "recipe1"
Expected: false
```

**Case 2**

```
# RecipeManager
Expected: null
# addRecipe
Input:    name = "Soup"
Input:    ingredients = ["water", "salt"]
Input:    steps = ["boil"]
Expected: "recipe1"
# addRecipe
Input:    name = "Bread"
Input:    ingredients = ["flour", "yeast"]
Input:    steps = ["knead", "bake"]
Expected: "recipe2"
# getRecipe
Input:    recipeId = "recipe2"
Expected: ["Bread", "flour,yeast", "knead,bake"]
# updateRecipe
Input:    recipeId = "recipe2"
Input:    name = "Soup"
Input:    ingredients = ["flour"]
Input:    steps = ["mix"]
Expected: false
# deleteRecipe
Input:    recipeId = "recipe1"
Expected: true
# updateRecipe
Input:    recipeId = "recipe2"
Input:    name = "Soup"
Input:    ingredients = ["flour"]
Input:    steps = ["mix"]
Expected: true
# getRecipe
Input:    recipeId = "recipe2"
Expected: ["Soup", "flour", "mix"]
```

**Case 3**

```
# RecipeManager
Expected: null
# addRecipe
Input:    name = "Cake"
Input:    ingredients = ["sugar", "flour", "egg"]
Input:    steps = ["mix", "bake"]
Expected: "recipe1"
# getRecipe
Input:    recipeId = "recipe1"
Expected: ["Cake", "sugar,flour,egg", "mix,bake"]
# deleteRecipe
Input:    recipeId = "recipe1"
Expected: true
# getRecipe
Input:    recipeId = "recipe1"
Expected: []
# updateRecipe
Input:    recipeId = "recipe1"
Input:    name = "Pie"
Input:    ingredients = ["apple"]
Input:    steps = ["bake"]
Expected: false
# addRecipe
Input:    name = "Cake"
Input:    ingredients = ["sugar"]
Input:    steps = ["mix"]
Expected: "recipe2"
# getRecipe
Input:    recipeId = "recipe2"
Expected: ["Cake", "sugar", "mix"]
```

**Case 4**

```
# RecipeManager
Expected: null
# addRecipe
Input:    name = "Soup"
Input:    ingredients = ["water", "salt"]
Input:    steps = ["boil"]
Expected: "recipe1"
# addRecipe
Input:    name = "Stew"
Input:    ingredients = ["beef"]
Input:    steps = ["simmer"]
Expected: "recipe2"
# updateRecipe
Input:    recipeId = "recipe1"
Input:    name = "stew"
Input:    ingredients = ["changed"]
Input:    steps = ["changed"]
Expected: false
# getRecipe
Input:    recipeId = "recipe1"
Expected: ["Soup", "water,salt", "boil"]
# getRecipe
Input:    recipeId = "recipe2"
Expected: ["Stew", "beef", "simmer"]
```

**Case 5**

```
# RecipeManager
Expected: null
# addRecipe
Input:    name = "Curry"
Input:    ingredients = ["rice", "spice"]
Input:    steps = ["cook"]
Expected: "recipe1"
# addRecipe
Input:    name = "Stew"
Input:    ingredients = ["beef", "carrot"]
Input:    steps = ["simmer"]
Expected: "recipe2"
# updateRecipe
Input:    recipeId = "recipe1"
Input:    name = "CURRY"
Input:    ingredients = ["rice"]
Input:    steps = ["boil"]
Expected: true
# getRecipe
Input:    recipeId = "recipe1"
Expected: ["CURRY", "rice", "boil"]
# updateRecipe
Input:    recipeId = "recipe1"
Input:    name = "stew"
Input:    ingredients = ["x"]
Input:    steps = ["y"]
Expected: false
# deleteRecipe
Input:    recipeId = "recipe2"
Expected: true
# updateRecipe
Input:    recipeId = "recipe1"
Input:    name = "Stew"
Input:    ingredients = ["x"]
Input:    steps = ["y"]
Expected: true
# addRecipe
Input:    name = "stew"
Input:    ingredients = ["z"]
Input:    steps = ["w"]
Expected: ""
# getRecipe
Input:    recipeId = "recipe1"
Expected: ["Stew", "x", "y"]
```
