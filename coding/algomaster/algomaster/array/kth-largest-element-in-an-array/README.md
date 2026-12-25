# Kth Largest Element in an Array

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/kth-largest-element-in-an-array) · **Difficulty:** Medium · **Language:** java

## Problem
Find the kth largest element in an unsorted array efficiently without fully sorting it.

## Approach
Use the Quickselect algorithm. Partition the array around a pivot and recursively search only the partition containing the target index.

## Complexity
Time: O(N) on average, O(N^2) in the worst case. 
Space: O(log N) average for the recursion stack.

## Review
The implementation is clean, modular, and correctly maps the kth largest element to the target sorted index.

## Improvements
Add a randomized pivot selection to avoid worst-case O(N^2) time complexity on sorted inputs.

## Takeaways
- Quickselect finds the kth element in average O(N) time without full sorting.
- Always randomize pivots in partition-based algorithms to prevent worst-case performance.

## Where it applies
Data structures and patterns: Divide-and-conquer, Quickselect, in-place partitioning. 
When to reach for it: When you need order statistics (like percentiles, medians, or top-k elements) faster than a full O(N log N) sort. 
Similar problems: Top K Frequent Elements, K Closest Points to Origin, Median of Two Sorted Arrays.
