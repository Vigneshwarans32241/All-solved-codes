class Solution {
    public int uniquePaths(int[][] grid) {
        final int MOD = 1_000_000_007;
        int m = grid.length, n = grid[0].length;
        int[][][] f = new int[m][n][2];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    long s = f[i][j][0] + f[i][j][1];
                    if (i == 0 && j == 0) s = 1;
                    s %= MOD;
                    if (s == 0) continue;
                    if (j + 1 < n) f[i][j + 1][0] = (int) ((f[i][j + 1][0] + s) % MOD);
                    if (i + 1 < m) f[i + 1][j][1] = (int) ((f[i + 1][j][1] + s) % MOD);
                } else {
                    if (i + 1 < m) f[i + 1][j][1] = (f[i + 1][j][1] + f[i][j][0]) % MOD;
                    if (j + 1 < n) f[i][j + 1][0] = (f[i][j + 1][0] + f[i][j][1]) % MOD;
                }
            }
        }
        return (int) (((long) f[m - 1][n - 1][0] + f[m - 1][n - 1][1]) % MOD);
    }
}