# Longest Substring Without Repeating Characters

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/longest-substring-without-repeating-characters) · **Difficulty:** Medium · **Language:** java

## Problem
Find the length of the longest substring without repeating characters in a given string.

## Approach
Use a sliding window with a HashMap to track the last seen index of each character. As the right pointer expands, if a duplicate is found, jump the left pointer directly past its previous occurrence.

## Complexity
Time Complexity: O(N) since each character is visited at most twice. Space Complexity: O(min(N, A)) where A is the character set size.

## Review
The original solution is correct and runs in O(N) time. However, it uses a redundant inner while loop and explicit map removals. It can be written much more cleanly.

## Improvements
Eliminate the inner while loop. Update the left pointer directly using `Math.max(left, map.get(c) + 1)` and update the character index in the map.

## Takeaways
Sliding window patterns paired with HashMaps are powerful for substring and subarray problems. Bypassing inner loops keeps code concise and reduces off-by-one errors.

## Where it applies
This pattern uses the **Sliding Window** and **HashMap** data structures. Reach for them when processing contiguous sequences, arrays, or streams where you need to track state within a dynamic range. 

Similar problems include:
- Minimum Window Substring
- Longest Substring with At Most K Distinct Characters
- Permutation in String
