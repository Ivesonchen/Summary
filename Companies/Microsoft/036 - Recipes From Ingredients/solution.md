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

## 推荐算法

**把每份食谱的用量与同一份库存逐项比较**

食材种类齐全不代表数量够用，例如 toast 需要两份 t。逐份食谱独立判断能否制作，不在食谱之间扣减库存，所以可用同一张库存表检查所有候选。

设库存和所有食谱合计有 S 个字符，最长单串长 L，食谱数 n。平均时间 O(S+n)，计数表只含 26 种字母，含字符数组的额外空间 O(L+26)。

## 伪代码

```text
逐字符统计库存量，把可做的食谱数设为 0
对每份食谱另建一张用量表
    逐项比较用量与库存，不存在的食材按 0 份计算
    发现任何一种不足就放弃这份食谱
    若每一项都足够，将可做数加 1，不改变库存
返回可做的食谱数
```

## Solution

```java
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
```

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
