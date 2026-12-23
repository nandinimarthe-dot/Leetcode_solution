class Solution {
    public int uniquePaths(int m, int n) {
        int totalMoves = m + n - 2;
        int r = Math.min(m - 1, n - 1);
        long result = 1;

        for (int i = 1; i <= r; i++) {
            result = result * (totalMoves - r + i) / i;
        }

        return (int) result;
    }
}