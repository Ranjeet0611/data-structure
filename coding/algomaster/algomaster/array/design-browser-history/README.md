# Design Browser History

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/design-browser-history) · **Difficulty:** Medium · **Language:** java

## Problem
Design a data structure that simulates a web browser's history, supporting visiting new URLs, and moving back and forth through history steps.

## Approach
The accepted solution uses a Doubly Linked List to model pages. A better approach uses a dynamic array and an index pointer. This avoids node allocation overhead and handles history truncation efficiently.

## Complexity
- Time Complexity: O(1) for all operations (`visit`, `back`, and `forward`).
- Space Complexity: O(N) where N is the total number of visited URLs stored in the array.

## Review
The linked list solution works well within constraints, but a dynamic array with arithmetic pointer adjustments is faster and cleaner. It achieves O(1) random-step jumps instead of sequential node traversal.

## Improvements
Use an `ArrayList` and a `currentIndex` integer to manage history state. Truncate forward history on new visits, and update the index directly using basic bounds math.

## Takeaways
1. Undo/redo and history navigation map well to dynamic arrays with index pointers.
2. Dynamic arrays offer O(1) random-step access, beating sequential node traversal for jump-heavy operations.

## Where it applies
This pattern uses dynamic arrays and index tracking to manage sequential states. Reach for it when building undo/redo systems or navigation history. Similar problems include text editor undo/redo systems, client-side browser routing, and database transaction logs.
