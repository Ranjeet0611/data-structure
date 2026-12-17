# Daily Temperatures

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/daily-temperatures) · **Difficulty:** Medium · **Language:** java

## Problem
Find the number of days you have to wait until a warmer temperature for each day in a daily temperatures array.

## Approach
Use a Monotonic Decreasing Stack. Iterate backwards through the array. Maintain a stack of indices to track future warmer days in linear time.

## Complexity
- Time: O(n) because each index is pushed and popped at most once.
- Space: O(n) for the stack and result array.

## Review
The solution is correct, clean, and implements the optimal monotonic stack pattern.

## Improvements
Replace the legacy `java.util.Stack` with `java.util.ArrayDeque` for better performance and remove redundant variable declarations.

## Takeaways
- Monotonic stacks efficiently solve "next greater or smaller element" problems.
- Iterating backwards helps resolve future dependencies.
- Always prefer `ArrayDeque` over `Stack` in Java.

## Where it applies
- Data structures: Monotonic Stack.
- When to reach for it: When you need to find the next or previous greater/smaller element in a sequence efficiently.
- Similar problems: Next Greater Element I/II, Trapping Rain Water, Largest Rectangle in Histogram, and Sum of Subarray Minimums.
