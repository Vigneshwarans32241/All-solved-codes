import java.util.*;

class Solution {
    int m;
    int[] bitC;
    long[] bitS;

    void add(int idx, int c, long v) {
        for (; idx <= m; idx += idx & -idx) {
            bitC[idx] += c;
            bitS[idx] += v;
        }
    }

    int kth(int kk) {
        int pos = 0;
        int pw = Integer.highestOneBit(m);
        for (; pw > 0; pw >>= 1) {
            if (pos + pw <= m && bitC[pos + pw] < kk) {
                pos += pw;
                kk -= bitC[pos];
            }
        }
        return pos + 1;
    }

    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;

        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int u = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) sorted[u++] = sorted[i];
        }
        int[] vals = Arrays.copyOf(sorted, u);
        m = u;
        bitC = new int[m + 1];
        bitS = new long[m + 1];

        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            rank[i] = Arrays.binarySearch(vals, nums[i]) + 1;
        }

        int W = n - x + 1;
        long[] cost = new long[W];
        long total = 0;
        int medK = (x + 1) / 2;

        for (int i = 0; i < n; i++) {
            add(rank[i], 1, nums[i]);
            total += nums[i];
            if (i >= x) {
                add(rank[i - x], -1, -nums[i - x]);
                total -= nums[i - x];
            }
            if (i >= x - 1) {
                int mi = kth(medK);
                long med = vals[mi - 1];
                int cntLE = 0;
                long sumLE = 0;
                for (int p = mi; p > 0; p -= p & -p) {
                    cntLE += bitC[p];
                    sumLE += bitS[p];
                }
                cost[i - x + 1] = med * cntLE - sumLE + (total - sumLE) - med * (x - cntLE);
            }
        }

        long INF = Long.MAX_VALUE / 4;
        long[][] dp = new long[k + 1][n + 1];
        for (int j = 1; j <= k; j++) Arrays.fill(dp[j], INF);

        for (int j = 1; j <= k; j++) {
            for (int i = 1; i <= n; i++) {
                long best = dp[j][i - 1];
                if (i >= x && dp[j - 1][i - x] < INF) {
                    best = Math.min(best, dp[j - 1][i - x] + cost[i - x]);
                }
                dp[j][i] = best;
            }
        }
        return dp[k][n];
    }
}