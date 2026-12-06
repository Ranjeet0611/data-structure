# Insert Interval

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/insert-interval) · **Difficulty:** Medium · **Language:** java

## Problem
Insert a new interval into a sorted list of non-overlapping intervals, merging any overlaps.

## Approach
The optimized approach uses a single-pass linear scan with three phases. First, add all intervals ending before the new interval starts. Second, merge all overlapping intervals into the new interval. Third, add the remaining intervals.

## Complexity
- Time Complexity: O(N) by leveraging the pre-sorted input.
- Space Complexity: O(N) to store the resulting list of intervals.

## Review
The initial solution appends the new interval and sorts the entire list from scratch, resulting in O(N log N) time. Because the input is already sorted, sorting again is redundant.

## Improvements
Avoid sorting entirely. Use a single pass to collect non-overlapping intervals, merge overlapping ones on the fly, and append the rest.

## Takeaways
Always check if input data is already sorted. Leveraging pre-existing ordering can reduce time complexity from O(N log N) down to O(N).

## Where it applies
Data structures and patterns: Interval manipulation and linear scanning. Reach for this pattern when dealing with ranges, timelines, and overlapping events in scheduling apps or database query ranges.
Similar problems:
- Merge Intervals
- Meeting Rooms II
- Employee Free Time
