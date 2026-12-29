# Sliding Window Maximum

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/sliding-window-maximum) · **Difficulty:** Hard · **Language:** java

## Problem
Find the maximum element in every sliding window of size $k$ as it moves across an array.

## Approach
The current solution uses a Max-Heap combined with a sliding window pointer. It adds elements to the heap and removes elements falling out of the window. 

## Complexity
- Time Complexity: $O(N \log K)$ average, but $O(N \cdot K)$ worst-case due to arbitrary heap removals.
- Space Complexity: $O(K)$ to store window elements in the heap.

## Review
The logic is correct and handles window bounds properly. However, calling `PriorityQueue.remove(Object)` takes $O(K)$ time. This causes Time Limit Exceeded (TLE) errors on large test cases.

## Improvements
Replace the PriorityQueue with a monotonic `Deque`. Store array indices instead of values, and keep the deque strictly decreasing. This drops the time complexity to $O(N)$.

## Takeaways
- Arbitrary removals from a standard PriorityQueue take linear time and ruin performance.
- Monotonic deques solve sliding window extrema problems in strict $O(N)$ time.

## Where it applies
Use the **Monotonic Queue** pattern when processing sliding windows to track maximums or minimums efficiently. Reach for it when you need to maintain a dynamically changing subset of elements in linear time. Similar problems include:
- Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit
- Shortest Subarray with Sum at Least K
- Sliding Window Median
