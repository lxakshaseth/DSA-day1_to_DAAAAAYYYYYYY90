# DSA 90 Days Challenge

A structured and comprehensive 90-day Data Structures and Algorithms repository in **Java**, tracking daily practice, core CS concepts, custom data structure implementations, and optimal solutions to classic **LeetCode** / **Blind 75** / **NeetCode 150** problems.

---

## Repository Structure

```text
├── day1/               # Introduction to Hashing, HashMap operations & iteration
├── day2/               # Custom HashMap implementation using bucket arrays & rehashing
├── day3/               # LinkedHashMap, TreeMap, Majority Element, Valid Anagram
├── day4/               # HashSet, Union & Intersection, Distinct Counts, Subarrays & Itineraries
├── Hashmap/            # Dedicated custom HashMap implementations & revisions
├── String/             # Core String manipulation fundamentals & methods
└── leetcode/           # Optimal solutions to Blind 75 / NeetCode 150 problems
```

---

## Solved LeetCode Problems

| Problem # | Title | Category | Optimal Approach | Time Complexity | Space Complexity |
|:---:|:---|:---|:---|:---:|:---:|
| 1 | Two Sum | Arrays & Hashing | HashMap complement lookup | O(n) | O(n) |
| 2 | Add Two Numbers | Linked List | Elementary Math with Carry Propagation | O(max(m, n)) | O(max(m, n)) |
| 3 | Longest Substring Without Repeating Characters | Sliding Window | Sliding Window + HashSet | O(n) | O(min(m, n)) |
| 4 | Median of Two Sorted Arrays | Binary Search | Binary Search Cut on Shorter Array | O(log(min(m, n))) | O(1) |
| 5 | Longest Palindromic Substring | Two Pointers | Expand Around Center | O(n^2) | O(1) |
| 7 | Reverse Integer | Math & Geometry | Overflow-Safe Modular Reversal | O(log10 n) | O(1) |
| 8 | String to Integer (atoi) | Math & Geometry | Deterministic Parsing with 32-Bit Overflow Clamping | O(n) | O(1) |
| 10 | Regular Expression Matching | 2-D DP | Dynamic Programming Matrix with Wildcard Handling | O(m * n) | O(m * n) |
| 11 | Container With Most Water | Two Pointers | Two-Pointer Greedy | O(n) | O(1) |
| 12 | Integer to Roman | Math & Geometry | Greedy Value-to-Symbol Mapping | O(1) | O(1) |
| 14 | Longest Common Prefix | Strings | Vertical String Scanning | O(S) | O(1) |
| 15 | 3Sum | Two Pointers | Sorting + Two Pointers | O(n^2) | O(1) |
| 17 | Letter Combinations of a Phone Number | Backtracking | Backtracking / Depth-First Search | O(n * 4^n) | O(n) |
| 18 | 4Sum | Two Pointers | Sorting + Two Pointers with Bounds Pruning | O(n^3) | O(1) |
| 19 | Remove Nth Node From End of List | Linked List | Two Pointers (Fast & Slow) + Dummy Head | O(L) | O(1) |
| 20 | Valid Parentheses | Stack | Stack matching | O(n) | O(n) |
| 21 | Merge Two Sorted Lists | Linked List | Dummy Node + Two Pointers | O(n + m) | O(1) |
| 22 | Generate Parentheses | Backtracking | Backtracking with Open & Close Counters | O(4^n / sqrt(n)) | O(n) |
| 23 | Merge k Sorted Lists | Linked List | Divide & Conquer (Bottom-Up Pairwise Merge) | O(N log k) | O(1) |
| 25 | Reverse Nodes in k-Group | Linked List | Iterative In-Place Reversal with Dummy Head | O(n) | O(1) |
| 28 | Find the Index of the First Occurrence in a String | Strings | Knuth-Morris-Pratt (KMP) Prefix-Suffix Table | O(n + m) | O(m) |
| 30 | Substring with Concatenation of All Words | Sliding Window | Multi-Offset Sliding Window + Frequency HashMap | O(n) | O(m * k) |
| 31 | Next Permutation | Two Pointers | Rightmost Pivot Swap + In-Place Suffix Reversal | O(n) | O(1) |
| 32 | Longest Valid Parentheses | Stack | Two-Pass Bidirectional Scan | O(n) | O(1) |
| 33 | Search in Rotated Sorted Array | Binary Search | Modified Binary Search | O(log n) | O(1) |
| 34 | Find First and Last Position of Element in Sorted Array | Binary Search | Dual Binary Search (First & Last Boundaries) | O(log n) | O(1) |
| 36 | Valid Sudoku | Arrays & Hashing | Single-Pass Boolean Lookup Arrays | O(1) | O(1) |
| 39 | Combination Sum | Backtracking | Backtracking with element reuse | O(2^(target/min)) | O(target/min) |
| 40 | Combination Sum II | Backtracking | Sorting + Backtracking with Duplicate and Exceeded-Sum Pruning | O(2^n) | O(n) |
| 41 | First Missing Positive | Arrays & Hashing | In-Place Cyclic Sort (Index Placement) | O(n) | O(1) |
| 42 | Trapping Rain Water | Two Pointers | Two Pointers with leftMax & rightMax Tracking | O(n) | O(1) |
| 43 | Multiply Strings | Math & Geometry | Positional Elementary Multiplication Array | O(m * n) | O(m + n) |
| 45 | Jump Game II | Greedy | Greedy Level-by-Level Range Expansion | O(n) | O(1) |
| 46 | Permutations | Backtracking | Backtracking with boolean used array | O(n * n!) | O(n) |
| 48 | Rotate Image | Math & Geometry | Matrix Transpose + Row Reverse | O(n^2) | O(1) |
| 49 | Group Anagrams | Arrays & Hashing | Categorization by sorted character key | O(n * k log k) | O(n * k) |
| 50 | Pow(x, n) | Math & Geometry | Binary Exponentiation (Fast Power) | O(log n) | O(1) |
| 51 | N-Queens | Backtracking | Backtracking with Column & Diagonal Bitmasks | O(n!) | O(n) |
| 53 | Maximum Subarray | Greedy | Kadane's Algorithm | O(n) | O(1) |
| 54 | Spiral Matrix | Math & Geometry | Four-Boundary Simulation | O(m * n) | O(1) |
| 55 | Jump Game | Greedy | Greedy Backward Goal Shift | O(n) | O(1) |
| 56 | Merge Intervals | Intervals | Sorting + Single-Pass Merge | O(n log n) | O(n) |
| 57 | Insert Interval | Intervals | Three-Phase Linear Merge | O(n) | O(n) |
| 58 | Length of Last Word | Strings | Reverse Traversal | O(n) | O(1) |
| 61 | Rotate List | Linked List | Circular Ring Linking & Tail Cut | O(n) | O(1) |
| 62 | Unique Paths | 2-D DP | Space-Optimized 1-D DP Array | O(m * n) | O(n) |
| 63 | Unique Paths II | 2-D DP | Space-Optimized 1-D Rolling DP with Obstacles | O(m * n) | O(n) |
| 64 | Minimum Path Sum | 2-D DP | Space-Optimized 1-D Rolling DP Array | O(m * n) | O(n) |
| 66 | Plus One | Math & Geometry | Right-to-Left Carry Propagation | O(n) | O(1) |
| 69 | Sqrt(x) | Binary Search | Binary Search (Overflow-Safe) | O(log x) | O(1) |
| 70 | Climbing Stairs | 1-D DP | Fibonacci Rolling Variables | O(n) | O(1) |
| 71 | Simplify Path | Stack | Linear Segment Parsing with Deque Stack | O(n) | O(n) |
| 72 | Edit Distance | 2-D DP | Space-Optimized 1-D Rolling DP Array | O(m * n) | O(min(m, n)) |
| 73 | Set Matrix Zeroes | Math & Geometry | In-Place Row & Column Markers | O(m * n) | O(1) |
| 74 | Search a 2D Matrix | Binary Search | Virtual 1-D Binary Search | O(log(m * n)) | O(1) |
| 75 | Sort Colors | Two Pointers | Dutch National Flag Three-Way Partition | O(n) | O(1) |
| 76 | Minimum Window Substring | Sliding Window | Sliding Window + ASCII Frequency Array | O(m + n) | O(1) |
| 77 | Combinations | Backtracking | Backtracking with Pruning | O(k * C(n, k)) | O(k) |
| 78 | Subsets | Backtracking | Recursive Backtracking / Bit Manipulation | O(n * 2^n) | O(n) |
| 79 | Word Search | Backtracking | Backtracking / In-Place Matrix DFS | O(m * n * 3^L) | O(L) |
| 82 | Remove Duplicates from Sorted List II | Linked List | Dummy Head + Lookahead Duplicate Block Skip | O(n) | O(1) |
| 84 | Largest Rectangle in Histogram | Stack | Monotonic Increasing Stack with Sentinel | O(n) | O(n) |
| 86 | Partition List | Linked List | Two-Chain Dummy Head Splitting | O(n) | O(1) |
| 88 | Merge Sorted Array | Two Pointers | Reverse Three-Pointer In-Place Merge | O(m + n) | O(1) |
| 90 | Subsets II | Backtracking | Sorting + Backtracking with Duplicate Pruning | O(n * 2^n) | O(n) |
| 91 | Decode Ways | 1-D DP | Space-Optimized 1-D Dynamic Programming | O(n) | O(1) |
| 92 | Reverse Linked List II | Linked List | Single-Pass In-Place Pointer Reversal | O(n) | O(1) |
| 97 | Interleaving String | 2-D DP | Space-Optimized 1-D Rolling DP Array | O(m * n) | O(min(m, n)) |
| 98 | Validate Binary Search Tree | Trees | Recursive Range Validation (min, max) | O(n) | O(h) |
| 99 | Recover Binary Search Tree | Trees | In-Order Traversal Anomaly Detection / Morris Traversal | O(n) | O(1) Morris / O(h) DFS |
| 100 | Same Tree | Trees | Recursive DFS Structural Equality | O(n) | O(h) |
| 101 | Symmetric Tree | Trees | Recursive Mirror Subtree Validation | O(n) | O(h) |
| 102 | Binary Tree Level Order Traversal | Trees | BFS Queue Level-by-Level | O(n) | O(n) |
| 103 | Binary Tree Zigzag Level Order Traversal | Trees | BFS with Alternating Head/Tail Deque Insertion | O(n) | O(n) |
| 104 | Maximum Depth of Binary Tree | Trees | Recursive Depth-First Search | O(n) | O(h) |
| 105 | Construct Binary Tree from Preorder and Inorder Traversal | Trees | Divide and Conquer + HashMap Lookup | O(n) | O(n) |
| 106 | Construct Binary Tree from Inorder and Postorder Traversal | Trees | Divide and Conquer + HashMap Lookup | O(n) | O(n) |
| 110 | Balanced Binary Tree | Trees | Bottom-Up Post-Order DFS (Short-Circuit Sentinel) | O(n) | O(h) |
| 114 | Flatten Binary Tree to Linked List | Trees | Morris-Style Rightmost Predecessor Relinking | O(n) | O(1) |
| 115 | Distinct Subsequences | 2-D DP | Space-Optimized 1-D Dynamic Programming | O(m * n) | O(n) |
| 117 | Populating Next Right Pointers in Each Node II | Trees | O(1) Space Iterative Level Sentinel Traversal | O(n) | O(1) |
| 120 | Triangle | 2-D DP | Bottom-Up Space-Optimized 1-D DP | O(n^2) | O(n) |
| 121 | Best Time to Buy and Sell Stock | Sliding Window | One-Pass Minimum Price Tracking | O(n) | O(1) |
| 122 | Best Time to Buy and Sell Stock II | Greedy | Single-Pass Positive Slope Accumulation | O(n) | O(1) |
| 123 | Best Time to Buy and Sell Stock III | 1-D DP | Single-Pass Four-State Machine DP | O(n) | O(1) |
| 124 | Binary Tree Maximum Path Sum | Trees | Post-Order DFS with Subtree Gain Pruning | O(n) | O(h) |
| 125 | Valid Palindrome | Two Pointers | Two Pointers with Alphanumeric Filtering | O(n) | O(1) |
| 127 | Word Ladder | Graphs | Bidirectional Breadth-First Search (BFS) | O(N * L * 26) | O(N * L) |
| 128 | Longest Consecutive Sequence | Arrays & Hashing | HashSet Sequence Start Check | O(n) | O(n) |
| 129 | Sum Root to Leaf Numbers | Trees | Pre-Order DFS Path Accumulation | O(n) | O(h) |
| 130 | Surrounded Regions | Graphs | Reverse Boundary DFS / Safe Cell Marking | O(m * n) | O(m * n) |
| 131 | Palindrome Partitioning | Backtracking | Backtracking with Two-Pointer Palindrome Validation | O(n * 2^n) | O(n) |
| 133 | Clone Graph | Graphs | Recursive DFS with Visited HashMap | O(V + E) | O(V) |
| 134 | Gas Station | Greedy | Single-Pass Greedy Tank Reset | O(n) | O(1) |
| 135 | Candy | Greedy | Single-Pass Peak/Valley Slope Tracking | O(n) | O(1) |
| 136 | Single Number | Bit Manipulation | XOR Cancellation Identity | O(n) | O(1) |
| 137 | Single Number II | Bit Manipulation | Bitwise Two-State Mod-3 Automaton | O(n) | O(1) |
| 138 | Copy List with Random Pointer | Linked List | Three-Pass In-Place Interleaving and Decoupling | O(n) | O(1) |
| 139 | Word Break | 1-D DP | Bottom-Up DP with HashSet Lookup | O(n^2 * k) | O(n) |
| 140 | Word Break II | Backtracking | DFS with Memoization + HashSet Lookup | O(2^n * n) | O(2^n * n) |
| 141 | Linked List Cycle | Linked List | Floyd's Tortoise and Hare | O(n) | O(1) |
| 143 | Reorder List | Linked List | Fast-Slow Middle Split + Reverse + Interleave Merge | O(n) | O(1) |
| 146 | LRU Cache | Linked List | HashMap + Doubly Linked List | O(1) all ops | O(capacity) |
| 148 | Sort List | Linked List | Bottom-Up Iterative Merge Sort | O(n log n) | O(1) |
| 149 | Max Points on a Line | Math & Geometry | Anchor Enumeration + GCD-Reduced Slope Packing | O(n^2) | O(n) |
| 150 | Evaluate Reverse Polish Notation | Stack | Stack-based Operand Evaluation | O(n) | O(n) |
| 151 | Reverse Words in a String | Strings | Reverse Two-Pointer Word Extraction | O(n) | O(n) |
| 152 | Maximum Product Subarray | 1-D DP | Modified Kadane's Algorithm (Min / Max Tracking) | O(n) | O(1) |
| 153 | Find Minimum in Rotated Sorted Array | Binary Search | Modified Binary Search (Pivot Inflection) | O(log n) | O(1) |
| 155 | Min Stack | Stack | Two-Stack Minimum Tracking | O(1) all ops | O(n) |
| 162 | Find Peak Element | Binary Search | Binary Search on Gradient Slope | O(log n) | O(1) |
| 167 | Two Sum II - Input Array Is Sorted | Two Pointers | Two Pointers (Left / Right) | O(n) | O(1) |
| 169 | Majority Element | Arrays & Hashing | Boyer-Moore Voting Algorithm | O(n) | O(1) |
| 173 | Binary Search Tree Iterator | Trees | Controlled Iterative In-Order Stack | O(1) amortized | O(h) |
| 179 | Largest Number | Greedy | Custom String Concatenation Comparator Sorting | O(n log n * k) | O(n * k) |
| 188 | Best Time to Buy and Sell Stock IV | 1-D DP | K-Transaction State DP + Unlimited Greedy Bypass | O(n * min(k, n)) | O(min(k, n)) |
| 189 | Rotate Array | Arrays & Hashing | Three-Step In-Place Array Reversal | O(n) | O(1) |
| 190 | Reverse Bits | Bit Manipulation | Bitwise Shift and Masking | O(1) | O(1) |
| 191 | Number of 1 Bits | Bit Manipulation | Brian Kernighan's n & (n - 1) | O(k) | O(1) |
| 198 | House Robber | 1-D DP | Space-Optimized Rolling DP | O(n) | O(1) |
| 199 | Binary Tree Right Side View | Trees | BFS Level Order Traversal (Last Node per Level) | O(n) | O(D) |
| 200 | Number of Islands | Graphs | DFS Island Sinking | O(m * n) | O(m * n) |
| 202 | Happy Number | Math & Geometry | Floyd's Two-Pointer Cycle Detection | O(log n) | O(1) |
| 206 | Reverse Linked List | Linked List | Iterative Three Pointers (prev, curr, next) | O(n) | O(1) |
| 207 | Course Schedule | Graphs | Kahn's Algorithm (Topological Sort BFS) | O(V + E) | O(V + E) |
| 208 | Implement Trie (Prefix Tree) | Tries | 26-Way Array TrieNode Tree | O(L) per op | O(N * L) |
| 209 | Minimum Size Subarray Sum | Sliding Window | Variable-Size Sliding Window | O(n) | O(1) |
| 210 | Course Schedule II | Graphs | Kahn's Algorithm (BFS Topological Ordering) | O(V + E) | O(V + E) |
| 211 | Design Add and Search Words Data Structure | Tries | Prefix Tree (Trie) + Wildcard DFS | O(L) add / O(26^k * L) search | O(N * L) |
| 212 | Word Search II | Tries | Prefix Tree (Trie) + Matrix DFS + Leaf Pruning | O(M * N * 3^L) | O(W * L) |
| 213 | House Robber II | 1-D DP | Two-Pass Space-Optimized Circular DP | O(n) | O(1) |
| 215 | Kth Largest Element in an Array | Heap | Min-Heap (PriorityQueue) of size k | O(n log k) | O(k) |
| 216 | Combination Sum III | Backtracking | Backtracking with Bounded Digits & Sum Pruning | O(k * C(9, k)) | O(k) |
| 217 | Contains Duplicate | Arrays & Hashing | Array Sorting / HashSet | O(n log n) | O(1) |
| 221 | Maximal Square | 2-D DP | Space-Optimized 1-D DP with Diagonal Tracking | O(m * n) | O(n) |
| 222 | Count Complete Tree Nodes | Trees | Iterative Subtree Height Binary Search | O((log n)^2) | O(1) |
| 224 | Basic Calculator | Stack | Stack Context & Sign Saving on Parentheses | O(n) | O(n) |
| 226 | Invert Binary Tree | Trees | Recursive DFS Subtree Swap | O(n) | O(h) |
| 227 | Basic Calculator II | Stack | Single-Pass Stack-Free Precedence Tracking | O(n) | O(1) |
| 228 | Summary Ranges | Intervals | Single-Pass Contiguous Range Grouping | O(n) | O(1) |
| 230 | Kth Smallest Element in a BST | Trees | Iterative In-Order Traversal with Stack | O(H + k) | O(H) |
| 232 | Implement Queue using Stacks | Stack | Amortized O(1) Two-Stack Lazy Transfer | O(1) amortized | O(n) |
| 234 | Palindrome Linked List | Linked List | Fast-Slow Split + In-Place Second-Half Reversal | O(n) | O(1) |
| 235 | Lowest Common Ancestor of a BST | Trees | Iterative BST Split Point Search | O(h) | O(1) |
| 236 | Lowest Common Ancestor of a Binary Tree | Trees | Recursive Post-Order DFS (LCA Split Point) | O(n) | O(h) |
| 238 | Product of Array Except Self | Arrays & Hashing | Prefix and Suffix Running Products | O(n) | O(1) |
| 239 | Sliding Window Maximum | Sliding Window | Monotonic Decreasing Deque | O(n) | O(k) |
| 240 | Search a 2D Matrix II | Binary Search | Stepwise Search from Top-Right (Row/Column Pruning) | O(m + n) | O(1) |
| 242 | Valid Anagram | Arrays & Hashing | 26-Letter Frequency Array | O(n) | O(1) |
| 252 | Meeting Rooms | Intervals | Start-Time Sorting & Adjacent Overlap Check | O(n log n) | O(1) |
| 253 | Meeting Rooms II | Intervals | Min-Heap Room Allocation by Meeting End Times | O(n log n) | O(n) |
| 261 | Graph Valid Tree | Graphs | Disjoint Set Union (Cycle Detection & Connectivity) | O(n * alpha(n)) | O(n) |
| 268 | Missing Number | Bit Manipulation | XOR Index-Value Cancellation | O(n) | O(1) |
| 269 | Alien Dictionary | Advanced Graphs | Directed Graph Construction + Kahn's Algorithm (BFS) | O(C) | O(1) |
| 274 | H-Index | Arrays & Hashing | Bucket Counting Sort (Clamped at n) | O(n) | O(n) |
| 279 | Perfect Squares | 1-D DP | Bottom-Up 1-D DP (Unbounded Square Choices) | O(n * sqrt(n)) | O(n) |
| 283 | Move Zeroes | Two Pointers | In-Place Two-Pointer Compaction (Minimal Swaps) | O(n) | O(1) |
| 286 | Walls and Gates | Graphs | Multi-Source Breadth-First Search (BFS) from Gates | O(m * n) | O(m * n) |
| 287 | Find the Duplicate Number | Linked List | Floyd's Tortoise and Hare (Cycle Detection) | O(n) | O(1) |
| 295 | Find Median from Data Stream | Heap | Two Balanced Heaps (Max-Heap + Min-Heap) | O(log n) add / O(1) find | O(n) |
| 297 | Serialize and Deserialize Binary Tree | Trees | Pre-Order DFS with Null Sentinel Markers | O(n) | O(n) |
| 300 | Longest Increasing Subsequence | 1-D DP | Dynamic Programming (n^2) | O(n^2) | O(n) |
| 309 | Best Time to Buy and Sell Stock with Cooldown | 1-D DP | State Machine Dynamic Programming (held, sold, rest) | O(n) | O(1) |
| 312 | Burst Balloons | 2-D DP | Interval Dynamic Programming (Reverse Last Burst) | O(n^3) | O(n^2) |
| 322 | Coin Change | 1-D DP | Bottom-Up DP Table | O(amount * n) | O(amount) |
| 323 | Number of Connected Components in an Undirected Graph | Graphs | Disjoint Set Union (Union-Find with Rank & Path Compression) | O(V + E * alpha(V)) | O(V) |
| 328 | Odd Even Linked List | Linked List | In-Place Odd/Even Pointer Splitting & Concatenation | O(n) | O(1) |
| 329 | Longest Increasing Path in a Matrix | 2-D DP | DFS with Memoization (DAG Dynamic Programming) | O(m * n) | O(m * n) |
| 332 | Reconstruct Itinerary | Graphs | Hierholzer's Algorithm (Eulerian Path with Min-Heap) | O(E log E) | O(V + E) |
| 334 | Increasing Triplet Subsequence | Greedy | Greedy Two-Threshold Tracking | O(n) | O(1) |
| 338 | Counting Bits | Bit Manipulation | Bit-Shift DP ans[i >> 1] + (i & 1) | O(n) | O(1) |
| 347 | Top K Frequent Elements | Arrays & Hashing | Frequency Map + Bucket Sort | O(n) | O(n) |
| 355 | Design Twitter | Heap | Multi-User Linked List News Feed Merge with Max-Heap | O(1) post / O(k log k) feed | O(U + T) |
| 371 | Sum of Two Integers | Bit Manipulation | Bitwise Half-Adder (XOR Sum & AND Carry Shift) | O(1) | O(1) |
| 373 | Find K Pairs with Smallest Sums | Heap | Min-Heap Multi-Way Sorted Merge | O(k log min(n1, k)) | O(min(n1, k)) |
| 380 | Insert Delete GetRandom O(1) | Arrays & Hashing | HashMap + ArrayList Swap-With-Last Removal | O(1) avg | O(n) |
| 392 | Is Subsequence | Two Pointers | Two-Pointer Greedy Linear Matching | O(n) | O(1) |
| 394 | Decode String | Stack | Two-Stack Iterative Nested Expression Decoder | O(L) | O(L) |
| 399 | Evaluate Division | Graphs | Weighted Directed Graph + DFS Path Product | O(E + Q * (V + E)) | O(V + E) |
| 410 | Split Array Largest Sum | Binary Search | Binary Search on Answer Space + Greedy Partition Check | O(n log(sum - max)) | O(1) |
| 416 | Partition Equal Subset Sum | 1-D DP | 0/1 Knapsack Space-Optimized DP | O(n * target) | O(target) |
| 417 | Pacific Atlantic Water Flow | Graphs | Reverse Multi-Source DFS from Ocean Borders | O(m * n) | O(m * n) |
| 424 | Longest Repeating Character Replacement | Sliding Window | Sliding Window + Character Frequency Array | O(n) | O(1) |
| 433 | Minimum Genetic Mutation | Graphs | Breadth-First Search (BFS) over Gene Bank States | O(B * L * 4) | O(B) |
| 435 | Non-overlapping Intervals | Intervals | Greedy End-Time Interval Scheduling | O(n log n) | O(1) |
| 438 | Find All Anagrams in a String | Sliding Window | Fixed-Size Window with 26-Letter Matches Counter | O(n) | O(1) |
| 452 | Minimum Number of Arrows to Burst Balloons | Intervals | Greedy End-Coordinate Interval Scheduling | O(n log n) | O(1) |
| 494 | Target Sum | 1-D DP | Mathematical Reduction to 0/1 Subset Sum DP | O(n * S) | O(S) |
| 502 | IPO | Heap | Capital Sorting + Max-Heap Greedy Profit Selection | O(n log n + k log n) | O(n) |
| 518 | Coin Change II | 1-D DP | Unbounded Knapsack Dynamic Programming | O(n * amount) | O(amount) |
| 530 | Minimum Absolute Difference in BST | Trees | In-Order DFS Adjacent Delta Tracking | O(n) | O(h) |
| 540 | Single Element in a Sorted Array | Binary Search | Binary Search on Even Index Pairs | O(log n) | O(1) |
| 542 | 01 Matrix | 2-D DP | Two-Pass Dynamic Programming (Top-Left & Bottom-Right) | O(m * n) | O(1) |
| 543 | Diameter of Binary Tree | Trees | Post-Order DFS / Subtree Depth Aggregation | O(n) | O(h) |
| 560 | Subarray Sum Equals K | Arrays & Hashing | Prefix Sum + Frequency HashMap | O(n) | O(n) |
| 567 | Permutation in String | Sliding Window | Fixed-Size Window with 26-Letter Matches Counter | O(n) | O(1) |
| 572 | Subtree of Another Tree | Trees | Recursive DFS + Same Tree Helper | O(n * m) | O(h) |
| 621 | Task Scheduler | Heap | Greedy Frequency Scheduling & Idle Slots Formula | O(n) | O(1) |
| 647 | Palindromic Substrings | Two Pointers | Expand Around Center (Odd & Even Centers) | O(n^2) | O(1) |
| 658 | Find K Closest Elements | Binary Search | Binary Search for Left Window Boundary | O(log(n - k) + k) | O(1) |
| 678 | Valid Parenthesis String | Greedy | Greedy Range of Open Parentheses [cmin, cmax] | O(n) | O(1) |
| 684 | Redundant Connection | Graphs | Disjoint Set Union (Union-Find with Rank & Path Compression) | O(n * alpha(n)) | O(n) |
| 703 | Kth Largest Element in a Stream | Heap | Min-Heap PriorityQueue Capped at Size k | O(log k) add | O(k) |
| 704 | Binary Search | Binary Search | Classical Two-Pointer Binary Search | O(log n) | O(1) |
| 721 | Accounts Merge | Graphs | Disjoint Set Union (DSU) over Account Indices + Email Sorting | O(N * alpha(A) + N log N) | O(N) |
| 735 | Asteroid Collision | Stack | Array-Backed Stack Collision Simulation | O(n) | O(n) |
| 739 | Daily Temperatures | Stack | Monotonic Decreasing Stack | O(n) | O(n) |
| 743 | Network Delay Time | Advanced Graphs | Dijkstra's Algorithm with Min-Heap | O((V + E) log V) | O(V + E) |
| 746 | Min Cost Climbing Stairs | 1-D DP | Space-Optimized Rolling DP Variables | O(n) | O(1) |
| 763 | Partition Labels | Greedy | Greedy Last-Occurrence Boundary Expansion | O(n) | O(1) |
| 773 | Sliding Puzzle | Graphs | Breadth-First Search (BFS) in Board State Space | O((R * C)!) | O((R * C)!) |
| 778 | Swim in Rising Water | Advanced Graphs | Dijkstra's Algorithm (Minimax Bottleneck Path) | O(n^2 log n) | O(n^2) |
| 787 | Cheapest Flights Within K Stops | Advanced Graphs | Bellman-Ford (Level-by-Level Edge Relaxation) | O(k * E) | O(n) |
| 846 | Hand of Straights | Greedy | HashMap Chain-Start Greedy Reduction | O(n) | O(n) |
| 853 | Car Fleet | Stack | Position Sorting + Monotonic Arrival-Time Tracking | O(n log n) | O(n) |
| 875 | Koko Eating Bananas | Binary Search | Binary Search on Eating Speed Answer Space | O(n log maxPile) | O(1) |
| 909 | Snakes and Ladders | Graphs | BFS with Boustrophedon Coordinate Mapping | O(n^2) | O(n^2) |
| 918 | Maximum Sum Circular Subarray | Greedy | Kadane's Max & Min Subarray Complement | O(n) | O(1) |
| 973 | K Closest Points to Origin | Heap | Randomized Quickselect (3-Way Partitioning) | O(n) avg | O(1) |
| 981 | Time Based Key-Value Store | Binary Search | HashMap + Chronological ArrayList + Binary Search | O(1) set / O(log n) get | O(N) |
| 994 | Rotting Oranges | Graphs | Multi-Source Breadth-First Search (BFS) | O(m * n) | O(m * n) |
| 1046 | Last Stone Weight | Heap | Max-Heap Simulation | O(n log n) | O(n) |
| 1143 | Longest Common Subsequence | 2-D DP | Space-Optimized 1-D DP (Rolling Diagonal) | O(m * n) | O(min(m, n)) |
| 1448 | Count Good Nodes in Binary Tree | Trees | Pre-Order DFS with Running Maximum | O(n) | O(h) |
| 1462 | Course Schedule IV | Advanced Graphs | Floyd-Warshall Transitive Closure (All-Pairs Reachability) | O(V^3 + Q) | O(V^2) |
| 1584 | Min Cost to Connect All Points | Advanced Graphs | Prim's Algorithm (Dense MST Optimization) | O(V^2) | O(V) |
| 1851 | Minimum Interval to Include Each Query | Intervals | Offline Query Sorting + Min-Heap Sweep-Line | O(N log N + Q log Q) | O(N + Q) |
| 1899 | Merge Triplets to Form Target Triplet | Greedy | Greedy Component Filtering & Union Matching | O(n) | O(1) |
| 2013 | Detect Squares | Math & Geometry | 2D Frequency Matrix + Diagonal Point Pairing | O(1) add / O(n) count | O(C^2 + n) |

---

## Languages & Tools

- **Language**: Java 21 (JDK 21)
- **Version Control**: Git & GitHub
- **Editor**: VS Code / Antigravity IDE
- **Core Topics Covered**:
  - Hashing & Custom HashMaps
  - Arrays & Two Pointers
  - Sliding Window
  - Stacks & Monotonic Stacks
  - Singly Linked Lists
  - Binary Trees & Binary Search Trees
  - Prefix Trees (Tries)
  - Heaps & Priority Queues
  - Backtracking & Recursion
  - 1-D & 2-D Dynamic Programming
  - Graphs (BFS, DFS, Topological Sort, Dijkstra)
  - Intervals & Greedy Algorithms
  - Bit Manipulation & Math

---

## Author

**Akshat Gupta**
- GitHub: [@lxakshaseth](https://github.com/lxakshaseth)