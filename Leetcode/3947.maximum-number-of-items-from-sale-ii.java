import java.util.*;
class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cnt = new int[n + 1];
        for (int[] it : items) cnt[it[0]]++;
        int[] mult = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            int s = 0;
            for (int m = f; m <= n; m += f) s += cnt[m];
            mult[f] = s;
        }
        long[][] arr = new long[n][2];
        long pmin = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            arr[i][0] = items[i][1];
            arr[i][1] = mult[items[i][0]] - 1;
            pmin = Math.min(pmin, arr[i][0]);
        }
        Arrays.sort(arr, (a, b) -> Long.compare(a[0], b[0]));
        long R = budget;
        long value = 0;
        for (int i = 0; i < n; i++) {
            long p = arr[i][0], d = arr[i][1];
            if (p > 2 * pmin) break;
            long t = Math.min(d, R / p);
            R -= t * p;
            value += 2 * t;
            if (t < d) break;
        }
        value += R / pmin;
        return (int) value;
    }
}