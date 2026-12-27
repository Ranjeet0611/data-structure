# Find All Anagrams in a String

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/find-all-anagrams-in-a-string) · **Difficulty:** Medium · **Language:** java

## Problem
Find all start indices of anagrams of a pattern string within a target string.

## Approach
The solution uses a fixed-size sliding window of length `p.length()` and a frequency array of size 26. It slides across string `s` using two pointers, updating character counts and checking if the window matches the pattern.

## Complexity
- Time Complexity: $O(N)$ where $N$ is the length of string `s`.
- Space Complexity: $O(1)$ auxiliary space for the fixed-size frequency array.

## Review
The solution is functionally correct and uses the sliding window pattern well. However, checking all 26 elements in the frequency array on every window shift introduces unnecessary overhead.

## Improvements
Maintain a running match count instead of scanning the entire frequency array on every step. This turns the inner check into an $O(1)$ operation.

## Takeaways
Sliding windows combined with frequency arrays excel at substring matching and permutation problems. Always track state changes incrementally rather than recomputing from scratch.

## Where it applies
This pattern uses fixed-size sliding windows and frequency arrays. Reach for it when processing contiguous subarrays or substrings with fixed constraints.
Similar problems include:
- Permutation in String
- Minimum Window Substring
- Longest Substring Without Repeating Characters
