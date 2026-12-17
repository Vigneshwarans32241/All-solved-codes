import java.util.*;

class LazySegmentTree {
    private final int n;
    private final int kMod;
    private final long[] lazy;
    private final long[] sums;
    private final long[] squaredSums;

    public LazySegmentTree(int n, int kMod) {
        this.n = n;
        this.kMod = kMod;
        lazy = new long[4 * n];
        sums = new long[4 * n];
        squaredSums = new long[4 * n];
    }

    public void updateRange(int l, int r) {
        updateRange(0, 0, n - 1, l, r);
    }

    private void propagate(int i, int l, int r) {
        long gap = r - l + 1;
        long val = lazy[i];

        squaredSums[i] = (squaredSums[i]
                + 2L * val * sums[i] % kMod
                + val * val % kMod * gap % kMod) % kMod;

        sums[i] = (sums[i] + val * gap) % kMod;

        if (l < r) {
            lazy[i * 2 + 1] = (lazy[i * 2 + 1] + val) % kMod;
            lazy[i * 2 + 2] = (lazy[i * 2 + 2] + val) % kMod;
        }

        lazy[i] = 0;
    }

    public int getTreeSquaredSums() {
        return (int) squaredSums[0];
    }

    private void updateRange(int i, int start, int end, int l, int r) {
        if (lazy[i] > 0) {
            propagate(i, start, end);
        }

        if (end < l || start > r) {
            return;
        }

        if (start >= l && end <= r) {
            lazy[i] = 1;
            propagate(i, start, end);
            return;
        }

        int mid = (start + end) / 2;

        updateRange(i * 2 + 1, start, mid, l, r);
        updateRange(i * 2 + 2, mid + 1, end, l, r);

        sums[i] = (sums[i * 2 + 1] + sums[i * 2 + 2]) % kMod;
        squaredSums[i] = (squaredSums[i * 2 + 1]
                + squaredSums[i * 2 + 2]) % kMod;
    }
}

class Solution {
    public int sumCounts(List<Integer> nums) {
        final int kMod = 1_000_000_007;
        int n = nums.size();
        long ans = 0;

        Map<Integer, Integer> lastSeen = new HashMap<>();
        LazySegmentTree tree = new LazySegmentTree(n, kMod);

        for (int r = 0; r < n; r++) {
            int num = nums.get(r);
            int l = lastSeen.getOrDefault(num, -1) + 1;

            tree.updateRange(l, r);
            lastSeen.put(num, r);

            ans = (ans + tree.getTreeSquaredSums()) % kMod;
        }

        return (int) ans;
    }
}