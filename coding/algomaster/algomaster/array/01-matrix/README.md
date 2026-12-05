# 01 Matrix

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/01-matrix) · **Difficulty:** Medium · **Language:** java

## Problem
Find the distance of the nearest 0 for each cell in a binary matrix.

## Approach
The solution uses Multi-Source Breadth-First Search (BFS). It starts from all 0-cells simultaneously. It marks 1-cells as unvisited and updates neighbors layer by layer.

## Complexity
- Time Complexity: O(m * n) since each cell is processed a constant number of times.
- Space Complexity: O(m * n) for the queue and result matrix.

## Review
The accepted solution is already a good one. It cleanly implements the optimal multi-source BFS pattern.

## Improvements
The accepted solution is already optimal. No further optimizations are necessary.

## Takeaways
- Multi-source BFS finds shortest distances from multiple origins simultaneously.
- Sentinel values (-1) track unvisited nodes to avoid separate visited matrices.
- Primitive arrays reduce memory overhead compared to custom wrapper classes in Java.

## Where it applies
- Data structures/patterns: Multi-source BFS, Queue-based level-order traversal, Grid distance propagation.
- When to reach for it: Finding the shortest path from multiple sources to all other nodes in a grid or graph.
- Similar problems: Rotten Oranges, Walls and Gates, As Far from Land as Possible.
