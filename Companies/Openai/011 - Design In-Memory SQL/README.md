# Design In-Memory SQL

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | MEDIUM |
| Topics | DESIGN, HASH_TABLE |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/691cfb44ba2fba0a9e173e8b/practice?questionId=691cfb5cba2fba0a9e173e8c |

## Problem

*(This question is a variation of the LeetCode question [2408. Design SQL](https://leetcode.com/problems/design-sql/). If you haven't completed that question yet, it is recommended to solve it first.)*

Design an in-memory SQL database system that supports creating tables, inserting data with dynamic type inference, and performing queries with filtering and sorting capabilities.

Implement the `SQLManager` class:

- `SQLManager()`
  Initializes the empty database system.

- `void createTable(String tableName, List<String> columnNames)`
  Creates a new table with the given `tableName` and a list of fixed `columnNames`.
  - The `tableName` is guaranteed to be **unique**.
  - Columns are initially untyped, but data inserted will be inferred as either integers or strings.

- `void insert(String tableName, List<String> values)`
  Inserts a row into the specified table.
  - The row ID is **auto-incremented** starting from `0` for each table.
  - `values` corresponds to the column names defined during table creation (in the same order).
  - Your implementation must infer the data type. If a value represents a valid integer (e.g., `"123"`), it is treated as a number for comparison; otherwise, it is treated as a string.

- `List<Integer> select(String tableName, List<List<String>> conditions, List<String> orderBy)`
  Selects rows from the table that satisfy **all** `conditions` (only consider `"AND"` logic) and returns their IDs in correct order.
  - `conditions`: A list of filters, where each filter is `[<columnName>, <operator>, <value>]`.
    - Supported operators: `"="` , `">"` and `"<"` .
  - `orderBy`: A list of column names. Results should be sorted by these columns in **ascending** order.
    - If `orderBy` is empty, return rows in insertion order.
    -  If two rows have the same value for the first order column, use the second, and so on.

**Constraints:**
- 1 ≤ `columnNames.length` ≤ 100
- All queries are valid (referenced tables and columns always exist).

**Example:**
> **Input:**
> ["SQLManager", "createTable", "insert", "insert", "insert", "insert", "select", "select", "select", "select"]
>
> [[], 
&nbsp;["users", ["name", "age"]], 
&nbsp;["users", ["Alice", "30"]], 
&nbsp;["users", ["Bob", "25"]], 
&nbsp;["users", ["Charlie", "35"]], 
&nbsp;["users", ["Mary", "25"]], 
&nbsp;["users", [["age", ">", "28"]], []], 
&nbsp;["users", [["age", ">", "25"], ["name", "<", "C"]], []], 
&nbsp;["users", [["age", ">", "20"]], ["name"]], 
&nbsp;["users", [["age", ">", "24"]], ["age", "name"]]]
>
> **Output:**
> [null, null, null, null, null, null, [0, 2], [0], [0, 1, 2, 3], [1, 3, 0, 2]]
>
> **Explanation:**
> - `SQLManager db = new SQLManager();` // Initializes the database.
> - `db.createTable("users", ["name", "age"]);` // Creates table "users".
> - `db.insert("users", ["Alice", "30"]);` // Inserts row with ID 0. "30" is treated as an integer.
> - `db.insert("users", ["Bob", "25"]);` // Inserts row with ID 1.
> - `db.insert("users", ["Charlie", "35"]);` // Inserts row with ID 2.
> - `db.insert("users", ["Mary", "25"]);` // Inserts row with ID 3.
> - `db.select("users", [["age", ">", "28"]], []);` // Returns [0, 2]. "Alice" (30) and "Charlie" (35) are > 28. "Bob" and "Mary" are not.
> - `db.select("users", [["age", ">", "25"], ["name", "<", "C"]], []);` // Returns [0]. Only "Alice" matches both.
> - `db.select("users", [["age", ">", "20"]], ["name"]);` // Returns [0, 1, 2, 3]. All match. Sorted by name: "Alice", "Bob", "Charlie", "Mary".
> - `db.select("users", [["age", ">", "24"]], ["age", "name"]);` // Returns [1, 3, 0, 2]. All match. Sorted by age first: "Bob" (25) and "Mary" (25) come before "Alice" (30) and "Charlie" (35). Tie-break for 25 uses name: "Bob" comes before "Mary".

## Signature

```java
public void createTable(String tableName, List<String> columnNames)
public void insert(String tableName, List<String> values)
public List<Integer> select(String tableName, List<List<String>> conditions, List<String> orderBy)
```

## Test cases

**Case 1**

```
# SQLManager
Expected: null
# createTable
Input:    tableName = "users"
Input:    columnNames = ["name", "age"]
Expected: null
# insert
Input:    tableName = "users"
Input:    values = ["Alice", "30"]
Expected: null
# insert
Input:    tableName = "users"
Input:    values = ["Bob", "25"]
Expected: null
# insert
Input:    tableName = "users"
Input:    values = ["Charlie", "35"]
Expected: null
# insert
Input:    tableName = "users"
Input:    values = ["Mary", "25"]
Expected: null
# select
Input:    tableName = "users"
Input:    conditions = [["age", ">", "28"]]
Input:    orderBy = []
Expected: [0, 2]
# select
Input:    tableName = "users"
Input:    conditions = [["age", ">", "25"], ["name", "<", "C"]]
Input:    orderBy = []
Expected: [0]
# select
Input:    tableName = "users"
Input:    conditions = [["age", ">", "20"]]
Input:    orderBy = ["name"]
Expected: [0, 1, 2, 3]
# select
Input:    tableName = "users"
Input:    conditions = [["age", ">", "24"]]
Input:    orderBy = ["age", "name"]
Expected: [1, 3, 0, 2]
```

**Case 2**

```
# SQLManager
Expected: null
# createTable
Input:    tableName = "books"
Input:    columnNames = ["title", "year", "rating"]
Expected: null
# insert
Input:    tableName = "books"
Input:    values = ["1984", "1949", "9"]
Expected: null
# insert
Input:    tableName = "books"
Input:    values = ["Dune", "1965", "10"]
Expected: null
# insert
Input:    tableName = "books"
Input:    values = ["Foundation", "1951", "8"]
Expected: null
# insert
Input:    tableName = "books"
Input:    values = ["Brave New World", "1932", "8"]
Expected: null
# insert
Input:    tableName = "books"
Input:    values = ["Neuromancer", "1984", "9"]
Expected: null
# select
Input:    tableName = "books"
Input:    conditions = [["year", "=", "1965"]]
Input:    orderBy = []
Expected: [1]
# select
Input:    tableName = "books"
Input:    conditions = [["year", "<", "1950"]]
Input:    orderBy = []
Expected: [0, 3]
# select
Input:    tableName = "books"
Input:    conditions = [["rating", ">", "8"]]
Input:    orderBy = []
Expected: [0, 1, 4]
# select
Input:    tableName = "books"
Input:    conditions = [["year", ">", "1940"], ["rating", ">", "8"]]
Input:    orderBy = []
Expected: [0, 1, 4]
# select
Input:    tableName = "books"
Input:    conditions = []
Input:    orderBy = ["year"]
Expected: [3, 0, 2, 1, 4]
# select
Input:    tableName = "books"
Input:    conditions = []
Input:    orderBy = ["rating", "title"]
Expected: [3, 2, 0, 4, 1]
```

**Case 3**

```
# SQLManager
Expected: null
# createTable
Input:    tableName = "employees"
Input:    columnNames = ["dept", "name", "salary", "years"]
Expected: null
# insert
Input:    tableName = "employees"
Input:    values = ["Engineering", "Alice", "90000", "5"]
Expected: null
# insert
Input:    tableName = "employees"
Input:    values = ["Sales", "Bob", "70000", "3"]
Expected: null
# insert
Input:    tableName = "employees"
Input:    values = ["Engineering", "Charlie", "95000", "7"]
Expected: null
# insert
Input:    tableName = "employees"
Input:    values = ["Sales", "Diana", "75000", "4"]
Expected: null
# insert
Input:    tableName = "employees"
Input:    values = ["Engineering", "Eve", "85000", "2"]
Expected: null
# insert
Input:    tableName = "employees"
Input:    values = ["Marketing", "Frank", "80000", "6"]
Expected: null
# insert
Input:    tableName = "employees"
Input:    values = ["Engineering", "Grace", "90000", "5"]
Expected: null
# insert
Input:    tableName = "employees"
Input:    values = ["Sales", "Henry", "72000", "8"]
Expected: null
# insert
Input:    tableName = "employees"
Input:    values = ["Marketing", "Ivy", "82000", "3"]
Expected: null
# insert
Input:    tableName = "employees"
Input:    values = ["Engineering", "Jack", "88000", "4"]
Expected: null
# select
Input:    tableName = "employees"
Input:    conditions = [["salary", ">", "75000"], ["dept", "<", "Sales"]]
Input:    orderBy = ["dept", "salary", "name"]
Expected: [4, 9, 0, 6, 2, 5, 8]
# select
Input:    tableName = "employees"
Input:    conditions = [["dept", "=", "Engineering"]]
Input:    orderBy = ["salary", "name"]
Expected: [4, 9, 0, 6, 2]
# select
Input:    tableName = "employees"
Input:    conditions = [["years", ">", "3"], ["salary", "<", "90000"]]
Input:    orderBy = []
Expected: [3, 5, 7, 9]
# select
Input:    tableName = "employees"
Input:    conditions = [["name", ">", "E"]]
Input:    orderBy = ["name"]
Expected: [4, 5, 6, 7, 8, 9]
# select
Input:    tableName = "employees"
Input:    conditions = []
Input:    orderBy = ["dept", "salary"]
Expected: [4, 9, 0, 6, 2, 5, 8, 1, 7, 3]
# select
Input:    tableName = "employees"
Input:    conditions = [["dept", "=", "Sales"]]
Input:    orderBy = ["salary"]
Expected: [1, 7, 3]
```

**Case 4**

```
# SQLManager
Expected: null
# createTable
Input:    tableName = "products"
Input:    columnNames = ["id", "quantity", "price"]
Expected: null
# insert
Input:    tableName = "products"
Input:    values = ["A001", "007", "100"]
Expected: null
# insert
Input:    tableName = "products"
Input:    values = ["A002", "7", "200"]
Expected: null
# insert
Input:    tableName = "products"
Input:    values = ["A003", "100", "050"]
Expected: null
# insert
Input:    tableName = "products"
Input:    values = ["A004", "50", "50"]
Expected: null
# insert
Input:    tableName = "products"
Input:    values = ["A005", "0010", "150"]
Expected: null
# insert
Input:    tableName = "products"
Input:    values = ["A006", "10", "300"]
Expected: null
# select
Input:    tableName = "products"
Input:    conditions = [["quantity", "=", "7"]]
Input:    orderBy = []
Expected: [0, 1]
# select
Input:    tableName = "products"
Input:    conditions = [["quantity", "=", "10"]]
Input:    orderBy = []
Expected: [4, 5]
# select
Input:    tableName = "products"
Input:    conditions = [["price", "=", "050"]]
Input:    orderBy = []
Expected: [2, 3]
# select
Input:    tableName = "products"
Input:    conditions = [["quantity", ">", "5"]]
Input:    orderBy = []
Expected: [0, 1, 2, 3, 4, 5]
# select
Input:    tableName = "products"
Input:    conditions = [["quantity", ">", "0"]]
Input:    orderBy = ["quantity"]
Expected: [0, 1, 4, 5, 3, 2]
# select
Input:    tableName = "products"
Input:    conditions = [["id", ">", "A002"]]
Input:    orderBy = ["id"]
Expected: [2, 3, 4, 5]
# select
Input:    tableName = "products"
Input:    conditions = [["quantity", "<", "50"], ["price", ">", "100"]]
Input:    orderBy = []
Expected: [1, 4, 5]
```

**Case 5**

```
# SQLManager
Expected: null
# createTable
Input:    tableName = "items"
Input:    columnNames = ["category", "price", "stock"]
Expected: null
# insert
Input:    tableName = "items"
Input:    values = ["Electronics", "500", "10"]
Expected: null
# insert
Input:    tableName = "items"
Input:    values = ["Electronics", "500", "5"]
Expected: null
# insert
Input:    tableName = "items"
Input:    values = ["Books", "20", "100"]
Expected: null
# insert
Input:    tableName = "items"
Input:    values = ["Electronics", "300", "15"]
Expected: null
# insert
Input:    tableName = "items"
Input:    values = ["Books", "15", "50"]
Expected: null
# select
Input:    tableName = "items"
Input:    conditions = [["price", ">", "1000"]]
Input:    orderBy = []
Expected: []
# select
Input:    tableName = "items"
Input:    conditions = []
Input:    orderBy = ["category", "price", "stock"]
Expected: [4, 2, 3, 1, 0]
```
