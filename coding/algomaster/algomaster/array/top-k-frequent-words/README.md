# Top K Frequent Words

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/top-k-frequent-words) · **Difficulty:** Medium · **Language:** java

## Problem
Find the top $k$ most frequent words in an array, sorting ties lexicographically.

## Approach
Count word frequencies with a HashMap. Use a bounded PriorityQueue of size $k$ to keep only the highest frequencies and correct tie-breaks.

## Complexity
Time: $O(N \log k)$ where $N$ is the number of unique words. Space: $O(N)$ for the map and heap.

## Review
The initial solution works but takes $O(N \log N)$ by processing all unique words in the heap. 

## Improvements
Constrain the priority queue size to $k$. Evict elements that fall outside the top $k$ boundary during iteration to optimize performance.

## Takeaways
Bounded priority queues reduce time complexity from $O(N \log N)$ to $O(N \log k)$ for Top $K$ problems.

## Where it applies
This uses HashMaps and Heaps for frequency counting and partial sorting. Use it for trending analytics and log parsing. Similar problems include "Top K Frequent Elements", "Kth Largest Element in an Array", and "Design Search Autocomplete System".
