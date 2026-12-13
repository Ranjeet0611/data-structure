# Find Median from Data Stream

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/find-median-from-data-stream) · **Difficulty:** Hard · **Language:** java

## Problem
Design a data structure that efficiently adds numbers from a stream and finds the running median.

## Approach
The accepted solution uses the two-heap pattern. It maintains a max-heap for the lower half and a min-heap for the upper half. The heaps stay balanced so the median is always accessible immediately.

## Complexity
- Time Complexity: $O(\log n)$ per add operation, $O(1)$ to find the median.
- Space Complexity: $O(n)$ to store all numbers in the heaps.

## Review
The solution is clean, elegant, and correctly implements the dual-heap pattern. The balance logic is robust and handles odd and even counts correctly.

## Improvements
The accepted solution is already a good one. No major algorithmic improvements are needed for the general streaming problem.

## Takeaways
1. The two-heap pattern is powerful for streaming percentile and median queries.
2. Maintaining balance invariants during insertion keeps extraction operations extremely fast.
3. Always consider boundary conditions like empty states or odd and even total counts.

## Where It Applies
- Data Structures: Heaps and Priority Queues.
- Patterns: Two-Heaps pattern for dynamic data partitioning.
- When to reach for it: Any time you need to track dynamic medians or percentiles in real-time data streams, such as telemetry monitoring, financial tickers, or live analytics.
- Similar problems: Sliding Window Median, IPO, and Meeting Rooms III.
