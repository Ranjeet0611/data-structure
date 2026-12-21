# Permutations

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/permutations) · **Difficulty:** Medium · **Language:** java

## Problem
Generate all possible permutations of a collection of distinct integers.

## Approach
The accepted solution uses a backtracking (DFS) approach with a boolean tracking array. It iterates through the input array, picks an unused element, recurses deeper, and backtracks by unmarking the element.

## Complexity
- Time Complexity: $O(N \cdot N!)$, where $N$ is the array length. There are $N!$ permutations, and copying each takes $O(N)$ time.
- Space Complexity: $O(N)$ for the recursion stack and tracking array.

## Review
The code is clean, idiomatic, and correct. Using a boolean array avoids the $O(N)$ lookup penalty of checking list containment.

## Improvements
The accepted solution is already a good one. No algorithmic changes are necessary.

## Takeaways
Backtracking is the standard paradigm for exhaustive search problems where choices are made sequentially and undone upon reaching dead ends. Auxiliary boolean state tracking arrays prevent redundant linear scans.

## Where it applies
This pattern uses state-space tree traversal and backtracking. Reach for it in constraint satisfaction, pathfinding, puzzle solvers, and combinatorial generators. 

Similar problems include:
- Subsets
- Combinations
- Word Search
- Palindrome Partitioning
