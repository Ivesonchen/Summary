# File System Collection

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | MEDIUM |
| Topics | DESIGN, HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/68fbce56378ce2f46141f91f/practice?questionId=68fbce5f378ce2f46141f920 |

## Problem

You are tasked with building a statistics module for a file system that organizes files into collections, possibly with hierarchical relationships between collections. Each file has a name, a positive integer size, and may belong to zero or more collections.

Each file record is a comma-separated string in the following format:
`"<fileName>,<fileSize>,<collectionId1>,<collectionId2>,..."`
The list of collection IDs is **optional**; if a file does not belong to any collections, the record will contain only the first two fields (`fileName` and `fileSize`).

Implement the `FileSystemStats` class:

* `FileSystemStats(List<String> files)`
  Builds the module from the given file records. For each file, its size contributes to the global total. For each collection listed after the size, add the file's size to that collection's **direct** total (counting each file only once per collection).

* `void setCollectionParents(List<String> relations)`
  Sets up parent-child relationships among collections. Each element in `relations` is a string in the format `"<childCollectionId>,<parentCollectionId>"`. 

* `int getTotalSize()`
  Returns the sum of **all** file sizes in the system.

* `List<String> getTopKCollections(int k)`
  Returns a list of the top `k` collection IDs by total size, sorted in **descending** order of size. If two collections have the same total size, return the one with the **lexicographically smaller** ID first.

  * The size of a collection is defined as the sum of the sizes of all files belonging to it, plus the sizes of all files in its descendant collections if a hierarchy is set.

**Constraints:**

* `$$1$$` ≤ `files.length` ≤ `$$10^5$$`
* `$$1$$` ≤  `fileSize` ≤ `$$10^6$$`
* Each `fileName` is a non-empty string of lowercase letters, digits, and periods.
* Each `collectionId` is a non-empty string of lowercase letters and digits.
* `$$1$$` ≤ `k` ≤ number of distinct collections
* For the hierarchy: no collection has more than one parent; no cycles exist.

 **Example**

> **Input:**
> <img src="https://res.cloudinary.com/algro/image/upload/v1761335696/production/post/68fbce56378ce2f46141f91f/bwt9ft9fstaarndauq9e.png" alt="" height="300" width="350" />
> ["FileSystemStats", "setCollectionParents", "getTotalSize", "getTopKCollections"]
>
> [[["file1.txt,100,root", "file2.txt,50,groupA", "file3.txt,30,leafA1", "file4.txt,20,leafA2", "file5.txt,80,groupB", "file6.txt,40,leafB1"]], [["groupA,root", "groupB,root", "leafA1,groupA", "leafA2,groupA", "leafB1,groupB"]], [], [3]]

>
> **Output:**
> [null, null, 320, ["root", "groupB", "groupA"]]
>
> **Explanation:**
>
> * `FileSystemStats fs = new FileSystemStats(["file1.txt,100,root", "file2.txt,50,groupA", "file3.txt,30,leafA1", "file4.txt,20,leafA2", "file5.txt,80,groupB", "file6.txt,40,leafB1"]);`
> * `fs.setCollectionParents([ "groupA,root", "groupB,root", "leafA1,groupA", "leafA2,groupA", "leafB1,groupB" ]);`     // Establishes a tree hierarchy.
> * `fs.getTotalSize();`     // Returns 320. This is the sum of all file sizes: 100 + 50 + 30 + 20 + 80 + 40 = 320.
> * `fs.getTopKCollections(3);`    // Returns ["root", "groupB", "groupA"]. "root" includes all files through its descendants (total 320), "groupB" (including "leafB1") totals 120, and "groupA" (including "leafA1" and "leafA2") totals 100. Collections are sorted by descending size.

## Signature

```java
public int getTotalSize()
public List<String> getTopKCollections(int k)
public void setCollectionParents(List<String> collectionParents)
```

## Test cases

**Case 1**

```
# FileSystemStats
Input:    arg0 = ["file1.txt,100,root", "file2.txt,50,groupA", "file3.txt,30,leafA1", "file4.txt,20,leafA2", "file5.txt,80,groupB", "file6.txt,40,leafB1"]
Expected: null
# setCollectionParents
Input:    collectionParents = ["groupA,root", "groupB,root", "leafA1,groupA", "leafA2,groupA", "leafB1,groupB"]
Expected: null
# getTotalSize
Expected: 320
# getTopKCollections
Input:    k = 3
Expected: ["root", "groupB", "groupA"]
```

**Case 2**

```
# FileSystemStats
Input:    arg0 = ["file1.txt,50,collectionA,collectionB", "file2.txt,100,collectionB", "file3.txt,150,collectionC"]
Expected: null
# getTotalSize
Expected: 300
# getTopKCollections
Input:    k = 2
Expected: ["collectionB", "collectionC"]
```

**Case 3**

```
# FileSystemStats
Input:    arg0 = ["file1.txt,100,collectionA", "file2.txt,50,collectionB", "file3.txt,80,collectionC"]
Expected: null
# setCollectionParents
Input:    collectionParents = ["collectionB,collectionA", "collectionC,collectionA"]
Expected: null
# getTotalSize
Expected: 230
# getTopKCollections
Input:    k = 2
Expected: ["collectionA", "collectionC"]
```

**Case 4**

```
# FileSystemStats
Input:    arg0 = ["file1.txt,100,c1", "file2.txt,50,c2", "file3.txt,30,c3", "file4.txt,20,c4", "file5.txt,200,c5"]
Expected: null
# setCollectionParents
Input:    collectionParents = ["c2,c1", "c3,c2", "c4,c1"]
Expected: null
# getTotalSize
Expected: 400
# getTopKCollections
Input:    k = 3
Expected: ["c1", "c5", "c2"]
```

**Case 5**

```
# FileSystemStats
Input:    arg0 = ["file1.txt,100,alpha", "file2.txt,100,beta", "file3.txt,100,charlie", "file4.txt,100,delta"]
Expected: null
# getTotalSize
Expected: 400
# getTopKCollections
Input:    k = 2
Expected: ["alpha", "beta"]
# getTopKCollections
Input:    k = 1
Expected: ["alpha"]
```

**Case 6**

```
# FileSystemStats
Input:    arg0 = ["file1.txt,100,A,B,C", "file2.txt,50,B,D", "file3.txt,80,C,D,E", "file4.txt,120,A,E"]
Expected: null
# getTotalSize
Expected: 350
# getTopKCollections
Input:    k = 5
Expected: ["A", "E", "C", "B", "D"]
```

**Case 7**

```
# FileSystemStats
Input:    arg0 = ["file1.txt,100,leaf1,leaf2", "file2.txt,50,leaf3", "file3.txt,80,leaf2,leaf4"]
Expected: null
# setCollectionParents
Input:    collectionParents = ["leaf1,parent1", "leaf2,parent1", "leaf3,parent2", "leaf4,parent2"]
Expected: null
# getTotalSize
Expected: 230
# getTopKCollections
Input:    k = 3
Expected: ["parent1", "leaf2", "parent2"]
```

**Case 8**

```
# FileSystemStats
Input:    arg0 = ["file1.txt,100,A", "file2.txt,50,B", "file3.txt,80,C", "file4.txt,60,D"]
Expected: null
# getTopKCollections
Input:    k = 2
Expected: ["A", "C"]
# setCollectionParents
Input:    collectionParents = ["B,A"]
Expected: null
# getTopKCollections
Input:    k = 2
Expected: ["A", "C"]
# setCollectionParents
Input:    collectionParents = ["C,A"]
Expected: null
# getTopKCollections
Input:    k = 3
Expected: ["A", "C", "D"]
# setCollectionParents
Input:    collectionParents = ["D,C"]
Expected: null
# getTopKCollections
Input:    k = 4
Expected: ["A", "C", "D", "B"]
# getTotalSize
Expected: 290
```

**Case 9**

```
# FileSystemStats
Input:    arg0 = ["file1.txt,100,A,B", "file2.txt,50", "file3.txt,80,C", "file4.txt,30"]
Expected: null
# getTotalSize
Expected: 260
# getTopKCollections
Input:    k = 3
Expected: ["A", "B", "C"]
# getTopKCollections
Input:    k = 2
Expected: ["A", "B"]
# setCollectionParents
Input:    collectionParents = ["C,B"]
Expected: null
# getTopKCollections
Input:    k = 3
Expected: ["B", "A", "C"]
```
