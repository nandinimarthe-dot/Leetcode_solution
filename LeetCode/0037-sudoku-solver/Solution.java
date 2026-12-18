class Solution {
    private boolean[][] rows = new boolean[9][9];
    private boolean[][] cols = new boolean[9][9];
    private boolean[][] boxes = new boolean[9][9];

    public void solveSudoku(char[][] board) {
        // Initialize tracking arrays with the existing digits on the board
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    int num = board[r][c] - '1';
                    int boxIndex = (r / 3) * 3 + (c / 3);
                    rows[r][num] = true;
                    cols[c][num] = true;
                    boxes[boxIndex][num] = true;
                }
            }
        }

        backtrack(board, 0, 0);
    }

    private boolean backtrack(char[][] board, int r, int c) {
        // Move to the next row if we finished the current one
        if (c == 9) {
            r++;
            c = 0;
        }
        // All rows filled successfully
        if (r == 9) {
            return true;
        }

        // Skip cells that are already filled
        if (board[r][c] != '.') {
            return backtrack(board, r, c + 1);
        }

        int boxIndex = (r / 3) * 3 + (c / 3);

        // Try digits '1' through '9' (mapped to 0-8)
        for (int num = 0; num < 9; num++) {
            if (!rows[r][num] && !cols[c][num] && !boxes[boxIndex][num]) {
                // Place digit and mark as used
                board[r][c] = (char) (num + '1');
                rows[r][num] = true;
                cols[c][num] = true;
                boxes[boxIndex][num] = true;

                // Recurse to the next cell
                if (backtrack(board, r, c + 1)) {
                    return true;
                }

                // Undo placement (backtrack) if it didn't lead to a solution
                board[r][c] = '.';
                rows[r][num] = false;
                cols[c][num] = false;
                boxes[boxIndex][num] = false;
            }
        }

        return false;
    }
}