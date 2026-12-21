# LRU Cache

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/lru-cache) · **Difficulty:** Medium · **Language:** java

## Problem
Design a data structure for Least Recently Used (LRU) caching that supports `get` and `put` operations in O(1) time.

## Approach
The solution combines a HashMap with a custom doubly linked list. The HashMap maps keys to list nodes for O(1) lookups. The doubly linked list tracks usage order, putting the most recently used items near the head and least recently used items near the tail.

## Complexity
Time Complexity: O(1) average time for both get and put operations. 
Space Complexity: O(capacity) to store elements in the map and list.

## Review
The accepted solution is a clean, standard implementation. It uses sentinel head and tail nodes to avoid null checks. Relocating nodes causes slight map churn, but the code remains functionally correct and easy to follow.

## Improvements
The accepted solution is already a good one. No algorithmic changes are needed.

## Takeaways
- Combine a hash map and a doubly linked list for O(1) cache operations.
- Use dummy head and tail nodes to eliminate edge case null checks.
- Keep helper methods focused on pointer updates to maintain readability.

## Where It Applies
This pattern applies whenever you need O(1) access paired with recency-based eviction. Use it for in-memory caches, database buffer pools, and browser history. Similar problems include LFU Cache, All O(1) Data Structure, and Time-Based Key-Value Store.
