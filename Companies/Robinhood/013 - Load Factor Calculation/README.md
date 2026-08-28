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
