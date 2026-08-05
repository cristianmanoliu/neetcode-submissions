class Solution {
  private static final int SIZE = 9;

  public boolean isValidSudoku(char[][] board) {
    // 1) Validate input dimensions
    if (board == null || board.length != SIZE) {
      return false;
    }
    for (int r = 0; r < SIZE; r++) {
      if (board[r] == null || board[r].length != SIZE) {
        return false;
      }
    }

    // 2) For each row i, we track used digits in sets for:
    //    row i, column i, and box i
    for (int i = 0; i < SIZE; i++) {
      Set<Character> rowSet = new HashSet<>();
      Set<Character> colSet = new HashSet<>();
      Set<Character> boxSet = new HashSet<>();

      for (int j = 0; j < SIZE; j++) {
        // ---- ROW CHECK ----
        char c = board[i][j];
        if (c != '.') {
          if (!rowSet.add(c)) {
            // duplicate in row i
            return false;
          }
        }

        // ---- COLUMN CHECK ----
        char d = board[j][i];
        if (d != '.') {
          if (!colSet.add(d)) {
            // duplicate in column i
            return false;
          }
        }

        // ---- 3×3 BOX CHECK ----
        // Map (i,j) → the i‑th box, j‑th position within that box:
        int boxRow = 3 * (i / 3) + (j / 3);
        int boxCol = 3 * (i % 3) + (j % 3);
        char e = board[boxRow][boxCol];
        if (e != '.') {
          if (!boxSet.add(e)) {
            // duplicate within this 3×3 sub‑box
            return false;
          }
        }
      }
    }

    // No duplicates found anywhere
    return true;
  }
}
