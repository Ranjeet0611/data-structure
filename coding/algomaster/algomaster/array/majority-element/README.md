# Majority Element

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/majority-element) · **Difficulty:** Easy · **Language:** java

## Problem
Find the element in an array that appears more than $n / 2$ times.

## Approach
Use the Boyer-Moore Voting Algorithm. Track a candidate and a count. Increment the count for matching elements, decrement for non-matching. Reset the candidate when the count hits zero. The true majority element will always survive to the end.

## Complexity
Time: $O(n)$ via a single pass.
Space: $O(1)$ using only two variables.

## Review
The accepted solution is already a good one. It is clean, correct, and meets the optimal time and space constraints.

## Improvements
The accepted solution is already optimal. No further optimizations are needed.

## Takeaways
The Boyer-Moore Voting Algorithm solves majority problems in linear time and constant space without needing hash maps or sorting.

## Where it applies
Use this pattern for consensus and frequency counting when one item dominates the dataset. 
- Data structures: Primitive counters and state variables.
- When to reach for it: When searching for an element that exceeds a strict frequency threshold.
- Similar problems: Majority Element II, Check If a Number Is Majority Element in a Sorted Array, Find the Majority Element in a Stream.
