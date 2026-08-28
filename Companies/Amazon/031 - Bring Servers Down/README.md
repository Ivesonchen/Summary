# Bring Servers Down

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67a536f62a9ed767fa215434/practice?questionId=67a56d81b571d6ff0a4bd238 |

## Problem

Implement a function to determine the minimum total number of requests needed to bring down all servers during a reliability drill. You are given two arrays, request and health, each of length `n`, where the `$$i^{\text{th}}$$` server can handle `request[i]` requests and starts with `health[i]` units of health. 

Each second, a number of requests equal to the sum of the capacities of all active servers is sent. Simultaneously, a virus can be directed at one server to reduce its health by an integer `k`. A server goes down when its health becomes 0 or less, and its capacity no longer contributes to future requests. After all servers are down, one final request is sent to conclude the shutdown. 

Return the **minimum** total number of requests required to bring down all servers.
    
**Constraints**
- `request.length` is the same as  `health.length`.
- All elements in the request and health are positive integers.
- `k` is a positive integer.

    
**Example 1:** 
> **Input:** request = [3, 4], health = [4, 6], k = 3 
> **Output:** 21 
> **Explanation:** The minimal number of requests is 21 if we hit the server with the virus in the order [1, 1, 0, 0] (0-indexed). Steps are below:
> - Send 3 + 4 requests to all servers, virus to server 1, making the health array [4, 3]. 
> - Send 3 + 4 requests to all servers, virus to server 1, making the health array [4, 0]. 
> - Send 3 requests (server 1 is down) to server 0, virus to server 0, making the health array [1, 0]. 
> - Send 3 requests (server 1 is down) to server 0, virus to server 0, making the health array [0, 0]. 
> - Send one more request to bring the server 0 down.  
>
> Alternatively, if we hit the servers in the order [0, 0, 1, 1], the total requests become 7 + 7 + 4 + 4 + 1 = 23, which is not the minimal value.

**Example 2:** 
> **Input:** request = [5, 3, 8], health = [10, 15, 20], k = 5
> **Output:** 86
> **Explanation:** The minimal number of requests is 86 if we hit the servers in the order [0, 0, 2, 2, 2, 2, 1, 1, 1] (0-indexed), which ends up with 16 + 16 + 11 + 11 + 11 + 11 + 3 + 3 + 3 + 1 = 86.

**Example 3:** 
> **Input:** request =[1, 1, 1], health =[2, 2, 2], k = 1
> **Output:** 13

## Signature

```java
public int bringServersDown(int[] request, int[] health, int k)
```

## Test cases

**Case 1**

```
Input:    request = [3, 4]
Input:    health = [4, 6]
Input:    k = 3
Expected: 21
```

**Case 2**

```
Input:    request = [5, 3, 8]
Input:    health = [10, 15, 20]
Input:    k = 5
Expected: 86
```

**Case 3**

```
Input:    request = [1, 1, 1]
Input:    health = [2, 2, 2]
Input:    k = 1
Expected: 13
```

**Case 4**

```
Input:    request = [10, 5]
Input:    health = [50, 25]
Input:    k = 10
Expected: 91
```

**Case 5**

```
Input:    request = [7, 8, 5, 10]
Input:    health = [30, 40, 20, 50]
Input:    k = 10
Expected: 258
```

**Case 6**

```
Input:    request = [100, 90]
Input:    health = [100, 1]
Input:    k = 1
Expected: 10191
```
