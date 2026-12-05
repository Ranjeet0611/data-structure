# Merge Intervals

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/merge-intervals) · **Difficulty:** Medium · **Language:** java

## Problem
Merge overlapping intervals from a collection of ranges.

## Approach
Sort intervals by their start times in ascending order. Iterate through the sorted list while keeping track of the current active interval. If the next interval overlaps, merge them by extending the end time. If it does not overlap, finalize the current interval and move on.

## Complexity
Time Complexity: O(N log N) due to sorting, followed by a linear O(N) scan. 
Space Complexity: O(N) to store the result list.

## Review
The solution is clean, concise, and correctly handles all core requirements. There is a minor stylistic redundancy when handling the first element, but it does not affect correctness or performance.

## Improvements
The accepted solution is already a good one. No extra optimizations are needed.

## Takeaways
1. Sorting by start times turns geometric overlaps into a simple linear scan.
2. Keeping a reference to the active interval avoids redundant list lookups.
3. Always handle edge cases like single-element inputs.

## Where it applies
Data structures and patterns: Sorting paired with a greedy linear scan.
When to reach for it: Use this pattern for scheduling, overlapping ranges, and resource allocation problems.
Similar problems: Meeting Rooms, Insert Interval, Employee Free Time, Interval List Intersections.
