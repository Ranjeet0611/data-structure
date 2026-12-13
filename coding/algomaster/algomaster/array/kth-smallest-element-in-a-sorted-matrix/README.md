# Kth Smallest Element in a Sorted Matrix

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/kth-smallest-element-in-a-sorted-matrix) · **Difficulty:** Medium · **Language:** java

## Problem
Find the $k$-th smallest element in an $n \times n$ matrix where rows and columns are sorted in ascending order.

## Approach
The current solution treats the matrix as an unsorted 2D array. It inserts every element into a max-heap of capacity $k$, removing excess elements. The root of the heap ends up as the target element.

## Complexity
Time Complexity: $O(n^2 \log k)$, because we process all matrix elements through a bounded heap.
Space Complexity: $O(k)$, required to store elements in the max-heap.

## Review
The solution works correctly and keeps space usage low at $O(k)$. However, it completely ignores the fact that the matrix rows and columns are already sorted.

## Improvements
Use binary search on the value range between the top-left and bottom-right corners. This eliminates heap overhead, dropping time complexity to $O(n \log(\text{max} - \text{min}))$ and space complexity to $O(1)$.

## Takeaways
1. Always leverage structural properties like sorted rows and columns instead of brute-forcing collections.
2. Binary search on the answer range is a powerful technique for monotonic search spaces.
3. Corner-to-corner matrix traversal lets you count elements in linear time without visiting every cell.

## Where it applies
Data Structures & Patterns: Binary search on answer ranges and sorted matrix/array traversal.
When to reach for it: When searching for a specific rank or value within a sorted search space where exact index navigation is non-trivial.
Similar problems: Find K Pairs with Smallest Sums, Find the Median in a Row-Sorted Matrix, Kth Smallest Number in Multiplication Table.
