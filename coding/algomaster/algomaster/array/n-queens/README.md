# N-Queens

**Platform:** [AlgoMaster](https://algomaster.io/practice/dsa/n-queens) · **Difficulty:** Hard · **Language:** java

## Problem
Place $N$ non-attacking queens on an $N \times N$ chessboard and return all distinct valid board configurations.

## Approach
The solution uses backtracking to place one queen per row. It uses three boolean tracking arrays to ensure no two queens share the same column or diagonals. This reduces conflict-checking time to $O(1)$ per placement.

## Complexity
- Time Complexity: $O(N!)$ in the worst case to explore valid configurations.
- Space Complexity: $O(N^2)$ to store the board state and recursion stack.

## Review
The initial approach used an exhaustive 8-direction scan and redundant conversions, adding unnecessary overhead. The optimized solution tracks state dynamically with lookup arrays, removing redundant scans and speeding up execution.

## Improvements
Replace expensive board scans with $O(1)$ boolean tracking arrays or bitmasks for columns and diagonals. Maintain a mutable character array during recursion to avoid costly object creation.

## Takeaways
- Exhaustive state-space search problems benefit heavily from pruning and $O(1)$ state validation.
- Recognizing structural constraints (like one queen per row) drastically reduces search space.
- Character arrays handle deep recursion states more efficiently than String allocations.

## Where it applies
- **Data Structures / Patterns:** Backtracking, Constraint Satisfaction, Lookup Arrays, Bitmasks.
- **When to reach for it:** Use this when you must explore combinatorial search spaces, find all valid configurations, or solve placement problems with strict geometric constraints.
- **Similar Problems:** Sudoku Solver, Word Search, Rat in a Maze.
