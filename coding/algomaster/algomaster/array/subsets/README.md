# Subsets

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/subsets) · **Difficulty:** Medium · **Language:** java

## Problem
Generate the power set (all possible subsets) of a given integer array containing unique elements.

## Approach
The accepted solution uses a backtracking (recursive DFS) approach. At each index, it makes a binary choice to include or exclude the current element. It builds subsets in a temporary list and adds copies to the final result.

## Complexity
- **Time Complexity:** $O(2^n \cdot n)$ to generate $2^n$ subsets and copy each of size up to $n$.
- **Space Complexity:** $O(n)$ auxiliary stack space, plus $O(2^n \cdot n)$ to store the final output.

## Review
The logic is correct and clean. However, using Java 21's `removeLast()` can break compatibility on older runtimes. Mutating a shared state variable can also cause issues if the method is ever run concurrently.

## Improvements
Replace `removeLast()` with the legacy `remove(arr.size() - 1)` for broader Java version support. Pass the current subset down the call stack as a parameter instead of mutating a shared state to ensure thread safety.

## Takeaways
1. Backtracking is the go-to pattern for generating combinatorial structures.
2. Watch out for modern language feature dependencies in shared codebases.
3. Passing state via parameters makes recursive functions cleaner and safer.

## Where it applies
- **Data structures & patterns:** Recursion, Backtracking, Depth-First Search (DFS).
- **When to reach for it:** Whenever you need to explore all possible combinations, choices, or configuration spaces.
- **Similar problems:** Combinations, Permutations, Combination Sum, and Word Search.
