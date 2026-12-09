# K Closest Points to Origin

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/k-closest-points-to-origin) · **Difficulty:** Medium · **Language:** java

## Problem
Find the $k$ closest points to the origin $(0, 0)$ in a 2D plane given an array of points.

## Approach
The current solution uses a priority queue to store all $N$ points. 
An optimized approach uses a Max-Heap of a fixed size $k$. 
We add points to the heap and remove the largest when the size exceeds $k$.

## Complexity
- Current Time: $O(N \log N)$
- Optimized Time: $O(N \log k)$
- Space: $O(k)$ for the heap

## Review
The current solution is correct but sub-optimal. 
It processes all elements through the heap and uses unnecessary wrapper objects. 
Using a bounded heap of size $k$ reduces time complexity and memory overhead.

## Improvements
- Use a Max-Heap capped at size $k$ to track only the smallest distances.
- Avoid wrapper objects by storing raw point arrays directly.
- Skip square root calculations by comparing squared Euclidean distances.

## Takeaways
- Use a heap of size $k$ instead of $N$ for top-$k$ problems to improve time complexity to $O(N \log k)$.
- Squared distance comparisons avoid costly floating-point operations.

## Where it applies
This pattern uses a bounded priority queue. Reach for it when you need to maintain a running subset of extreme values in a stream or large dataset.

Similar problems:
- Top K Frequent Elements
- Find Median from Data Stream
- Sliding Window Maximum
