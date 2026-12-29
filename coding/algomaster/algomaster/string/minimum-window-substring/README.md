# Minimum Window Substring

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/minimum-window-substring) · **Difficulty:** Hard · **Language:** java

## Problem
Find the minimum window substring in `s` that contains all characters of `t`.

## Approach
Expand the right pointer until the window is valid. Then contract the left pointer while keeping it valid to minimize the length.

## Complexity
- **Time Complexity:** $O(m + n)$ because each character is visited at most twice.
- **Space Complexity:** $O(1)$ assuming a fixed alphabet size.

## Review
The solution is functionally correct and optimal in time. However, using a generic HashMap introduces boxing overhead.

## Improvements
Replace the HashMap with a fixed-size integer array of size 128 for ASCII characters. This eliminates hash lookups and reduces allocations.

## Takeaways
1. Sliding window is the standard pattern for substring range constraints.
2. Primitive frequency arrays beat HashMaps when the alphabet size is restricted.

## Where It Applies
- **Data Structures/Patterns:** Sliding window, primitive frequency arrays.
- **When to reach for it:** When searching for the shortest or longest contiguous subarrays or substrings that satisfy specific criteria.
- **Similar Problems:** Longest Substring Without Repeating Characters, Permutation in String, Find All Anagrams in a String.
