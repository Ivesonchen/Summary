# Coding Interview Problem Categories —— 编程面试题型分类总览

> A map of the patterns that cover the vast majority of coding interviews, each with recognition signals, core techniques, and the classic problems to drill.
> 覆盖绝大多数面试题的题型分类，每类都给出识别信号、核心套路和必刷经典题。
> **Every problem below links to a solution file in this repo.** —— 下面每道题都链接到本仓库中的题解文件。

---

## 0. Quick Priority Table —— 优先级速查

| Tier | Categories | Why 原因 |
|---|---|---|
| **Must know 必会** | Arrays & Two Pointers, Hash Map, Binary Search, Sliding Window, Linked List, Trees/BST, BFS, DFS/Backtracking, Heap | ~70% of interviews 约占七成 |
| **High value 高价值** | Dynamic Programming, Graph, Stack/Queue, Intervals, Sorting, String | Common at senior/FAANG 中高级常考 |
| **Nice to have 加分** | Trie, Union-Find, Bit Manipulation, Math, Design (OOD/LRU), Greedy, Matrix, Topological Sort | Differentiators 拉开差距 |

---

## 1. Signal → Pattern Cheat Table —— 关键词到套路的映射

| If the problem says... 题目里出现 | Reach for... 首选套路 |
|---|---|
| "sorted array", "find a pair" | Two pointers / Binary search 双指针 / 二分 |
| "contiguous subarray / substring" | Sliding window / Prefix sum 滑动窗口 / 前缀和 |
| "top K", "K largest/smallest", "median of stream" | Heap / Quickselect 堆 / 快速选择 |
| "all permutations / combinations / subsets" | Backtracking 回溯 |
| "shortest path", "minimum number of steps" | BFS (unweighted) / Dijkstra (weighted) |
| "number of ways", "min/max cost", "can we reach" | Dynamic programming 动态规划 |
| "next greater / smaller element", "histogram" | Monotonic stack 单调栈 |
| "prefix", "autocomplete", "dictionary of words" | Trie 字典树 |
| "connected components", "are X and Y connected" | Union-Find / DFS 并查集 |
| "course schedule", "build order", "dependencies" | Topological sort 拓扑排序 |
| "cycle in a list", "middle of the list" | Fast & slow pointers 快慢指针 |
| "in O(1) extra space" | In-place swap / two pointers / bit tricks 原地操作 |
| "merge / overlap of ranges" | Sort by start + sweep line 区间排序扫描 |
| "minimize the maximum", "maximize the minimum" | Binary search on the answer 答案二分 |
| "sorted output from a BST" | In-order traversal 中序遍历 |
| "design a class that supports ..." | OOD + composite data structures 设计题 |

---

## 2. Arrays & Two Pointers —— 数组与双指针
📁 [Categories/Array](../Categories/Array)

**Signals 信号:** sorted input, pair/triplet sums, in-place rearrangement, deduplication, partition.
**Core techniques 核心套路:** opposite-direction pointers (left/right), same-direction pointers (slow writer / fast reader), sort-then-scan, prefix sum, partition (Dutch national flag).

**Typical problems 典型题:**
- [2 Sum](../Categories/Array/2%20Sum/solution.java) · [Two Sum II Sorted Array](../Categories/Array/Two%20Sum%20II%20Sorted%20Array/solution.java) · [2 Sum Closest](../Categories/Array/2%20Sum%20Closest/solution.java) · [2 Sum Smaller](../Categories/Array/2%20Sum%20Smaller/solution.java)
- [2 Sum All Pair I](../Categories/Array/2%20Sum%20All%20Pair%20I/solution.java) · [2 Sum All Pair II](../Categories/Array/2%20Sum%20All%20Pair%20II/solution.java) · [2 Sum 2 Arrays](../Categories/Array/2%20Sum%202%20Arrays/solution.java) · [2 Difference In Sorted Array](../Categories/Array/2%20Difference%20In%20Sorted%20Array/solution.java)
- [3 Sum](../Categories/Array/3%20Sum/solution.java) · [3Sum Closest](../Categories/Array/3Sum%20Closest/solution.java) · [3Sum Smaller](../Categories/Array/3Sum%20Smaller/solution.java) · [4 Sum](../Categories/Array/4%20Sum/solution.java)
- [Number Of Pairs Diff To Target](../Categories/Array/Number%20Of%20Pairs%20Diff%20To%20Target/solution.java) · [Number Of Valid Triangles](../Categories/Array/Number%20Of%20Valid%20Triangles/solution.java)
- [Array Deduplication I](../Categories/Array/Array%20Deduplication%20I/solution.java) · [II](../Categories/Array/Array%20Deduplication%20II/solution.java) · [III](../Categories/Array/Array%20Deduplication%20III/solution.java) · [IV](../Categories/Array/Array%20Deduplication%20IV/solution.java) · [V](../Categories/Array/Array%20Deduplication%20V/solution.java)
- [Move 0s To The End I](../Categories/Array/Move%200s%20To%20The%20End%20I/solution.java) · [Move 0s To The End II](../Categories/Array/Move%200s%20To%20The%20End%20II/solution.java) · [Remove Element](../Categories/Array/Remove%20Element/solution.java)
- [Rainbow Sort I](../Categories/Array/Rainbow%20Sort%20I/solution.java) · [II](../Categories/Array/Rainbow%20Sort%20II/solution.java) · [III](../Categories/Array/Rainbow%20Sort%20III/solution.java) · [Interleave Positive And Negative Elements](../Categories/Array/Interleave%20Positive%20And%20Negative%20Elements/solution.java) · [ReOrder Array](../Categories/Array/ReOrder%20Array/solution.java) · [WiggleSort](../Categories/Array/WiggleSort/solution.java)
- [Largest Container](../Categories/Array/Largest%20Container/solution.java) · [Trapping Rain Water](../Categories/Array/Trapping%20Rain%20Water/solution.java) · [Max Water Trapped I](../Categories/Array/Max%20Water%20Trapped%20I/solution.java)
- [Merge Two Sorted Array](../Categories/Array/Merge%20Two%20Sorted%20Array/solution.java) · [Merge K Sorted Array](../Categories/Array/Merge%20K%20Sorted%20Array/solution.java)
- [Common Numbers Of Two Sorted Arrays](../Categories/Array/Common%20Numbers%20Of%20Two%20Sorted%20Arrays/solution.java) · [Common Elements In Three Sorted Array](../Categories/Array/Common%20Elements%20In%20Three%20Sorted%20Array/solution.java) · [Different Elements In Two Sorted Arrays](../Categories/Array/Different%20Elements%20In%20Two%20Sorted%20Arrays/solution.java) · [Minimum Three Array Distance](../Categories/Array/Minimum%20Three%20Array%20Distance/solution.java)
- [Maximum SubArray](../Categories/Array/Maximum%20SubArray/solution.java) · [Subarray sum equals to k](../Categories/Array/Subarray%20sum%20equals%20to%20k/solution.java) · [Product of Array Except Self](../Categories/DP2/Product%20of%20Array%20Except%20Self/solution.java)
- [Best Time to Buy and Sell Stock I](../Categories/Array/Best%20Time%20to%20Buy%20and%20Sell%20Stock%20I/solution.java) · [II](../Categories/Array/Best%20Time%20to%20Buy%20and%20Sell%20Stock%20II/solution.java)
- [Kth Largest Element in an Array](../Categories/Array/Kth%20Largest%20Element%20in%20an%20Array/solution.java) · [Rotate Array](../Categories/Array/Rotate%20Array/solution.java) · [Longest Consecutive Sequence](../Categories/Array/Longest%20Consecutive%20Sequence/solution.java)

**Complexity 复杂度:** two pointers O(n) time / O(1) space; sort-first patterns O(n log n).

---

## 3. Hash Map & Hash Set —— 哈希表
📁 mostly inside [Categories/Array](../Categories/Array), [Categories/String](../Categories/String), [Categories/Sliding window](../Categories/Sliding%20window)

**Signals:** "have I seen this before?", counting frequency, grouping, O(1) lookup needed, unsorted input.
**Core techniques:** value → index map, frequency counter, prefix-sum → count map, canonical key for grouping (sorted string / char-count signature).

**Typical problems:**
- [2 Sum](../Categories/Array/2%20Sum/solution.java) · [Subarray sum equals to k](../Categories/Array/Subarray%20sum%20equals%20to%20k/solution.java)
- [Group Anagrams](../Categories/String/Group%20Anagrams/solution.java) · [Valid Anagram](../Categories/String/Valid%20Anagram/solution.java) · [All Anagrams](../Categories/Sliding%20window/All%20Anagrams/solution.java)
- [Longest Consecutive Sequence](../Categories/Array/Longest%20Consecutive%20Sequence/solution.java) · [First Unique Character In A String](../Categories/String/First%20Unique%20Character%20In%20A%20String/solution.java)
- [Top K Frequent Elements](../Categories/Heap/Top%20K%20Frequent%20Elements/solution.java) · [Top K Frequent Words](../Categories/Heap/Top%20K%20Frequent%20Words/solution.java)
- [Contains Duplicate I](../Categories/Sliding%20window/Contains%20Duplicate%20I/solution.java) · [II](../Categories/Sliding%20window/Contains%20Duplicate%20II/solution.java) · [III](../Categories/Sliding%20window/Contains%20Duplicate%20III/solution.java)
- [Majority Number I](../Categories/Array/Majority%20Number%20I/solution.java) · [II](../Categories/Array/Majority%20Number%20II/solution.java) · [III](../Categories/Array/Majority%20Number%20III/solution.java)
- [Isomorphic String I](../Categories/String/Isomorphic%20String%20I/solution.java) · [WordPattern II](../Categories/String/WordPattern%20II/solution.java)
- [Accounts Merge](../Categories/Homeless/Accounts%20Merge/solution.java) · [Sort In Specified Order](../Categories/Array/Sort%20In%20Specified%20Order/solution.java)

**Complexity:** O(n) average time, O(n) space; worst case O(n) per op with pathological collisions.

---

## 4. Binary Search —— 二分查找
📁 [Categories/Binary Search](../Categories/Binary%20Search)

**Signals:** sorted (or rotated-sorted) data, "find the first/last position", "minimize the maximum", monotonic predicate, O(log n) required.
**Core techniques:** classic search, first/last occurrence, search in rotated array, search in 2D matrix, binary search on the answer space, `left + (right - left) / 2` to avoid overflow.

**Typical problems:**
- [Classical Binary Search](../Categories/Binary%20Search/Classical%20Binary%20Search/solution.java) · [First Occurrence](../Categories/Binary%20Search/First%20Occurrence/solution.java) · [Last Occurrence](../Categories/Binary%20Search/Last%20Occurrence/solution.java) · [Search Insert Position](../Categories/Binary%20Search/Search%20Insert%20Position/solution.java)
- [Closest In Sorted Array](../Categories/Binary%20Search/Closest%20In%20Sorted%20Array/solution.java) · [K Closest In Sorted Array](../Categories/Binary%20Search/K%20Closest%20In%20Sorted%20Array/solution.java)
- [Search In Shifted Sorted Array I](../Categories/Binary%20Search/Search%20In%20Shifted%20Sorted%20Array%20I/solution.java) · [II](../Categories/Binary%20Search/Search%20In%20Shifted%20Sorted%20Array%20II/solution.java) · [Find Minimum In Rotated Sorted Array](../Categories/Binary%20Search/Find%20Minimum%20In%20Rotated%20Sorted%20Array/solution.java)
- [Search In Unknown Sized Sorted Array](../Categories/Binary%20Search/Search%20In%20Unknown%20Sized%20Sorted%20Array/solution.java) · [Search In Bitonic Array](../Categories/Binary%20Search/Search%20In%20Bitonic%20Array/solution.java) · [Single Element in a Sorted Array](../Categories/Binary%20Search/Single%20Element%20in%20a%20Sorted%20Array/solution.java)
- [Search In Sorted Matrix I](../Categories/Binary%20Search/Search%20In%20Sorted%20Matrix%20I/solution.java) · [II](../Categories/Binary%20Search/Search%20In%20Sorted%20Matrix%20II/solution.java) · [Smallest Rectangle Enclosing Black Pixels](../Categories/Binary%20Search/Smallest%20Rectangle%20Enclosing%20Black%20Pixels/solution.java)
- [Find Peak Element](../Categories/Binary%20Search/Find%20Peak%20Element/solution.java) · [Find Local Minimum](../Categories/Binary%20Search/Find%20Local%20Minimum/solution.java)
- [Square Root I](../Categories/Binary%20Search/Square%20Root%20I/solution.java) · [Divide Two Integers With Restrictions](../Categories/Binary%20Search/Divide%20Two%20Integers%20With%20Restrictions/solution.java) · [Missing Number II](../Categories/Binary%20Search/Missing%20Number%20II/solution.java) · [Shift Position](../Categories/Binary%20Search/Shift%20Position/solution.java)
- **Binary search on the answer:** [Split Array Largest Sum](../Categories/Binary%20Search/Split%20Array%20Largest%20Sum/solution.java) · [Koko Eating Bananas](../Categories/Binary%20Search/Koko%20Eating%20Bananas/solution.java)
- [Median of Two Sorted Arrays](../Categories/Binary%20Search/Median%20of%20Two%20Sorted%20Arrays/solution.java) · [Kth Smallest In Two Sorted Arrays](../Categories/Binary%20Search/Kth%20Smallest%20In%20Two%20Sorted%20Arrays/solution.java)

**Complexity:** O(log n); on answer space O(log(range) · costOfCheck).

---

## 5. Sliding Window —— 滑动窗口
📁 [Categories/Sliding window](../Categories/Sliding%20window)

**Signals:** contiguous subarray/substring, "longest/shortest ... such that", constraint on window content (at most K distinct, no repeats, sum ≥ target).
**Core techniques:** fixed-size window, variable window with shrink-while-invalid, window state as a hash map / counter / deque.

**Typical problems:**
- [Longest Substring Without Repeating Characters](../Categories/Sliding%20window/Longest%20Substring%20Without%20Repeating%20Characters/solution.java)
- [Longest Substring with At Most K Distinct Characters](../Categories/Sliding%20window/Longest%20Substring%20with%20At%20Most%20K%20Distinct%20Characters/solution.java) · [At Most Two Distinct](../Categories/Sliding%20window/Longest%20Substring%20with%20At%20Most%20Two%20Distinct%20Characters/solution.java) · [Longest Substring With K Typed Characters](../Categories/Sliding%20window/Longest%20Substring%20With%20K%20Typed%20Characters/solution.java)
- [Minimum Window Substring](../Categories/Sliding%20window/Minimum%20Window%20Substring/solution.java) · [Shortest Substring With K Typed Characters](../Categories/Sliding%20window/Shortest%20Substring%20With%20K%20Typed%20Characters/solution.java)
- [Permutation In String](../Categories/Sliding%20window/Permutation%20In%20String/solution.java) · [All Anagrams](../Categories/Sliding%20window/All%20Anagrams/solution.java) · [String Frequency In Windows](../Categories/Sliding%20window/String%20Frequency%20In%20Windows/solution.java)
- [Minimum Size Subarray Sum](../Categories/Sliding%20window/Minimum%20Size%20Subarray%20Sum/solution.java) · [Longest Repeating Character Replacement](../Categories/Sliding%20window/Longest%20Repeating%20Character%20Replacement/solution.java)
- [Maximum Values Of Size K Sliding Windows](../Categories/Sliding%20window/Maximum%20Values%20Of%20Size%20K%20Sliding%20Windows/solution.java) (monotonic deque)
- [Shortest Word Distance I](../Categories/Sliding%20window/Shortest%20Word%20Distance%20I/solution.java) · [III](../Categories/Sliding%20window/Shortest%20Word%20Distance%20III/solution.java)

**Complexity:** O(n) — each index enters and leaves the window once.

---

## 6. String —— 字符串
📁 [Categories/String](../Categories/String)

**Signals:** parsing, in-place char manipulation, palindromes, encoding/decoding, pattern matching.
**Core techniques:** two pointers on chars, `StringBuilder` (never `+=` in a loop), char-count arrays of size 26/128, expand-around-center, rolling hash / KMP for matching.

**Typical problems:**
- [Reverse String](../Categories/String/Reverse%20String/solution.java) · [Reverse Words In A Sentence I](../Categories/String/Reverse%20Words%20In%20A%20Sentence%20I/solution.java) · [II](../Categories/String/Reverse%20Words%20In%20A%20Sentence%20II/solution.java) · [Reverse Only Vowels](../Categories/String/Reverse%20Only%20Vowels/solution.java) · [Right Shift By N Characters](../Categories/String/Right%20Shift%20By%20N%20Characters/solution.java)
- [Remove Spaces](../Categories/String/Remove%20Spaces/solution.java) · [Remove Certain Characters](../Categories/String/Remove%20Certain%20Characters/solution.java) · [Remove Duplicate Letters](../Categories/String/Remove%20Duplicate%20Letters/solution.java) · [String Replace](../Categories/String/String%20Replace/solution.java)
- [Longest Palindromic Substring](../Categories/DP1/Longest%20Palindromic%20Substring/solution.java) · [Valid palindrome I](../Categories/String/Valid%20palindrome%20I/solution.java) · [II](../Categories/String/Valid%20palindrome%20II/solution.java) · [Shortest Palindrome](../Categories/String/Shortest%20Palindrome/solution.java) · [Palindrome Pairs](../Categories/String/Palindrome%20Pairs/solution.java)
- [Compress String](../Categories/String/Compress%20String/solution.java) · [Decompress String I](../Categories/String/Decompress%20String%20I/solution.java) · [Encode Space](../Categories/String/Encode%20Space/solution.java)
- [Valid Parenthese](../Categories/String/Valid%20Parenthese/solution.java) · [Longest Valid Parentheses](../Categories/String/Longest%20Valid%20Parentheses/solution.java)
- [indexOf (strStr)](../Categories/String/indexOf/solution.java) · [Determine If One String Is Another's Substring](../Categories/String/Determine%20If%20One%20String%20Is%20Another's%20Substring/solution.java) · [String Abbreviation Matching](../Categories/String/String%20Abbreviation%20Matching/solution.java)
- [String to Integer](../Categories/Mathmatics/String%20to%20Integer/solution.java) · [Add Binary](../Categories/String/Add%20Binary/solution.java) · [Plus One](../Categories/String/Plus%20One/solution.java) · [Multiply Strings](../Categories/Mathmatics/Multiply%20Strings/solution.java)
- [Word Break](../Categories/String/Word%20Break/solution.java) · [One Edit Distance](../Categories/String/One%20Edit%20Distance/solution.java) · [Longest Common Prefix](../Categories/String/Longest%20Common%20Prefix/solution.java)
- [Text Justification](../Categories/String/Text%20Justification/solution.java) · [ZigZag Conversion](../Categories/String/ZigZag%20Conversion/solution.java) · [Valid IP address](../Categories/String/Valid%20IP%20address/solution.java) · [IntegerToEnglishWords](../Categories/String/IntegerToEnglishWords/solution.java)
- [Group Anagrams](../Categories/String/Group%20Anagrams/solution.java) · [Valid Anagram](../Categories/String/Valid%20Anagram/solution.java) · [First Unique Character In A String](../Categories/String/First%20Unique%20Character%20In%20A%20String/solution.java) · [Minimum Deletions to Make Character Frequencies Unique](../Categories/String/Minimum%20Deletions%20to%20Make%20Character%20Frequencies%20Unique/solution.java)

**Complexity:** usually O(n), or O(n²) for expand-around-center palindromes.

---

## 7. Linked List —— 链表
📁 [Categories/LinkedList](../Categories/LinkedList)

**Signals:** pointer surgery, no random access, "do it in one pass / O(1) space".
**Core techniques:** dummy head node, fast & slow pointers, reverse in place, merge, split at midpoint, careful null checks.

**Typical problems:**
- [Reverse LinkedList](../Categories/LinkedList/Reverse%20LinkedList/solution.java) · [Reverse Linked List In Pairs](../Categories/LinkedList/Reverse%20Linked%20List%20In%20Pairs/solution.java) · [Reverse Nodes in k-Group](../Categories/LinkedList/Reverse%20Nodes%20in%20k-Group/solution.java) · [Reverse Alternate Nodes](../Categories/LinkedList/Reverse%20Alternate%20Nodes/solution.java)
- [Middle Node Of Linked List](../Categories/LinkedList/Middle%20Node%20Of%20Linked%20List/solution.java) · [Check If Linked List Has A Cycle](../Categories/LinkedList/Check%20If%20Linked%20List%20Has%20A%20Cycle/solution.java) · [Cycle Node In Linked List](../Categories/LinkedList/Cycle%20Node%20In%20Linked%20List/solution.java) · [Intersection Of Two Linked Lists](../Categories/LinkedList/Intersection%20Of%20Two%20Linked%20Lists/solution.java)
- [Merge Two Sorted Linked Lists](../Categories/LinkedList/Merge%20Two%20Sorted%20Linked%20Lists/solution.java) · [Merge K Sorted Lists](../Categories/LinkedList/Merge%20K%20Sorted%20Lists/solution.java) · [Merge Sort Linked List](../Categories/LinkedList/Merge%20Sort%20Linked%20List/solution.java) · [Insertion Sort Linked List](../Categories/LinkedList/Insertion%20Sort%20Linked%20List/solution.java)
- [Remove Nth Node From End of List](../Categories/LinkedList/Remove%20Nth%20Node%20From%20End%20of%20List/solution.java) · [Remove Linked List Elements](../Categories/LinkedList/Remove%20Linked%20List%20Elements/solution.java) · [Remove Duplicates from Sorted List](../Categories/LinkedList/Remove%20Duplicates%20from%20Sorted%20List/solution.java) · [Remove Extra Duplicates from Sorted List](../Categories/LinkedList/Remove%20Extra%20Duplicates%20from%20Sorted%20List/solution.java)
- [Partition Linked List](../Categories/LinkedList/Partition%20Linked%20List/solution.java) · [Odd Even Linked List](../Categories/LinkedList/Odd%20Even%20Linked%20List/solution.java) · [ReOrder Linked List](../Categories/LinkedList/ReOrder%20Linked%20List/solution.java) · [Rotate List by K places](../Categories/LinkedList/Rotate%20List%20by%20K%20places/solution.java)
- [Insert In Sorted Linked List](../Categories/LinkedList/Insert%20In%20Sorted%20Linked%20List/solution.java) · [Linked List Insert At Index](../Categories/LinkedList/Linked%20List%20Insert%20At%20Index/solution.java) · [Delete Node At Index](../Categories/LinkedList/Delete%20Node%20At%20Index/solution.java) · [Delete Nodes At Indices](../Categories/LinkedList/Delete%20Nodes%20At%20Indices/solution.java)
- [Add Two Numbers](../Categories/LinkedList/Add%20Two%20Numbers/solution.java) · [Add Two Numbers II](../Categories/LinkedList/Add%20Two%20Numbers%20II/solution.java)
- [Deep Copy Linked List With Random Pointer](../Categories/LinkedList/Deep%20Copy%20Linked%20List%20With%20Random%20Pointer/solution.java) · [Check If Linked List Is Palindrome](../Categories/LinkedList/Check%20If%20Linked%20List%20Is%20Palindrome/solution.java) · [Print LinkedList in Reverse Order](../Categories/LinkedList/Print%20LinkedList%20in%20Reverse%20Order/solution.java)

**Complexity:** O(n) time / O(1) space is the expected bar.

---

## 8. Stack & Queue (incl. Monotonic Stack) —— 栈与队列
📁 [Categories/Homeless](../Categories/Homeless) · [Design](../Design)

**Signals:** matching pairs, "next greater/smaller", undo/history, nested structures, expression evaluation, needing amortized O(1) extremes.
**Core techniques:** monotonic increasing/decreasing stack, two stacks to build a queue (and vice versa), auxiliary stack for min/max, deque for a sliding window.

**Typical problems:**
- [Valid Parenthese](../Categories/String/Valid%20Parenthese/solution.java) · [Longest Valid Parentheses](../Categories/String/Longest%20Valid%20Parentheses/solution.java)
- [MinStack](../Design/MinStack/solution.java) · [MaxStack](../Design/MaxStack/solution.java) · [StackSorting](../Categories/Homeless/StackSorting/solution.java)
- [Queue With Two Stacks](../Design/Queue%20With%20Two%20Stacks/solution.java) · [Stack With Two Queues](../Design/Stack%20With%20Two%20Queues/solution.java)
- **Monotonic stack:** [Next Greater Element I](../Categories/Homeless/Next%20Greater%20Element%20I/solution.java) · [Daily Temperatures](../Categories/Homeless/Daily%20Temperatures/solution.java) · [Largest Rectangle in Histogram](../Categories/Homeless/Largest%20Rectangle%20in%20Histogram/solution.java) · [Largest Rectangle Of 1s](../Categories/DP1/Largest%20Rectangle%20Of%201s/solution.java) · [Trapping Rain Water](../Categories/Array/Trapping%20Rain%20Water/solution.java) · [Remove K Digits](../Categories/Homeless/Remove%20K%20Digits/solution.java) · [Remove Duplicate Letters](../Categories/String/Remove%20Duplicate%20Letters/solution.java)
- **Expression evaluation:** [Evaluate Reverse Polish Notation](../Categories/Homeless/Evaluate%20Reverse%20Polish%20Notation/solution.java) · [Basic Calculater II](../Categories/Homeless/Basic%20Calculater%20II/solution.java) · [Decompress String I](../Categories/String/Decompress%20String%20I/solution.java)
- **Monotonic deque:** [Maximum Values Of Size K Sliding Windows](../Categories/Sliding%20window/Maximum%20Values%20Of%20Size%20K%20Sliding%20Windows/solution.java)

**Complexity:** monotonic stack is amortized O(n) — each element pushed and popped once.

---

## 9. Binary Tree —— 二叉树
📁 [Categories/Tree](../Categories/Tree)

**Signals:** recursive structure, "for each node ...", path problems, tree shape properties.
**Core techniques:** the three DFS orders (pre/in/post), "what do I return to my parent, and what do I need from my children" (divide & conquer), level-order via queue, global variable vs. return value, serialization.

**Typical problems:**
- [Binary Tree preorder Traversal](../Categories/Tree/Binary%20Tree%20preorder%20Traversal/solution.java) · [Inorder](../Categories/Tree/Binary%20Tree%20Inorder%20Traversal/solution.java) · [Postorder](../Categories/Tree/Binary%20Tree%20Postorder%20Traversal/solution.java)
- [Height of Binary Tree](../Categories/Tree/Height%20of%20Binary%20Tree/solution.java) · [Minimum Depth of Binary Tree](../Categories/Tree/Minimum%20Depth%20of%20Binary%20Tree/solution.java) · [Check If Binary Tree Is Balanced](../Categories/Tree/Check%20If%20Binary%20Tree%20Is%20Balanced/solution.java) · [Check If Binary Tree Is Completed](../Categories/Tree/Check%20If%20Binary%20Tree%20Is%20Completed/solution.java) · [Determine If Binary Tree Is Full Tree](../Categories/Tree/Determine%20If%20Binary%20Tree%20Is%20Full%20Tree/solution.java)
- [Symmetric Binary Tree](../Categories/Tree/Symmetric%20Binary%20Tree/solution.java) · [Identical Binary Tree](../Categories/Tree/Identical%20Binary%20Tree/solution.java) · [Tweaked Identical Binary Trees](../Categories/Tree/Tweaked%20Identical%20Binary%20Trees/solution.java) · [Invert Binary Tree](../Categories/Tree/Invert%20Binary%20Tree/solution.java)
- [Binary Tree Diameter](../Categories/Tree/Binary%20Tree%20Diameter/solution.java) · [Diameter of N-Ary Tree](../Categories/Tree/Diameter%20of%20N-Ary%20Tree/solution.java) · [Distance Of Two Nodes In Binary Tree](../Categories/Tree/Distance%20Of%20Two%20Nodes%20In%20Binary%20Tree/solution.java)
- [Binary Tree Path Sum To Target I](../Categories/Tree/Binary%20Tree%20Path%20Sum%20To%20Target%20I/solution.java) · [II](../Categories/Tree/Binary%20Tree%20Path%20Sum%20To%20Target%20II/solution.java) · [III](../Categories/Tree/Binary%20Tree%20Path%20Sum%20To%20Target%20III/solution.java) · [Binary Tree Paths](../Categories/Tree/Binary%20Tree%20Paths/solution.java)
- [Maximum Path Sum Binary Tree I](../Categories/Tree/Maximum%20Path%20Sum%20Binary%20Tree%20I/solution.java) · [II](../Categories/Tree/Maximum%20Path%20Sum%20Binary%20Tree%20II/solution.java) · [III](../Categories/Tree/Maximum%20Path%20Sum%20Binary%20Tree%20III/solution.java) · [Longest Ascending Path Binary Tree](../Categories/Tree/Longest%20Ascending%20Path%20Binary%20Tree/solution.java) · [Binary Tree Longest Consecutive Sequence](../Categories/Tree/Binary%20Tree%20Longest%20Consecutive%20Sequence/solution.java)
- [Lowest Common Ancestor I](../Categories/Tree/Lowest%20Common%20Ancestor%20I/solution.java) · [II](../Categories/Tree/Lowest%20Common%20Ancestor%20II/solution.java) · [III](../Categories/Tree/Lowest%20Common%20Ancestor%20III/solution.java) · [IV](../Categories/Tree/Lowest%20Common%20Ancestor%20IV/solution.java)
- [Flatten Binary Tree to Linked List](../Categories/Tree/Flatten%20Binary%20Tree%20to%20Linked%20List/solution.java) · [Convert Binary Tree To Doubly Linked List I](../Categories/Tree/Convert%20Binary%20Tree%20To%20Doubly%20Linked%20List%20I/solution.java) · [Reverse Binary Tree Upside Down](../Categories/Tree/Reverse%20Binary%20Tree%20Upside%20Down/solution.java)
- [Reconstruct With Preorder And Inorder](../Categories/Tree/Reconstruct%20Binary%20Tree%20With%20Preorder%20And%20Inorder/solution.java) · [Postorder And Inorder](../Categories/Tree/Reconstruct%20Binary%20Tree%20With%20Postorder%20And%20Inorder/solution.java) · [Levelorder And Inorder](../Categories/Tree/Reconstruct%20Binary%20Tree%20With%20Levelorder%20And%20Inorder/solution.java) · [Get Post-order Sequence By Pre-order and In-order](../Categories/Tree/Get%20Post-order%20Sequence%20By%20Pre-order%20and%20In-order/solution.java)
- [Serialize and Deserialize Binary Tree](../Categories/Tree/Serialize%20and%20Deserialize%20Binary%20Tree/solution.java) · [Verify Preorder Serialization of a Binary Tree](../Categories/Tree/Verify%20Preorder%20Serialization%20of%20a%20Binary%20Tree/solution.java)
- **Level order:** [Get Keys In Binary Tree Layer By Layer](../Categories/Tree/Get%20Keys%20In%20Binary%20Tree%20Layer%20By%20Layer/solution.java) · [Zig-Zag Order](../Categories/Tree/Get%20Keys%20In%20Binary%20Tree%20Layer%20By%20Layer%20Zig-Zag%20Order/solution.java) · [Binary Tree Level Order Traversal II](../Categories/Tree/Binary%20Tree%20Level%20Order%20Traversal%20II/solution.java) · [Right View Of Binary Tree](../Categories/Tree/Right%20View%20Of%20Binary%20Tree/solution.java) · [Border View Of Binary Tree](../Categories/Tree/Border%20View%20Of%20Binary%20Tree/solution.java) · [Binary Tree Vertical Order Traversal](../Categories/Tree/Binary%20Tree%20Vertical%20Order%20Traversal/solution.java) · [Connect Right Pointer To Successor](../Categories/Tree/Connect%20Right%20Pointer%20To%20Successor/solution.java)

**Complexity:** O(n) time; O(h) space for recursion — O(log n) balanced, O(n) skewed.

---

## 10. Binary Search Tree —— 二叉搜索树
📁 [Categories/Binary Search Tree](../Categories/Binary%20Search%20Tree)

**Signals:** ordered tree, "kth smallest", range queries, validate ordering.
**Core techniques:** in-order traversal gives sorted order, use the BST property to prune one subtree, iterative predecessor/successor.

**Typical problems:**
- [Search In Binary Search Tree](../Categories/Binary%20Search%20Tree/Search%20In%20Binary%20Search%20Tree/solution.java) · [Insert In Binary Search Tree](../Categories/Binary%20Search%20Tree/Insert%20In%20Binary%20Search%20Tree/solution.java) · [Delete In Binary Search Tree](../Categories/Binary%20Search%20Tree/Delete%20In%20Binary%20Search%20Tree/solution.java)
- [Is Binary Search Tree Or Not](../Categories/Binary%20Search%20Tree/Is%20Binary%20Search%20Tree%20Or%20Not/solution.java) · [Valid Post-order Traversal Of Binary Search Tree](../Categories/Binary%20Search%20Tree/Valid%20Post-order%20Traversal%20Of%20Binary%20Search%20Tree/solution.java) · [Largest BST Subtree](../Categories/Binary%20Search%20Tree/Largest%20BST%20Subtree/solution.java)
- [Kth Smallest Element in a BST](../Categories/Binary%20Search%20Tree/Kth%20Smallest%20Element%20in%20a%20BST/solution.java) · [Second Largest In Binary Search Tree](../Categories/Binary%20Search%20Tree/Second%20Largest%20In%20Binary%20Search%20Tree/solution.java)
- [Lowest Common Ancestor Binary Search Tree I](../Categories/Binary%20Search%20Tree/Lowest%20Common%20Ancestor%20Binary%20Search%20Tree%20I/solution.java)
- [Closest Number In Binary Search Tree](../Categories/Binary%20Search%20Tree/Closest%20Number%20In%20Binary%20Search%20Tree/solution.java) · [II](../Categories/Binary%20Search%20Tree/Closest%20Number%20In%20Binary%20Search%20Tree%20II/solution.java) · [Largest Number Smaller In Binary Search Tree](../Categories/Binary%20Search%20Tree/Largest%20Number%20Smaller%20In%20Binary%20Search%20Tree/solution.java)
- [Get Keys In Binary Search Tree In Given Range](../Categories/Binary%20Search%20Tree/Get%20Keys%20In%20Binary%20Search%20Tree%20In%20Given%20Range/solution.java) · [Count of Range Sum](../Categories/Binary%20Search%20Tree/Count%20of%20Range%20Sum/solution.java) · [Count of Smaller Numbers After Self](../Categories/Binary%20Search%20Tree/Count%20of%20Smaller%20Numbers%20After%20Self/solution.java)
- [Convert Sorted Array To Binary Search Tree](../Categories/Binary%20Search%20Tree/Convert%20Sorted%20Array%20To%20Binary%20Search%20Tree/solution.java) · [Reconstruct With Preorder](../Categories/Binary%20Search%20Tree/Reconstruct%20Binary%20Search%20Tree%20With%20Preorder%20Traversal/solution.java) · [Postorder](../Categories/Binary%20Search%20Tree/Reconstruct%20Binary%20Search%20Tree%20With%20Postorder%20Traversal/solution.java) · [Level Order](../Categories/Binary%20Search%20Tree/Reconstruct%20Binary%20Search%20Tree%20With%20Level%20Order%20Traversal/solution.java)
- [Recover Binary Search Tree](../Categories/Binary%20Search%20Tree/Recover%20Binary%20Search%20Tree/solution.java) · [Transform Binary Search Tree To Greater Sum Tree](../Categories/Binary%20Search%20Tree/Transform%20Binary%20Search%20Tree%20To%20Greater%20Sum%20Tree/solution.java) · [Tree Iterator](../Design/Tree%20Iterator/solution.java)

**Complexity:** O(h) per operation — O(log n) balanced, O(n) worst case.

---

## 11. Heap / Priority Queue —— 堆与优先队列
📁 [Categories/Heap](../Categories/Heap)

**Signals:** "top K", "kth largest/smallest", streaming data, repeatedly pull the min/max, merge sorted sources, scheduling.
**Core techniques:** min-heap of size k for "k largest", max-heap of size k for "k smallest", two heaps for a running median, heap + visited set for BFS-like expansion, lazy deletion.

**Typical problems:**
- [Kth Largest Element in an Array](../Categories/Heap/Kth%20Largest%20Element%20in%20an%20Array/solution.java) · [K Smallest In Unsorted Array](../Categories/Heap/K%20Smallest%20In%20Unsorted%20Array/solution.java)
- [Top K Frequent Elements](../Categories/Heap/Top%20K%20Frequent%20Elements/solution.java) · [Top K Frequent Words](../Categories/Heap/Top%20K%20Frequent%20Words/solution.java) · [Kth Closest Point To Origin](../Categories/Breadth%20and%20Best%20First%20Search/Kth_Closest_Point_To%5B0,0,0%5D/solution.java)
- [Merge K Sorted Lists](../Categories/LinkedList/Merge%20K%20Sorted%20Lists/solution.java) · [Merge K Sorted Array](../Categories/Array/Merge%20K%20Sorted%20Array/solution.java) · [K Sorted Array](../Categories/Heap/K%20Sorted%20Array/solution.java)
- [Median Tracker](../Categories/Heap/Median%20Tracker/solution.java) · [Find Median from Data Stream](../Categories/Homeless/Find%20Median%20from%20Data%20Stream/solution.java)
- [Kth Smallest Number In Sorted Matrix](../Categories/Breadth%20and%20Best%20First%20Search/Kth%20Smallest%20Number%20In%20Sorted%20Matrix/solution.java) · [Super Ugly Number](../Categories/Breadth%20and%20Best%20First%20Search/Super%20Ugly%20Number/solution.java) · [Kth Smallest With Only 2, 3 As Factors](../Categories/Breadth%20and%20Best%20First%20Search/Kth%20Smallest%20With%20Only%202,%203%20As%20Factors/solution.java)
- [Task Scheduler](../Categories/Heap/Task%20Scheduler/solution.java) · [Reorganize String](../Categories/Heap/Reorganize%20String/solution.java) · [Meeting Rooms II](../Categories/Array/Meeting%20Rooms%20II/solution.java)
- [Heap Sort](../Categories/Heap/Heap%20Sort/solution.java) · [Heap Offer Operation](../Categories/Heap/Heap%20Offer%20Operation/solution.java) · [Determine If Array Is Min Heap](../Categories/Heap/Determine%20If%20Array%20Is%20Min%20Heap/solution.java) · [Determine If Binary Tree Is Min Heap](../Categories/Heap/Determine%20If%20Binary%20Tree%20Is%20Min%20Heap/solution.java)

**Complexity:** O(n log k) for top-K; O(log n) per push/pop.

---

## 12. Breadth-First / Best-First Search —— 广度优先与最佳优先搜索
📁 [Categories/Breadth and Best First Search](../Categories/Breadth%20and%20Best%20First%20Search)

**Signals:** shortest path in an unweighted graph/grid, level-by-level processing, "minimum number of moves/steps", multi-source spread.
**Core techniques:** queue + visited set, process a full level per iteration (`size = queue.size()`), multi-source BFS (seed the queue with all starts), bidirectional BFS, best-first with a priority queue (Dijkstra / A*).

**Typical problems:**
- [Get Keys In Binary Tree Layer By Layer](../Categories/Tree/Get%20Keys%20In%20Binary%20Tree%20Layer%20By%20Layer/solution.java) · [Zig-Zag Order](../Categories/Tree/Get%20Keys%20In%20Binary%20Tree%20Layer%20By%20Layer%20Zig-Zag%20Order/solution.java) · [Binary Tree Level Order Traversal II](../Categories/Tree/Binary%20Tree%20Level%20Order%20Traversal%20II/solution.java)
- **Grid BFS:** [Number of Islands](../Categories/Graph/Number%20of%20Islands/solution.java) · [Rotting Oranges](../Categories/Breadth%20and%20Best%20First%20Search/Rotting%20Oranges/solution.java) · [Walls and gates](../Categories/Breadth%20and%20Best%20First%20Search/Walls%20and%20gates/solution.java) · [01 Matrix](../Categories/Breadth%20and%20Best%20First%20Search/01%20Matrix/solution.java) · [The Maze](../Categories/Breadth%20and%20Best%20First%20Search/The%20Maze/solution.java) · [Shortest path to get food](../Categories/Breadth%20and%20Best%20First%20Search/Shortest%20path%20to%20get%20food/solution.java) · [Best Meeting Point](../Categories/Breadth%20and%20Best%20First%20Search/Best%20Meeting%20Point/solution.java) · [Build Post Office](../Categories/Breadth%20and%20Best%20First%20Search/Build%20Post%20Office/solution.java)
- [Word Ladder](../Categories/Breadth%20and%20Best%20First%20Search/Word%20Ladder/solution.java) · [Array Hopper IV](../Categories/Breadth%20and%20Best%20First%20Search/Array%20Hopper%20IV/solution.java) · [Bulbs On](../Categories/Breadth%20and%20Best%20First%20Search/Bulbs%20On/solution.java)
- [Course Schedule](../Categories/Breadth%20and%20Best%20First%20Search/Course%20Schedule/solution.java) · [Bipartite](../Categories/Graph/Bipartite/solution.java)
- **Best-first / Dijkstra:** [Kth Smallest Number In Sorted Matrix](../Categories/Breadth%20and%20Best%20First%20Search/Kth%20Smallest%20Number%20In%20Sorted%20Matrix/solution.java) · [Max Water Trapped II](../Categories/Breadth%20and%20Best%20First%20Search/Max%20Water%20Trapped%20II/solution.java) · [Network Delay Time](../Categories/Breadth%20and%20Best%20First%20Search/Network%20Delay%20Time/solution.java) · [Cheapest Flights Within K Stops](../Categories/Breadth%20and%20Best%20First%20Search/Cheapest%20Flights%20Within%20K%20Stops/solution.java)

**Complexity:** O(V + E); grid BFS is O(rows · cols); Dijkstra O(E log V).

---

## 13. DFS & Backtracking —— 深度优先与回溯
📁 [Categories/DFS Backtracking](../Categories/DFS%20Backtracking)

**Signals:** enumerate all solutions, permutations/combinations/subsets, "find all paths", constraint satisfaction, grid exploration.
**Core techniques:** the recursion tree ("what does each level decide, how many branches per level"), choose → explore → un-choose, pruning, dedup by sorting + `if (i > start && a[i] == a[i-1]) continue`, visited marking with restore.

**Typical problems:**
- [Subsets I](../Categories/DFS%20Backtracking/Subsets%20I/solution.java) · [Subsets II](../Categories/DFS%20Backtracking/Subsets%20II/solution.java) · [Combinations](../Categories/DFS%20Backtracking/Combinations/solution.java)
- [All Permutations I](../Categories/DFS%20Backtracking/All%20Permutations%20I/solution.java) · [II](../Categories/DFS%20Backtracking/All%20Permutations%20II/solution.java) · [Permutations](../Categories/DFS%20Backtracking/Permutations/solution.java) · [Palindrome Permutation](../Categories/DFS%20Backtracking/Palindrome%20Permutation/solution.java) · [II](../Categories/DFS%20Backtracking/Palindrome%20Permutation%20II/solution.java)
- [Combination Sum I](../Categories/DFS%20Backtracking/Combination%20Sum%20I/solution.java) · [II](../Categories/DFS%20Backtracking/Combination%20Sum%20II/solution.java) · [Factor Combinations](../Categories/DFS%20Backtracking/Factor%20Combinations/solution.java)
- [All Valid Permutations Of Parentheses I](../Categories/DFS%20Backtracking/All%20Valid%20Permutations%20Of%20Parentheses%20I/solution.java) · [Different Ways to Add Parentheses](../Categories/DFS%20Backtracking/Different%20Ways%20to%20Add%20Parentheses/solution.java)
- [Palindrome Partitioning](../Categories/DFS%20Backtracking/Palindrome%20Partitioning/solution.java) · [Restore IP Addresses](../Categories/DFS%20Backtracking/Restore%20IP%20Addresses/solution.java) · [Additive Number](../Categories/DFS%20Backtracking/Additive%20Number/solution.java)
- [Letter Combinations of a Phone Number](../Categories/DFS%20Backtracking/Letter%20Combinations%20of%20a%20Phone%20Number/solution.java) · [Combinations For Telephone Pad I](../Categories/DFS%20Backtracking/Combinations%20For%20Telephone%20Pad%20I/solution.java)
- **Grid DFS:** [Word Search](../Categories/DFS%20Backtracking/Word%20Search/solution.java) · [Word Search II](../Categories/DFS%20Backtracking/Word%20Search%20II/solution.java) · [Number of islands](../Categories/DFS%20Backtracking/Number%20of%20islands/solution.java) · [Number of Province](../Categories/DFS%20Backtracking/Number%20of%20Province/solution.java)
- **Constraint satisfaction:** [N-Queens](../Categories/DFS%20Backtracking/N-Queens/solution.java) · [Sudoku Solver](../Categories/DFS%20Backtracking/Sudoku%20Solver/solution.java) · [Flip Game I](../Categories/DFS%20Backtracking/Flip%20Game%20I/solution.java) · [II](../Categories/DFS%20Backtracking/Flip%20Game%20II/solution.java) · [distributeCoins](../Categories/DFS%20Backtracking/distributeCoins/solution.java)

**Complexity:** typically O(branch^depth) — subsets O(2ⁿ · n), permutations O(n! · n); recursion depth space O(n).

---

## 14. Graph —— 图论
📁 [Categories/Graph](../Categories/Graph)

**Signals:** nodes and edges, prerequisites, connectivity, cycles, clones, "can we reach".
**Core techniques:** adjacency list construction, DFS/BFS traversal, topological sort (Kahn's BFS or DFS post-order), union-find for connectivity, cycle detection, Dijkstra / Bellman-Ford for weighted shortest paths.

**Typical problems:**
- [Deep Copy Undirected Graph](../Categories/Graph/Deep%20Copy%20Undirected%20Graph/solution.java) (Clone Graph)
- **Topological sort:** [Course Schedule](../Categories/Graph/Course%20Schedule/solution.java) · [Course Schedule II](../Categories/Graph/Course%20Schedule%20II/solution.java) · [Alien Dictionary](../Categories/Graph/Alien%20Dictionary/solution.java) · [Minimum Height Trees](../Categories/Graph/Minimum%20Height%20Trees/solution.java)
- **Connectivity:** [Number of Connected Components in an Undirected Graph](../Categories/Graph/Number%20of%20Connected%20Components%20in%20an%20Undirected%20Graph/solution.java) · [Graph Valid Tree](../Categories/Graph/Graph%20Valid%20Tree/solution.java) · [Redundant Connection](../Categories/Graph/Redundant%20Connection/solution.java) · [Number of Islands](../Categories/Graph/Number%20of%20Islands/solution.java) · [Number of Islands II](../Categories/Graph/Number%20of%20Islands%20II/solution.java) · [Disjoint White Objects](../Categories/Graph/Disjoint%20White%20Objects/solution.java) · [Accounts Merge](../Categories/Homeless/Accounts%20Merge/solution.java)
- [Bipartite](../Categories/Graph/Bipartite/solution.java) · [Depth Of Forest](../Categories/Graph/Depth%20Of%20Forest/solution.java) · [Reconstruct Itinerary](../Categories/Graph/Reconstruct%20Itinerary/solution.java) (Eulerian path)
- [Celebrity Problem](../Categories/Graph/Celebrity%20Problem/solution.java) · [Find Celebrity](../Categories/Homeless/Find%20Celebrity/solution.java)
- **Weighted shortest path:** [Network Delay Time](../Categories/Breadth%20and%20Best%20First%20Search/Network%20Delay%20Time/solution.java) · [Cheapest Flights Within K Stops](../Categories/Breadth%20and%20Best%20First%20Search/Cheapest%20Flights%20Within%20K%20Stops/solution.java) · [Word Ladder](../Categories/Breadth%20and%20Best%20First%20Search/Word%20Ladder/solution.java)

**Complexity:** DFS/BFS O(V + E); union-find near O(α(n)) per op; Dijkstra O(E log V).

---

## 15. Dynamic Programming —— 动态规划
📁 [Categories/DP1](../Categories/DP1) · [Categories/DP2](../Categories/DP2)

**Signals:** count the number of ways, min/max cost or length, "can we reach/partition", optimal substructure + overlapping subproblems, exponential brute force with repeated states.
**Core techniques:** define the state precisely, write the recurrence, set base cases, choose top-down memoization or bottom-up tabulation, then optimize space (rolling array).

### 15.1 1-D linear 一维线性
[Climbing Stairs](../Categories/DP1/Climbing%20Stairs/solution.java) · [House Robber](../Categories/DP2/House%20Robber/solution.java) · [II](../Categories/DP2/House%20Robber%20II/solution.java) · [Largest SubArray Sum](../Categories/DP1/Largest%20SubArray%20Sum/solution.java) · [Largest SubArray Product](../Categories/DP1/Largest%20SubArray%20Product/solution.java) · [Longest Ascending Subsequence](../Categories/DP1/Longest%20Ascending%20Subsequence/solution.java) · [Longest Ascending SubArray](../Categories/DP1/Longest%20Ascending%20SubArray/solution.java) · [Longest Consecutive 1s](../Categories/DP1/Longest%20Consecutive%201s/solution.java) · [Longest Bitonic Sequence](../Categories/DP2/Longest%20Bitonic%20Sequence/solution.java) · [Ascending Triple I](../Categories/DP2/Ascending%20Triple%20I/solution.java) · [Least Moves To Ascending Array](../Categories/DP2/Least%20Moves%20To%20Ascending%20Array/solution.java) · [Decode Ways](../Categories/DP1/Decode%20Ways/solution.java) · [Paint Fence](../Categories/DP1/Paint%20Fence/solution.java) · [Paint House](../Categories/DP2/Paint%20House/solution.java) · [Paint House II](../Categories/DP2/Paint%20House%20II/solution.java)

### 15.2 Jump / reach 跳跃可达
[Array Hopper I](../Categories/DP1/Array%20Hopper%20I/solution.java) · [II](../Categories/DP1/Array%20Hopper%20II/solution.java) · [III](../Categories/DP1/Array%20Hopper%20III/solution.java) · [IV](../Categories/Breadth%20and%20Best%20First%20Search/Array%20Hopper%20IV/solution.java)

### 15.3 Grid 二维网格
[Unique Paths](../Categories/DP1/Unique%20Paths/solution.java) · [Minimum Path Sum](../Categories/DP1/Minimum%20Path%20Sum/solution.java) · [Longest Cross Of 1s](../Categories/DP1/Longest%20Cross%20Of%201s/solution.java) · [Largest Square Of 1s](../Categories/DP1/Largest%20Square%20Of%201s/solution.java) · [Largest X Of 1s](../Categories/DP1/Largest%20X%20Of%201s/solution.java) · [Largest Rectangle Of 1s](../Categories/DP1/Largest%20Rectangle%20Of%201s/solution.java) · [Largest SubMatrix Sum](../Categories/DP1/Largest%20SubMatrix%20Sum/solution.java)

### 15.4 Two sequences 双序列
[Edit Distance](../Categories/DP1/Edit%20Distance/solution.java) · [One Edit Distance](../Categories/String/One%20Edit%20Distance/solution.java) · [Longest Common Subsequence](../Categories/DP1/Longest%20Common%20Subsequence/solution.java) · [Longest Common Substring](../Categories/DP1/Longest%20Common%20Substring/solution.java) · [Distinct Subsequences](../Categories/DP2/Distinct%20Subsequences/solution.java) · [Interleave Strings](../Categories/DP1/Interleave%20Strings/solution.java) · [Regular Expression Matching](../Categories/DP2/Regular%20Expression%20Matching/solution.java) · [Wildcard Matching](../Categories/DP2/Wildcard%20Matching/solution.java) · [Scramble String](../Categories/DP2/Scramble%20String/solution.java) · [Replacements Of A And B](../Categories/DP2/Replacements%20Of%20A%20And%20B/solution.java) · [Word Break](../Categories/String/Word%20Break/solution.java)

### 15.5 Knapsack 背包
[Coin Change](../Categories/DP1/Coin%20Change/solution.java) · [Partition Equal Subset Sum](../Categories/DP2/Partition%20Equal%20Subset%20Sum/solution.java) · [Target Sum](../Categories/DP2/Target%20Sum/solution.java)

### 15.6 Interval / partition 区间划分
[Burst Balloons](../Categories/DP2/Burst%20Balloons/solution.java) · [Merge Stones](../Categories/DP2/Merge%20Stones/solution.java) · [Cutting Wood I](../Categories/DP2/Cutting%20Wood%20I/solution.java) · [Max Product Of Cutting Rope](../Categories/DP2/Max%20Product%20Of%20Cutting%20Rope/solution.java) · [Longest Palindromic Substring](../Categories/DP1/Longest%20Palindromic%20Substring/solution.java) · [Least Insertions To Form A Palindrome](../Categories/DP2/Least%20Insertions%20To%20Form%20A%20Palindrome/solution.java)

### 15.7 Stock / state machine 股票状态机
[Buy Stock I](../Categories/DP2/Buy%20Stock%20I/solution.java) · [II](../Categories/DP2/Buy%20Stock%20II/solution.java) · [III](../Categories/DP2/Buy%20Stock%20III/solution.java) · [IV](../Categories/DP2/Buy%20Stock%20IV/solution.java) · [with Cooldown](../Categories/DP2/Best%20Time%20to%20Buy%20and%20Sell%20Stock%20with%20Cooldown/solution.java)

### 15.8 Tree DP 树形
[House Robber III](../Categories/DP2/House%20Robber%20III/solution.java) · [Maximum Path Sum Binary Tree II](../Categories/Tree/Maximum%20Path%20Sum%20Binary%20Tree%20II/solution.java) · [Find all binary search trees](../Categories/Tree/Find%20all%20binary%20search%20trees/solution.java)

**How to present it 讲解方式:** "State: `dp[i]` means ... · Recurrence: ... · Base case: ... · Answer: ... · Time O(states × transition), Space O(states), reducible to O(1 row)."

---

## 16. Intervals & Sweep Line —— 区间与扫描线
📁 [Categories/Array](../Categories/Array)

**Signals:** start/end pairs, overlaps, booking/scheduling, "minimum number of rooms/platforms".
**Core techniques:** sort by start (merge) or split into +1/−1 events sorted by time (sweep line), min-heap of end times.

**Typical problems:**
- [Merge Intevals](../Categories/Array/Merge%20Intevals/solution.java) · [Insert Interval](../Categories/Array/Insert%20Interval/solution.java)
- [Meeting Rooms](../Categories/Array/Meeting%20Rooms/solution.java) · [Meeting Rooms II](../Categories/Array/Meeting%20Rooms%20II/solution.java)
- [Non-overlapping Intervals](../Categories/Array/Non-overlapping%20Intervals/solution.java)
- [Smallest Range](../Categories/Array/Smallest%20Range/solution.java) · [Summary Ranges](../Categories/Mathmatics/Summary%20Ranges/solution.java)

**Complexity:** O(n log n) dominated by the sort.

---

## 17. Sorting & Order Statistics —— 排序与顺序统计
📁 [Categories/Array](../Categories/Array) · [Categories/Heap](../Categories/Heap)

**Signals:** "sort with a custom comparator", counting inversions, kth element, near-sorted input, bounded value range.
**Core techniques:** merge sort (and its divide-and-conquer counting variants), quicksort/quickselect with a random pivot, counting/bucket/radix sort when values are bounded, custom `Comparator`, stability.

**Typical problems:**
- [MergeSort](../Categories/Array/MergeSort/solution.java) · [QuickSort](../Categories/Array/QuickSort/solution.java) · [InsertionSort](../Categories/Array/InsertionSort/solution.java) · [SelectionSort](../Categories/Array/SelectionSort/solution.java) · [Heap Sort](../Categories/Heap/Heap%20Sort/solution.java)
- [Rainbow Sort I](../Categories/Array/Rainbow%20Sort%20I/solution.java) · [II](../Categories/Array/Rainbow%20Sort%20II/solution.java) · [III](../Categories/Array/Rainbow%20Sort%20III/solution.java) (Dutch national flag) · [WiggleSort](../Categories/Array/WiggleSort/solution.java) · [ReOrder Array](../Categories/Array/ReOrder%20Array/solution.java)
- [Kth Largest Element in an Array](../Categories/Array/Kth%20Largest%20Element%20in%20an%20Array/solution.java) (quickselect) · [K Smallest In Unsorted Array](../Categories/Heap/K%20Smallest%20In%20Unsorted%20Array/solution.java)
- [Count of Smaller Numbers After Self](../Categories/Array/Count%20of%20Smaller%20Numbers%20After%20Self/solution.java) · [Count of Range Sum](../Categories/Binary%20Search%20Tree/Count%20of%20Range%20Sum/solution.java) (merge-sort counting)
- [Form Largest Number](../Categories/Mathmatics/Form%20Largest%20Number/solution.java) · [Sort In Specified Order](../Categories/Array/Sort%20In%20Specified%20Order/solution.java) (custom comparator)
- [K Sorted Array](../Categories/Heap/K%20Sorted%20Array/solution.java) (almost-sorted, heap of size k) · [Merge Sort Linked List](../Categories/LinkedList/Merge%20Sort%20Linked%20List/solution.java)

**Complexity:** comparison sort lower bound Ω(n log n); counting/radix O(n + k).

---

## 18. Trie (Prefix Tree) —— 字典树
📁 [Design](../Design) · [Categories/DFS Backtracking](../Categories/DFS%20Backtracking)

**Signals:** prefixes, dictionaries, autocomplete, many-word search over a board.
**Core techniques:** node with a 26-child array (or map) and `isWord` flag, insert/search/startsWith, DFS over a trie, trie + grid DFS for Word Search II.

**Typical problems:**
- [Implement Trie](../Design/Implement%20Trie/solution.java) · [Add And Search Word](../Design/Add%20And%20Search%20Word/solution.java) (`.` wildcard)
- [Search Autocomplete System](../Design/Search%20Autocomplete%20System/solution.java)
- [Word Search II](../Categories/DFS%20Backtracking/Word%20Search%20II/solution.java) · [Palindrome Pairs](../Categories/String/Palindrome%20Pairs/solution.java) · [Longest Common Prefix](../Categories/String/Longest%20Common%20Prefix/solution.java)

**Complexity:** O(L) per operation where L is the word length; O(totalChars × alphabet) space.

---

## 19. Union-Find (Disjoint Set Union) —— 并查集
📁 [Categories/Graph](../Categories/Graph)

**Signals:** dynamic connectivity, merging groups, "count the components after each operation", detecting a cycle in an undirected graph.
**Core techniques:** parent array, path compression + union by rank/size, component count maintenance.

**Typical problems:**
- [Number of Connected Components in an Undirected Graph](../Categories/Graph/Number%20of%20Connected%20Components%20in%20an%20Undirected%20Graph/solution.java) · [Graph Valid Tree](../Categories/Graph/Graph%20Valid%20Tree/solution.java)
- [Redundant Connection](../Categories/Graph/Redundant%20Connection/solution.java) · [Number of Islands II](../Categories/Graph/Number%20of%20Islands%20II/solution.java) · [Number of Province](../Categories/DFS%20Backtracking/Number%20of%20Province/solution.java)
- [Accounts Merge](../Categories/Homeless/Accounts%20Merge/solution.java) · [Disjoint White Objects](../Categories/Graph/Disjoint%20White%20Objects/solution.java)

**Complexity:** near O(1) amortized — O(α(n)) — per operation.

---

## 20. Bit Manipulation —— 位运算
📁 [Categories/Bit Operation](../Categories/Bit%20Operation)

**Signals:** "O(1) extra space", subsets of ≤ 20 elements, single/duplicate numbers, power of two, hamming distance.
**Core techniques:** `x & 1`, `x >> 1`, `x & (x - 1)` clears the lowest set bit, `x & -x` isolates it, XOR for pairing-off, bitmask subset enumeration, `>>>` for unsigned shift in Java.

**Typical problems:**
- [Power Of Two](../Categories/Bit%20Operation/Power%20Of%20Two/solution.java) · [Counting Bits](../Categories/Bit%20Operation/Counting%20Bits/solution.java) · [Number Of Different Bits](../Categories/Bit%20Operation/Number%20Of%20Different%20Bits/solution.java) (Hamming distance)
- [Single Number](../Categories/Bit%20Operation/Single%20Number/solution.java) · [Missing Number I](../Categories/Bit%20Operation/Missing%20Number%20I/solution.java) · [Missing Number II](../Categories/Binary%20Search/Missing%20Number%20II/solution.java)
- [Reverse Bits](../Categories/Bit%20Operation/Reverse%20Bits/solution.java) · [Hexadecimal Representation](../Categories/Bit%20Operation/Hexadecimal%20Representation/solution.java) · [Bitwise AND of Numbers Range](../Categories/Bit%20Operation/Bitwise%20AND%20of%20Numbers%20Range/solution.java)
- **Bitmask:** [All Unique Characters I](../Categories/Bit%20Operation/All%20Unique%20Characters%20I/solution.java) · [II](../Categories/Bit%20Operation/All%20Unique%20Characters%20II/solution.java) · [Largest Product Of Length](../Categories/Bit%20Operation/Largest%20Product%20Of%20Length/solution.java)

**Complexity:** O(1) or O(32) per number.

---

## 21. Math & Number Theory —— 数学
📁 [Categories/Mathmatics](../Categories/Mathmatics)

**Signals:** primes, GCD, digits, modular arithmetic, geometry, overflow risk.
**Core techniques:** sieve of Eratosthenes, Euclid's GCD, fast power (binary exponentiation), digit extraction with `% 10` / `/ 10`, modular arithmetic with `1_000_000_007`.

**Typical problems:**
- [Primes](../Categories/Mathmatics/Primes/solution.java) (sieve) · [Prime Factors](../Categories/Mathmatics/Prime%20Factors/solution.java) · [Greatest Common Factor](../Categories/Mathmatics/Greatest%20Common%20Factor/solution.java)
- [Power](../Categories/Mathmatics/Power/solution.java) (fast power) · [Square Root I](../Categories/Binary%20Search/Square%20Root%20I/solution.java) · [Compact Divide](../Categories/Mathmatics/Compact%20Divide/solution.java) · [Divide Two Integers With Restrictions](../Categories/Binary%20Search/Divide%20Two%20Integers%20With%20Restrictions/solution.java)
- [Reverse Integer](../Categories/Mathmatics/Reverse%20Integer/solution.java) · [Palindrome Number](../Categories/Mathmatics/Palindrome%20Number/solution.java) · [Number of Digit One](../Categories/Mathmatics/Number%20of%20Digit%20One/solution.java) · [Plus One](../Categories/String/Plus%20One/solution.java)
- [Integer to Roman](../Categories/Mathmatics/Integer%20to%20Roman/solution.java) · [Roman to Integer](../Categories/Mathmatics/Roman%20to%20Integer/solution.java) · [Integer to English Words](../Categories/Mathmatics/Integer%20to%20English%20Words/solution.java) · [String to Integer](../Categories/Mathmatics/String%20to%20Integer/solution.java) · [Multiply Strings](../Categories/Mathmatics/Multiply%20Strings/solution.java)
- [Next Permutation](../Categories/Mathmatics/Next%20Permutation/solution.java) · [Strobogrammatic Number I](../Categories/Mathmatics/Strobogrammatic%20Number%20I/solution.java) · [III](../Categories/Mathmatics/Strobogrammatic%20Number%20III/solution.java) · [Smallest Non-Existed Subsequence Sum](../Categories/Mathmatics/Smallest%20Non-Existed%20Subsequence%20Sum/solution.java) · [Summary Ranges](../Categories/Mathmatics/Summary%20Ranges/solution.java)

---

## 22. Matrix / 2-D Grid —— 矩阵与网格
📁 [Categories/Array](../Categories/Array) · [Categories/DFS Backtracking](../Categories/DFS%20Backtracking)

**Signals:** m × n grid, spiral/rotate, flood fill, path in a grid, sorted rows and columns.
**Core techniques:** direction arrays `{{0,1},{1,0},{0,-1},{-1,0}}`, boundary simulation, in-place rotation (transpose + reverse), using the first row/column as marker storage, staircase search from the top-right.

**Typical problems:**
- [Spiral Matrix](../Categories/Array/Spiral%20Matrix/solution.java) · [Spiral Order Traverse I](../Categories/Array/Spiral%20Order%20Traverse%20I/solution.java) · [II](../Categories/Array/Spiral%20Order%20Traverse%20II/solution.java) · [Spiral Order Generate I](../Categories/Array/Spiral%20Order%20Generate%20I/solution.java) · [II](../Categories/Array/Spiral%20Order%20Generate%20II/solution.java)
- [Rotate Matrix](../Categories/Array/Rotate%20Matrix/solution.java) · [Set Matrix Zeroes](../Categories/Array/Set%20Matrix%20Zeroes/solution.java) · [Robot Bounded In Circle](../Categories/Homeless/Robot%20Bounded%20In%20Circle/solution.java)
- [Search In Sorted Matrix I](../Categories/Binary%20Search/Search%20In%20Sorted%20Matrix%20I/solution.java) · [II](../Categories/Binary%20Search/Search%20In%20Sorted%20Matrix%20II/solution.java) · [Search Common Element in Sorted Matrix](../Categories/Array/Search%20Common%20Element%20in%20Sorted%20Matrix/solution.java) · [Number Of Negative Numbers In Sorted Matrix](../Categories/Array/Number%20Of%20Negative%20Numbers%20In%20Sorted%20Matrix/solution.java)
- [Number of Islands](../Categories/Graph/Number%20of%20Islands/solution.java) · [Word Search](../Categories/DFS%20Backtracking/Word%20Search/solution.java) · [Walls and gates](../Categories/Breadth%20and%20Best%20First%20Search/Walls%20and%20gates/solution.java) · [The Maze](../Categories/Breadth%20and%20Best%20First%20Search/The%20Maze/solution.java) · [01 Matrix](../Categories/Breadth%20and%20Best%20First%20Search/01%20Matrix/solution.java)
- [Largest SubMatrix Sum](../Categories/DP1/Largest%20SubMatrix%20Sum/solution.java) · [Smallest Rectangle Enclosing Black Pixels](../Categories/Binary%20Search/Smallest%20Rectangle%20Enclosing%20Black%20Pixels/solution.java)

---

## 23. Greedy —— 贪心
📁 spread across [Categories/Array](../Categories/Array), [Categories/String](../Categories/String), [Categories/Graph](../Categories/Graph)

**Signals:** "minimum number of ...", scheduling/intervals, jump/reach problems, when a local optimum provably leads to a global optimum.
**Core techniques:** sort by the right key, exchange argument to justify, maintain a running best/farthest reach, prove correctness aloud (interviewers ask "why is greedy correct here?").

**Typical problems:**
- [Array Hopper I](../Categories/DP1/Array%20Hopper%20I/solution.java) · [II](../Categories/DP1/Array%20Hopper%20II/solution.java) (jump game) · [Gas Station](../Categories/Array/Gas%20Station/solution.java)
- [Non-overlapping Intervals](../Categories/Array/Non-overlapping%20Intervals/solution.java) · [Meeting Rooms II](../Categories/Array/Meeting%20Rooms%20II/solution.java) · [Task Scheduler](../Categories/Heap/Task%20Scheduler/solution.java)
- [Partition Labels](../Categories/String/Partition%20Labels/solution.java) · [Remove Duplicate Letters](../Categories/String/Remove%20Duplicate%20Letters/solution.java) · [Remove K Digits](../Categories/Homeless/Remove%20K%20Digits/solution.java) · [Reorganize String](../Categories/Heap/Reorganize%20String/solution.java)
- [Best Time to Buy and Sell Stock II](../Categories/Array/Best%20Time%20to%20Buy%20and%20Sell%20Stock%20II/solution.java) · [Form Largest Number](../Categories/Mathmatics/Form%20Largest%20Number/solution.java) · [Minimum Deletions to Make Character Frequencies Unique](../Categories/String/Minimum%20Deletions%20to%20Make%20Character%20Frequencies%20Unique/solution.java) · [Smallest Non-Existed Subsequence Sum](../Categories/Mathmatics/Smallest%20Non-Existed%20Subsequence%20Sum/solution.java) · [Reconstruct Itinerary](../Categories/Graph/Reconstruct%20Itinerary/solution.java)

---

## 24. Design / OOD —— 设计题
📁 [Design](../Design)

**Signals:** "design a class that supports these operations in O(1)", cache/iterator/rate limiter, follow-ups on thread-safety and scale.
**Core techniques:** compose primitives (hash map + doubly linked list, hash map + array, stack + stack, heap + map), clarify the API and complexity target first, discuss thread safety at the end.

**Typical problems:**
- [LRU cache](../Design/LRU%20cache/solution.java) (map + doubly linked list) · [LFU cache](../Design/LFU%20cache/solution.java)
- [HashMap](../Design/HashMap/solution.java) · [Insert Delete GetRandom O(1)](../Design/Insert%20Delete%20GetRandom%20O%281%29/solution.java)
- [MinStack](../Design/MinStack/solution.java) · [MaxStack](../Design/MaxStack/solution.java) · [Queue With Two Stacks](../Design/Queue%20With%20Two%20Stacks/solution.java) · [Stack With Two Queues](../Design/Stack%20With%20Two%20Queues/solution.java)
- [Implement Trie](../Design/Implement%20Trie/solution.java) · [Add And Search Word](../Design/Add%20And%20Search%20Word/solution.java) · [Search Autocomplete System](../Design/Search%20Autocomplete%20System/solution.java)
- [File System](../Design/File%20System/solution.java) · [Tic Tac Toe](../Design/Tic%20Tac%20Toe/solution.java) · [Tree Iterator](../Design/Tree%20Iterator/solution.java)
- [Median Tracker](../Categories/Heap/Median%20Tracker/solution.java) · [Find Median from Data Stream](../Categories/Homeless/Find%20Median%20from%20Data%20Stream/solution.java)

---

## 25. How to Practice —— 刷题方法

1. **Categorize first 先归类** — before coding, name the pattern out loud. If you can't, that's the real gap.
2. **Brute force → optimize 先暴力后优化** — always be able to state the naive solution and its complexity.
3. **Re-derive, don't memorize 重推不背** — for DP, re-derive the state and recurrence every time.
4. **Dry run on paper 手动跑用例** — trace at least one example and one edge case before claiming it works.
5. **Say the complexity every time 每次都讲复杂度** — including why, not just what.
6. **Space it out 间隔重复** — redo a problem 3 days, 1 week, and 1 month later.
7. **Time yourself 计时** — easy 15 min, medium 25–30 min, hard 40 min.

See also: [Interview-Communication-Cheatsheet.md](Interview-Communication-Cheatsheet.md) · [Java-Cheatsheet.md](Java-Cheatsheet.md) · [Python-Cheatsheet.md](Python-Cheatsheet.md)
