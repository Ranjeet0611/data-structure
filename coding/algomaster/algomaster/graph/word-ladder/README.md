# Word Ladder

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/word-ladder) · **Difficulty:** Hard · **Language:** java

## Problem
Find the length of the shortest transformation sequence from a start word to an end word, changing only one letter at a time, using a given dictionary of words.

## Approach
The accepted solution is already a good one. It models the problem as an unweighted graph and uses Breadth-First Search (BFS). Instead of building an explicit adjacency list, it dynamically generates single-character mutations on the fly and uses a hash set for fast dictionary lookups.

## Complexity
Time Complexity: $O(N \cdot L \cdot 26)$, where $N$ is the number of words and $L$ is the word length.
Space Complexity: $O(N \cdot L)$ for the queue and visited set.

## Review
The solution is clean, modular, and correctly implements level-order traversal using BFS. This guarantees the shortest path in an unweighted graph and avoids expensive upfront graph creation.

## Improvements
The accepted solution is already a good one. No extra optimizations are necessary.

## Takeaways
- Implicit graph traversal avoids expensive upfront adjacency list construction.
- BFS guarantees the shortest path in unweighted graphs.
- Dynamic neighbor generation (testing character mutations) is efficient for string-based state spaces.

## Where it applies
Data structures and patterns: Graphs, Breadth-First Search (BFS), and dynamic neighbor generation. 

Reach for this pattern when finding the shortest path or minimum steps in an unweighted state-space graph where valid transitions can be computed on the fly. 

Similar well-known problems:
- Minimum Genetic Mutation
- Open the Lock
- Word Ladder II
