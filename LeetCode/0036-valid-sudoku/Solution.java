class Solution {
    public boolean isValidSudoku(char[][] board) {
        // Track seen digits (1-9 mapped to indices 0-8)
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char val = board[r][c];
                if (val == '.') {
                    continue;
                }

                int num = val - '1'; // Convert '1'-'9' to 0-8
                int boxIndex = (r / 3) * 3 + (c / 3); // Map (r, c) to sub-box 0-8

                // If the digit has already been seen in the current row, column, or 3x3 box
                if (rows[r][num] || cols[c][num] || boxes[boxIndex][num]) {
                    return false;
                }

                rows[r][num] = true;
                cols[c][num] = true;
                boxes[boxIndex][num] = true;
            }
        }

        return true;
    }
}