class Solution {
    public int minCost(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        final int K = 1024;
        boolean[][] prev = new boolean[n][K];
        boolean[][] curr = new boolean[n][K];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                java.util.Arrays.fill(curr[j], false);
                int v = grid[i][j];
                if (i == 0 && j == 0) {
                    curr[0][v] = true;
                    continue;
                }
                for (int x = 0; x < K; x++) {
                    boolean reachable = false;
                    if (i > 0 && prev[j][x]) reachable = true;
                    if (j > 0 && curr[j - 1][x]) reachable = true;
                    if (reachable) curr[j][x ^ v] = true;
                }
            }
            boolean[][] tmp = prev;
            prev = curr;
            curr = tmp;
        }
        for (int x = 0; x < K; x++) if (prev[n - 1][x]) return x;
        return -1;
    }
}