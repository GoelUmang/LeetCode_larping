class Solution {

    public int countPyramids(int[][] grid) {
        int m = grid.length,
            n = grid[0].length;
        int[][] fertile = new int[m][n];
        int ans = 0;

        // straight one
        for (int i = m - 1; i >= 0; --i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 0) {
                    fertile[i][j] = -1;
                } else if (i == m - 1 || j == 0 || j == n - 1) {
                    fertile[i][j] = 0;
                } else {
                    fertile[i][j] =
                        Math.min(
                            Math.min(fertile[i + 1][j - 1], fertile[i + 1][j]),
                            fertile[i + 1][j + 1]) + 1;
                    ans += fertile[i][j];
                }
            }
        }

        // Inverse pyramids
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 0) {
                    fertile[i][j] = -1;
                } else if (i == 0 || j == 0 || j == n - 1) {
                    fertile[i][j] = 0;
                } else {
                    fertile[i][j] =
                        Math.min(
                            Math.min(fertile[i - 1][j - 1], fertile[i - 1][j]),
                            fertile[i - 1][j + 1]
                        ) + 1;
                    ans += fertile[i][j];
                }
            }
        }

        return ans;
    }
}