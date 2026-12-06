# Non-overlapping Intervals

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/non-overlapping-intervals) · **Difficulty:** Medium · **Language:** java

## Problem
Find the minimum number of intervals to remove to make the rest non-overlapping.

## Approach
Sort the intervals by their end times in ascending order. Always pick the interval that ends the earliest to leave the maximum possible space for future intervals.

## Complexity
Time Complexity: O(N log N) for sorting.
Space Complexity: O(1) auxiliary space beyond the sorting stack by sorting the 2D array in place.

## Review
The initial logic is correct and uses the standard greedy strategy. However, wrapping the 2D array in custom Pair objects creates unnecessary heap allocations and extra memory overhead.

## Improvements
Sort the 2D array directly using a custom comparator. This eliminates helper objects and optimizes memory usage.

## Takeaways
1. Greedy algorithms with earliest-end-time sorting solve interval overlap problems efficiently.
2. Direct primitive array manipulation reduces garbage collection pressure compared to custom wrapper objects.

## Where it applies
Data structures and patterns: Greedy choice property, interval scheduling. Reach for this pattern when dealing with time ranges, scheduling, or overlapping resources. Similar problems: Meeting Rooms II, Minimum Number of Arrows to Burst Balloons, and Merge Intervals.
