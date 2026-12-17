# Top K Frequent Words

| Field | Value |
| --- | --- |
| Category | Heap |
| Group | 1 - Basic |

## Problem

Given a composition with different kinds of words, return a list of the top K most frequent words in the composition.

**Assumptions**

- the composition is not null and is not guaranteed to be sorted
- K >= 1 and K could be larger than the number of distinct words in the composition, in this case, just return all the distinct words
- Return

- a list of words ordered from most frequent one to least frequent one (the list could be of size K or smaller than K)

**Examples**

```text
Composition = ["a", "a", "b", "b", "b", "b", "c", "c", "c", "d"], top 2 frequent words are [“b”, “c”]
Composition = ["a", "a", "b", "b", "b", "b", "c", "c", "c", "d"], top 4 frequent words are [“b”, “c”, "a", "d"]
Composition = ["a", "a", "b", "b", "b", "b", "c", "c", "c", "d"], top 5 frequent words are [“b”, “c”, "a", "d"]
```

## 推荐算法

**用词频小根堆筛选，倒序填入结果**

先数每个词出现几次，再让堆顶保存最先淘汰的词。题目只规定词频降序，这里沿用原解法的并列规则，词频相同时先淘汰字典序较小的词。出堆时从后往前填，就能让高频词排在前面。

n 个词中有 u 个不同的词，q = min(k, u)，最长词长为 L（至少按 1 计）。时间平均 O((n + u log(q + 1)) · L)，含结果的额外空间 O(u)。

## 伪代码

```text
统计每个词的出现次数
建小根堆，先按词频升序，再按字典序升序比较
依次把每个不同的词放入堆：
	若堆大小超过 k，弹出最先淘汰的词
按剩余词数创建结果数组
从数组末尾向前逐格填入弹出的堆顶
返回结果数组
```

## Solution

```java
import java.util.*;

class Solution {
	public String[] topKFrequent(String[] combo, int k) {
		Map<String, Integer> count = new HashMap<>();
		for (String word : combo) count.merge(word, 1, Integer::sum);

		Comparator<String> byFrequency = Comparator.comparingInt(count::get);
		PriorityQueue<String> top = new PriorityQueue<>(byFrequency.thenComparing(Comparator.naturalOrder()));
		for (String word : count.keySet()) {
			top.offer(word);
			if (top.size() > k) top.poll();
		}

		String[] result = new String[top.size()];
		for (int i = result.length - 1; i >= 0; i--) result[i] = top.poll();
		return result;
	}
}
```

## 原有笔记与解法

### 原始笔记

size k min-heap

### 原始代码（仅供对照）

```java
public class Solution {
    public String[] topKFrequent(String[] combo, int k) {
      // Write your solution here
      //min-heap
      HashMap<String, Integer> map = new HashMap<>();
  
      for(String str : combo){
        map.put(str, map.getOrDefault(str, 0) + 1);
      }
  
      PriorityQueue<Map.Entry<String, Integer>> pq = new PriorityQueue<>(new Comparator<Map.Entry<String, Integer>>(){
        public int compare(Map.Entry<String, Integer> e1, Map.Entry<String, Integer> e2){
          return e1.getValue() == e2.getValue() ? e1.getKey().compareTo(e2.getKey()) : e1.getValue() - e2.getValue();
        }
      });
  
      for(Map.Entry<String, Integer> entry : map.entrySet()){
        pq.offer(entry);
  
        if(pq.size() > k){
          pq.poll();
        }
      }
  
      String[] res = new String[pq.size()];
      int index = pq.size() - 1;
  
      while(pq.size() > 0){
        res[index--] = pq.poll().getKey();
      }
  
      return res;
    }
  }
```
