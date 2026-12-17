# Min Stack

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/min-stack) · **Difficulty:** Medium · **Language:** java

## Problem
Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.

## Approach
Use two stacks. The main stack stores all elements. An auxiliary min stack tracks the minimum element at each state. Push and pop updates both stacks conditionally.

## Complexity
Time Complexity: O(1) for all operations.  
Space Complexity: O(N) to store elements in the auxiliary stack.

## Review
The logic is correct and achieves optimal O(1) time. However, using the legacy `java.util.Stack` class adds unnecessary synchronization overhead.

## Improvements
Replace `java.util.Stack` with `java.util.Deque` backed by `ArrayDeque` for better performance.

## Takeaways
1. Auxiliary data structures solve time complexity bottlenecks.
2. Tracking state parallel to a primary collection is a powerful pattern.
3. Always prefer `ArrayDeque` over the legacy `Stack` class in Java.

## Where It Applies
Data Structure/Pattern: Auxiliary tracking stack.  
When to use: Whenever you need constant-time queries for rolling aggregates over a LIFO or FIFO stream.  
Similar problems: Max Stack, Sliding Window Maximum, and Largest Rectangle in Histogram.
