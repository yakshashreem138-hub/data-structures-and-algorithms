# Data Structures and Algorithms — Java Assignment

A collection of Java solutions for the 15 programming questions in the supplied **Data Structures Programs** assignment PDF. Solutions use standard data structures and efficient algorithms, with reusable linked-list and binary-tree node classes.

## Topics covered

- Stack: balanced brackets, longest valid parentheses
- Linked lists: merge sorted lists, swap pairs, rotate, remove duplicates
- Binary trees / BST: inorder traversal, generate and count unique BSTs, symmetry, tree equality, recover BST, level order
- Sliding window / deque: window maximum, longest subarray within a limit

## Project structure

```text
src/
  main/java/com/assignment/dsa/
    common/       # ListNode and TreeNode
    stack/        # Problems 1–2
    linkedlist/   # Problems 3–4, 6–7
    tree/         # Tree traversal and BST problems
    dp/           # Count unique BSTs
    slidingwindow/# Problems 14–15
  test/java/com/assignment/dsa/ # Dependency-free example checks
run-tests.sh
```

## Requirements

- JDK 17 or later
- A terminal (Linux/macOS, or Git Bash/WSL on Windows)

## Run the checks

```bash
./run-tests.sh
```

Expected output:

```text
All 15 assignment solution checks passed.
```

On Windows PowerShell, compile and run with:

```powershell
$files = Get-ChildItem -Recurse src/main/java,src/test/java -Filter *.java | ForEach-Object FullName
New-Item -ItemType Directory -Force build/classes | Out-Null
javac -encoding UTF-8 -d build/classes $files
java -ea -cp build/classes com.assignment.dsa.AssignmentSmokeTest
```

## Solution index

| Assignment item | Problem | Main technique | Complexity |
|---|---|---|---|
| 1 | Valid Parentheses | Stack | O(n) time, O(n) space |
| 2 | Longest Valid Parentheses | Index stack | O(n) time, O(n) space |
| 3 | Merge Two Sorted Lists | Two pointers | O(m+n) time, O(1) extra space |
| 4 | Swap Nodes in Pairs | Pointer rewiring | O(n) time, O(1) space |
| 6 | Rotate List | Length + circular link | O(n) time, O(1) space |
| 7 | Remove Duplicates from Sorted List | One-pass pointers | O(n) time, O(1) space |
| 8a | Binary Tree Inorder Traversal | Iterative DFS | O(n) time, O(h) space |
| 8b | Count Unique BSTs | Catalan dynamic programming | O(n²) time, O(n) space |
| 9 | Generate Unique BSTs | Recursion / backtracking | Output-sensitive |
| 10 | Symmetric Tree | Recursive mirror check | O(n) time, O(h) space |
| 11 | Same Tree | Recursive comparison | O(n) time, O(h) space |
| 12 | Recover BST | Inorder inversion detection | O(n) time, O(h) space |
| 13 | Level Order Traversal | BFS queue | O(n) time, O(n) space |
| 14 | Sliding Window Maximum | Monotonic deque | O(n) time, O(k) space |
| 15 | Longest Subarray Within Limit | Two monotonic deques | O(n) time, O(n) space |

> **Numbering note:** The supplied PDF skips item 5 and labels both the inorder traversal and unique-BST counting questions as item 8. This repository preserves the PDF's question labels and uses 8a/8b to distinguish the two item-8 questions.

## Detailed explanations

See [SOLUTIONS.md](SOLUTIONS.md) for the approach, example, and complexity analysis for every question.

## Notes

- Each solution is a separate class with a clearly named method, suitable for study or adaptation to an online judge.
- `ListNode` and `TreeNode` are shared helper classes.
- The test runner checks representative examples from the assignment. Add more edge cases as you practise.
- For generated BSTs, each returned tree is built with independent node objects (no accidental subtree sharing between answers).

## Source

Problem statements and examples are based on the assignment PDF provided for this work.
