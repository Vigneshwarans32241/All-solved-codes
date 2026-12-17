class Solution {
    public int climbStairs(int n, int[] costs) {
        long INF = Long.MAX_VALUE / 2;
        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int j = 1; j <= n; j++) {
            for (int k = 1; k <= 3 && j - k >= 0; k++) {
                dp[j] = Math.min(dp[j], dp[j - k] + (long) k * k);
            }
            dp[j] += costs[j - 1];
        }
        return (int) dp[n];
    }
}