class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int minP = Integer.MAX_VALUE;
        int[] dp = new int[budget + 1];
        for (int i = 0; i < n; i++) {
            int f = 0;
            for (int j = 0; j < n; j++) {
                if (j != i && items[j][0] % items[i][0] == 0) {
                    f++;
                }
            }
            int p = items[i][1];
            minP = Math.min(minP, p);
            for (int b = budget; b >= p; b--) {
                dp[b] = Math.max(dp[b], dp[b - p] + 1 + f);
            }
        }
        int ans = 0;
        for (int b = 0; b <= budget; b++) {
            ans = Math.max(ans, dp[b] + (budget - b) / minP);
        }
        return ans;
    }
}