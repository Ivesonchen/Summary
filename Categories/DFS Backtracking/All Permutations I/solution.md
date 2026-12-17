# All Permutations I

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 1 - Basic |

## Problem

Given a string with no duplicate characters, return a list with all permutations of the characters. Assume that input string is not null.

**Examples**

```text
Set = “abc”, all permutations are [“abc”, “acb”, “bac”, “bca”, “cab”, “cba”]
Set = "", all permutations are [""]
```

## 推荐算法

**从未固定的后缀中挑一个字符，交换到当前位置**

字符各不相同，固定前 i 位后，后缀中的每个字符都能产生一组不同的排列。把候选换到第 i 位，递归处理后缀，返回时再交换一次就能恢复原顺序。空串没有位置要填，直接得到一种排列。

设字符数为 n。写出所有字符串需 O((n+1)·n!) 时间和输出空间，字符数组与递归栈共占 O(n+1) 额外空间。

## 伪代码

```text
把字符串转成字符码点数组，从位置 0 开始
固定位置(i)：
    若 i 已到末尾，将整个数组转成字符串加入结果并返回
    枚举尚未固定的位置 j，从 i 到最后一个位置：
        交换 i 和 j 两处的字符
        固定位置(i+1)
        再交换 i 和 j 以恢复后缀
返回全部排列
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> permutations(String input) {
        List<String> result = new ArrayList<>();
        fill(input.codePoints().toArray(), 0, result);
        return result;
    }

    private void fill(int[] letters, int i, List<String> result) {
        if (i == letters.length) {
            result.add(new String(letters, 0, letters.length));
            return;
        }
        for (int j = i; j < letters.length; j++) {
            swap(letters, i, j);
            fill(letters, i + 1, result);
            swap(letters, i, j);
        }
    }

    private void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}
```

## 原有笔记与解法

### 原始笔记

O(n!)

### 原始代码（仅供对照）

```java
public class Solution {
    public List<String> permutations(String input) {
      // Write your solution here
      List<String> res = new ArrayList<>();
      if(input == null || input.length() == 0) {
        res.add("");
        return res;
      } 
  
      dfs(res, new StringBuilder(), new boolean[input.length()], input);
  
      return res;
    }
  
    public void dfs(List<String> res, StringBuilder sb, boolean[] visited, String input){
      if(sb.length() == input.length()){
        res.add(sb.toString());
        return;
      }
  
      for(int i = 0; i < input.length(); i++){
        if(visited[i]) continue;
  
        visited[i] = true;
        sb.append(input.charAt(i));
        dfs(res, sb, visited, input);
        visited[i] = false;
        sb.deleteCharAt(sb.length() - 1);
      }
    }
  }

public List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> list = new ArrayList<>();
    // Arrays.sort(nums); // not necessary
    backtrack(list, new ArrayList<>(), nums);
    return list;
 }
 
 private void backtrack(List<List<Integer>> list, List<Integer> tempList, int [] nums){
    if(tempList.size() == nums.length){
       list.add(new ArrayList<>(tempList));
    } else{
       for(int i = 0; i < nums.length; i++){ 
          if(tempList.contains(nums[i])) continue; // element already exists, skip      使用原生方法检测走没走过
          tempList.add(nums[i]);
          backtrack(list, tempList, nums);
          tempList.remove(tempList.size() - 1);
       }
    }
 }

class test {

 public List<String> func (String str) {
   List<String> res = new ArrayList<>();

   if(str == null || str.length() == 0) {
     res.add("");
     return res;
   }

   dfs(res, new StringBuilder(), new boolean[str.length()], str);

   return res;
 }

 public static void dfs(List<String> res, StringBuilder sb, boolean[] visited, String str) {
   if(sb.length() === str.length()) {
     res.add(sb.toString());
     return;
   }

   for(int i = 0; i < str.length(); i ++){
     if(visited[i]) continue;
     visited[i] = true;
     sb.append(str.charAt(i));
     dfs(res, sb, visited, str);
     sb.deleteCharAt(str.length() - 1);
     visited[i] = false;
   }
 }
}
```
