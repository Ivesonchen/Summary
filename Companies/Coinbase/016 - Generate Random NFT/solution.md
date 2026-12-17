# Generate Random NFT

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, BINARY_SEARCH |
| Interview stage | ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/6791aa8374ebe9de6650635b/practice?questionId=6791b00b74ebe9de6650635c |

## Problem

You are provided with a JSON configuration containing various traits (e.g., "nose", "mouth", "eyes") and their respective possible values. You are asked to randomly generate *n* **random** [Non-fungible tokens (NFTs)](https://en.wikipedia.org/wiki/Non-fungible_token) based on these traits. Each NFT must select exactly one value for every trait. In this scenario, duplicates are permitted, meaning multiple generated NFTs can have the same combination of traits.

Example JSON Configuration:

```json
{
    "name": "config-1",
    "size": "large",
    "traits": {
        "nose": ["pointy", "tiny", "flat"],
        "mouth": ["small", "wide", "thin"],
        "eyes": ["blue", "green", "brown"]
    },
    ...
}
```

**Constraints:**
- You can assume the JSON string is valid and includes a `traits` field.
- The number of traits can vary, and each trait can have one or more possible values.
- *n* can be any positive integer.

**Example:**
> **Input:**
config = {
&nbsp;&nbsp;"name": "config-1",
&nbsp;&nbsp;"size": "large",
&nbsp;&nbsp;"traits": {
&nbsp;&nbsp;&nbsp;&nbsp;"nose": ["pointy", "tiny", "flat"],
&nbsp;&nbsp;&nbsp;&nbsp;"mouth": ["small", "wide", "thin"],
&nbsp;&nbsp;&nbsp;&nbsp;"eyes": ["blue", "green", "brown"]
&nbsp;&nbsp;}
},
n = 5
**Output:**
[
&nbsp;&nbsp;{"nose": "pointy", "mouth": "small", "eyes": "blue"},
&nbsp;&nbsp;{"nose": "tiny", "mouth": "wide", "eyes": "green"},
&nbsp;&nbsp;{"nose": "flat", "mouth": "thin", "eyes": "brown"},
&nbsp;&nbsp;{"nose": "pointy", "mouth": "small", "eyes": "green"},
&nbsp;&nbsp;{"nose": "tiny", "mouth": "thin", "eyes": "blue"}
]
>
> **Explanation:** The above output contains 5 possible NFTs generated randomly using the provided traits. Each NFT is created by selecting one value at random for each trait.

## 推荐算法

**为每个属性独立地随机选一个候选值**

一份配置有多少个属性，生成的对象就要有多少个键。对每个非空候选列表等概率抽一个下标，每生成一个对象就重新抽取。允许重复组合，不必枚举所有组合或去重。

设生成 n 个对象，每个有 t 项属性，所有输出字符串共 L 个字符。候选列表支持常数时间下标访问时，平均时间 O(n(t + 1) + L)，属性表占 O(t) 空间，含字符串结果的总空间 O(n + t + L)。

## 伪代码

```text
读取配置中的 traits，准备空结果列表
重复 n 次，每次新建一张属性表
    逐个取出属性名和对应的候选列表
        在 0 到候选数减一之间等概率选一个下标
        把该候选值填入当前属性
    把属性表转成字符串追加到结果，不检查是否已有相同组合
返回这 n 个字符串，表内键的顺序不作保证
```

## Solution

```java
import java.util.*;

public class Solution {
    public List<String> generateNFT(Map<String, Object> config, int n) {
        Map<String, List<String>> traits = (Map<String, List<String>>) config.get("traits");
        List<String> result = new ArrayList<>();

        Random random = new Random();

        // Generate num random objects
        while (result.size() < n) {
            Map<String, String> obj = new HashMap<>();
            for (String key : traits.keySet()) {
                List<String> options = traits.get(key);
                String randomValue = options.get(random.nextInt(options.size()));
                obj.put(key, randomValue);
            }
            result.add(obj.toString());
        }

        return result;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    private static void test1() {
        System.out.println(" ========= Test 1  =========");
        Solution solution = new Solution();
        Map<String, Object> config = new HashMap<>();
        config.put("name", "config-1");
        config.put("size", "large");
        config.put("traits", Map.of(
                "nose", List.of("pointy", "tiny", "flat"),
                "mouth", List.of("small", "wide", "thin"),
                "eyes", List.of("blue", "green", "brown")
        ));
        List<String> result = solution.generateNFT(config, 5);
        printResult(result);
    }

    private static void test2() {
        System.out.println(" ========= Test 2  =========");
        Solution solution = new Solution();
        Map<String, Object> config = new HashMap<>();
        config.put("name", "config-2");
        config.put("size", "small");
        config.put("traits", Map.of(
                "color", List.of("red", "blue", "green"),
                "shape", List.of("circle", "square")
        ));
        List<String> result = solution.generateNFT(config, 3);
        printResult(result);
    }

    private static void test3() {
        System.out.println(" ========= Test 3  =========");
        Solution solution = new Solution();
        Map<String, Object> config = new HashMap<>();
        config.put("name", "config-3");
        config.put("size", "large");
        config.put("traits", Map.of(
                "color", List.of("red", "blue", "green", "yellow", "purple"),
                "texture", List.of("smooth", "rough", "grainy"),
                "size", List.of("tiny", "small", "medium", "large")
        ));
        List<String> result = solution.generateNFT(config, 3);
        printResult(result);
    }

    private static void printResult(List<String> result){
        for(String each : result){
            System.out.println(each);
        }
    }
}
```
