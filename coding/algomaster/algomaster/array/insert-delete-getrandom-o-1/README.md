# Insert Delete GetRandom O(1)

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/insert-delete-getrandom-o1) · **Difficulty:** Medium · **Language:** java

## Problem
Design a data structure that supports insert, remove, and getRandom operations in constant time O(1).

## Approach
Combine an ArrayList and a HashMap. The ArrayList enables O(1) random access and removal. The HashMap maps values to their list indices for O(1) lookups. To delete in O(1) time without shifting, swap the target element with the last element in the list, update its index in the map, and remove from the end.

## Complexity
Time Complexity: O(1) average for insert, remove, and getRandom. 
Space Complexity: O(N) to store the elements.

## Review
The accepted solution is exceptionally well-written. The swap-with-last removal trick expertly avoids costly array shifting.

## Improvements
The accepted solution is already a good one. No further optimizations are needed.

## Takeaways
Combining a dynamic array with a hash map bridges the gap between O(1) random access and O(1) lookups. The swap-with-last pattern is vital for O(1) deletions in contiguous storage.

## Where it applies
Data structures and patterns: Hash Map + Dynamic Array (Index Mapping). Reach for this pattern when you need fast lookups, random sampling, and dynamic mutations simultaneously. 
Similar problems: Design Tic-Tac-Toe, All O(1) Data Structure, and randomized load balancing algorithms.
