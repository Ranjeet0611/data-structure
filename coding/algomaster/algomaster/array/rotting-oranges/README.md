# Rotting Oranges

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/rotting-oranges) · **Difficulty:** Medium · **Language:** java

## Problem
Find the minimum time needed for all fresh oranges to rot in a grid via adjacent spread, or return -1 if impossible.

## Approach
The solution uses multi-source Breadth-First Search (BFS). It adds all initial rotten oranges to a queue at minute zero. It then propagates the rotting effect level by level to adjacent fresh oranges.

## Complexity
- Time Complexity: O(M * N) since every grid cell is processed a constant number of times.
- Space Complexity: O(M * N) in the worst case to hold all coordinates in the queue.

## Review
The solution is correct and cleanly implemented. However, creating custom objects for every queue entry adds unnecessary memory overhead. A final grid scan is also used to check for remaining fresh oranges.

## Improvements
Track the fresh orange count upfront and decrement it as they rot. This removes the need for a final grid scan. Use primitive arrays for queue coordinates to reduce object allocation.

## Takeaways
Multi-source BFS handles simultaneous outward propagation efficiently. Tracking counts dynamically during traversal prevents redundant scans.

## Where it applies
- Data structures and patterns: Breadth-First Search (BFS), multi-source grid traversal.
- When to reach for it: Simulating wave-front expansion, shortest paths, or infection spreads.
- Similar problems: Walls and Gates, 01 Matrix, Shortest Path in Binary Matrix.
