# Clone Graph

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/clone-graph) · **Difficulty:** Medium · **Language:** java

## Problem
Clone an undirected graph, returning a deep copy of the connected component.

## Approach
Use Breadth-First Search (BFS) with a Hash Map.
Map original nodes to their cloned counterparts to prevent infinite loops in cyclic graphs.
Traverse the graph level by level and wire up all neighbor connections.

## Complexity
- Time: $O(V + E)$ to visit every vertex and edge.
- Space: $O(V)$ for the hash map and BFS queue.

## Review
The code is clean, concise, and safely handles null inputs.
It correctly avoids redundant node creation using the lookup map.

## Improvements
The accepted solution is already a good one.
No extra optimizations are needed.

## Takeaways
- Graph cloning requires a lookup mechanism to map original nodes to clones.
- This prevents infinite loops caused by graph cycles.
- Both BFS and DFS work well for deep copy problems.

## Where it applies
- Data structures: Hash Maps and Graphs.
- When to reach for it: Object serialization, deep copying objects with circular references, and dependency resolution.
- Similar problems: Copy List with Random Pointer, Course Schedule, and Pacific Atlantic Water Flow.
