# Recipes From Ingredients

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67a43ebb5141b0ac3b8be4de/practice?questionId=67a43f105141b0ac3b8be4df |

## Problem

You are given an array `recipes` of `N` recipes, where each recipe is represented by a string indicating the required ingredients. Each character in the recipe string represents one unit of that ingredient. For example, "toast" is made of two 't', one 'o', one 'a', and one 's'. You are also given a string `ingredients` containing your available ingredients. The task is to determine how many recipes can be prepared using the available ingredients, where each ingredient's supply must be sufficient to meet a recipe's requirement.

**Constraints:**
- 1 ≤ `N` ≤ 100
- 0 ≤ `ingredients.length()` ≤ 100
- 1 ≤ `recipes.length` ≤ 100
- All elements in `recipes`  are unique.
- `ingredients` and all `recipes` consist of lowercase letters (`'a'` - `'z'`) only.

**Example 1:**
> **Input:** recipes = ["toast", "bread", "breada", "cheese"], ingredients = "abcdeehrse" 
> **Output:** 2 
> **Explanation:**  We can form "bread" and "cheese" using the given letters. "toast" is not possible because there is no 't' in the ingredients. "breada" is not possible because there are not enough 'a' characters.

**Example 2:**
> **Input:** recipes = ["apple", "banana", "orange"], ingredients = "aabbnnoo" 
> **Output:** 0

**Example 3:**
> **Input:** recipes = ["soup", "salad", "sandwich"], ingredients = "aaslddhiinnsuw" 
> **Output:** 1

## Signature

```java
public int countAvailableRecipes(String[] recipes, String ingredients)
```

## Test cases

**Case 1**

```
Input:    recipes = ["toast", "bread", "breada", "cheese"]
Input:    ingredients = "abcdeehrse"
Expected: 2
```

**Case 2**

```
Input:    recipes = ["apple", "banana", "orange"]
Input:    ingredients = "aabbnnoo"
Expected: 0
```

**Case 3**

```
Input:    recipes = ["soup", "salad", "sandwich"]
Input:    ingredients = "aaslddhiinnsuw"
Expected: 1
```

**Case 4**

```
Input:    recipes = ["banana", "apple", "pineapple", "orange", "grapefruit"]
Input:    ingredients = "aaaaabnnpplleeeiorrgfut"
Expected: 4
```

**Case 5**

```
Input:    recipes = ["international", "rational", "ant", "ration", "latent", "rental"]
Input:    ingredients = "iinnntteraol"
Expected: 4
```
