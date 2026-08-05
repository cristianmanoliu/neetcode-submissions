class Solution {
    
  /**
   * Main API: mutates the input board in-place so that surrounded 'O' cells become 'X'.
   *
   * @param board 2D grid containing only 'X' and 'O'; modified in-place
   */
  public void solve(char[][] board) {
    // Base case: null or degenerate boards, nothing to do
    if (board == null || board.length == 0 || board[0].length == 0) {
      return;
    }

    int rows = board.length;
    int cols = board[0].length;

    // 1) From all border 'O's, run DFS and mark connected safe region cells as 'T'.
    // Top and bottom rows
    for (int c = 0; c < cols; c++) {
      // Top row cell (0, c)
      if (board[0][c] == 'O') {
        dfsMarkSafe(0, c, board, rows, cols);
      }
      // Bottom row cell (rows - 1, c)
      if (board[rows - 1][c] == 'O') {
        dfsMarkSafe(rows - 1, c, board, rows, cols);
      }
    }

    // Left and right columns
    for (int r = 0; r < rows; r++) {
      // Left column cell (r, 0)
      if (board[r][0] == 'O') {
        dfsMarkSafe(r, 0, board, rows, cols);
      }
      // Right column cell (r, cols - 1)
      if (board[r][cols - 1] == 'O') {
        dfsMarkSafe(r, cols - 1, board, rows, cols);
      }
    }

    // 2) Post-processing:
    //    - Any 'O' not marked as 'T' is surrounded → flip to 'X'.
    //    - Any 'T' is safe/border-connected → restore back to 'O'.
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        if (board[r][c] == 'O') {
          // This 'O' never connected to the border reverse-flow, so it is surrounded
          board[r][c] = 'X';
        } else if (board[r][c] == 'T') {
          // This was a safe cell, restore its original 'O' value
          board[r][c] = 'O';
        }
      }
    }
  }

  /**
   * Reverse-flow DFS: starting from a border 'O', mark all reachable 'O' cells as safe 'T'. We only move to neighbors that are in-bounds and currently 'O'.
   *
   * @param r     current row
   * @param c     current column
   * @param board the board being mutated
   * @param rows  total row count (cached to avoid recomputing)
   * @param cols  total column count (cached to avoid recomputing)
   */
  private void dfsMarkSafe(int r, int c, char[][] board, int rows, int cols) {
    // Base case 1: out of bounds → stop recursion
    if (r < 0 || r >= rows || c < 0 || c >= cols) {
      return;
    }
    // Base case 2: not an 'O' anymore (already visited or is 'X') → stop
    if (board[r][c] != 'O') {
      return;
    }

    // Mark current cell as safe/visited using temporary marker 'T'
    board[r][c] = 'T';

    // Explore neighbors in 4 directions: down, up, right, left
    dfsMarkSafe(r + 1, c, board, rows, cols); // down
    dfsMarkSafe(r - 1, c, board, rows, cols); // up
    dfsMarkSafe(r, c + 1, board, rows, cols); // right
    dfsMarkSafe(r, c - 1, board, rows, cols); // left
  }
}
