# Generate Parentheses

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/generate-parentheses) · **Difficulty:** Medium · **Language:** java

## Problem
Generate all valid combinations of $n$ pairs of well-formed parentheses.

## Approach
Use backtracking to build valid strings recursively. Track the count of open and closed parentheses. Add an open parenthesis if under the limit $n$. Add a close parenthesis only if it does not exceed the open count. Use a mutable buffer to avoid string allocation overhead.

## Complexity
- Time Complexity: $\mathcal{O}(\frac{4^n}{\sqrt{n}} \cdot n)$, matching the Catalan number growth rate.
- Space Complexity: $\mathcal{O}(n)$ for the recursion stack and buffer.

## Review
The accepted solution is already a good one. It is clean, idiomatic, and highly efficient.

## Improvements
The accepted solution is already optimal. No algorithmic changes are necessary.

## Takeaways
1. Backtracking with strict state pruning prevents exploring dead-end branches.
2. Reusing a single mutable buffer during recursion eliminates unnecessary intermediate object allocations.

## Where it applies
- Data Structures & Patterns: Recursion, Backtracking, Depth-First Search (DFS), and State Space Tree Traversal.
- When to reach for them: When you need to generate all valid permutations or combinations that must satisfy specific structural rules or constraints.
- Similar problems: Letter Combinations of a Phone Number, Permutations, Combinations, and Palindrome Partitioning.
