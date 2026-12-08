# Top K Frequent Elements

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/top-k-frequent-elements) · **Difficulty:** Medium · **Language:** java

## Problem
Find the top $k$ most frequent elements in an integer array.

## Approach
Count element frequencies using a HashMap. Push all unique elements into a max-heap ordered by frequency, then poll $k$ times to get the result.

## Complexity
Time Complexity: $O(N + U \log U)$ where $N$ is the array size and $U$ is the number of unique elements. 
Space Complexity: $O(N)$ for the map and heap storage.

## Review
The current solution works correctly. However, it is suboptimal because pushing all unique elements into the heap takes $O(U \log U)$ time instead of utilizing a min-heap of size $k$ or bucket sort.

## Improvements
Refactor the solution using Bucket Sort. This achieves an optimal $O(N)$ time complexity by grouping numbers into frequency-indexed buckets and collecting the top $k$ elements from right to left.

## Takeaways
1. Frequency counting with HashMaps is a foundational pattern.
2. Heaps are useful for top-k problems, but bounding the heap size to $k$ improves efficiency.
3. Bucket Sort achieves $O(N)$ time when frequencies are bounded by array size.

## Where it applies
Data structures and patterns: HashMaps, Priority Queues, and Bucket Sort. 
When to reach for them: Counting occurrences, tracking trending items, and finding top-k elements under bounded ranges.
Similar problems: 'Kth Largest Element in an Array', 'Top K Frequent Words', and 'Design Hit Counter'.
