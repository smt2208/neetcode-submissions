class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];

        // Base case 1: First column has only 1 path (all down moves)
        for (int r = 0; r < m; r++) {
            dp[r][0] = 1;
        }

        // Base case 2: First row has only 1 path (all right moves)
        for (int c = 0; c < n; c++) {
            dp[0][c] = 1;
        }

        // Fill the rest of the grid: paths from top + paths from left
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                dp[r][c] = dp[r - 1][c] + dp[r][c - 1];
            }
        }

        // Bottom-right corner holds the final answer
        return dp[m - 1][n - 1];
    }
}
