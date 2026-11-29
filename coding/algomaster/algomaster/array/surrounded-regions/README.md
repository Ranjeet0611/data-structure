# Surrounded Regions

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/surrounded-regions) · **Difficulty:** Medium · **Language:** java

## Problem
Given a 2D board containing 'X' and 'O', capture all regions surrounded by 'X' by flipping all 'O's in those regions to 'X'.

## Approach
Instead of finding surrounded regions, start from all 'O's on the border. Use traversal to mark any 'O' connected to the border with a temporary character. Finally, flip remaining 'O's to 'X' and restore the temporary marks back to 'O'.

## Complexity
- Time Complexity: O(M * N) since every cell is visited a constant number of times.
- Space Complexity: O(M * N) in the worst case for the traversal queue or recursion stack.

## Review
The recursive DFS solution is clean and correct. However, it risks a StackOverflowError in Java for deep recursion on large grids.

## Improvements
Use iterative Breadth-First Search (BFS) with a Queue to eliminate recursion stack limits while keeping the optimal time and space complexity.

## Takeaways
- Working from boundaries inward is effective when edge-connectivity dictates internal component validity.
- Prefer iterative BFS or explicit stacks over recursive DFS in Java to avoid stack overflow exceptions.

## Where it applies
This pattern uses graph traversal algorithms (DFS/BFS) on 2D grids. Reach for it when solving connected component problems, flood fill operations, or boundary-reachability checks. It helps solve problems like Number of Islands, Pacific Atlantic Water Flow, and Flood Fill.
