# String Frequency In Windows

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 2 - Medium |

## Problem

Given a string containing only 'A', 'B', 'C', 'D', return the number of occurrences of substring which has length 4 and includes all of the characters from 'A', 'B', 'C', 'D' with in descending sorted order.

**Assumptions**

- The given string is not null and has length of >= 4.
- In the output, if two substrings have the same frequency, then they should be sorted by the their natural order.

**Examples**

```text
 “ABCDABCDD”, --> {"ABCD" : 2, "BCDA" : 1, "CDAB" : 1, "DABC" : 1}
```

## 推荐算法

**滑动四字符窗口，按原子串分别计数再排序**

输入只有 A、B、C、D。四个位置中每种字母各出现一次才合格。计数表只用来筛选窗口，分组时必须用原来的四个字符作键，否则 ABCD 和 BCDA 会被合并。重叠窗口也要计入。

串长为 n，合格子串有 u 种，u 至多为 24。时间 O(n + u log(u + 1))，含结果空间 O(u + 1)，在本题中为常数空间。

## 伪代码

```text
设置四个字母的窗口次数为零，子串频次表为空
从左到右加入字母，增加对应次数：
    若窗口超过四位，扣掉最左字母的次数并移出它
    若四个次数都为一，把当前四字符子串的频次加一
把每个子串及其频次组成一条记录
先按频次从高到低排，同频次按子串字典序从小到大排
返回排好序的记录列表
```

## Solution

```java
import java.util.*;

class Frequency {
    public String str;
    public int freq;

    public Frequency(String str, int freq) {
        this.str = str;
        this.freq = freq;
    }
}

class Solution {
    public List<Frequency> frequency(String input) {
        int[] count = new int[4];
        Map<String, Integer> times = new HashMap<>();
        for (int i = 0; i < input.length(); i++) {
            count[input.charAt(i) - 'A']++;
            if (i >= 4) count[input.charAt(i - 4) - 'A']--;
            if (count[0] == 1 && count[1] == 1 && count[2] == 1 && count[3] == 1) {
                String word = input.substring(i - 3, i + 1);
                times.merge(word, 1, Integer::sum);
            }
        }
        List<Frequency> result = new ArrayList<>();
        times.forEach((word, n) -> result.add(new Frequency(word, n)));
        result.sort(Comparator.comparingInt((Frequency f) -> f.freq).reversed()
                              .thenComparing(f -> f.str));
        return result;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
提供了map遍历 和 compartor 的写法  使用hashmap来计数     int有限数组来记录sliding window
```

```text
public class Frequency {
  public String str;
  public int freq;
  public Frequency(String str, int freq) {
    this.str = str;
    this.freq = freq;
  }
}
```

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Frequency> frequency(String input) {
      // Write your solution here.
      List<Frequency> res = new ArrayList<Frequency>();
      HashMap<String, Integer> map = new HashMap<>();
      int len = input.length();
  
      int[] record = new int[4];
  
      for(int i = 0; i < len; i++){
        record[input.charAt(i) - 'A']++;
        if(i >= 4) {
          record[input.charAt(i - 4) - 'A']--;
        }
        if(check(record)){
          String str = input.substring(i - 3, i + 1);
          map.put(str, map.getOrDefault(str, 0) + 1);
        }
      }
  
      for(Map.Entry<String, Integer> entry : map.entrySet()){
        res.add(new Frequency(entry.getKey(), entry.getValue()));
      }
  
      Collections.sort(res, new Comparator<Frequency>(){
        public int compare(Frequency f1, Frequency f2){
          if(f1.freq != f2.freq) return f2.freq - f1.freq;
          else return f1.str.compareTo(f2.str);
        }
      });
      return res;
    }
  
    public boolean check(int[] arr){
      for(int ele : arr){
        if(ele != 1) return false;
      }
  
      return true;
    }
  }
```
