# Text Justification

| Field | Value |
| --- | --- |
| Category | String |

## Problem

Given an array of words and a length L, format the text such that each line has exactly L characters and is fully (left and right) justified. For the last line, it should be left justified and no extra space is inserted between words.

```text
Input: words: ["This", "is", "an", "example", "of", "text", "justification."]    L: 16.

Output:[
          "This    is    an",
          "example  of text",
          "justification.  "
           ]

Input: words: [“This”, “is”, “my”]       L = 5

    Output: [
         “This ”,
         “is my”
        ]
```

## 推荐算法

**每行尽量多放词，再把空格均分到词间**

装行时只给每个间隔预留一个空格。行内单词确定后，剩余宽度全是空格。普通行用商决定每个间隔的基本空格数，余数从左到右各多分一个。末行和单词独占的行只做左对齐，把多余空格补到行尾。

按码点计宽，设有 n 个词，输出共 R 个字符。时间 O(n + R)，每行缓冲区占 O(L) 额外空间，返回列表和各行共占 O(n + R) 空间。

## 伪代码

```text
从第一个未排版的单词开始，重复直到用完所有词：
    每次尝试再放一个词，若词长之和加最少间隔数超过 L 就停止
    若连一个词都放不下，报告行宽不足
    可用空格数 ← L − 本行词长之和，间隔数 ← 本行词数 − 1
    若是末行或只有一个词：
        词间只放一个空格，剩余的空格全部补在行尾
    否则：
        用可用空格数除以间隔数，得到商 q 和余数 r
        前 r 个间隔各放 q + 1 个空格，其余间隔各放 q 个
    保存整行，从下一个未排版的词继续
返回所有行
```

## Solution

```java
import java.util.ArrayList;

class Solution {
    public ArrayList<String> fullJustify(String[] words, int L) {
        ArrayList<String> result = new ArrayList<>();
        int start = 0;
        while (start < words.length) {
            int end = start, letters = 0;
            while (end < words.length) {
                String word = words[end];
                int width = word.codePointCount(0, word.length());
                if ((long) letters + width + (end - start) > L) break;
                letters += width;
                end++;
            }
            if (end == start) throw new IllegalArgumentException("Word exceeds line width");
            int spaces = L - letters, gaps = end - start - 1;
            boolean alignLeft = end == words.length || gaps == 0;
            int each = alignLeft ? 1 : spaces / gaps;
            int extra = alignLeft ? 0 : spaces % gaps;
            StringBuilder line = new StringBuilder(words[start]);
            for (int i = start + 1; i < end; i++) {
                int gap = each + (i - start <= extra ? 1 : 0);
                line.append(" ".repeat(gap)).append(words[i]);
            }
            if (alignLeft) line.append(" ".repeat(spaces - gaps));
            result.add(line.toString());
            start = end;
        }
        return result;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public ArrayList<String> fullJustify(String[] words, int L) {
      //Input your code here
      int left = 0;
      ArrayList<String> result = new ArrayList<>();
  
      while(left < words.length){
        int right = findRight(left, words, L);
        result.add(justify(left, right, words, L));
        left = right + 1;
      }
  
      return result;
    }
  
    // 找到一句话的右边界  返回值是 应该添加到第几个单词
    private int findRight(int left, String[] words, int maxWidth){
      int right = left;
      int sum = words[right++].length(); // init value
  
      while(right < words.length && (sum + 1 + words[right].length()) <= maxWidth){
        // add another word behind and length is not overflow
        sum += 1 + words[right++].length();
      }
      return right - 1;
    }
  
    // 有了 左边界和右边界 需要调整一句话中的 空格
    private String justify(int left, int right, String[] words, int maxWidth){
      if(right - left == 0) return padResult(words[left], maxWidth); // 一行里面只有一个单词
  
      boolean isLastLine = right == words.length - 1;
      int numSpaces = right - left;
      int totalSpace = maxWidth - wordsLength(left, right, words);
  
      String space = isLastLine ? " " : blank(totalSpace / numSpaces);
      int remainder = isLastLine ? 0 : totalSpace % numSpaces;
  
      StringBuilder result = new StringBuilder();
      for(int i = left; i <= right; i++){
        result.append(words[i])
              .append(space)
              .append(remainder-- > 0 ? " " : "");
      }
  
      return padResult(result.toString().trim(), maxWidth);
    }

    // 指定句子中 单词的左右边界位置 计算所有单词的长度
    private int wordsLength(int left, int right, String[] words){
      int wordsLength = 0;
      for(int i = left; i <= right; i++){
        wordsLength += words[i].length();
      }
      return wordsLength;
    }
    // 字符串后补全空白位置
    private String padResult(String result, int maxWidth){
      return result + blank(maxWidth - result.length());
    }
    // 创建指定长度的空白位置
    private String blank(int length){
      return new String(new char[length]).replace('\0', ' ');
    }
  }
```
