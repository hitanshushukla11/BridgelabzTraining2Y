RECURSION AND BACKTRACKING ASSIGNMENT

Problem 1: Recursive directory size

(a) Recursive structure
- Base case: If the current path is a file, return its size.
- Recursive case: If it is a directory, recursively calculate the size of every child and return their sum.
- The Java implementation is DirectorySizeCalculator.java.

(b) Trace for the supplied directory
src = main.java (100 KB) + utils.java (50 KB) = 150 KB
docs = readme.txt (10 KB) + guides
guides = setup.pdf (200 KB) = 200 KB
docs = 10 KB + 200 KB = 210 KB
project = src (150 KB) + docs (210 KB) + config.xml (20 KB) = 380 KB

Call sequence:
size(project)
  size(src)
    size(main.java) -> 100 KB
    size(utils.java) -> 50 KB
  returns 150 KB
  size(docs)
    size(readme.txt) -> 10 KB
    size(guides)
      size(setup.pdf) -> 200 KB
    returns 200 KB
  returns 210 KB
  size(config.xml) -> 20 KB
returns 380 KB

(c) Time complexity: O(F + D), where F is the number of files and D is the number of directories, because each entry is visited once. Auxiliary recursion space is O(H), where H is the maximum directory nesting depth.

(d) Yes. An explicit stack or queue can hold paths waiting to be processed. The iterative version avoids recursive call-stack growth but requires an explicit data structure. Both approaches are O(F + D).

(e) A symbolic link can create a cycle. Track canonical paths or file identity keys in a visited set. If an identity has already been visited, do not traverse it again. The Java recursive implementation follows this approach.

Problem 2: Word search for DREAM

(a) State: current row, current column, index of the next character, and visited-cell matrix.
Choices: any of the eight adjacent cells (horizontal, vertical, diagonal).
Constraints: the next cell must be in bounds, contain the required character, and not already be visited.
Goal: index equals the target word length.

(b) One successful path for the given grid:
D at (2,0) -> R at (1,1) -> E at (1,2) -> A at (2,2) -> M at (2,3).
Coordinates use zero-based row and column numbering. Every move is adjacent, and no cell is reused.

(c) The algorithm marks a matching cell as visited, recursively tests all eight neighbors, and unmarks the cell if none leads to a complete word. On success it returns true. The visited state is restored while returning.

(d) Let the grid contain N rows and M columns and the word length be L. There are at most N*M starting cells and up to 8 choices at each later step. A safe worst-case upper bound is O(N*M*8^(L-1)); recursion/visited storage is O(L) call depth plus O(N*M) for the visited matrix.

(e) To find all paths, do not stop at the first successful path. Record a copy of each completed coordinate path in a list, continue exploring, and restore visited cells after every branch. The list stores all found paths.

The Java implementation is WordSearch.java. It searches in all eight directions and checks that a cell is not reused.

Problem 3: N-Queens

(a) For N=8:
- Brute-force assignments with one queen independently selected for each row: 8^8 = 16,777,216.
- With exactly one queen per row and one distinct column per row: 8! = 40,320.
- Backtracking explores only placements that pass column and diagonal checks. The exact number of attempted nodes depends on the search order; pruning rejects conflicting partial boards early. It is not appropriate to claim a single estimated count without specifying whether failed candidate checks or accepted partial placements are counted.

(b) Use a one-dimensional board array where board[row] stores the queen's column. Track used columns, descending diagonals (row - col + N - 1), and ascending diagonals (row + col) in boolean arrays. A candidate is safe only if all three flags are false. Mark flags, recurse to the next row, then unmark flags when backtracking.

(c) For N=4, the first solution in left-to-right column order is:
board = [1, 3, 0, 2]
Rows:
. Q . .
. . . Q
Q . . .
. . Q .
The algorithm tries candidates row by row. If a row has no safe column, it returns to the previous row, clears the previous queen's column and diagonal flags, and tries the next column.

(d) To find only one solution, stop recursion immediately when the first complete placement is found. The NQueens.java program supports this behavior by using a first-only flag in its solve method; its default run prints all solutions.

(e) For forbidden squares, add a boolean forbidden[N][N] matrix and reject a candidate when forbidden[row][col] is true. This adds O(N^2) storage and an O(1) check per candidate. The worst-case exponential search bound remains factorial in the row-by-row, one-queen-per-row approach, although pruning may reduce actual work.

COMPILE AND RUN

Compile a file:
javac FileName.java

Run a LinkedList program:
java ClassName

Run recursion programs:
java DirectorySizeCalculator path_to_directory
java WordSearch
java NQueens 4

All Java source files in these folders contain no code comments.
