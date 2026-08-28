# API Path Matching

| Field | Value |
| --- | --- |
| Company | Tiktok |
| Difficulty | MEDIUM |
| Topics | TRIE, HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/tiktok/coding-questions/6862efceeb0810914237ab04/practice?questionId=6862f418eb0810914237ab13 |

## Problem

A social media platform handles a large number of HTTP API endpoints across our services. To manage these endpoints and their associated handlers, we need a utility that can both register and look up the most specific handler for any incoming request path.

Design and implement the `APIMatchingSystem` class:

- `APIMatchingSystem()` Initializes an empty API router.

- `void registerPath(String path, String handler)` Registers the exact `path` with the given `handler`. If the same `path` is registered again, its handler should be overwritten.

- `String matchPath(String path)` Return the handler stored at the **closest registered ancestor** of the full path (i.e. the longest matching prefix). If no registered prefix matches, return `""`.

**Example**
> **Input:**
> \["APIMatchingSystem", "registerPath", "matchPath", "matchPath", "registerPath", "registerPath", "matchPath", "matchPath", "registerPath", "matchPath", "matchPath"]
> \[\[], \["/api/v1/tiktok","create\_user"], \["/api/v1/tiktok"], \["/api/v1/tiktok/delete"], \["/api/v1/tiktok/delete","delete\_user"], \["/api/v1/tiktok/update","update\_user"], \["/api/v1/tiktok/delete"], \["/api/v1/tiktok/delete/123/confirm"], \["/api/v1/tiktok","user\_management"], \["/api/v1/tiktok"], \["/api/v1/tiktok/profile"]]
>
> **Output:**
> \[null, null, "create\_user", "create\_user", null, null, "delete\_user", "delete\_user", null, "user\_management", "user\_management"]
>
> **Explanation:**
>
> * `APIMatchingSystem system = new APIMatchingSystem();`
> * `system.registerPath("/api/v1/tiktok", "create_user");`
> * `system.matchPath("/api/v1/tiktok");` // Returns "create_user", which is exact match.
> * `system.matchPath("/api/v1/tiktok/delete");` // Returns "create_user", which is closest registered ancestor.
> * `system.registerPath("/api/v1/tiktok/delete", "delete_user");`
> * `system.registerPath("/api/v1/tiktok/update", "update_user");`
> * `system.matchPath("/api/v1/tiktok/delete");` // Returns "delete_user".
> * `system.matchPath("/api/v1/tiktok/delete/123/confirm");` // Returns "delete_user", which is deepest match.
> * `system.registerPath("/api/v1/tiktok", "user_management");` // Overwrites existing handler.
> * `system.matchPath("/api/v1/tiktok");` // Returns "user_management".
> * `system.matchPath("/api/v1/tiktok/profile");` // Returns "user_management".

## Signature

```java
public void registerPath(String path, String handler)
public String matchPath(String path)
```

## Test cases

**Case 1**

```
# APIMatchingSystem
Expected: null
# registerPath
Input:    path = "/api/v1/tiktok"
Input:    handler = "create_user"
Expected: null
# matchPath
Input:    path = "/api/v1/tiktok"
Expected: "create_user"
# matchPath
Input:    path = "/api/v1/tiktok/delete"
Expected: "create_user"
# registerPath
Input:    path = "/api/v1/tiktok/delete"
Input:    handler = "delete_user"
Expected: null
# registerPath
Input:    path = "/api/v1/tiktok/update"
Input:    handler = "update_user"
Expected: null
# matchPath
Input:    path = "/api/v1/tiktok/delete"
Expected: "delete_user"
# matchPath
Input:    path = "/api/v1/tiktok/delete/123/confirm"
Expected: "delete_user"
# registerPath
Input:    path = "/api/v1/tiktok"
Input:    handler = "user_management"
Expected: null
# matchPath
Input:    path = "/api/v1/tiktok"
Expected: "user_management"
# matchPath
Input:    path = "/api/v1/tiktok/profile"
Expected: "user_management"
```

**Case 2**

```
# APIMatchingSystem
Expected: null
# registerPath
Input:    path = "/api/v2/users"
Input:    handler = "user_handler"
Expected: null
# matchPath
Input:    path = "/api/v2"
Expected: ""
# matchPath
Input:    path = "/api/v2/users/profile"
Expected: "user_handler"
# registerPath
Input:    path = "/api/v2"
Input:    handler = "api_v2_handler"
Expected: null
# registerPath
Input:    path = "/api"
Input:    handler = "base_api_handler"
Expected: null
# matchPath
Input:    path = "/api/v2"
Expected: "api_v2_handler"
# matchPath
Input:    path = "/api/v3/experimental"
Expected: "base_api_handler"
```

**Case 3**

```
# APIMatchingSystem
Expected: null
# matchPath
Input:    path = "/internal/health"
Expected: ""
# registerPath
Input:    path = "/internal/health/detailed"
Input:    handler = "detailed_health"
Expected: null
# matchPath
Input:    path = "/internal/health"
Expected: ""
# matchPath
Input:    path = "/internal/health/detailed"
Expected: "detailed_health"
# registerPath
Input:    path = "/internal"
Input:    handler = "internal_handler"
Expected: null
# matchPath
Input:    path = "/internal/health"
Expected: "internal_handler"
# matchPath
Input:    path = "/internal/metrics/cpu"
Expected: "internal_handler"
```

**Case 4**

```
# APIMatchingSystem
Expected: null
# matchPath
Input:    path = "/"
Expected: ""
# matchPath
Input:    path = "/admin"
Expected: ""
# registerPath
Input:    path = "/admin/users"
Input:    handler = "user_admin"
Expected: null
# matchPath
Input:    path = "/admin"
Expected: ""
# matchPath
Input:    path = "/admin/users/permissions"
Expected: "user_admin"
# matchPath
Input:    path = "/admin"
Expected: ""
# matchPath
Input:    path = "/admin/users/permissions"
Expected: "user_admin"
# registerPath
Input:    path = "/admin"
Input:    handler = "admin_handler"
Expected: null
# matchPath
Input:    path = "/admin"
Expected: "admin_handler"
# matchPath
Input:    path = "/admin/dashboard"
Expected: "admin_handler"
```

**Case 5**

```
# APIMatchingSystem
Expected: null
# registerPath
Input:    path = "/webhooks"
Input:    handler = "base_webhook"
Expected: null
# matchPath
Input:    path = "/webhooks/unknown"
Expected: "base_webhook"
# registerPath
Input:    path = "/webhooks/payments/stripe"
Input:    handler = "stripe_handler"
Expected: null
# matchPath
Input:    path = "/webhooks/payments"
Expected: "base_webhook"
# matchPath
Input:    path = "/webhooks/payments/stripe/success"
Expected: "stripe_handler"
```
