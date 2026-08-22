# Coding Interview Communication Cheatsheet —— 编程面试英文表达速查

> Ready-to-say sentences for every phase of a coding interview: clarify → brainstorm → design → code → test → analyze → follow-up.
> 面试全流程可直接照说的英文句子：澄清题意 → 头脑风暴 → 方案设计 → 写码 → 跑测试 → 复杂度分析 → 延伸讨论。

---

## 0. The 7-Phase Script (say these in order) —— 七步流程（按顺序说）

| # | Phase 阶段 | One-liner you say 开场白 |
|---|---|---|
| 1 | Restate 复述题目 | "Let me make sure I understand the problem correctly." |
| 2 | Clarify 澄清 | "Before I start, I have a few clarifying questions." |
| 3 | Examples 举例 | "Let me walk through a small example to build intuition." |
| 4 | Brute force 暴力解 | "The most straightforward solution would be..." |
| 5 | Optimize 优化 | "The bottleneck here is ... , so I'd like to optimize it by ..." |
| 6 | Code 编码 | "I'll start coding now and talk through it as I go." |
| 7 | Test + Complexity 测试与复杂度 | "Let me trace through my code with the example, then analyze complexity." |

---

## 1. Restating the Problem —— 复述题目

- "Let me restate the problem in my own words to make sure we're on the same page."
  用我自己的话复述一下题目，确认我们理解一致。
- "So, given an array of integers and a target value, I need to return the indices of the two numbers that add up to the target."
- "The input is ... , the output should be ... , and the constraint is ..."
- "Just to confirm — we're asked to return the value itself, not the index, right?"
- "Is my understanding correct so far?"
- "So essentially this reduces to finding the shortest path in an unweighted graph."
  本质上这题可以归约为在无权图中找最短路径。

---

## 2. Clarifying Questions (ask 3–5) —— 澄清问题（问 3~5 个）

### Input / constraints 输入与约束
- "What's the expected size of the input? Are we talking about hundreds or millions of elements?"
- "Can the input be empty or null? How should I handle that?"
- "Are the values guaranteed to be integers, or could they be floating point?"
- "Can the numbers be negative, or zero?"
- "Is the array sorted? Can I assume any ordering?"
- "Are duplicates allowed in the input?"
- "Is the input guaranteed to be valid, or do I need to validate it?"
- "What's the range of the values? Could there be integer overflow?"
- "Are we dealing with ASCII characters only, or full Unicode?"
- "Is the string case-sensitive?"

### Output 输出
- "If there's no valid answer, what should I return — `-1`, an empty list, or throw an exception?"
- "If there are multiple valid answers, can I return any one of them, or is there a preferred order?"
- "Should the output be sorted?"
- "Do we need to return the actual path, or just its length?"

### Behavior / trade-offs 行为与取舍
- "Am I allowed to modify the input array in place?"
- "Should I optimize for time or for space?"
- "Is this a one-time query, or will it be called many times? That affects whether preprocessing is worth it."
- "Do we need to handle concurrent access, or can I assume single-threaded?"
- "Can I use built-in library functions like `sort()`, or would you like me to implement it myself?"

---

## 3. Working Through an Example —— 手动举例

- "Let me work through the given example by hand first."
- "Let me construct a small example to build some intuition: `nums = [2, 7, 11, 15], target = 9`."
- "I'll also think about a tricky edge case: what if the array has only one element?"
- "Walking through this, I notice a pattern: every time we move the left pointer, the sum increases."
- "This observation gives me the key insight — I can discard half of the search space each step."
  这个观察给了我关键洞见 —— 每一步可以排除一半的搜索空间。

---

## 4. Proposing the Brute Force —— 提出暴力解

- "Let me start with a brute-force approach to establish a baseline, then optimize from there."
  先给出一个暴力解作为基线，然后再优化。
- "The naive solution is to check every pair, which is two nested loops."
- "That would be O(n²) time and O(1) extra space — correct, but not efficient enough given the constraints."
- "This works, but I think we can do better."
- "I want to make sure I have a working solution first before I optimize."
- "Would you like me to code the brute force first, or should I go straight to the optimized version?"

---

## 5. Optimizing —— 优化思路

### Identifying the bottleneck 找瓶颈
- "The bottleneck is the inner loop, where we repeatedly search for the complement."
- "We're doing redundant work — we recompute the same subproblem over and over."
  存在重复计算 —— 同一个子问题被反复求解。
- "If I can make that lookup O(1) instead of O(n), the whole algorithm drops to linear time."

### Classic trade-off phrases 经典权衡说法
- "I can trade space for time by using a hash map to cache what I've already seen."
  用哈希表缓存已见元素，以空间换时间。
- "Since the array is sorted, I can use two pointers and avoid the extra space entirely."
- "This has optimal substructure and overlapping subproblems, so dynamic programming is a good fit."
- "I'll use a min-heap of size k, so I only keep the elements I actually care about."
- "A monotonic stack lets me process each element exactly once, giving amortized O(1) per element."
- "Instead of recomputing the sum each time, I'll maintain a running sum with a sliding window."
- "I can binary search on the answer rather than on the array itself."
- "By preprocessing a prefix-sum array, each range query becomes O(1)."

### Naming the technique 说出算法名
> two pointers 双指针 · sliding window 滑动窗口 · binary search 二分查找 · hash map / hash set 哈希表 · prefix sum 前缀和 · monotonic stack 单调栈 · heap / priority queue 堆 · BFS 广度优先 · DFS 深度优先 · backtracking 回溯 · memoization 记忆化 · bottom-up DP 自底向上动态规划 · greedy 贪心 · divide and conquer 分治 · union-find / DSU 并查集 · topological sort 拓扑排序 · trie 字典树 · bit manipulation 位运算 · in-order traversal 中序遍历 · fast & slow pointers 快慢指针

---

## 6. Explaining the Approach Before Coding —— 编码前讲方案

- "Here's my plan at a high level, and then I'll code it up."
- "The core idea is to iterate once through the array while maintaining a hash map from value to index."
- "At each step, I check whether the complement already exists in the map. If it does, we've found the answer."
- "The invariant I'm maintaining is that the window always contains no duplicate characters."
  我维护的不变量是：窗口内始终没有重复字符。
- "Let me define my state: `dp[i]` represents the maximum sum of a subarray ending at index `i`."
- "The recurrence relation is `dp[i] = max(nums[i], dp[i-1] + nums[i])`."
- "Base case: `dp[0] = nums[0]`."
- "The transition is ... and the final answer is the max over all `dp[i]`."
- "I'll break this into three steps: first ... , then ... , finally ..."
- "Does this approach sound reasonable to you before I start writing code?"
  在我开始写代码前，这个思路听起来合理吗？

---

## 7. Narrating While Coding —— 编码时的旁白

- "I'll start by handling the edge cases up front."
- "First, I'll declare the variables I need: a hash map for the lookups and a result array."
- "I'm naming this `remainingCapacity` so it's clear what it tracks."
- "I'll iterate from index 0 to n-1, inclusive."
- "Here I'm updating the map after the check, so I don't match an element with itself."
- "I'm using `left + (right - left) / 2` instead of `(left + right) / 2` to avoid integer overflow."
- "I'll come back and fill in this helper logic in a moment — let me get the main flow down first."
- "Let me pause here and re-read what I've written."
- "Actually, I realize this should be `<=` rather than `<`, otherwise I'd miss the last element."
  其实这里应该是 `<=` 而不是 `<`，否则会漏掉最后一个元素。
- "I want to be careful with the off-by-one here."
- "That's the main loop done. Now for the return statement."

### Buying thinking time 争取思考时间
- "Give me a moment to think this through."
- "Let me think out loud for a second."
- "I want to consider a couple of options before I commit to one."
- "Let me sketch this out on the whiteboard / in a comment first."

---

## 8. Tracing Through a Test Case (Dry Run) —— 手动跑测试用例

- "Now let me trace through my code with the example to verify correctness."
  现在我用示例手动跑一遍代码，验证正确性。
- "I'll use `nums = [2, 7, 11, 15]` and `target = 9`."
- "Initially, `map` is empty and `i = 0`."
- "**Iteration 1:** `i = 0`, `nums[i] = 2`, complement is `9 - 2 = 7`. The map doesn't contain 7, so we store `2 → 0` and move on."
- "**Iteration 2:** `i = 1`, `nums[i] = 7`, complement is `2`. The map does contain 2 at index 0, so we return `[0, 1]`."
- "That matches the expected output, so this case passes."
- "Let me also step through the state table row by row:"

| Step | i | value | window / state | result so far |
|---|---|---|---|---|
| 1 | 0 | 2 | `{}` → `{2:0}` | — |
| 2 | 1 | 7 | complement 2 found | `[0, 1]` |

### Edge cases to call out 需要主动提到的边界情况
- "Let me check a few edge cases: empty input, a single element, all duplicates, and all negatives."
- "If the array is empty, we skip the loop entirely and return the default value, which is correct."
- "If there's exactly one element, the window never grows, so we return 1 — that's the expected behavior."
- "What if all the elements are the same? The set stays size 1, and we'd return ... — correct."
- "What about integer overflow? Since the values can be up to 10⁹ and we sum n of them, I'll use `long` for the accumulator."
- "The pointers can never cross because we always shrink from the left, so no infinite loop."

### If you find a bug 发现 bug 时
- "I found a bug in my trace — at this step the pointer should have moved before the comparison."
- "Good catch on my part — let me fix that."
- "Let me re-trace from that step to confirm the fix works."
- "That's exactly why tracing through is worth the time."

---

## 9. Time & Space Complexity —— 时间与空间复杂度

### Stating the result 陈述结论
- "The time complexity is **O(n)** and the space complexity is **O(n)**."
- "This runs in **O(n log n)** time, dominated by the sort, and **O(1)** auxiliary space if we sort in place."
- "Time is **O(n · m)** where `n` is the number of rows and `m` is the number of columns."
- "Space is **O(1)** — I only use a constant number of variables regardless of input size."
- "Space is **O(h)** for the recursion stack, where `h` is the height of the tree — that's O(log n) if balanced, O(n) in the worst case."

### Justifying it 论证过程
- "I visit each element exactly once, and each hash-map operation is O(1) on average, so the total is O(n)."
- "The outer loop runs n times and the inner loop runs at most n times, giving O(n²) in the worst case."
- "Although there's a nested loop, each element is pushed and popped from the stack at most once, so it's **amortized O(n)**, not O(n²)."
  虽然有嵌套循环，但每个元素最多进栈出栈一次，所以是均摊 O(n)，而不是 O(n²)。
- "Each recursive call halves the search space, so the depth is log n."
- "There are n·k distinct states and each transition is O(1), so the DP is O(n·k)."
- "The dominant term is the sort, so lower-order terms are absorbed."
- "The hash map stores at most n entries, hence O(n) space."
- "I'm not counting the output array in the space complexity — if we do count it, it's O(n)."
  我没有把输出数组算进空间复杂度；如果算上，就是 O(n)。

### Best / average / worst case 最好/平均/最坏
- "In the average case it's O(1) per lookup, but in the worst case with hash collisions it degrades to O(n)."
- "Quickselect is O(n) on average but O(n²) in the worst case; with a random pivot that's very unlikely."
- "Best case is O(1) if the target is the first element; worst case we scan the whole array."

### Lower bound / optimality 下界与最优性
- "We have to look at every element at least once, so O(n) is a lower bound — this solution is optimal."
  必须至少扫描每个元素一次，所以 O(n) 是下界，本解已是最优。
- "Any comparison-based sort needs Ω(n log n), so we can't do better without extra assumptions."
- "I don't think we can do better than O(n log n) here unless the values have a bounded range, in which case counting sort would give O(n)."

### Complexity vocabulary 词汇
> constant 常数 · logarithmic 对数 · linear 线性 · linearithmic (n log n) · quadratic 平方 · cubic 立方 · exponential 指数 · factorial 阶乘 · amortized 均摊 · auxiliary space 额外空间 · in place 原地 · recursion stack 递归栈 · dominated by 由…主导 · negligible 可忽略 · degrades to 退化为 · upper bound 上界 · lower bound 下界

---

## 10. Responding to Hints & Pushback —— 回应提示与追问

- "That's a good point — let me think about how that changes my approach."
- "Ah, I see what you mean. If the input is sorted, I don't need the hash map at all."
- "You're right, that case would break my current solution. Let me handle it."
- "Let me reconsider. Instead of a set, I could use a bitmask since there are only 26 letters."
- "I'm not sure I follow — could you elaborate on that a bit?"
  我不太明白 —— 能再解释一下吗？
- "Are you hinting that I should think about the problem from the end rather than the beginning?"
- "I haven't used that data structure much, but based on what I know about it, I'd expect ..."

### If you're stuck 卡住时
- "I'm stuck on how to handle this case. Let me go back to my examples and look for a pattern."
- "Let me try a different angle: what if I sort the input first?"
- "I know a similar problem that uses ... — I wonder if the same technique applies here."
- "Let me simplify: if there were only one dimension instead of two, I'd solve it by ... , and maybe I can extend that."
- "Could I get a small hint to unblock myself? I'd rather keep making progress than stall."

---

## 11. Wrapping Up & Follow-ups —— 收尾与延伸

- "That's my solution. To summarize: I use a single pass with a hash map, giving O(n) time and O(n) space."
- "If I had more time, I'd add unit tests for the edge cases I mentioned."
- "In production code, I'd validate the input and add proper error handling rather than assuming valid input."
- "One thing I'd refactor is extracting this block into a well-named method for readability."
- "How would this change if the data didn't fit in memory? I'd process it in chunks or use external sorting."
- "If this were called millions of times, I'd precompute the prefix sums once and answer each query in O(1)."
- "To make this thread-safe, I'd use a `ConcurrentHashMap` or guard the shared state with a lock."
- "If the input were streaming, I'd use a fixed-size heap so memory stays bounded."
- "Do you have any other test cases you'd like me to run through?"
- "Is there anything you'd like me to improve or explore further?"

---

## 12. High-Value Vocabulary —— 高频词汇

| English | 中文 | Example sentence |
|---|---|---|
| constraint | 约束条件 | "Given the constraint that n ≤ 10⁵, an O(n²) solution would time out." |
| edge case | 边界情况 | "Let me enumerate the edge cases." |
| invariant | 不变量 | "The invariant is that the left half is always sorted." |
| complement | 补数 | "I look up the complement in the map." |
| in place | 原地 | "I'll reverse the array in place." |
| overlapping subproblems | 重叠子问题 | "This has overlapping subproblems, so I'll memoize." |
| optimal substructure | 最优子结构 | "It exhibits optimal substructure." |
| recurrence relation | 递推关系 | "The recurrence relation is ..." |
| base case | 基础情况 | "The base case is when the list is empty." |
| prune | 剪枝 | "I can prune branches that already exceed the target." |
| backtrack | 回溯 | "After exploring, I backtrack by undoing the choice." |
| traverse | 遍历 | "I traverse the tree level by level." |
| iterate | 迭代 | "I iterate over the array once." |
| dereference | 解引用 | "I need a null check before dereferencing." |
| off-by-one error | 差一错误 | "Let me double-check for an off-by-one error." |
| degenerate case | 退化情况 | "A skewed tree is the degenerate case." |
| tie-break | 打破平手 | "I tie-break by the smaller index." |
| deduplicate | 去重 | "I deduplicate by skipping equal neighbors." |
| bounded / unbounded | 有界/无界 | "The values are bounded by 26 letters." |
| monotonic | 单调 | "The stack stays monotonically decreasing." |
| amortized | 均摊 | "Each push is amortized O(1)." |
| trade-off | 权衡 | "There's a trade-off between time and space." |
| reduce to | 归约为 | "This reduces to a shortest-path problem." |
| short-circuit | 短路 | "I short-circuit and return early." |
| sentinel | 哨兵 | "I add a sentinel node to simplify the edge cases." |
| stale | 过期的 | "I pop stale indices out of the deque." |

---

## 13. Filler Phrases That Buy Time (natural, not awkward) —— 自然的缓冲语

- "Right, so..."
- "Let me think about this for a second."
- "Okay, here's what I'm thinking..."
- "The way I see it..."
- "Bear with me for a moment while I work this out."
- "Let me write down what I know so far."
- "One thing I want to verify is..."
- "Just to double-check my reasoning..."

---

## 14. One-Minute Template (memorize this) —— 一分钟模板（背下来）

> "Let me restate the problem: given **[input]**, I need to return **[output]**, with the constraint that **[constraint]**.
> A few clarifying questions: **[Q1]**, **[Q2]**?
> The brute-force approach would be **[brute force]**, which is **O(x)** time — too slow given the constraints.
> The key observation is **[insight]**, so I'll use **[technique]**.
> My plan: **[step 1]**, **[step 2]**, **[step 3]**. Does that sound good?
> *[code it]*
> Let me trace through `[example]`: at step 1 ... , at step 2 ... , and we return `[result]` — which matches.
> Edge cases: **[empty]**, **[single element]**, **[duplicates]** — all handled.
> Time complexity is **O(n)** because each element is processed once; space is **O(n)** for the hash map.
> If we needed to save space, I could **[alternative]**, at the cost of **[trade-off]**."
