# Palindrome Partitioning

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/palindrome-partitioning) · **Difficulty:** Medium · **Language:** java

## Problem
Find all possible ways to partition a given string such that every substring in the partition is a palindrome.

## Approach
The accepted solution uses backtracking. It tries every possible ending point for a substring starting at the current index. If the substring is a palindrome, it adds it to the current list and recursively processes the rest of the string. Once the string ends, it saves the partition.

## Complexity
- **Time Complexity:** $O(N \cdot 2^N)$ because there are up to $2^{N-1}$ possible partitions and each takes $O(N)$ to validate.
- **Space Complexity:** $O(N)$ for the recursion stack and current tracking list.

## Review
The solution is clean, concise, and correctly implements the backtracking pattern. The helper function checks palindromes efficiently, and the mutable state is managed properly.

## Improvements
The accepted solution is already a good one.

## Takeaways
- Backtracking is the standard pattern for generating all configurations meeting specific constraints.
- Combining search state with validation functions keeps code modular.
- Properly adding and removing state prevents data contamination across recursive branches.

## Where it applies
This pattern applies to combinatorial search, constraint satisfaction, and sequence parsing. Reach for it when you need to find all valid combinations or segmentations of data. 

Similar problems:
- Word Break
- Combination Sum
- Permutations
