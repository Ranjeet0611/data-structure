# Number of Provinces

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/number-of-provinces) · **Difficulty:** Medium · **Language:** java

## Problem
Count the total number of disconnected provinces (connected components) in an undirected graph given as an adjacency matrix.

## Approach
The solution uses Depth-First Search (DFS) to explore connected nodes. It loops through all cities, and whenever it finds an unvisited city, it triggers a DFS traversal and increments the province count.

## Complexity
Time Complexity: $O(n^2)$ because we inspect every cell in the $n \times n$ adjacency matrix.
Space Complexity: $O(n)$ for the visited array and the DFS recursion stack.

## Review
The initial approach unnecessarily converted the matrix into an adjacency list. This adds extra overhead and allocation time.

## Improvements
Traverse the `isConnected` matrix directly. This removes extra data structures, saves memory, and simplifies the code.

## Takeaways
Avoid converting input data structures unless necessary. Working directly with the given matrix often yields cleaner and more efficient code.

## Where it applies
This pattern uses Graph Traversal (DFS/BFS) for Connected Components. Reach for it when you need to group related items or count clusters. Similar problems include:
- Number of Islands
- Redundant Connection
- Accounts Merge
