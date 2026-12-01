# Climbing Stairs

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/climbing-stairs) · **Difficulty:** Easy · **Language:** java

## Problem
Find the number of distinct ways to climb to the top of a staircase with $n$ steps, taking either 1 or 2 steps at a time.

## Approach
The accepted solution uses top-down dynamic programming with memoization. A recursive helper function computes the ways to reach each step. A cache array prevents redundant calculations. Base cases handle exact step completion and negative step counts.

## Complexity
- Time Complexity: $O(n)$, because each subproblem is computed only once.
- Space Complexity: $O(n)$, for the recursion stack and memoization table.

## Review
The implementation is correct and avoids exponential time complexity. The logic flows well, though base case ordering could be slightly tidier. Overall, it is clean and effective.

## Improvements
The accepted solution is already a good one. 

## Takeaways
1. Recognizing recurrence relations enables dynamic programming optimizations.
2. Top-down memoization is intuitive, but bottom-up iteration reduces space and avoids stack overflow.

## Where it applies
This pattern relies on Dynamic Programming and state-transition recurrence relations. Reach for this approach when a problem can be broken down into overlapping subproblems with optimal substructure. It helps solve problems like House Robber, Coin Change, Edit Distance, and Unique Paths.
