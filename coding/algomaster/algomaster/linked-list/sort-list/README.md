# Sort List

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/sort-list) · **Difficulty:** Medium · **Language:** java

## Problem
Sort a singly linked list in $O(n \log n)$ time using constant space complexity if possible.

## Approach
The accepted solution implements the Merge Sort algorithm for a singly linked list. It uses the fast and slow pointer technique to find the middle of the linked list, splits it into two halves, recursively sorts both halves, and finally merges them back together.

## Complexity
Time Complexity: $O(n \log n)$ because we divide the list in half at each step and perform a linear scan to merge. Space Complexity: $O(\log n)$ due to the recursive call stack frames.

## Review
The implementation is clean, idiomatic, and correct. It properly handles edge cases such as empty lists or lists with a single element. The merge routine avoids redundant node creation by manipulating pointer references directly.

## Improvements
While the time complexity is optimal, space complexity is $O(\log n)$. To achieve $O(1)$ auxiliary space, an iterative bottom-up merge sort approach can be used instead of top-down recursion.

## Takeaways
1. Fast and slow pointers are the standard tool for finding the midpoint of a linked list.
2. Merge Sort is the ideal sorting algorithm for linked lists because sequential access makes pointer-based merging efficient.
3. Recursion introduces $O(\log n)$ stack space overhead, which can be eliminated using bottom-up iteration.

## Where it applies
Data structures and patterns: Divide and conquer, fast/slow pointers, and pointer manipulation for merging. 
Reach for these when processing sequential data streams or managing memory free lists where random access is unavailable.
Similar well-known problems: Merge k Sorted Lists, Reorder List, and Partition List.
