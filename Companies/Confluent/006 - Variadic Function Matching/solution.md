# Variadic Function Matching

| Field | Value |
| --- | --- |
| Company | Confluent |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, STRING |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/confluent/coding-questions/677b2d9378175fce2ecdfc0f/practice?questionId=677b491778175fce2ecdfc10 |

## Problem

Design a function library that allows registering functions with specific argument types and retrieving matching functions based on input arguments.

Implement the `FunctionLibrary` class:

-  `FunctionLibrary(List<List<String>> functions)`:  Registers a list of functions by its name, a list of argument types, and a flag indicating whether the function is variadic. If a function is variadic (`isVariadic = true`), the last argument type can appear one or more times.
- `findMatches(List<String> arguments)`: Given a list of input argument types, returns all function names that match the input. A function matches if the input arguments correspond to the function's argument types, considering the variadic nature of the last argument if applicable.

**Constraints:**
- Function names consist of uppercase and lowercase English letters.
- Argument types are strings containing uppercase and lowercase English letters.
- The number of functions registered does not exceed `$$10^4$$`.
- The number of arguments in `findMatches` does not exceed `$$10^3$$`.

**Example 1:**
> **Input:**
> ["FunctionLibrary", "findMatches", "findMatches", "findMatches", "findMatches", "findMatches"]
>
> [
> &emsp;[
> &emsp;&emsp;["FuncA", "false", "String", "Integer", "Integer"],
> &emsp;&emsp;["FuncB", "true", "String", "Integer"],
> &emsp;&emsp;["FuncC", "true", "Integer"],
> &emsp;&emsp;["FuncD", "true", "Integer", "Integer"],
> &emsp;&emsp;["FuncE", "false", "Integer", "Integer", "Integer"],
> &emsp;&emsp;["FuncF", "false", "String"],
> &emsp;&emsp;["FuncG", "false", "Integer"]
> &emsp;],
> &emsp;["String"],
> &emsp;["Integer"],
> &emsp;["Integer", "Integer", "Integer", "Integer"],
> &emsp;["Integer", "Integer", "Integer"],
> &emsp;["String", "Integer", "Integer", "Integer"],
> &emsp;["String", "Integer", "Integer"],
> &emsp;["String", "String", "Integer", "Integer"]
> ]
>
> **Output:**
> [
>&emsp;null,
> &emsp;["FuncF"],
> &emsp;["FuncC", "FuncG"],
> &emsp;["FuncC", "FuncD"],
> &emsp;["FuncC", "FuncD", "FuncE"],
> &emsp;["FuncB"],
> &emsp;["FuncA", "FuncB"],
> &emsp;[]
> ]
>
>
> **Explanation:**
> -  `FunctionLibrary library = new FunctionLibrary(functions);` // Register a list of functions.
> - `findMatches(["String"])` // Return `[FuncF]` because only `FuncF` matches a single "String" argument.
> - `findMatches(["Integer"])` // Return `[FuncC, FuncG]` as both functions can accept a single "Integer".
> - `findMatches(["Integer", "Integer", "Integer", "Integer"])` // Returns `[FuncC, FuncD]` as `FuncC` and `FuncD` are variadic and match the exact input type sequence.
> - `findMatches(["Integer", "Integer", "Integer"])` // Returns `[FuncC, FuncD, FuncE]`. `FuncC` and `FuncD` match with variadic arguments, `FuncE` matches a fixed signature.
> - `findMatches(["String", "Integer", "Integer", "Integer"])` // Returns `[FuncB]` because `FuncB` is variadic and matches the "String" followed by three "Integer" arguments.
> - `findMatches(["String", "Integer", "Integer"])` // Returns `[FuncA, FuncB]` as `FuncA` matches the fixed sequence and `FuncB` matches variadically.
> - `findMatches(["String", "String", "Integer", "Integer"])` // Returns `[]` because no function matches the input sequence.

## 推荐算法

**逐个签名匹配固定前缀和可重复的末尾类型**

普通函数要求个数和每个位置的类型都相同。变长函数只有最后一种类型能重复，而且至少出现一次。例如签名为 A、B 且 B 可重复时，A、B、B 合法，单独一个 A 不合法。

设有 f 个签名、实参 m 个、命中 k 个。按类型比较和列表下标访问为常数计，注册用列表视图，平均时间和新增空间均为 O(f)。查询时间 O(f × (m + 1))，结果空间 O(k)。

## 伪代码

```text
逐行登记函数名、是否变长和从第三列开始的类型列表
查询时逐个检查已登记的签名
    若是定长函数，个数和逐位类型都相同才收下函数名
    若是变长函数，实参少于声明的类型数就跳过
        核对最后一个声明类型之前的每个位置
        从最后一个声明位置到实参末尾，要求每项都等于最后一种类型
        两段都符合才收下函数名
返回所有收下的名称，不依赖集合的遍历顺序
```

## Solution

```java
import java.util.*;
import java.math.*;

class Function {
    String name;
    List<String> argumentTypes;
    boolean isVariadic;

    Function(String name, List<String> argumentTypes, boolean isVariadic) {
        this.name = name;
        this.argumentTypes = argumentTypes;
        this.isVariadic = isVariadic;
    }
}

class FunctionLibrary {
    private Set<Function> functions = new HashSet<>();

    public FunctionLibrary(List<List<String>> functions) {
        for (List<String> function : functions) {
            String name = function.get(0);
            boolean isVariadic = Boolean.parseBoolean(function.get(1));
            List<String> argumentTypes = function.subList(2, function.size());
            this.functions.add(new Function(name, argumentTypes, isVariadic));
        }
    }

    public List<String> findMatches(List<String> argumentTypes) {
        List<String> result = new ArrayList<>();
        for (Function function : functions) {
            if (isMatch(function, argumentTypes)) {
                result.add(function.name);
            }
        }
        return result;
    }

    private boolean isMatch(Function function, List<String> argumentTypes) {
        if (function.isVariadic) {
            int funcArgsSize = function.argumentTypes.size();
            int fixedArgsSize = funcArgsSize - 1; // Excluding the variadic argument
            if (argumentTypes.size() < fixedArgsSize + 1) {
                return false; // Need at least one variadic argument
            }
            // Check fixed arguments
            for (int i = 0; i < fixedArgsSize; i++) {
                if (i >= argumentTypes.size() || !argumentTypes.get(i).equals(function.argumentTypes.get(i))) {
                    return false;
                }
            }
            // Check variadic arguments
            String variadicType = function.argumentTypes.get(funcArgsSize - 1);
            for (int i = fixedArgsSize; i < argumentTypes.size(); i++) {
                if (!argumentTypes.get(i)
                        .equals(variadicType)) {
                    return false;
                }
            }
            return true;
        } else {
            if (function.argumentTypes.size() != argumentTypes.size()) {
                return false;
            }
            for (int i = 0; i < argumentTypes.size(); i++) {
                if (!argumentTypes.get(i).equals(function.argumentTypes.get(i))) {
                    return false;
                }
            }
            return true;
        }
    }
}
```

## Signature

```java
public List<String> findMatches(List<String> argumentTypes)
```

## Test cases

**Case 1**

```
# FunctionLibrary
Input:    arg0 = [["FuncA", "false", "String", "Integer", "Integer"], ["FuncB", "true", "String", "Integer"], ["FuncC", "true", "Integer"], ["FuncD", "true", "Integer", "Integer"], ["FuncE", "false", "Integer", "Integer", "Integer"], ["FuncF", "false", "String"], ["FuncG", "false", "Integer"]]
Expected: null
# findMatches
Input:    argumentTypes = ["String"]
Expected: ["FuncF"]
# findMatches
Input:    argumentTypes = ["Integer"]
Expected: ["FuncC", "FuncG"]
# findMatches
Input:    argumentTypes = ["Integer", "Integer", "Integer", "Integer"]
Expected: ["FuncC", "FuncD"]
# findMatches
Input:    argumentTypes = ["Integer", "Integer", "Integer"]
Expected: ["FuncC", "FuncD", "FuncE"]
# findMatches
Input:    argumentTypes = ["String", "Integer", "Integer", "Integer"]
Expected: ["FuncB"]
# findMatches
Input:    argumentTypes = ["String", "Integer", "Integer"]
Expected: ["FuncA", "FuncB"]
# findMatches
Input:    argumentTypes = ["String", "String", "Integer", "Integer"]
Expected: []
```

**Case 2**

```
# FunctionLibrary
Input:    arg0 = [["FuncA", "false", "String", "Boolean", "Integer"], ["FuncB", "true", "String", "Boolean"], ["FuncC", "false", "Integer"]]
Expected: null
# findMatches
Input:    argumentTypes = []
Expected: []
# findMatches
Input:    argumentTypes = ["String"]
Expected: []
# findMatches
Input:    argumentTypes = ["String", "Boolean", "Integer"]
Expected: ["FuncA"]
```

**Case 3**

```
# FunctionLibrary
Input:    arg0 = [["FuncA", "false", "Character", "Character", "Character", "Character"], ["FuncB", "true", "Character"], ["FuncC", "true", "Integer", "Character"], ["FuncD", "false", "Integer", "String"], ["FuncE", "true", "Integer", "String"]]
Expected: null
# findMatches
Input:    argumentTypes = ["Character", "Character", "Character", "Character"]
Expected: ["FuncA", "FuncB"]
# findMatches
Input:    argumentTypes = ["Character", "Character"]
Expected: ["FuncB"]
# findMatches
Input:    argumentTypes = ["Integer", "String"]
Expected: ["FuncD", "FuncE"]
```
