# Course Schedule II

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/course-schedule-ii) · **Difficulty:** Medium · **Language:** java

## Problem
Find a valid ordering of courses to finish, given the total number of courses and their prerequisite pairs.

## Approach
Uses Depth First Search (DFS) for topological sort on a directed graph. 
A three-state tracking array detects cycles and a stack stores the post-order traversal sequence.

## Complexity
- Time: O(V + E) to visit every vertex and edge.
- Space: O(V + E) for the adjacency list, state array, and recursion stack.

## Review
The implementation is clean and idiomatic. 
The three-state DFS approach correctly handles cycle detection and ordering.

## Improvements
The accepted solution is already a good one. 
No algorithmic improvements are necessary.

## Takeaways
1. DFS with a three-state cycle detection mechanism solves topological sorting cleanly.
2. Pushing nodes to a stack after exploration reverses post-order traversal into the correct sequence.

## Where it applies
- **Data Structures / Patterns**: Directed Acyclic Graphs (DAG), adjacency lists, and state-tracking DFS.
- **When to use**: Whenever you need to sequence tasks or dependencies that have strict directional prerequisites.
- **Similar Problems**: Course Schedule I, Alien Dictionary, and Find Eventual Safe States.
