# Letter Combinations of a Phone Number

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |

## Problem

Given a string containing digits from `2` to `9`, return all possible letter combinations the number could spell, using the standard telephone keypad mapping (`2 -> abc`, `3 -> def`, ..., `7 -> pqrs`, `8 -> tuv`, `9 -> wxyz`).

**Assumptions**

- `1` does not map to any letter.
- An empty input produces an empty result.
- The answer may be returned in any order.

**Examples**

```text
digits = "23" -> ["ad","ae","af","bd","be","bf","cd","ce","cf"]
digits = ""   -> []
digits = "2"  -> ["a","b","c"]
```

## Solution

```java
class Solution {
  public List<String> letterCombinations(String digits) {
      List<String> res = new ArrayList<>();
      if(digits.length() == 0) return res;

      String[] pad = new String[]{"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
      
      dfs(pad, digits, 0, new StringBuilder(), res);
      
      return res;
      
  }
  
  public void dfs(String[] pad, String digits, int index, StringBuilder sb, List<String> res) {
      if (index == digits.length()) {
          res.add(sb.toString());
          return ;
      }
      
      String onePad = pad[Integer.valueOf(String.valueOf(digits.charAt(index)))];
      
      for(int i = 0; i < onePad.length(); i++) {
          sb.append(onePad.charAt(i));
          dfs(pad, digits, index + 1, sb, res);
          sb.deleteCharAt(sb.length() - 1);
      }
  }
}
```
