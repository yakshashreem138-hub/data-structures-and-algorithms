# Solution Notes and Complexity Analysis

This guide explains the main idea behind every program in the assignment. Source-code files contain the complete Java implementations.

## 1. Valid Parentheses
**Idea:** Use a stack. Push each opening bracket. For a closing bracket, the stack must be non-empty and its top must be the matching opening bracket. At the end, the stack must be empty.

- Example: `s = "([])"` → `true`; `s = "([)]"` → `false`.
- Time: **O(n)** — each character is processed once.
- Space: **O(n)** — in the worst case, all characters are opening brackets.
- Code: `stack/ValidParentheses.java`

## 2. Longest Valid Parentheses
**Idea:** Keep indices in a stack and begin with `-1` as the base index. Push the index of every `(`. On `)`, pop. If the stack becomes empty, the current index becomes the new base; otherwise, the valid length is `i - stack.peek()`.

- Example: `s = ")()())"` → `4`.
- Time: **O(n)**.
- Space: **O(n)**.
- Code: `stack/LongestValidParentheses.java`

## 3. Merge Two Sorted Linked Lists
**Idea:** Use a dummy node and a tail pointer. Repeatedly attach the smaller current node, then attach the remaining list. Existing nodes are relinked; their values are not copied into new data nodes.

- Example: `[1,2,4]` + `[1,3,4]` → `[1,1,2,3,4,4]`.
- Time: **O(m+n)**.
- Extra space: **O(1)**.
- Code: `linkedlist/MergeTwoSortedLists.java`

## 4. Swap Nodes in Pairs
**Idea:** Use a dummy node before the head. For each pair, redirect three links so the second node comes first. Move the previous pointer to the first node of the swapped pair. Node values are never modified.

- Example: `[1,2,3,4]` → `[2,1,4,3]`.
- Time: **O(n)**.
- Extra space: **O(1)**.
- Code: `linkedlist/SwapNodesInPairs.java`

## 6. Rotate List
**Idea:** Find the list length and tail. Reduce rotations using `k % length`. Temporarily connect the tail to the head to form a circle, locate the new tail, and break the circle.

- Example: `[1,2,3,4,5]`, `k = 2` → `[4,5,1,2,3]`.
- Time: **O(n)**.
- Extra space: **O(1)**.
- Code: `linkedlist/RotateList.java`

## 7. Remove Duplicates from Sorted List
**Idea:** Since the list is sorted, duplicates are adjacent. Compare each node with its next node. If values match, skip the next node; otherwise move forward.

- Example: `[1,1,2,3,3]` → `[1,2,3]`.
- Time: **O(n)**.
- Extra space: **O(1)**.
- Code: `linkedlist/RemoveDuplicatesFromSortedList.java`

## 8a. Binary Tree Inorder Traversal
**Idea:** Inorder means left subtree, node, right subtree. An explicit stack simulates recursive traversal: keep moving left, visit the top node, then explore its right subtree.

- Example: `[1,null,2,3]` → `[1,3,2]`.
- Time: **O(n)**.
- Space: **O(h)**, where `h` is tree height (up to O(n)).
- Code: `tree/BinaryTreeInorderTraversal.java`

## 8b. Count Unique Binary Search Trees
**Idea:** Dynamic programming using the Catalan recurrence. If `root` is selected, the number of trees is `dp[root-1] * dp[n-root]`. Sum over every possible root. Set `dp[0] = 1` for the empty subtree.

- Example: `n = 3` → `5`.
- Time: **O(n²)**.
- Space: **O(n)**.
- Code: `dp/UniqueBinarySearchTrees.java`

## 9. Generate Unique Binary Search Trees
**Idea:** Try every value in the current range as the root. Recursively generate all possible left and right subtrees, then combine every left/right pair. Each result gets independent node objects so separate returned trees do not share mutable nodes.

- Example: `n = 3` → `5` distinct BSTs.
- Complexity: **Output-sensitive**; the number of returned trees is the Catalan number `C(n)`, so output size grows rapidly.
- Code: `tree/GenerateUniqueBinarySearchTrees.java`

## 10. Symmetric Tree
**Idea:** Compare the left and right subtrees as mirrors. Their root values must match; the left child of one side must mirror the right child of the other, and vice versa.

- Example: `[1,2,2,3,4,4,3]` → `true`.
- Time: **O(n)**.
- Space: **O(h)** recursion stack.
- Code: `tree/SymmetricTree.java`

## 11. Same Tree
**Idea:** Two trees are the same when both nodes are null, or both exist with equal values and their corresponding left and right subtrees are also the same.

- Example: `[1,2,3]` and `[1,2,3]` → `true`.
- Time: **O(n)** for the nodes visited (bounded by the smaller tree before a mismatch).
- Space: **O(h)** recursion stack.
- Code: `tree/SameTree.java`

## 12. Recover Binary Search Tree
**Idea:** Inorder traversal of a valid BST produces sorted values. A swapped pair creates one or two descending adjacent-value violations. Record the first previous node and the current node at each violation, then swap their values once traversal finishes.

- Example: `[3,1,4,null,null,2]` → `[2,1,4,null,null,3]`.
- Time: **O(n)**.
- Space: **O(h)** recursion stack.
- Code: `tree/RecoverBinarySearchTree.java`

## 13. Binary Tree Level Order Traversal
**Idea:** Use a queue for breadth-first search. At the start of each loop, record the queue size; process exactly that many nodes to build one level, adding their children for the next level.

- Example: `[3,9,20,null,null,15,7]` → `[[3],[9,20],[15,7]]`.
- Time: **O(n)**.
- Space: **O(n)** for the queue and result.
- Code: `tree/BinaryTreeLevelOrderTraversal.java`

## 14. Sliding Window Maximum
**Idea:** Maintain a deque of array indices in decreasing order of their values. Remove indices outside the current window from the front and smaller values from the back. The front always identifies the maximum.

- Example: `[1,3,-1,-3,5,3,6,7]`, `k = 3` → `[3,3,5,5,6,7]`.
- Time: **O(n)** — each index enters and leaves the deque at most once.
- Space: **O(k)**.
- Code: `slidingwindow/SlidingWindowMaximum.java`

## 15. Longest Subarray Within Limit
**Idea:** Use a sliding window with two monotonic deques: one tracks the maximum index and the other tracks the minimum index. While `max - min > limit`, move the left boundary and discard expired indices. Track the largest valid window.

- Example: `[10,1,2,4,7,2]`, `limit = 5` → `4`.
- Time: **O(n)** — each index is inserted and removed at most once in each deque.
- Space: **O(n)** in the worst case.
- Code: `slidingwindow/LongestSubarrayWithinLimit.java`

---

## Source-PDF numbering note
The PDF jumps from question 4 to question 6 (there is no question 5 in the supplied document). It also uses the number 8 for both inorder traversal and counting unique BSTs. Both are included here and distinguished as **8a** and **8b**.
