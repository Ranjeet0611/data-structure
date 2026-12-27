# Permutation in String

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/permutation-in-string) · **Difficulty:** Medium · **Language:** java

## Problem
Determine if one string contains a permutation of another string as a substring.

## Approach
Use a fixed-size sliding window with a character frequency array. Expand the window with a right pointer and shrink it from the left. Track exact character matches incrementally to avoid scanning the entire frequency array on every step.

## Complexity
Time Complexity: O(N + M) where N and M are the lengths of the strings. Space Complexity: O(1) auxiliary space due to the fixed size 26 frequency array.

## Review
The initial solution correctly uses a sliding window but incurs extra overhead by checking all 26 frequencies on every window shift. 

## Improvements
Track the count of matching frequencies incrementally as characters enter and leave the window. This reduces window validation time from O(26) to O(1).

## Takeaways
Fixed-size sliding windows efficiently solve permutation and anagram problems. Tracking state changes incrementally prevents redundant full-array scans.

## Where it applies
Data structures: Frequency arrays and fixed-size sliding windows. 
When to reach for them: When searching for continuous subarrays or substrings that satisfy fixed condition constraints. 
Similar problems: 'Find All Anagrams in a String', 'Minimum Window Substring', 'Longest Substring Without Repeating Characters'.
