# Load Factor Calculation

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | MEDIUM |
| Topics | QUEUE, GRAPH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/67cf7c4eaca6a2fa74a72d1c/practice?questionId=67cf7ef7aca6a2fa74a72d1f |

## Problem

You are building an application composed of multiple services, where each service may rely on one or more other services, forming a **directed acyclic graph (DAG)** of dependencies. One of these services serves as the entry point that receives user requests and, upon receiving a request, calls each of its dependencies. These dependencies then call their own dependencies, and so on.

The ***load factor*** of a service is defined as the number of units of load it must handle when the entry point receives **1 unit** of load, assuming all upstream services issue their requests simultaneously. When multiple paths lead to the same service, the corresponding loads accumulate.

You are provided with a list of service definitions in the format `"<service_name>=<dependency_1>,<dependency_2>,..."`. A service may have no dependencies (e.g., "auth="), and any dependency that is not defined within the list should be ignored. Each service appears exactly once.

Given a designated entry point service (which is guaranteed to be defined in the list), determine the **worst-case** load factor for every service that is reachable from the entry point, including the entry point itself. The result should be returned as an array of strings formatted as `"<service_name>*<load_factor>"`, sorted lexicographically by the service name, and should include only those services that are reachable from the entry point.

**Constraints:**
- The input is a list of unique service definitions.
- Non-defined dependencies should be ignored.

**Example 1:**
> **Input:** serviceList = ["logging=", "user=logging", "orders=user,foobar", "recommendations=user,orders", "dashboard=user,orders,recommendations"], entryPoint = "dashboard"
> **Output:** ["dashboard\*1", "logging\*4", "orders\*2", "recommendations\*1", "user\*4"]
> **Explanation:** The dependency graph is constructed as follows:
>
>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<img src="https://res.cloudinary.com/algro/image/upload/v1744249068/production/post/67cf7c4eaca6a2fa74a72d1c/ail6yt5ihl7rqkjmuiei.png" alt="" height="400" width="550" />
>
> Starting from **dashboard** (load factor = 1):
> - **recommendations**: receives loads only from upstream **dashboard**.
> - **orders**: accumulates loads from upstreams - **dashboard** and **recommendations**.
> - **user**: receives load both directly from **dashboard** and indirectly via **orders** and **recommendations**, resulting in a cumulative load of 4.
> - **logging**: receives load solely through **user**, accumulating to 4.
>
> Thus, the final sorted output is ["dashboard\*1", "logging\*4", "orders\*2", "recommendations\*1", "user\*4"].

**Example 2:**
> **Input:** serviceList = ["A=B","B=C","C="], entryPoint = "A"
> **Output:** ["A\*1", "B\*1", "C*1"]

**Example 3:**
> **Input:** serviceList = ["auth=", "db=", "user=auth", "orders=user,db", "inventory=db", "shipping=orders,inventory", "reporting=shipping,user"], entryPoint = "reporting"
> **Output:** ["auth\*2", "db\*2", "inventory\*1", "orders\*1", "reporting\*1", "shipping\*1", "user*2"]

## 推荐算法

**按拓扑序累加从入口传到每个服务的调用次数**

入口的一次请求沿每条调用路径传递一次，所以服务的负载是从入口到它的路径数。多条路径汇合时要相加，不能只记访问过一次。入口以外的服务从零开始，不可达的服务即使参与排序也不会产生负载。

设有 n 个服务、m 个依赖项、r 个可达服务，最大负载占 b 位。按定长名称计，平均时间 O(n + mb + r log(r+1))，另计大整数转字符串的时间。图占 O(n + m) 空间，负载值至多占 O(nb) 位。

## 伪代码

```text
先登记所有服务名，再从调用方连边到已定义的依赖，统计各点入度
入口负载设为 1，其他服务为 0，把所有入度为 0 的服务入队
每次取出一个服务，依次处理它的依赖
    将该服务的全部负载加到对应依赖的负载上，用大整数保存
    依赖的入度减 1，归零时入队，此时所有上游都已贡献完毕
取出负载为正的服务名，按字典序升序排列
依次组成「服务名*负载」并返回
```

## Solution

```java
import java.math.BigInteger;
import java.util.*;

class Solution {
    public List<String> loadFactorCalc(List<String> serviceList, String entryPoint) {
        Map<String, List<String>> graph = new HashMap<>();
        Map<String, Integer> indegree = new HashMap<>();
        Map<String, BigInteger> load = new HashMap<>();
        for (String definition : serviceList) {
            String name = definition.substring(0, definition.indexOf('='));
            graph.put(name, new ArrayList<>());
            indegree.put(name, 0);
            load.put(name, BigInteger.ZERO);
        }
        for (String definition : serviceList) {
            String[] parts = definition.split("=", 2);
            for (String dependency : parts[1].split(",")) {
                if (graph.containsKey(dependency)) {
                    graph.get(parts[0]).add(dependency);
                    indegree.merge(dependency, 1, Integer::sum);
                }
            }
        }

        load.put(entryPoint, BigInteger.ONE);
        Queue<String> ready = new ArrayDeque<>();
        for (String name : graph.keySet()) {
            if (indegree.get(name) == 0) {
                ready.add(name);
            }
        }
        List<String> reachable = new ArrayList<>();
        while (!ready.isEmpty()) {
            String name = ready.remove();
            if (load.get(name).signum() > 0) {
                reachable.add(name);
            }
            for (String dependency : graph.get(name)) {
                load.merge(dependency, load.get(name), BigInteger::add);
                if (indegree.merge(dependency, -1, Integer::sum) == 0) {
                    ready.add(dependency);
                }
            }
        }
        Collections.sort(reachable);
        List<String> result = new ArrayList<>();
        for (String name : reachable) {
            result.add(name + "*" + load.get(name));
        }
        return result;
    }
}
```

## Signature

```java
public List<String> loadFactorCalc(List<String> serviceList, String entryPoint)
```

## Test cases

**Case 1**

```
Input:    serviceList = ["logging=", "user=logging", "orders=user,foobar", "recommendations=user,orders", "dashboard=user,orders,recommendations", "website=post,news", "post=auth", "news=date"]
Input:    entryPoint = "dashboard"
Expected: ["dashboard*1", "logging*4", "orders*2", "recommendations*1", "user*4"]
```

**Case 2**

```
Input:    serviceList = ["A=B", "B=C", "C="]
Input:    entryPoint = "A"
Expected: ["A*1", "B*1", "C*1"]
```

**Case 3**

```
Input:    serviceList = ["auth=", "db=", "user=auth", "orders=user,db", "inventory=db", "shipping=orders,inventory", "reporting=shipping,user"]
Input:    entryPoint = "reporting"
Expected: ["auth*2", "db*2", "inventory*1", "orders*1", "reporting*1", "shipping*1", "user*2"]
```
