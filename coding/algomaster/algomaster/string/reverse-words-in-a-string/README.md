# Reverse Words in a String

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/reverse-words-in-a-string) · **Difficulty:** Medium · **Language:** java

## Problem
Reverse the words in a string in-place or with clean spacing, ignoring extra spaces.

## Approach
Scan the string from right to left using pointers. Extract words manually, skip spaces naturally, and append them to a StringBuilder with a single space separator.

## Complexity
Time Complexity: $O(N)$ for a single pass.
Space Complexity: $O(N)$ to build the result.

## Review
The initial solution ignored the trimmed string variable and used inefficient regex splitting that required extra filtering for empty tokens.

## Improvements
Avoid regex and extra array allocations. Use a right-to-left pointer approach to parse words efficiently and handle erratic whitespace in one pass.

## Takeaways
Always verify that intermediate variables are actually used. Manual character scanning is often faster and cleaner than heavy regex for string manipulation.

## Where it applies
Data structures and patterns: Two-pointer scanning, StringBuilders, character iteration. Use this pattern for text editors, log parsers, and command-line arguments. Similar problems: Valid Palindrome, Longest Substring Without Repeating Characters, and Reverse Words in a String II.
