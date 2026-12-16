# Decode String

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/decode-string) · **Difficulty:** Medium · **Language:** java

## Problem
Decode a string containing nested encoded substrings (e.g., `3[a2[c]]`), where a number `k` precedes brackets to indicate that the enclosed string should be repeated `k` times.

## Approach
The accepted solution uses a single character stack to push characters until a closing bracket is found, then pops elements to decode substrings. The optimized approach uses two parallel stacks: a `countStack` for multipliers and a `resStack` for `StringBuilder` objects. This avoids character-by-character stack overhead and string reversals.

## Complexity
- Time Complexity: $O(N \times M)$, where $N$ is the output string length and $M$ is the max multiplier.
- Space Complexity: $O(N)$ to store characters and strings in the stacks.

## Review
The initial solution is correct and handles nested brackets. However, using a character stack with repeated character-by-character pushes and inefficient string insertions degrades performance.

## Improvements
Use two parallel stacks to track counts and string builders separately. This removes the need for individual character pushes, string reversals, and slow insertions.

## Takeaways
1. Character stacks often cause overhead in string parsing due to boxing and rebuilding.
2. Parallel stacks (one for state, one for partial results) effectively evaluate nested expressions with delimiters.

## Where It Applies
Data structures and patterns: Stacks, parallel stacks, and state tracking for nested grammars. Reach for these when processing hierarchical or nested text formats. Similar well-known problems include:
- Basic Calculator
- Evaluate Reverse Polish Notation
- Valid Parentheses
